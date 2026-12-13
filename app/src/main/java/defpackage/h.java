package defpackage;

import java.io.InputStream;
import java.util.Vector;
import com.fishinglegend.j2me.lcdui.Graphics;
import com.fishinglegend.j2me.lcdui.Image;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:h.class */
public final class h {
    public static int a;
    public static int b;
    public static int c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f235a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static boolean f236b;
    public static int d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int[] f237a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int[] f238b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int[][] f239a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean[] f240a;
    public static int e;
    public static int f;
    private static int E;
    private static int F;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static boolean f242c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Image f244a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int[][] f245b;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static int k;
    public static int l;
    private static int G;
    private static int H;
    private static int I;
    private static int J;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    public static int t;
    public static int u;
    private static int K;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static b[] f246a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static int[] f247c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Vector f248a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Vector f249b;
    public static int w;
    public static int x;
    public static int y;
    public static int z;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static int[] f250d;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static b[] f251b;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static boolean f252d;
    public static int A;
    public static int B;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Image[] f241a = new Image[9];

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static Image[] f243b = new Image[8];
    public static int v = 1;
    public static int C = 0;
    public static int D = 16777215;

    public static final int a(b bVar) {
        int i2 = 0;
        for (int i3 = 0; i3 < w; i3++) {
            if (f251b[i3] != null && f251b[i3].c == bVar.c) {
                i2 = -1;
                break;
            }
        }
        if (i2 == 0) {
            for (int i4 = 0; i4 < w; i4++) {
                if (f251b[i4] == null && i2 == 0) {
                    i2 = 1;
                    f251b[i4] = bVar;
                    x++;
                    f248a.removeElement(bVar);
                }
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final boolean m26a(b bVar) {
        boolean z2 = false;
        for (int i2 = 0; i2 < w; i2++) {
            if (f251b[i2] == bVar && !z2) {
                z2 = true;
                f251b[i2] = null;
                x--;
            }
        }
        return z2;
    }

    public static final void a() {
        if (v == 1) {
            defpackage.d.setLoadProgress(0);
            p = 5000;
            q = 65536;
            r = 0;
            s = 0;
            t = 0;
            u = 0;
            K = 100;
            m = 0;
            n = 0;
            o = 0;
            defpackage.d.setLoadProgress(10);
            f249b = new Vector(18, 0);
            f246a = new b[6];
            f247c = new int[6];
            b bVarA = defpackage.b.a(3, 5, 0, true);
            bVarA.m = bVarA.g;
            defpackage.d.setLoadProgress(20);
            c(defpackage.b.a(3, 1, 0, true));
            defpackage.d.setLoadProgress(30);
            c(defpackage.b.a(3, 2, 0, true));
            defpackage.d.setLoadProgress(40);
            c(defpackage.b.a(3, 3, 0, true));
            defpackage.d.setLoadProgress(50);
            c(defpackage.b.a(3, 4, 0, true));
            c(bVarA);
            defpackage.d.setLoadProgress(60);
            f246a[5] = defpackage.b.a(3, 6, 0, false);
            f248a = new Vector(f246a[5].k, 10);
            f251b = new b[10];
            f250d = new int[5];
            w = 2;
            y = 0;
            for (int i2 = 0; i2 < 5; i2++) {
                f250d[i2] = -1;
            }
            defpackage.d.setLoadProgress(70);
            try {
                InputStream inputStreamA = defpackage.a.a("/quest.dat");
                inputStreamA.skip(7L);
                int iA = defpackage.a.a(inputStreamA);
                int iA2 = defpackage.a.a(inputStreamA);
                f239a = new int[iA][iA2];
                for (int i3 = 0; i3 < iA; i3++) {
                    for (int i4 = 0; i4 < iA2; i4++) {
                        f239a[i3][i4] = defpackage.a.a(inputStreamA);
                    }
                }
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
            } catch (Exception unused) {
            }
            f237a = new int[5];
            f238b = new int[30];
            f240a = new boolean[39];
            for (int i5 = 0; i5 < f237a.length; i5++) {
                f237a[i5] = -1;
            }
            f235a = false;
            f236b = false;
            v = 2;
            defpackage.d.setLoadProgress(100);
        }
    }

    public static final void b() {
        for (int i2 = 0; i2 < f241a.length; i2++) {
            f241a[i2] = null;
        }
        for (int i3 = 0; i3 < f243b.length; i3++) {
            f243b[i3] = null;
        }
        f244a = null;
        f245b = (int[][]) null;
    }

    public static final void a(int i2) {
        C = 0;
        f252d = false;
        q = 65536 << i2;
        r = i2;
        defpackage.a.a(f241a, defpackage.e.b[3], defpackage.e.g, 39, 47);
        defpackage.a.a(f243b, defpackage.e.b[3], defpackage.e.g, 48, 55);
        f244a = defpackage.a.a(defpackage.e.b[3], defpackage.e.g, i2);
        G = (f244a.getWidth() * 2) / 10;
        H = f244a.getHeight() / 10;
        I = ((G * 1000) / (1000 / defpackage.c.f32k)) / 3;
        J = ((G * 1000) / (1000 / defpackage.c.f32k)) / 2;
        k = defpackage.a.m2a(0, 1) == 0 ? -1 : 1;
        l = defpackage.a.m2a(0, 1) == 0 ? -1 : 1;
        i = defpackage.a.m2a(G * (-1), G);
        j = defpackage.a.m2a(H * (-1), H);
        g = defpackage.d.V;
        h = defpackage.d.U + (f241a[e].getHeight() / (defpackage.d.f46a != 3 ? 2 : 3));
        E = g;
        F = h;
        e = 0;
        f245b = new int[][]{new int[]{-2, -f241a[5].getHeight()}, new int[]{-13, -96}, new int[]{14, -89}, new int[]{0, -103}};
    }

    public static final void c() {
        C = 0;
        f252d = false;
        f242c = true;
        f = 0;
        e = 0;
    }

    public static final void d() {
        f242c = true;
        f = 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final boolean m27a() {
        return !f242c;
    }

    public static final void b(int i2) {
        i += I * k;
        j += J * l;
        if (j >= H * 1000 || j <= H * (-1000)) {
            l *= -1;
        }
        if (i >= G * 1000 || i <= G * (-1000)) {
            k *= -1;
        }
        switch (i2) {
            case 3:
                e();
                break;
        }
    }

    private static void e() {
        if (f242c) {
            return;
        }
        f242c = true;
        e = 5;
        f242c = false;
    }

    public static final void a(Graphics graphics, int i2, int i3, int i4) {
        if (i2 == 3) {
            byte[] bArr = {0, 1, 2, 2, 2, 3, 4, 5, 5, 5};
            e = bArr[f];
            if (f >= 2 && f <= 4) {
                int i5 = f - 1;
                graphics.drawImage(f243b[i5], (E + (i / 1000)) - defpackage.e.e[i5 << 1], (F + (j / 1000)) - defpackage.e.e[(i5 << 1) + 1], 20);
            }
            if (e == 2) {
                graphics.drawImage(f243b[0], (E + (i / 1000)) - defpackage.e.e[0], (F + (j / 1000)) - defpackage.e.e[1], 20);
            } else if (e == 5) {
                graphics.setColor(255, 255, 255);
                graphics.drawImage(f243b[7], i3 - defpackage.e.e[14], i4 - defpackage.e.e[15], 20);
                graphics.drawLine(i3, i4, g + f245b[0][0] + (i / 1000), h + f245b[0][1] + (j / 1000));
            }
            if (f < bArr.length - 1) {
                f++;
            } else {
                f242c = false;
            }
        } else if (i2 == 4 || i2 == 7 || i2 == 5 || i2 == 6) {
            if (i2 == 4) {
                graphics.drawImage(f243b[7], i3 - defpackage.e.e[14], i4 - defpackage.e.e[15], 20);
            } else if (defpackage.d.K != 3) {
                int i6 = 4 + (defpackage.c.d % 3);
                graphics.drawImage(f243b[i6], i3 - defpackage.e.e[i6 << 1], i4 - defpackage.e.e[(i6 << 1) + 1], 20);
            }
            graphics.setColor(D);
            if (C < 10 && e >= 5) {
                graphics.drawLine(i3, i4, g + f245b[e - 5][0] + (i / 1000), h + f245b[e - 5][1] + (j / 1000));
            }
        }
        graphics.drawImage(f244a, (g + (i / 1000)) - f244a.getWidth(), h + (j / 1000), 36);
        defpackage.a.a(graphics, g + (i / 1000), h + (j / 1000), f244a, 1, f244a.getWidth(), f244a.getHeight());
        graphics.drawImage(f241a[e], (E + (i / 1000)) - defpackage.e.d[e << 1], (F + (j / 1000)) - defpackage.e.d[(e << 1) + 1], 20);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final void m28a(b bVar) {
        int i2 = 0;
        if (bVar.f > t) {
            if (bVar.q == 2) {
                i2 = 5000;
            } else if (bVar.q == 1 || bVar.q == 0) {
                i2 = 3334;
            }
        }
        u += i2;
        if (u >= 10000) {
            u -= 10000;
            t++;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final int m29a() {
        return q;
    }

    public static final void c(int i2) {
        p += i2;
        if (p > 999999) {
            p = 999999;
        }
    }

    public static final void d(int i2) {
        s += i2;
        if (s > 9999) {
            s = 9999;
        }
    }

    public static final void e(int i2) {
        t += i2;
        if (t > 9999) {
            t = 9999;
        }
    }

    public static final void f(int i2) {
        K = i2;
    }

    public static final void g(int i2) {
        K += i2;
        if (K >= 100) {
            K = 100;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static final int m30b() {
        return p;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static final int m31c() {
        return s;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public static final int m32d() {
        return K;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public static final int m33e() {
        return t + f();
    }

    public static final int f() {
        int i2 = 0;
        for (int i3 = 0; i3 < f247c.length; i3++) {
            i2 += f247c[i3];
        }
        return i2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final b m34a(b bVar) {
        b bVar2 = f246a[bVar.b - 1];
        if (bVar.b == 5) {
            if (f246a[4] == null) {
                f246a[bVar.b - 1] = bVar;
                f246a[bVar.b - 1].m = bVar.m;
            } else if (f246a[4].c == bVar.c) {
                bVar2 = null;
                h(bVar.m);
            } else {
                f246a[bVar.b - 1] = bVar;
                f246a[bVar.b - 1].m = bVar.m;
            }
        } else if (bVar.b == 6) {
            f246a[5] = bVar;
            Vector vector = new Vector(bVar.k, 0);
            for (int i2 = 0; i2 < f248a.size(); i2++) {
                vector.addElement(f248a.elementAt(i2));
            }
            f248a = vector;
        } else {
            f246a[bVar.b - 1] = bVar;
        }
        if (bVar.j == 3) {
            f247c[bVar.b - 1] = bVar.k;
        } else if (bVar.j == 0) {
            f247c[bVar.b - 1] = 0;
        }
        return bVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final b[] m35a() {
        return f246a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final Vector m36a() {
        return f248a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static final Vector m37b() {
        return f249b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final b m38a(int i2) {
        return (b) f249b.elementAt(i2);
    }

    public static final int g() {
        return f246a[5].k;
    }

    public static final void h(int i2) {
        f246a[4].m += i2;
        if (f246a[4].m <= 0) {
            f246a[4] = null;
        }
    }

    public static final int h() {
        if (f246a[4] == null) {
            return 0;
        }
        int i2 = f246a[4].l;
        if (f246a[4].m <= 0) {
            return 0;
        }
        return i2;
    }

    public static final int i() {
        return f246a[4].c;
    }

    public static final boolean b(b bVar) {
        if (f248a.size() >= f246a[5].k) {
            return false;
        }
        f248a.addElement(bVar);
        return true;
    }

    public static final boolean c(b bVar) {
        if (f249b.size() >= 18 && bVar.b != 9 && bVar.b != 5) {
            return false;
        }
        if (bVar.b == 5 || bVar.b == 9) {
            for (int i2 = 0; i2 < f249b.size(); i2++) {
                b bVar2 = (b) f249b.elementAt(i2);
                if (bVar.b == bVar2.b && bVar.c == bVar2.c) {
                    bVar2.m += bVar.m;
                    return true;
                }
            }
        }
        if (f249b.size() >= 18) {
            return false;
        }
        f249b.addElement(bVar);
        return true;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static final void m39b(b bVar) {
        f249b.removeElement(bVar);
    }
}
