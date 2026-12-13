package defpackage;

import com.fishinglegend.j2me.lcdui.Display;
import com.fishinglegend.j2me.midlet.MIDlet;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:FeFish.class */
public class FeFish extends MIDlet {
    private static c a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Display f0a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f2a;
    public static int b;
    public boolean isActive = true;
    public boolean d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f1a = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static boolean f3b = true;

    public FeFish() {
        a = new c(this);
    }

    public final void startApp() {
        f0a = Display.getDisplay(this);
        f0a.setCurrent(a);
        a();
    }

    public final void destroyApp(boolean z) {
        notifyDestroyed();
    }

    public final void a() {
        if (c.f35d) {
            c.f21a.ad = -8888;
        }
        c.v = b;
        b = -1;
        c.f15a = f1a;
        c.f16a = f2a;
        if (!f2a || f3b) {
            c.f15a = -1;
        }
        f1a = -1;
        f2a = false;
        a.d();
        c.f24b = true;
        g.f234a = false;
        if (defpackage.a.f4a != null) {
            defpackage.a.f4a.j();
        }
        this.isActive = true;
    }

    public final void pauseApp() {
        b();
    }

    public final void b() {
        if (this.isActive) {
            if (c.v == 0 && c.f15a == 7) {
                this.d = true;
            }
            if (!c.f35d && c.f21a.ad != -8888) {
                c.j = c.f21a.ad;
                c.f21a.ad = -8888;
            }
            b = c.v;
            c.v = -1;
            f1a = c.f15a;
            f2a = c.f16a;
            c.a.a();
            c.f24b = false;
            g.f234a = true;
            a.d();
            this.isActive = false;
        }
    }
}
