#!/usr/bin/env python3
"""
HD Asset Upscaler & Audio/Data Pipeline for Fishing Legend Android.

Upscales all standalone PNGs and packed .dat PNG archives (fish.dat, item.dat,
aqua.dat, play.dat) by SCALE (default 4x: 320x240 -> 1280x960) using:
- Alpha-preserving RGBA conversion (honoring PNG tRNS)
- Color bleeding into transparent pixels to eliminate dark halos
- Alpha-premultiplied Lanczos4 resampling
- Subtle edge-preserving bilateral smoothing on illustrations/backgrounds
- Subtle unsharp mask for crisp HD detail
- Per-cell upscaling for bitmap fonts and fixed-grid sprite sheets (zero bleed)

Also copies MIDI audio (s/*.mid), localization tables (t/*.t), and game data
tables (*.dat) to app/src/main/assets/, generates asset_manifest.json with
updated .dat byte offsets, and creates HD ic_launcher icons in res/drawable-*.
"""

import argparse
import io
import json
import os
import shutil
from pathlib import Path

import cv2
import numpy as np
from PIL import Image

# Exact byte-offset tables from J2ME class `e.java`
DAT_OFFSETS = {
    "fish.dat": [
        0, 625, 1180, 1749, 2408, 3096, 3871, 4409, 5299, 5967, 7042, 7536,
        8183, 8482, 9021, 9385, 9933, 10476, 10806, 11375, 12093, 12913, 13282,
        13931, 14479, 14920, 15410, 16092, 16595, 17392, 18509, 19219, 19784,
        20457, 21054, 21670, 22610, 23208, 23850, 24824, 25079,
    ],
    "item.dat": [
        0, 194, 400, 606, 812, 990, 1168, 1346, 1537, 1721, 1899, 2119, 2314,
        2492, 2712, 2929, 3116, 3279, 3477, 3667, 3925, 4102, 4279, 4456, 4633,
        4819, 4981, 5169, 5416, 5578, 5804, 5973, 6129, 6291, 6507, 6709, 6957,
        7208, 7428, 7660, 7840, 8020, 8235, 8416, 8622, 8828, 9034, 9240, 9446,
        9627, 9840, 10049, 10298, 10491, 10708, 10972, 11238, 11504, 11770,
        12022, 12283, 12492, 12744, 13010, 13184, 13367, 13579, 13726, 13914,
        14102, 14294, 14501, 14706, 14913,
    ],
    "aqua.dat": [
        0, 288, 597, 921, 1387, 1767, 2141, 2464, 2811, 3150, 3642, 3932, 5866,
        6283, 6958, 7710, 8184, 8409, 8632, 8849, 10250,
    ],
    "play.dat": [
        0, 529, 995, 1423, 2136, 2677, 3031, 3628, 3740, 3850, 3957, 4068, 4179,
        4295, 4418, 4552, 4694, 4839, 5171, 5369, 5531, 5706, 5927, 6201, 6361,
        6552, 6902, 7062, 7252, 7446, 7635, 7814, 7992, 8108, 8243, 8397, 8587,
        8785, 8929, 9120, 9890, 10767, 11597, 12505, 13270, 13984, 14857, 15747,
        16537, 16745, 16925, 17101, 17280, 17410, 17541, 17671, 17780,
    ],
}

# Fixed-grid sprite sheets & bitmap fonts: (cell_w, cell_h)
GRID_SHEETS = {
    "f/L.png": (8, 12),
    "f/S.png": (5, 10),
    "i/normal_number.png": (6, 9),
    "i/small_number.png": (5, 7),
    "i/menu_arrow.png": (9, 9),
    "i/ox.png": (16, 16),
    "i/trash.png": (15, 15),
}

# Illustrations/backgrounds that benefit from subtle bilateral smoothing
ILLUSTRATION_PREFIXES = (
    "i/intro.png",
    "i/intB",
    "i/bg_",
    "i/center_bg_",
    "i/fishing_spot_bg_",
    "i/prolog_ending_",
    "i/town",
    "i/portrait_",
    "f/lo",
)


def bleed_rgb_into_transparent(rgba: np.ndarray, passes: int = 4) -> np.ndarray:
    """Propagate RGB from opaque pixels into alpha==0 pixels to prevent dark halos."""
    out = rgba.copy()
    rgb = out[:, :, :3].astype(np.float32)
    alpha = out[:, :, 3]
    valid = alpha > 0

    if np.all(valid) or not np.any(valid):
        return out

    for _ in range(passes):
        # 3x3 average of valid neighbor RGBs
        h, w = valid.shape
        acc_rgb = np.zeros_like(rgb)
        acc_cnt = np.zeros((h, w), dtype=np.float32)
        for dy in (-1, 0, 1):
            for dx in (-1, 0, 1):
                if dy == 0 and dx == 0:
                    continue
                y0_s, y1_s = max(0, -dy), min(h, h - dy)
                x0_s, x1_s = max(0, -dx), min(w, w - dx)
                y0_d, y1_d = max(0, dy), min(h, h + dy)
                x0_d, x1_d = max(0, dx), min(w, w + dx)

                v_slice = valid[y0_s:y1_s, x0_s:x1_s]
                acc_rgb[y0_d:y1_d, x0_d:x1_d][v_slice] += rgb[y0_s:y1_s, x0_s:x1_s][v_slice]
                acc_cnt[y0_d:y1_d, x0_d:x1_d][v_slice] += 1.0

        fill_mask = (~valid) & (acc_cnt > 0)
        if not np.any(fill_mask):
            break
        rgb[fill_mask] = acc_rgb[fill_mask] / acc_cnt[fill_mask, None]
        valid = valid | fill_mask

    out[:, :, :3] = np.clip(rgb, 0, 255).astype(np.uint8)
    return out


def upscale_rgba_array(
    rgba: np.ndarray,
    scale: int,
    smooth_illustration: bool = False,
    is_font: bool = False,
) -> np.ndarray:
    """Upscale an RGBA uint8 numpy array cleanly by `scale` with zero dark halos."""
    h, w = rgba.shape[:2]
    new_w, new_h = w * scale, h * scale

    has_alpha = np.any(rgba[:, :, 3] < 255)
    prepped = bleed_rgb_into_transparent(rgba, passes=4) if has_alpha else rgba.copy()

    rgb_f = prepped[:, :, :3].astype(np.float32)
    alpha_f = prepped[:, :, 3].astype(np.float32) / 255.0

    if smooth_illustration and w >= 16 and h >= 16:
        # Subtle edge-preserving bilateral filter to reduce 8-bit palette banding
        rgb_u8 = np.clip(rgb_f, 0, 255).astype(np.uint8)
        rgb_f = cv2.bilateralFilter(rgb_u8, d=5, sigmaColor=18, sigmaSpace=18).astype(
            np.float32
        )

    if has_alpha:
        # Alpha-premultiplied Lanczos4 resampling
        rgb_premult = rgb_f * alpha_f[:, :, None]
        up_rgb_premult = cv2.resize(
            rgb_premult, (new_w, new_h), interpolation=cv2.INTER_LANCZOS4
        )
        up_alpha = cv2.resize(
            alpha_f, (new_w, new_h), interpolation=cv2.INTER_LANCZOS4
        )
        up_alpha = np.clip(up_alpha, 0.0, 1.0)

        up_rgb = np.zeros_like(up_rgb_premult)
        mask = up_alpha > 1e-4
        up_rgb[mask] = up_rgb_premult[mask] / up_alpha[mask, None]
        # Fill fully-transparent pixels with nearest RGB to stay halo-free
        if not np.all(mask):
            up_rgb_raw = cv2.resize(
                rgb_f, (new_w, new_h), interpolation=cv2.INTER_LANCZOS4
            )
            up_rgb[~mask] = up_rgb_raw[~mask]
    else:
        up_rgb = cv2.resize(
            rgb_f, (new_w, new_h), interpolation=cv2.INTER_LANCZOS4
        )
        up_alpha = np.ones((new_h, new_w), dtype=np.float32)

    # Subtle unsharp mask for crisp HD detail
    blur_sigma = 0.8 if is_font else 1.0
    sharp_amount = 0.28 if is_font else 0.18
    blurred = cv2.GaussianBlur(up_rgb, (0, 0), sigmaX=blur_sigma)
    up_rgb = up_rgb * (1.0 + sharp_amount) - blurred * sharp_amount

    if is_font:
        # Slightly tighten font alpha edges so small text remains crisp
        up_alpha = np.clip((up_alpha - 0.15) / 0.70, 0.0, 1.0)

    out = np.empty((new_h, new_w, 4), dtype=np.uint8)
    out[:, :, :3] = np.clip(up_rgb, 0, 255).astype(np.uint8)
    out[:, :, 3] = np.clip(up_alpha * 255.0, 0, 255).astype(np.uint8)
    return out


def upscale_pil_image(
    im: Image.Image,
    scale: int,
    rel_path: str = "",
) -> Image.Image:
    """Convert PIL Image to RGBA and upscale cleanly, honoring grid cells if needed."""
    rgba_im = im.convert("RGBA")
    arr = np.array(rgba_im, dtype=np.uint8)

    if rel_path in GRID_SHEETS:
        cw, ch = GRID_SHEETS[rel_path]
        h, w = arr.shape[:2]
        cols, rows = w // cw, h // ch
        is_font = rel_path.startswith("f/")
        out = np.zeros((h * scale, w * scale, 4), dtype=np.uint8)
        for r in range(rows):
            for c in range(cols):
                cell = arr[r * ch : (r + 1) * ch, c * cw : (c + 1) * cw]
                if np.any(cell[:, :, 3] > 0):
                    up_cell = upscale_rgba_array(
                        cell, scale, smooth_illustration=False, is_font=is_font
                    )
                    out[
                        r * ch * scale : (r + 1) * ch * scale,
                        c * cw * scale : (c + 1) * cw * scale,
                    ] = up_cell
        return Image.fromarray(out, mode="RGBA")

    smooth_ill = any(rel_path.startswith(p) for p in ILLUSTRATION_PREFIXES)
    up_arr = upscale_rgba_array(arr, scale, smooth_illustration=smooth_ill)
    return Image.fromarray(up_arr, mode="RGBA")


def generate_app_icons(intro_path: Path, res_dir: Path) -> list[str]:
    """Generate HD ic_launcher.png icons from the hero title art (intro.png)."""
    im = Image.open(intro_path).convert("RGBA")
    w, h = im.size  # 320x240
    # Center-crop a 240x240 square focusing on the title/hero scene
    left = (w - h) // 2
    square = im.crop((left, 0, left + h, h))

    # Upscale hero square cleanly to 512x512
    arr = np.array(square, dtype=np.uint8)
    up = upscale_rgba_array(arr, scale=4, smooth_illustration=True)
    master = Image.fromarray(up, mode="RGBA").resize(
        (512, 512), Image.Resampling.LANCZOS
    )

    densities = {
        "drawable-mdpi": 48,
        "drawable-hdpi": 72,
        "drawable-xhdpi": 96,
        "drawable-xxhdpi": 144,
        "drawable-xxxhdpi": 192,
    }
    created = []
    for folder, size in densities.items():
        out_dir = res_dir / folder
        out_dir.mkdir(parents=True, exist_ok=True)
        out_file = out_dir / "ic_launcher.png"
        master.resize((size, size), Image.Resampling.LANCZOS).save(
            out_file, format="PNG", optimize=True
        )
        created.append(str(out_file.relative_to(res_dir.parent)))

    nodpi_dir = res_dir / "drawable-nodpi"
    nodpi_dir.mkdir(parents=True, exist_ok=True)
    hd_file = nodpi_dir / "ic_launcher_hd.png"
    master.save(hd_file, format="PNG", optimize=True)
    created.append(str(hd_file.relative_to(res_dir.parent)))
    return created


def main() -> None:
    parser = argparse.ArgumentParser(description="Upscale Fishing Legend assets to HD.")
    parser.add_argument("--scale", type=int, default=4, help="Integer upscale factor (default: 4)")
    parser.add_argument(
        "--project-root",
        type=Path,
        default=Path("/home/b-ict/fishing-legend-android"),
        help="Root directory of fishing-legend-android",
    )
    args = parser.parse_args()

    scale = args.scale
    root = args.project_root
    extracted = root / "analysis" / "extracted"
    assets_out = root / "app" / "src" / "main" / "assets"
    res_out = root / "app" / "src" / "main" / "res"

    assets_out.mkdir(parents=True, exist_ok=True)

    manifest = {
        "scale_factor": scale,
        "logical_resolution": [320, 240],
        "hd_resolution": [320 * scale, 240 * scale],
        "note": "All PNGs (standalone and packed .dat) are RGBA 32-bit without PLTE chunks.",
        "images": {},
        "dat_archives": {},
        "audio": [],
        "text": [],
        "data": [],
        "icons": [],
    }

    # 1. Upscale standalone PNGs (icon.png, f/*.png, i/*.png)
    png_paths = sorted(extracted.rglob("*.png"))
    for p in png_paths:
        rel = p.relative_to(extracted).as_posix()
        dst = assets_out / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        with Image.open(p) as im:
            orig_size = list(im.size)
            up_im = upscale_pil_image(im, scale, rel_path=rel)
            up_im.save(dst, format="PNG", optimize=True)
            manifest["images"][rel] = {
                "orig": orig_size,
                "hd": list(up_im.size),
            }

    # 2. Upscale and repack packed PNG archives (i/fish.dat, item.dat, aqua.dat, play.dat)
    for dat_name, offs in DAT_OFFSETS.items():
        src_dat = extracted / "i" / dat_name
        dst_dat = assets_out / "i" / dat_name
        dst_dat.parent.mkdir(parents=True, exist_ok=True)
        raw = src_dat.read_bytes()

        new_chunks = []
        new_offsets = [0]
        entry_sizes = []
        for idx in range(len(offs) - 1):
            chunk = raw[offs[idx] : offs[idx + 1]]
            with Image.open(io.BytesIO(chunk)) as im:
                up_im = upscale_pil_image(im, scale, rel_path=f"i/{dat_name}/{idx}")
                buf = io.BytesIO()
                up_im.save(buf, format="PNG", optimize=True)
                png_bytes = buf.getvalue()
                new_chunks.append(png_bytes)
                new_offsets.append(new_offsets[-1] + len(png_bytes))
                entry_sizes.append(list(up_im.size))

        dst_dat.write_bytes(b"".join(new_chunks))
        manifest["dat_archives"][f"i/{dat_name}"] = {
            "count": len(new_chunks),
            "offsets": new_offsets,
            "hd_sizes": entry_sizes,
        }

    # 3. Copy MIDI audio files (s/*.mid)
    for mid in sorted((extracted / "s").glob("*.mid")):
        rel = mid.relative_to(extracted).as_posix()
        dst = assets_out / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(mid, dst)
        manifest["audio"].append(rel)

    # 4. Copy UTF-8 text tables (t/*.t)
    for txt in sorted((extracted / "t").glob("*.t")):
        rel = txt.relative_to(extracted).as_posix()
        dst = assets_out / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(txt, dst)
        manifest["text"].append(rel)

    # 5. Copy root binary game data files (*.dat)
    for dat in sorted(extracted.glob("*.dat")):
        rel = dat.relative_to(extracted).as_posix()
        dst = assets_out / rel
        shutil.copy2(dat, dst)
        manifest["data"].append(rel)

    # 6. Generate HD ic_launcher icons
    manifest["icons"] = generate_app_icons(extracted / "i" / "intro.png", res_out)

    # 7. Write asset_manifest.json and asset_scale.txt
    manifest_path = assets_out / "asset_manifest.json"
    manifest_path.write_text(json.dumps(manifest, indent=2), encoding="utf-8")
    (assets_out / "asset_scale.txt").write_text(f"{scale}\n", encoding="utf-8")

    print(f"Upscaled {len(manifest['images'])} standalone PNGs at {scale}x.")
    for k, v in manifest["dat_archives"].items():
        print(f"Repacked {k}: {v['count']} HD PNGs ({v['offsets'][-1]} bytes).")
    print(
        f"Copied {len(manifest['audio'])} MIDIs, {len(manifest['text'])} text tables, "
        f"{len(manifest['data'])} data files."
    )
    print(f"Generated {len(manifest['icons'])} HD launcher icons.")
    print(f"Wrote {manifest_path}")


if __name__ == "__main__":
    main()
