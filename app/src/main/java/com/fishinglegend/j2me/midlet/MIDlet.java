package com.fishinglegend.j2me.midlet;

import java.util.HashMap;
import java.util.Map;
import com.fishinglegend.j2me.io.ConnectionNotFoundException;

public abstract class MIDlet {
    private static final Map<String, String> APP_PROPERTIES = new HashMap<>();

    static {
        APP_PROPERTIES.put("MIDlet-Name", "FLeg SEfan.RU");
        APP_PROPERTIES.put("MIDlet-Version", "1.0.0");
        APP_PROPERTIES.put("MIDlet-Vendor", "eFUSION");
        APP_PROPERTIES.put("Default-Vendor-Key", "NOKIA");
        APP_PROPERTIES.put("Force-Language", "EN");
        APP_PROPERTIES.put("D_Sound", "ON");
        APP_PROPERTIES.put("D_Speed", "2");
        APP_PROPERTIES.put("Default-Cheat", "OFF");
        APP_PROPERTIES.put("More-Menu", "OFF");
        APP_PROPERTIES.put("Force-SFC", "OFF");
    }

    private Runnable onDestroyListener;

    public void setOnDestroyListener(Runnable listener) {
        this.onDestroyListener = listener;
    }

    public abstract void startApp();

    public abstract void pauseApp();

    public abstract void destroyApp(boolean unconditional);

    public final void notifyDestroyed() {
        if (onDestroyListener != null) {
            onDestroyListener.run();
        }
    }

    public String getAppProperty(String key) {
        String val = APP_PROPERTIES.get(key);
        return val != null ? val : "";
    }

    public boolean platformRequest(String url) throws ConnectionNotFoundException {
        return false;
    }
}
