package com.fishinglegend.j2me.lcdui;

public abstract class Canvas {
    public static final int LOGICAL_WIDTH = 320;
    public static final int LOGICAL_HEIGHT = 480;

    private int logicalWidth = LOGICAL_WIDTH;
    private int logicalHeight = LOGICAL_HEIGHT;

    public interface RenderHost {
        void onCanvasRepaint(Canvas canvas);
    }

    private RenderHost renderHost;

    public void setRenderHost(RenderHost host) {
        this.renderHost = host;
    }

    public void setLogicalSize(int width, int height) {
        this.logicalWidth = Math.max(320, width);
        this.logicalHeight = Math.max(240, height);
    }

    public void setFullScreenMode(boolean mode) {
        // Always fullscreen in logical 320xH viewport
    }

    public int getWidth() {
        return logicalWidth;
    }

    public int getHeight() {
        return logicalHeight;
    }

    public void repaint() {
        RenderHost host = this.renderHost;
        if (host != null) {
            host.onCanvasRepaint(this);
        }
    }

    public void repaint(int x, int y, int width, int height) {
        repaint();
    }

    public void serviceRepaints() {
        // Handled synchronously in repaint()
    }

    public abstract void paint(Graphics g);

    public void keyPressed(int keyCode) {
    }

    public void keyReleased(int keyCode) {
    }

    public void keyRepeated(int keyCode) {
    }

    public void hideNotify() {
    }

    public void showNotify() {
    }

    public void pointerPressed(int x, int y) {
    }

    public void pointerDragged(int x, int y) {
    }

    public void pointerReleased(int x, int y) {
    }
}
