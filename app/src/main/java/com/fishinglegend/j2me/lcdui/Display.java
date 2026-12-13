package com.fishinglegend.j2me.lcdui;

import com.fishinglegend.j2me.midlet.MIDlet;

public class Display {
    private static final Display INSTANCE = new Display();
    private Canvas currentCanvas;

    private Display() {
    }

    public static Display getDisplay(MIDlet midlet) {
        return INSTANCE;
    }

    public void setCurrent(Canvas canvas) {
        this.currentCanvas = canvas;
    }

    public Canvas getCurrent() {
        return currentCanvas;
    }
}
