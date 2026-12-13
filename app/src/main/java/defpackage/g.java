package defpackage;

import java.io.InputStream;
import com.fishinglegend.j2me.media.Manager;
import com.fishinglegend.j2me.media.Player;
import com.fishinglegend.j2me.media.control.VolumeControl;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:g.class */
public final class g extends Thread {
    public Player a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f234a = true;
    public boolean b = false;
    public boolean c = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Thread f233a = new Thread(this);

    public g() {
        this.f233a.start();
    }

    public final void a(int i) {
        try {
            VolumeControl control = this.a.getControl("VolumeControl");
            if (control != null) {
                control.setLevel(50);
            }
        } catch (Exception unused) {
        }
    }

    public final void a(String str) {
        try {
            if (this.a != null) {
                this.a.close();
                this.a = null;
            }
            InputStream resourceAsStream = com.fishinglegend.engine.J2meContext.INSTANCE.openAsset("s/" + str + ".mid");
            this.a = Manager.createPlayer(resourceAsStream, "audio/midi");
            this.a.prefetch();
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (Exception unused) {
        }
    }

    public final void a() {
        try {
            if (this.a != null) {
                this.a.stop();
                this.a.deallocate();
            }
        } catch (Exception unused) {
        }
    }

    public final synchronized void a(String str, boolean z) {
        if (str.equals("")) {
            return;
        }
        try {
            a();
            a(str);
            a(0);
            this.c = z;
            this.b = true;
            f234a = true;
            notify();
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            synchronized (this) {
                while (!this.b) {
                    try {
                        wait();
                    } catch (Exception unused) {
                    }
                }
            }
            try {
                Player playerToStart = null;
                boolean shouldLoop = false;
                synchronized (this) {
                    this.b = false;
                    playerToStart = this.a;
                    shouldLoop = this.c;
                }
                if (playerToStart != null) {
                    playerToStart.setLoopCount(shouldLoop ? -1 : 1);
                    playerToStart.prefetch();
                    playerToStart.start();
                }
            } catch (Throwable unused2) {
            }
        }
    }
}
