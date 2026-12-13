package com.fishinglegend.j2me.lcdui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import com.fishinglegend.engine.J2meContext;
import java.io.IOException;
import java.io.InputStream;

public class Image {
    private final Bitmap bitmap;
    private final int logicalWidth;
    private final int logicalHeight;
    private final int assetScale;

    private Image(Bitmap bitmap, int logicalWidth, int logicalHeight, int assetScale) {
        this.bitmap = bitmap;
        this.logicalWidth = logicalWidth;
        this.logicalHeight = logicalHeight;
        this.assetScale = assetScale;
    }

    public static Image createImage(String name) throws IOException {
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inScaled = false;
        opts.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap bmp;
        try (InputStream is = J2meContext.INSTANCE.openAsset(name)) {
            bmp = BitmapFactory.decodeStream(is, null, opts);
        }
        if (bmp == null) {
            throw new IOException("Failed to decode image asset: " + name);
        }
        int scale = J2meContext.INSTANCE.getAssetScale();
        int logicalW = Math.max(1, bmp.getWidth() / scale);
        int logicalH = Math.max(1, bmp.getHeight() / scale);
        return new Image(bmp, logicalW, logicalH, scale);
    }

    public static Image createImage(byte[] imageData, int imageOffset, int imageLength) {
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inScaled = false;
        opts.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap bmp = BitmapFactory.decodeByteArray(imageData, imageOffset, imageLength, opts);
        if (bmp == null) {
            throw new IllegalArgumentException("Failed to decode image bytes (len=" + imageLength + ")");
        }
        int scale = Math.max(1, J2meContext.INSTANCE.getAssetScale());
        int logicalW = Math.max(1, bmp.getWidth() / scale);
        int logicalH = Math.max(1, bmp.getHeight() / scale);
        return new Image(bmp, logicalW, logicalH, scale);
    }

    public static Image createImage(Bitmap bmp, int scale) {
        int s = Math.max(1, scale);
        int logicalW = Math.max(1, bmp.getWidth() / s);
        int logicalH = Math.max(1, bmp.getHeight() / s);
        return new Image(bmp, logicalW, logicalH, s);
    }

    public static Image createImage(int width, int height) {
        int scale = Math.max(1, J2meContext.INSTANCE.getAssetScale());
        Bitmap bmp = Bitmap.createBitmap(width * scale, height * scale, Bitmap.Config.ARGB_8888);
        return new Image(bmp, width, height, scale);
    }

    public int getWidth() {
        return logicalWidth;
    }

    public int getHeight() {
        return logicalHeight;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }

    public int getAssetScale() {
        return assetScale;
    }

    public Graphics getGraphics() {
        Canvas canvas = new Canvas(bitmap);
        canvas.scale((float) assetScale, (float) assetScale);
        return new Graphics(canvas, logicalWidth, logicalHeight);
    }
}
