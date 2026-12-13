package com.fishinglegend.j2me.lcdui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

public class Graphics {
    public static final int HCENTER = 1;
    public static final int VCENTER = 2;
    public static final int LEFT = 4;
    public static final int RIGHT = 8;
    public static final int TOP = 16;
    public static final int BOTTOM = 32;
    public static final int BASELINE = 64;

    private final Canvas canvas;
    private final int baseSaveCount;
    private final Paint fillPaint;
    private final Paint strokePaint;
    private final Paint bitmapPaint;
    private final Rect srcRect = new Rect();
    private final RectF dstRect = new RectF();
    private final Path trianglePath = new Path();

    private int translateX = 0;
    private int translateY = 0;
    private int clipX = 0;
    private int clipY = 0;
    private int clipW;
    private int clipH;
    private int color = 0xFF000000;

    public Graphics(Canvas canvas, int logicalWidth, int logicalHeight) {
        this.canvas = canvas;
        this.clipW = logicalWidth;
        this.clipH = logicalHeight;
        this.baseSaveCount = canvas.save();

        this.fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        this.fillPaint.setStyle(Paint.Style.FILL);
        this.fillPaint.setColor(color);

        this.strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        this.strokePaint.setStyle(Paint.Style.STROKE);
        this.strokePaint.setStrokeWidth(1.0f);
        this.strokePaint.setColor(color);

        this.bitmapPaint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.ANTI_ALIAS_FLAG);
    }

    public void setColor(int rgb) {
        this.color = 0xFF000000 | (rgb & 0x00FFFFFF);
        fillPaint.setColor(this.color);
        strokePaint.setColor(this.color);
    }

    public void setColor(int red, int green, int blue) {
        this.color = (0xFF << 24) | ((red & 0xFF) << 16) | ((green & 0xFF) << 8) | (blue & 0xFF);
        fillPaint.setColor(this.color);
        strokePaint.setColor(this.color);
    }

    public int getColor() {
        return color & 0x00FFFFFF;
    }

    public void translate(int x, int y) {
        translateX += x;
        translateY += y;
        clipX -= x;
        clipY -= y;
        canvas.translate(x, y);
    }

    public int getTranslateX() {
        return translateX;
    }

    public int getTranslateY() {
        return translateY;
    }

    public int getClipX() {
        return clipX;
    }

    public int getClipY() {
        return clipY;
    }

    public int getClipWidth() {
        return clipW;
    }

    public int getClipHeight() {
        return clipH;
    }

    public void setClip(int x, int y, int width, int height) {
        canvas.restoreToCount(baseSaveCount);
        canvas.save();
        if (translateX != 0 || translateY != 0) {
            canvas.translate(translateX, translateY);
        }
        int w = Math.max(0, width);
        int h = Math.max(0, height);
        clipX = x;
        clipY = y;
        clipW = w;
        clipH = h;
        canvas.clipRect(x, y, x + w, y + h);
    }

    public void clipRect(int x, int y, int width, int height) {
        int x1 = Math.max(clipX, x);
        int y1 = Math.max(clipY, y);
        int x2 = Math.min(clipX + clipW, x + Math.max(0, width));
        int y2 = Math.min(clipY + clipH, y + Math.max(0, height));
        clipX = x1;
        clipY = y1;
        clipW = Math.max(0, x2 - x1);
        clipH = Math.max(0, y2 - y1);
        canvas.clipRect(x, y, x + Math.max(0, width), y + Math.max(0, height));
    }

    public void fillRect(int x, int y, int width, int height) {
        if (width <= 0 || height <= 0) return;
        canvas.drawRect(x, y, x + width, y + height, fillPaint);
    }

    public void drawRect(int x, int y, int width, int height) {
        if (width < 0 || height < 0) return;
        canvas.drawRect(x + 0.5f, y + 0.5f, x + width + 0.5f, y + height + 0.5f, strokePaint);
    }

    public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        if (width < 0 || height < 0) return;
        dstRect.set(x + 0.5f, y + 0.5f, x + width + 0.5f, y + height + 0.5f);
        canvas.drawRoundRect(dstRect, arcWidth * 0.5f, arcHeight * 0.5f, strokePaint);
    }

    public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        if (width <= 0 || height <= 0) return;
        dstRect.set(x, y, x + width, y + height);
        canvas.drawRoundRect(dstRect, arcWidth * 0.5f, arcHeight * 0.5f, fillPaint);
    }

    public void drawLine(int x1, int y1, int x2, int y2) {
        canvas.drawLine(x1 + 0.5f, y1 + 0.5f, x2 + 0.5f, y2 + 0.5f, strokePaint);
    }

    public void drawArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        if (width <= 0 || height <= 0) return;
        dstRect.set(x + 0.5f, y + 0.5f, x + width + 0.5f, y + height + 0.5f);
        canvas.drawArc(dstRect, -startAngle, -arcAngle, false, strokePaint);
    }

    public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        if (width <= 0 || height <= 0) return;
        dstRect.set(x, y, x + width, y + height);
        canvas.drawArc(dstRect, -startAngle, -arcAngle, true, fillPaint);
    }

    public void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3) {
        trianglePath.reset();
        trianglePath.moveTo(x1, y1);
        trianglePath.lineTo(x2, y2);
        trianglePath.lineTo(x3, y3);
        trianglePath.close();
        canvas.drawPath(trianglePath, fillPaint);
    }

    public void drawImage(Image img, int x, int y, int anchor) {
        if (img == null) return;
        int w = img.getWidth();
        int h = img.getHeight();
        int dx = resolveAnchorX(x, w, anchor);
        int dy = resolveAnchorY(y, h, anchor);
        srcRect.set(0, 0, img.getBitmap().getWidth(), img.getBitmap().getHeight());
        dstRect.set(dx, dy, dx + w, dy + h);
        canvas.drawBitmap(img.getBitmap(), srcRect, dstRect, bitmapPaint);
    }

    public void drawImageFlippedX(Image img, int x, int y) {
        if (img == null) return;
        int w = img.getWidth();
        int h = img.getHeight();
        canvas.save();
        canvas.scale(-1.0f, 1.0f, x + w * 0.5f, y + h * 0.5f);
        srcRect.set(0, 0, img.getBitmap().getWidth(), img.getBitmap().getHeight());
        dstRect.set(x, y, x + w, y + h);
        canvas.drawBitmap(img.getBitmap(), srcRect, dstRect, bitmapPaint);
        canvas.restore();
    }

    public void drawString(String str, int x, int y, int anchor) {
        if (str == null) return;
        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(color);
        textPaint.setTextSize(10f);
        if ((anchor & HCENTER) != 0) {
            textPaint.setTextAlign(Paint.Align.CENTER);
        } else if ((anchor & RIGHT) != 0) {
            textPaint.setTextAlign(Paint.Align.RIGHT);
        } else {
            textPaint.setTextAlign(Paint.Align.LEFT);
        }
        float drawY = y + 9f;
        if ((anchor & VCENTER) != 0) {
            drawY = y + 4f;
        } else if ((anchor & BOTTOM) != 0) {
            drawY = y;
        }
        canvas.drawText(str, x, drawY, textPaint);
    }

    private static int resolveAnchorX(int x, int w, int anchor) {
        if ((anchor & HCENTER) != 0) {
            return x - (w >> 1);
        } else if ((anchor & RIGHT) != 0) {
            return x - w;
        }
        return x;
    }

    private static int resolveAnchorY(int y, int h, int anchor) {
        if ((anchor & VCENTER) != 0) {
            return y - (h >> 1);
        } else if ((anchor & BOTTOM) != 0 || (anchor & BASELINE) != 0) {
            return y - h;
        }
        return y;
    }
}
