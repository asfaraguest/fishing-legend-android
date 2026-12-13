# Fishing Legend (`Fishing_Legend_320.jar`) — J2ME Reverse Engineering Report

## 1. MIDlet Metadata & Display Configuration

From `META-INF/MANIFEST.MF` and `c.java` / `d.java`:

| Property | Value |
| :--- | :--- |
| **MIDlet-Name** | `FLeg SEfan.RU` |
| **MIDlet-Version** | `1.0.0` |
| **MIDlet-Vendor** | `eFUSION` |
| **Main MIDlet Class** | `FeFish` (`MIDlet-1: FLeg SEfan.RU, /icon.png, FeFish`) |
| **Configuration / Profile** | `CLDC-1.0` / `MIDP-2.0` |
| **Default-Vendor-Key** | `NOKIA` |
| **Force-Language** | `EN` |
| **D_Sound / D_Speed** | `ON` / `2` |
| **Default-Cheat / More-Menu / Force-SFC** | `OFF` / `OFF` / `OFF` |
| **Logical Screen Dimensions** | **320 × 240** (Landscape) |
| **Playfield Viewport** | `320 × 228` (`f = g - 12`, reserving bottom **12 px** for the softkey bar) |
| **Fullscreen Mode** | `setFullScreenMode(true)` in `c` constructor |
| **Layout Tier (`d.f46a`)** | `4` (selected when `T >= 320`; `T < 220` → 1, `T < 320` → 3, `T >= 320` → 4) |
| **Dialog Box Dimensions** | `176 × 200` (`d.b = 176`, `d.c = 200` when `f46a >= 3`) |

---

## 2. Class Architecture & Responsibilities (10 Classes)

All classes are in the default package (`defpackage` in JADX output), compiled with JDK 1.4.2_18.

| Class | Lines | Super / Impl | Responsibilities |
| :--- | ---: | :--- | :--- |
| **`FeFish`** | 85 | `MIDlet` | MIDlet lifecycle (`startApp`, `pauseApp`, `destroyApp`). Holds `Display` and singleton canvas `c`. Saves/restores audio state (`v`, `f15a`, `f16a`) and game state (`ad`) across pause/resume. |
| **`a`** | 554 | `implements e` | Base screen/state class and global utility library: screen geometry constants (`T, U, V, W, X, Y, Z, aa, ab, ac`), active screen switching (`a(a)`), `RecordStore` read/write helpers, big-endian binary readers, UTF-8 text loader (`/t/ENtxt0..8.t`) & word-wrapper, packed `.dat` image/sprite extractor (`fish.dat`, `item.dat`, `aqua.dat`, `play.dat`), horizontal image flip via 1px `setClip` strips, and **runtime PNG `PLTE` palette manipulation** (grayscale, color swap, tinting, CRC32 recomputation). |
| **`b`** | 214 | `Object` | Game data model for Fish (`i == 1`), Bait/Trash (`i == 2`), and Equipment/Items (`i == 3`: rods, reels, lines, hooks, lures, bags, etc.). Loads records from `/fishing_data.dat` and maps names from text tables and icons from `fish.dat` / `item.dat`. |
| **`c`** | 584 | `Canvas implements Runnable` | Main game loop (`run()`), rendering entry (`paint()`), input dispatcher (`keyPressed`, `keyReleased`, `getGameAction`), vendor key mapping (`f()`), audio state synchronization (`f37e` BGM list, `f38f` SFX list), sprite-digit number renderer, and 12px bottom softkey bar renderer. Frame delay: `50 + 30 * f19a[1]` ms (with `D_Speed=2`, `110 ms` ≈ ~9 FPS; `10 ms` during loading). |
| **`d`** | 6720 | `extends a` | Core game state machine (`this.ad`), screens, gameplay, and persistence: <br>• `ad = 7`: Splash logos (`lo0..2`), language select, sound prompt<br>• `ad = 1`: Title screen (`intro.png`) & main menu (`intB0..5.png`)<br>• `ad = 2, 5`: Prologue & ending cutscenes (`prolog_ending_*.png`)<br>• `ad = 3`: Village hub (`town0..11.png`, `village_postion.dat`, NPCs, quests)<br>• `ad = 4`: Fishing spot gameplay (`H = 0..8`: casting, bobber/underwater view, baiting, bite detection, reeling tension/battle, catch result)<br>• `ad = 6`: Aquarium view & fish management<br>• `ad = 256`: Player's House (save/load, equipment, status, aquarium entry)<br>• `ad = 512`: Shop (buy/sell tackle & bait from `shop_sell_data.dat`)<br>• `ad = 1025..1040`: Town buildings (Seafood Center, Quay, Food Center, etc.)<br>• `ad = 2048`: Boat / Sea Radar & spot selection<br>• `ad = 4096`: Sea navigation / timing mini-game (`wind_course.png`, `ox.png`)<br>Also handles RMS serialization (`m16a()`, `g()`, `h()`) and loading progress bar (`b(Graphics)`). |
| **`e`** | 30 | `interface` | Static lookup tables: 5 fishing spot water depth color palettes (`a[5][4][3]`), `.dat` resource paths (`b`), sprite/bobber offset tables (`f206b`, `c`, `f207c`, `d`, `e`, `f`, `f208a`), and byte-offset index tables (`f209d`, `f210e`, `f211f`, `g`) for `fish.dat`, `item.dat`, `aqua.dat`, and `play.dat`. |
| **`f`** | 1607 | `extends a` | Reusable UI Window / Dialog / Menu / List / Popup widget system. Supports titled dialogs, scrollable lists, two-column item/fish details, NPC portraits (`portrait_0..4.png`), confirmation prompts, and rounded 1px beveled frames (`a(Graphics, ...)`). |
| **`g`** | 104 | `extends Thread` | Asynchronous MIDI audio player. Loads `/s/<name>.mid` via `Manager.createPlayer(..., "audio/midi")`, sets `VolumeControl` to 50, supports looping (`setLoopCount(-1)` for BGM, `1` for SFX) on a dedicated background thread. |
| **`h`** | 511 | `Object` | Player state & inventory manager: money (`p`), experience/level (`s`, `t`, `u`), stamina/HP (`K`), equipped gear (`f246a[0..5]`), bag items (`f249b`, max 18), creel/fish catch (`f248a`), aquarium fish (`f251b`), quest flags (`f237a`, `f238b`, `f239a`, `f240a` from `/quest.dat`), and fishing rod/line animation state. |
| **`i`** | 362 | `Object` | Bitmap font renderer & text wrapper. Loads `/f/L.png` (Large: `8×12` cell, 7px advance) and `/f/S.png` (Small: `5×10` cell, 6px advance). Supports ASCII `0x20–0x7F`, Latin-1 `0xA0–0xFF`, and currency symbols `U+20A0–U+20BF`, plus `\n`-equivalent `\` line breaks. |

---

## 3. J2ME APIs Used & Input Mapping

### J2ME APIs
- **MIDP / LCDUI**: `javax.microedition.midlet.MIDlet`, `javax.microedition.lcdui.Display`, `javax.microedition.lcdui.Canvas`, `javax.microedition.lcdui.Graphics`, `javax.microedition.lcdui.Image`.
  - *Note*: `GameCanvas`, `Sprite`, and `TiledLayer` (`javax.microedition.lcdui.game.*`) are **not** used. All sprite sheets, animations, and horizontal flips are implemented manually using `Graphics.setClip()` and `Graphics.drawImage()`.
- **RMS Persistence**: `javax.microedition.rms.RecordStore`
  - `"fishSetting"` (1 record): stores `c.f19a` (sound on/off, game speed, language index, etc.).
  - `"fishsave"` (3 records, slots 0–2): stores full serialized player state (`DataOutputStream` / `DataInputStream` in `d.m16a()`).
- **MMAPI Audio**: `javax.microedition.media.Manager`, `javax.microedition.media.Player`, `javax.microedition.media.control.VolumeControl` (`audio/midi`).
- **Networking / Platform**: `javax.microedition.io.ConnectionNotFoundException` (used by `FeFish.platformRequest(More-Url)` when `More-Menu: ON`).

### Key Codes & Softkeys (`c.java`, Default `NOKIA` Profile)
| Logical Action | Game Action Bitmask | Default Key Code(s) | Alternate / QWERTY Key Codes |
| :--- | :--- | :--- | :--- |
| **Up** | `1` | `-1` (`c.o`) | `116` (`'t'`) |
| **Down** | `2` | `-2` (`c.p`) | `98` (`'b'`) |
| **Left** | `4` | `-3` (`c.q`) | `102` (`'f'`) |
| **Right** | `8` | `-4` (`c.r`) | `104` (`'h'`) |
| **Fire / OK** | `16` | `-5` (`c.l`) | `103` (`'g'`) |
| **Left Softkey (LSK)** | `c.c(c.m)` | `-6` (`c.m`) | — |
| **Right Softkey (RSK)** | `64` / `c.c(c.n)` | `-7` (`c.n`) | — |
| **Info / Special (`*`)** | `128` | `117` (`'u'`, `c.s`) | `42` (`*` in `*:INFO.` prompt) |
| **Special 2 (`#`)** | `256` | `106` (`'j'`, `c.t`) | — |
| **Other / Cheat Keys** | `0` / `4096` | `114` (`'r'`), `122` (`'z'`), `110` (`'n'`), `109` (`'m'`) | Used in `d.a(int, int)` & `d.R()` |

---

## 4. Asset Inventory & UI Color Palette

### Asset Summary
- **76 PNG images** (`f/`, `i/`, `/icon.png`)
- **16 MIDI audio files** (`s/*.mid`)
- **15 Binary data files** (`*.dat` at root and `i/*.dat`)
- **9 UTF-8 text tables** (`t/ENtxt0.t` – `t/ENtxt8.t`)

### PNG Image Inventory

#### Fonts & Splash Logos (`f/` and `/icon.png`)
| Path | Dimensions | Format | Alpha / Transparency | Size |
| :--- | :---: | :--- | :---: | ---: |
| `/icon.png` | 24×24 | Indexed (8bpp) | No | 610 B |
| `/f/L.png` | 256×72 | Indexed (2bpp) | Yes (`tRNS`) | 1,475 B |
| `/f/S.png` | 160×60 | Indexed (1bpp) | Yes (`tRNS`) | 870 B |
| `/f/lo0.png` | 151×78 | Indexed (4bpp) | No | 1,403 B |
| `/f/lo1.png` | 119×51 | Indexed (8bpp) | No | 1,178 B |
| `/f/lo2.png` | 100×33 | RGB (8bpp) | No | 1,076 B |

#### Title, Intro, Prolog/Ending & Town Backgrounds (`i/`)
| Path | Dimensions | Format | Alpha | Size |
| :--- | :---: | :--- | :---: | ---: |
| `/i/intro.png` | 320×240 | Indexed (8bpp) | No | 27,455 B |
| `/i/intB0.png` – `intB5.png` (6 files) | 320×40 | Indexed (4–8bpp) | No | 828–2,599 B |
| `/i/bg_0.png`, `bg_1.png` | 320×100 | Indexed (8bpp) | No | 4,283–4,874 B |
| `/i/bg_3.png` | 320×95 | Indexed (8bpp) | No | 5,058 B |
| `/i/bg_4.png` | 320×230 | Indexed (8bpp) | No | 14,852 B |
| `/i/center_bg_0.png` – `center_bg_4.png` (5 files) | 320×100 | Indexed (8bpp) | No | 3,610–6,055 B |
| `/i/fishing_spot_bg_0_1.png` – `4_1.png` (5 files) | 320×53 | Indexed (4bpp) | No | 1,682–4,906 B |
| `/i/prolog_ending_0,2,3.png` (3 files) | 320×100 | Indexed (8bpp) | No | 6,022–10,345 B |
| `/i/town0.png` – `town4.png`, `town6.png` – `town10.png` (10 files) | 320×40 | Indexed (8bpp) | No | 2,649–5,204 B |
| `/i/town5.png`, `town11.png` | 320×20 | Indexed (8bpp) | No | 1,518–2,112 B |

#### Sprites, Portraits, HUD & UI Icons (`i/`)
| Path | Dimensions | Format | Alpha | Size |
| :--- | :---: | :--- | :---: | ---: |
| `/i/info_bg.png` | 165×51 | RGBA (8bpp) | Yes | 963 B |
| `/i/portrait_0.png` | 56×68 | Indexed (8bpp) | Yes | 1,040 B |
| `/i/portrait_1.png` | 60×105 | Indexed (8bpp) | Yes | 1,399 B |
| `/i/portrait_2.png` | 63×107 | Indexed (8bpp) | Yes | 1,411 B |
| `/i/portrait_3.png` | 64×85 | Indexed (8bpp) | Yes | 1,286 B |
| `/i/portrait_4.png` | 58×80 | Indexed (8bpp) | Yes | 801 B |
| `/i/b0.png`, `b1.png` | 10×10 | Indexed (8bpp) | Yes | 104 B |
| `/i/s0.png`, `s1.png`, `s2.png` | 11×10 | Indexed (8bpp) | Yes | 143–156 B |
| `/i/menu_arrow.png` | 36×9 | Indexed (8bpp) | Yes | 174 B |
| `/i/normal_number.png` | 60×9 | Indexed (8bpp) | Yes | 201 B |
| `/i/small_number.png` | 50×7 | Indexed (8bpp) | Yes | 161 B |
| `/i/ox.png` | 32×16 | Indexed (8bpp) | Yes | 251 B |
| `/i/quest_mark_0.png`, `quest_mark_1.png` | 9×19, 12×20 | Indexed (8bpp) | Yes | 189–202 B |
| `/i/vil_p.png` | 22×38 | Indexed (8bpp) | Yes | 396 B |
| `/i/wind_course.png` | 28×7 | Indexed (8bpp) | Yes | 237 B |
| `/i/bait_bar.png` | 42×37 | Indexed (8bpp) | Yes | 374 B |
| `/i/bait_p0.png` – `bait_p3.png` (4 files) | 25–37×39–45 | Indexed (8bpp) | Yes | 473–552 B |
| `/i/bait_worm_0.png` – `bait_worm_2.png` (3 files) | 23×9–12 | Indexed (8bpp) | Yes | 186–210 B |
| `/i/object_fish_0.png` – `3.png` (4 files) | 15–20×11–18 | Indexed (8bpp) | Yes | 170–189 B |
| `/i/object_wave.png` | 43×66 | Indexed (8bpp) | Yes | 227 B |
| `/i/spot_wave.png` | 69×132 | Indexed (8bpp) | Yes | 804 B |
| `/i/trash.png` | 150×15 | Indexed (8bpp) | Yes | 399 B |

### MIDI Audio Inventory (`s/*.mid`)
`battle1.mid` (5,003 B), `catch_big.mid` (951 B), `ending.mid` (7,478 B), `fail.mid` (768 B), `fishing_spot_rader.mid` (1,452 B), `fishing_spot_wave.mid` (177 B), `food_center_shop.mid` (5,687 B), `house.mid` (2,970 B), `intro.mid` (3,725 B), `menu_move.mid` (129 B), `menu_ok.mid` (310 B), `quay.mid` (3,966 B), `quest.mid` (1,905 B), `seafood_center.mid` (4,476 B), `shop.mid` (4,492 B), `village.mid` (3,816 B).

### Binary Data & Text Files
- **Packed Image Archives**: `i/fish.dat` (25,079 B, 40 images), `i/item.dat` (14,913 B, 73 images), `i/aqua.dat` (10,250 B, 20 images), `i/play.dat` (17,780 B, 56 images).
- **Game Tables**: `fishing_data.dat` (4,763 B), `fishing_spot_0.dat` – `4.dat` (700 B each), `fishing_spot_dircetion_postion.dat` (1,139 B), `quest.dat` (2,055 B), `see_below.dat` (1,437 B), `shop_sell_data.dat` (4,235 B), `village_postion.dat` (1,223 B).
- **Localization**: `t/ENtxt0.t` – `t/ENtxt8.t` (UTF-8, 2-byte little-endian offset table).

---

## 5. UI Color & Style Palette (Virtual Pad Theme Reference)

Derived from `f.java`, `d.java`, `c.java`, and `e.java`:

| Role | RGB / Hex | Usage in Game |
| :--- | :--- | :--- |
| **Primary Dialog Fill** | `#4859A6` (`4741542`, `72, 89, 166`) | Main UI window & menu panel background (`f.b`) |
| **Deep Navy Accent** | `#242A65` (`2370117`) / `#102063` (`16, 32, 99`) | Selected menu row / inner HUD frame |
| **Active Menu Highlight** | `#21388C` (`33, 56, 140`) | Main menu selected item bar (`d.e(Graphics)`) |
| **Loading Bar Fill** | `#000084` (`0, 0, 132`) | Progress bar fill (`d.b(Graphics)`) |
| **Bevel Highlight (Top/Left)** | `#FFFFFF` (`16777215`) | 1px outer top/left border & active text (`f.c`) |
| **Bevel Shadow (Bottom/Right)** | `#000000` (`0`) | 1px outer bottom/right border & 12px softkey bar |
| **Muted Divider / Inactive** | `#9FA79B` (`10463131`) / `#CECECE` (`13553358`) | Horizontal rule & secondary highlight (`f.f212a`) |
| **Active Tab / Green Accent** | `#708150` (`7373008`) / `#46FF50` (`70, 255, 80`) | Focused sub-panel & tension/success bar |
| **Dark Teal Panel** | `#085542` (`8, 85, 66`) / `#219E84` (`33, 158, 132`) | Sea/radar HUD & secondary panels |
| **Water Depth Palettes** | `#0168AE`→`#59A5E4` (Spot 0), `#0834B6`→`#6A83EA` (Spot 1), `#C65C00`→`#EFA04F` (Spot 2), `#044E81`→`#5381AB` (Spot 3), `#5A442A`→`#857864` (Spot 4) | 4-band underwater depth gradients (`e.a`) |
