package defpackage;

import com.fishinglegend.j2me.io.ConnectionNotFoundException;
import com.fishinglegend.j2me.lcdui.Canvas;
import com.fishinglegend.j2me.lcdui.Graphics;
import com.fishinglegend.j2me.lcdui.Image;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:c.class */
public final class c extends Canvas implements Runnable {
    public static g a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f15a;
    public static int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static String[] f17a;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static FeFish f20a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static d f21a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static i f22a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread f23a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static String[] f25c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static String f26a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static String f27b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static String f28c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static String[] f29d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image[] f30a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Image[] f31b;
    public static int j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public static int f32k;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f34a = 0;
    private int w;
    private int x;
    private int y;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static boolean f35d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static boolean f36e;
    public static int v;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static boolean f39f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static boolean f40g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static boolean f41h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static boolean f42i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public static boolean f43j;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static String f44d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f16a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static String[] f18b = {"EN", "DE", "FR", "ES", "IT", "PT"};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int[] f19a = {3, 1, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static boolean f24b = true;
    private static boolean k = false;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static boolean f33c = true;
    public static int l = -5;
    public static int m = -6;
    public static int n = -7;
    public static int o = -1;
    public static int p = -2;
    public static int q = -3;
    public static int r = -4;
    public static int s = 117;
    public static int t = 106;
    public static int u = -1;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static final String[] f37e = {"house", "shop", "seafood_center", "quay", "", "food_center_shop", "village", "quest", "", "", "battle1", "", "", "catch_big", "", "fail", "intro", "ending"};

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static final String[] f38f = {"", "menu_ok", "", "", "", "", "", "fishing_spot_wave", "", "", "", "", "fishing_spot_rader", "", "", "", ""};

    public c(FeFish feFish) {
        setFullScreenMode(true);
        f20a = feFish;
        defpackage.a.a = this;
        f15a = -1;
        f16a = false;
        f30a = new Image[2];
        f31b = new Image[3];
        try {
            f30a[0] = Image.createImage("/i/small_number.png");
            f30a[1] = Image.createImage("/i/normal_number.png");
            f31b[0] = Image.createImage("/i/s0.png");
            f31b[1] = Image.createImage("/i/s1.png");
            f31b[2] = Image.createImage("/i/s2.png");
        } catch (Exception unused) {
        }
        f22a = new i(this);
        f21a = new d();
        // Initialize logical dimensions deterministically before starting game loop thread
        e = getWidth();
        g = getHeight();
        f = g - 12;
        defpackage.a.T = e;
        defpackage.a.U = f;
        defpackage.a.V = e >> 1;
        defpackage.a.W = f >> 1;
        h = f >= 210 ? 4 : 2;
        defpackage.d.i();
        defpackage.i.e = e;
        defpackage.i.f = g;
        f33c = false;
        defpackage.d.f63b = defpackage.a.c(108);
        defpackage.a.a(f21a);
        f25c = new String[3];
        f25c[0] = defpackage.a.c(127);
        f25c[1] = defpackage.a.c(125);
        f25c[2] = defpackage.a.c(126);
        f26a = defpackage.a.c(149);
        f27b = defpackage.a.c(148);
        f28c = defpackage.a.c(40);
        f29d = defpackage.a.m3a(877, 888);
        f17a = defpackage.a.m3a(854, 862);
        a();
    }

    public final void hideNotify() {
        f20a.b();
    }

    public final void showNotify() {
        f20a.a();
    }

    public final void a() {
        a = new g();
        k = true;
        this.f23a = new Thread(this);
        this.f23a.start();
    }

    public final void b() {
        k = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (k) {
            try {
                c ^= 1;
                d++;
                if (d > 1000000) {
                    d = 0;
                }
                System.currentTimeMillis();
                if (f24b) {
                    defpackage.a.f4a.a();
                    Thread.yield();
                    if (f15a >= 0 && !defpackage.g.f234a && f19a[0] != 0) {
                        if (v == 0) {
                            a.a(f37e[f15a], f16a);
                        } else if (v == 1) {
                            a.a(f38f[f15a], f16a);
                        }
                    }
                    repaint();
                    serviceRepaints();
                }
                f32k = 50 + (30 * f19a[1]);
                if (defpackage.d.f49b) {
                    Thread.sleep(10L);
                } else if (defpackage.a.f4a == f21a) {
                    Thread.sleep(f32k);
                } else {
                    Thread.sleep(50L);
                }
                if (f36e) {
                    break;
                }
            } catch (Exception unused) {
                return;
            }
        }
        if (f20a != null) {
            f20a.destroyApp(true);
        }
    }

    public final void c() {
        repaint(0, 0, e, g);
    }

    public final void paint(Graphics graphics) {
        if (f33c) {
            e = getWidth();
            g = getHeight();
            f = g - 12;
            defpackage.a.T = e;
            defpackage.a.U = f;
            defpackage.a.V = e >> 1;
            defpackage.a.W = f >> 1;
            h = f >= 210 ? 4 : 2;
            defpackage.d.i();
            defpackage.i.e = e;
            defpackage.i.f = g;
            f33c = false;
        }
        if (defpackage.d.f202k) {
            defpackage.d.b(graphics);
            return;
        }
        if (defpackage.d.f49b && defpackage.a.f4a == f21a) {
            graphics.setColor(16, 32, 99);
            graphics.fillRect(0, 0, e, g);
            return;
        }
        if (f21a.ad != -8888 && f21a.ad != -7777) {
            defpackage.a.f4a.a(graphics);
            a(graphics);
        } else {
            graphics.setColor(0);
            graphics.fillRect(0, 0, e, g);
            defpackage.i.a(graphics, defpackage.d.f63b, defpackage.a.V, defpackage.a.W - 10, 17, 0);
            f24b = false;
        }
    }

    public final int getGameAction(int i2) {
        if (i2 == 114 || i2 == 122 || i2 == 118 || i2 == 110) {
            return 0;
        }
        if (i2 == 116) {
            return 1;
        }
        if (i2 == 98) {
            return 2;
        }
        if (i2 == 102) {
            return 4;
        }
        if (i2 == 104) {
            return 8;
        }
        if (i2 == o) {
            return 1;
        }
        if (i2 == p) {
            return 2;
        }
        if (i2 == q) {
            return 4;
        }
        if (i2 == r) {
            return 8;
        }
        if (i2 == 109) {
            return 0;
        }
        if (i2 == s) {
            return 128;
        }
        if (i2 == t) {
            return 256;
        }
        if (i2 == n) {
            return 64;
        }
        return (i2 == l || i2 == 103) ? 16 : 4096;
    }

    public final void keyReleased(int i2) {
        this.y = 0;
    }

    public final void keyPressed(int i2) {
        if (f42i && f21a.ad == 1 && defpackage.d.q == 4 && defpackage.d.r == 5 && (i2 == l || i2 == 103)) {
            e();
            j = 1;
            f35d = true;
            try {
                try {
                    if (f20a.platformRequest(f20a.getAppProperty("More-Url"))) {
                        f36e = true;
                        return;
                    } else {
                        f21a.ad = -7777;
                        return;
                    }
                } catch (ConnectionNotFoundException unused) {
                    f21a.ad = -7777;
                    return;
                }
            } catch (Exception unused2) {
                f21a.ad = -7777;
                return;
            }
        }
        if (f21a.ad != -8888 && f21a.ad != -7777) {
            int gameAction = getGameAction(i2);
            this.y = gameAction;
            this.w = gameAction;
            this.x = i2;
            this.f34a = System.currentTimeMillis();
            if (defpackage.a.f4a != null) {
                defpackage.a.f4a.a(i2, gameAction);
                return;
            }
            return;
        }
        if (i2 == l || i2 == 103) {
            f35d = false;
            if (f20a.d) {
                v = 0;
                f16a = true;
                f15a = 7;
                f20a.d = false;
            }
            f21a.ad = j;
            f24b = true;
        }
    }

    public final boolean a(int i2) {
        boolean z;
        if (this.w == i2 || (i2 == -1 && this.w != 0)) {
            z = true;
            this.w = 0;
        } else {
            z = false;
        }
        return z;
    }

    public final boolean b(int i2) {
        return this.y == i2 && System.currentTimeMillis() - this.f34a >= ((long) f32k);
    }

    public final boolean c(int i2) {
        boolean z;
        if (this.x == i2) {
            z = true;
            this.x = 0;
        } else {
            z = false;
        }
        return z;
    }

    public final void d() {
        this.y = 0;
        this.w = 0;
        this.x = 0;
    }

    public static final void a(int i2, boolean z) {
        if (i2 >= f37e.length || i2 == -1 || f37e[i2].equals("")) {
            f15a = -1;
            f16a = false;
            v = -1;
        } else {
            f15a = i2;
            f16a = z;
            v = 0;
        }
    }

    public static final void b(int i2, boolean z) {
        if (i2 != 1 && i2 != 7 && i2 != 12) {
            f15a = -1;
            f16a = false;
            v = -1;
        } else {
            defpackage.g.f234a = false;
            f15a = i2;
            f16a = z;
            v = 1;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final void m10a(int i2) {
        b(i2, false);
    }

    public static final void e() {
        a.a();
        defpackage.g.f234a = false;
        f15a = -1;
        f16a = false;
        v = -1;
    }

    public static final void a(Graphics graphics, int i2, int i3, int i4, int i5, int i6) {
        int i7 = 5 + i5;
        int i8 = 7 + (i5 << 1);
        int i9 = i6 == 8 ? i7 : 0;
        for (int i10 = 0; i10 != -1; i10++) {
            int i11 = (i2 - (i10 * i7)) - i9;
            graphics.setClip(i11, i3, i7, i8);
            graphics.drawImage(f30a[i5], i11 - ((i4 % 10) * i7), i3, 20);
            int i12 = i4 / 10;
            i4 = i12;
            if (i12 == 0) {
                break;
            }
        }
        graphics.setClip(0, 0, e, f);
    }

    public final void a(Graphics graphics, String str, int i2) {
        graphics.setClip(-e, -g, e << 1, g << 1);
        int width = 3;
        int i3 = 4;
        if (i2 == 1) {
            width = defpackage.a.V;
            i3 = 1;
        } else if (i2 == 2) {
            width = (getWidth() - 4) - (str.length() * 7);
        }
        defpackage.i.a(graphics, str, width, getHeight() - 13, i3, 0);
    }

    public final void a(Graphics graphics, int i2, int i3, boolean z) {
        graphics.setClip(0, 0, e, g);
        if (z) {
            if (f41h) {
                graphics.setColor(20, 109, 0);
            } else {
                graphics.setColor(0);
            }
            graphics.fillRect(0, g - 12, e, 12);
        }
        if (i2 != 0 && i2 != 1 && i2 != 5) {
            a(graphics, f17a[i2], i3);
            return;
        }
        if (i2 == 0) {
            graphics.drawImage(f31b[1], e >> 1, g - 11, 17);
        } else if (i2 == 1) {
            graphics.drawImage(f31b[2], e - 2, g - 11, 24);
        } else if (i2 == 5) {
            graphics.drawImage(f31b[0], 1, g - 11, 20);
        }
    }

    public final void a(Graphics graphics) {
        if (!defpackage.d.f49b) {
            if (b == -1) {
                graphics.setClip(0, 0, e, g);
                graphics.setColor(0);
                graphics.fillRect(0, g - 12, e, 12);
            } else if (b == 1) {
                a(graphics, 0, 1, true);
            } else if (b == 2) {
                a(graphics, 0, 1, true);
                a(graphics, 5, 0, false);
            } else if (b == 3) {
                a(graphics, 0, 1, true);
                a(graphics, 1, 2, false);
            } else if (b == 4) {
                a(graphics, 3, 0, true);
                a(graphics, 4, 2, false);
            } else if (b == 5) {
                a(graphics, 1, 2, true);
            } else if (b == 6) {
                a(graphics, 6, 2, true);
            } else if (b == 7) {
                a(graphics, 0, 1, true);
                a(graphics, 6, 2, false);
            } else if (b == 8) {
                a(graphics, 0, 1, true);
                a(graphics, 5, 0, false);
                a(graphics, 1, 2, false);
            } else if (b == 9) {
                a(graphics, 0, 1, true);
                a(graphics, 5, 0, false);
                a(graphics, 8, 2, false);
            } else if (b == 10) {
                a(graphics, 5, 0, true);
            } else if (b == 11) {
                a(graphics, 5, 0, true);
                a(graphics, 1, 2, false);
            }
        }
        if (defpackage.d.f49b || defpackage.a.f4a != f21a) {
            return;
        }
        if (f21a.ad == 3) {
            a(graphics, 0);
            return;
        }
        if (f21a.ad == 4) {
            if (f21a.H == 0) {
                a(graphics, 0);
            }
        } else {
            if (f21a.ad != 4096 || defpackage.d.f107g) {
                return;
            }
            a(graphics, 10);
        }
    }

    public static final void a(Graphics graphics, int i2) {
        defpackage.i.a(graphics, "*:INFO.", 1, (f - 22) + i2, 20, 0);
    }

    public final void f() {
        int i2 = 0;
        String[] strArr = {"NOKIA", "MOTO1", "MOTO2", "MOTO3", "MOTO4", "SHARP1", "SAGEM1", "SAGEM2", "LGT1", "BENQ"};
        String appProperty = f20a.getAppProperty("Default-Vendor-Key");
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (appProperty.equals(strArr[i3])) {
                i2 = i3 * 7;
                break;
            }
        }
        short[] sArr = {-5, -6, -7, -1, -2, -3, -4, -20, -21, -22, -1, -6, -2, -5, 20, 21, 22, 1, 6, 2, 5, -5, -21, -22, -1, -2, -3, -4, -5, -10, -11, -1, -2, -3, -4, 8, 21, 22, 1, 6, 2, 5, -5, -7, -6, -1, -2, -3, -4, -5, 105, 106, -1, -2, -3, -4, -5, -202, -203, -1, -2, -3, -4, -26, -1, -4, -59, -60, -61, -62};
        l = sArr[i2];
        m = sArr[i2 + 1];
        n = sArr[i2 + 2];
        o = sArr[i2 + 3];
        p = sArr[i2 + 4];
        q = sArr[i2 + 5];
        r = sArr[i2 + 6];
        if (f20a.getAppProperty("Default-Cheat").equals("ON")) {
            f40g = true;
            f41h = true;
        }
        if (f20a.getAppProperty("More-Menu").equals("ON")) {
            f42i = true;
        }
        if (f20a.getAppProperty("Force-SFC").equals("ON")) {
            f39f = false;
        } else {
            f39f = true;
        }
        f20a.getAppProperty("D_Sound").equals("ON");
        f44d = f20a.getAppProperty("D_Speed");
        if (!f44d.equals("0")) {
            f44d.equals("1");
        }
        f44d = f20a.getAppProperty("Force-Language");
        if (!f44d.equals("NONE")) {
            for (int i4 = 0; i4 < f18b.length; i4++) {
                if (f44d.equals(f18b[i4])) {
                    f19a[2] = i4;
                    break;
                } else {
                    if (i4 == 6) {
                        f19a[2] = 0;
                    }
                }
            }
        }
        i = f19a[2];
    }
}
