package javax.microedition.lcdui;

public abstract class Canvas {
    public static final int LOGICAL_WIDTH = 320;
    public static final int LOGICAL_HEIGHT = 240;

    public interface RenderHost {
        void onCanvasRepaint(Canvas canvas);
    }

    private RenderHost renderHost;

    public void setRenderHost(RenderHost host) {
        this.renderHost = host;
    }

    public void setFullScreenMode(boolean mode) {
        // Always fullscreen in logical 320x240 viewport
    }

    public int getWidth() {
        return LOGICAL_WIDTH;
    }

    public int getHeight() {
        return LOGICAL_HEIGHT;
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
