package defpackage;

import java.util.Vector;
import com.fishinglegend.j2me.lcdui.Graphics;
import com.fishinglegend.j2me.lcdui.Image;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:f.class */
public final class f extends a {
    public static final int e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static d f213a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image f214a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public a f215b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Image f216b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public Image f217c;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f219b;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public boolean f221d;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String[] f222c;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static short[][][] f223a;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public int A;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String[] f224d;
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Vector f225a;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public boolean f226e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public boolean f227f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public f f228a;
    public int E;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private boolean f229g;
    private int H;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Vector f230b;
    private int I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public b f231a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int[] f232a;
    public boolean[] a = {false, false, false, false};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f212a = 13553358;
    public int b = 4741542;
    public int c = 16777215;
    public int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f218a = false;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f220c = false;
    public int B = -1;
    public int D = -1;
    public int F = -1;

    @Override // defpackage.a
    public final void j() {
        this.i = 5;
        this.f219b = true;
        this.f220c = true;
        if (this.f215b != null) {
            this.f215b.j();
        }
        if (this.f228a != null) {
            this.f228a.f219b = true;
        }
        if (this.j == 0) {
            for (int i = 0; i < this.f225a.size(); i++) {
                f fVar = (f) this.f225a.elementAt(i);
                fVar.j();
                fVar.f220c = false;
            }
        }
    }

    public final void a(int i, boolean z) {
        this.a[i] = z;
    }

    public final void b(a aVar) {
        this.f215b = aVar;
        this.a[1] = aVar != null;
        if (this.a[3]) {
            this.a[3] = this.a[1];
        }
    }

    public f(int i, int i2) {
        this.f219b = false;
        this.j = i;
        this.k = i2;
        try {
            if (f214a == null) {
                f214a = Image.createImage("/i/menu_arrow.png");
            }
            this.g = 0;
            this.h = defpackage.d.c >> 1;
            this.f = 6;
            this.i = 5;
            if (i == 0) {
                this.E = defpackage.d.c;
                this.f227f = true;
            } else if (i == 1) {
                this.a[0] = true;
                this.a[1] = true;
            } else if (i == 21) {
                this.f216b = Image.createImage("/i/info_bg.png");
                this.t = 0;
                this.n = defpackage.d.b;
                this.o = this.f216b.getHeight() + defpackage.c.h;
                this.f = 3;
                this.g = this.n >> 1;
                this.h = this.o >> 1;
            }
        } catch (Exception unused) {
        }
        this.f219b = true;
    }

    public final void a(f fVar, int i, int i2, int i3) {
        if (this.f225a == null) {
            this.f225a = new Vector();
        }
        fVar.a(i, i2, i3);
        fVar.a(1, false);
        this.f225a.addElement(fVar);
    }

    public final void a(int i, int i2, int i3) {
        this.l = i;
        this.m = i2;
        if ((i3 & 1) != 0) {
            this.l -= this.n >> 1;
        } else if ((i3 & 8) != 0) {
            this.l -= this.n;
        }
        if ((i3 & 2) != 0) {
            this.m -= this.o >> 1;
        } else if ((i3 & 32) != 0) {
            this.m -= this.o;
        }
        this.u = this.l;
        this.v = this.m;
    }

    public final void a(String str, String str2, int i, int i2, Image image) {
        this.A = 0;
        this.f216b = image;
        this.g = 0;
        this.h = 0;
        this.h = -5;
        if ((this.k & 1) == 1) {
            this.h = 0;
        }
        this.f = 33;
        if (this.f216b != null) {
            this.g = this.f216b.getWidth() >> 1;
        }
        this.f222c = defpackage.d.a(str2, (i - this.A) - 10, 1);
        a(str, this.f222c, i, i2);
        this.C = 1;
        this.F = 0;
        this.f218a = false;
        this.j = 2;
    }

    public final void a(String str, String[] strArr, int i, int i2) {
        this.n = i;
        this.o = i2;
        this.t = strArr.length;
        this.q = 0;
        this.y = 0;
        this.f218a = false;
        int i3 = (i - this.A) - 10;
        if (str != null) {
            this.f224d = defpackage.d.a(str, i3, 1);
        }
        this.f222c = strArr;
        this.p = defpackage.i.c;
        this.w = defpackage.c.h;
        this.x = this.w / 2;
        int length = i2 <= 0 ? defpackage.d.c : i2;
        if ((this.k & 1) == 0) {
            length -= 5;
        }
        if ((this.k & 2) == 0) {
            length -= 5;
        }
        if (str != null) {
            length -= this.f224d.length * (this.p + this.w);
        }
        this.z = (length - 2) / (this.p + this.w);
        if (this.z > this.f222c.length) {
            this.z = this.f222c.length;
        } else if (this.z < this.f222c.length) {
            this.f218a = true;
        }
        if (i2 < 0) {
            if (this.f224d != null) {
                this.o = this.f224d.length * (this.p + this.w);
            }
            this.o += this.z * (this.p + this.w);
            if ((this.k & 1) == 0) {
                this.o += 5;
            }
            if ((this.k & 2) == 0) {
                this.o += 5;
            }
            this.o += 2;
            this.C = 1;
        } else {
            this.C = (length - (this.z * (this.p + this.w))) / 2;
        }
        if (this.j != 5) {
            this.j = 3;
        }
    }

    public final void a(String str, String str2, int i, int i2) {
        int i3 = i - this.A;
        if ((this.k & 4) == 0) {
            i3 -= 5;
        }
        if ((this.k & 8) == 0) {
            i3 -= 5;
        }
        this.f222c = defpackage.d.a(str2, i3, 1);
        a(str, this.f222c, i, i2);
        if (this.f218a) {
            this.f222c = defpackage.d.a(str2, i3 - 9, 1);
            a(str, this.f222c, i, i2);
        }
    }

    public final void a(String[] strArr, int i, int i2, int i3, boolean z) {
        this.f229g = z;
        this.f222c = strArr;
        this.t = this.f222c.length;
        this.o = i2;
        int i4 = 0;
        for (int i5 = 0; i5 < this.f222c.length; i5++) {
            int iA = defpackage.a.m7a(this.f222c[i5], 1);
            if (iA > i4) {
                i4 = iA;
            }
        }
        this.n = i4 + 10 + 18;
        if (this.n < i) {
            this.n = i;
        }
        if (this.o < 0) {
            this.o = defpackage.i.c + defpackage.c.h;
            if (9 > this.o) {
                this.o = 9;
            }
            if ((this.k & 1) == 0) {
                this.o += 5;
            }
            if ((this.k & 2) == 0) {
                this.o += 5;
            }
        }
        this.q = i3;
        this.r = this.q + 1;
        this.s = this.q - 1;
        if (this.s < 0) {
            this.s = this.t - 1;
        }
        this.j = 4;
    }

    public final void a(String[] strArr, int i, int i2, int i3, int i4, int i5, int i6) {
        this.f222c = strArr;
        this.t = this.f222c.length;
        this.w = defpackage.c.h;
        this.p = defpackage.i.c;
        int i7 = 0;
        for (int i8 = 0; i8 < this.f222c.length; i8++) {
            int iA = defpackage.a.m7a(this.f222c[i8], 1);
            if (iA > i7) {
                i7 = iA;
            }
        }
        this.n = i7 + 4 + 10;
        if (this.n > defpackage.d.b) {
            this.n = defpackage.d.b;
        } else if (this.n < i3) {
            if (i6 == 4) {
                this.F = (i3 - this.n) / 2;
            }
            this.n = i3;
        }
        this.o = (this.p * (this.f222c.length + this.w)) + 10;
        if (this.o > i4 || i4 != -1) {
            this.o = i4;
        }
        a((String) null, this.f222c, this.n, this.o);
        if (this.n < defpackage.d.b && this.f218a) {
            this.n += 9;
        }
        this.j = 1;
        a(i, i2, i5);
    }

    public final int moveFocus(int i) {
        int i2 = this.D;
        int i3 = i2;
        int size = this.f225a.size();
        do {
            int i4 = i3 + i;
            i3 = i4;
            if (i4 < 0) {
                i3 = size - 1;
            } else if (i3 >= this.f225a.size()) {
                if (i2 < 0) {
                    return -1;
                }
                i3 = 0;
            }
        } while (!((f) this.f225a.elementAt(i3)).f226e);
        return i3;
    }

    @Override // defpackage.a
    public final void a() {
        a(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v319, types: [java.lang.Exception] */
    public final void a(boolean z) {
        if (this.B >= 0) {
            this.B -= defpackage.c.f32k;
            if (this.B <= 0) {
                this.B = -1;
                if (this.f215b != null) {
                    a(this.f215b);
                }
            }
            this.f219b = true;
        } else {
            if (this.i > 0) {
                this.i--;
                this.f219b = true;
            }
            this.B = -1;
        }
        if (z) {
            boolean z2 = false;
            boolean z3 = false;
            if (this.a[0] && defpackage.a.a.a(16)) {
                z2 = true;
            }
            if (this.a[1] && defpackage.a.a.a(64)) {
                defpackage.c.e();
                z3 = true;
            }
            if (this.j == 0) {
                if (!this.f227f && !this.f227f && this.D >= 0) {
                    if (defpackage.a.a.a(1)) {
                        this.D = moveFocus(-1);
                        f fVar = (f) this.f225a.elementAt(this.D);
                        if (fVar.j == 23 || fVar.j == 21) {
                            fVar.B = 2000;
                            if (defpackage.h.f249b.size() > 0 && fVar.j == 23 && defpackage.h.m38a(this.q) != null) {
                                f213a.a(fVar, defpackage.h.m37b(), fVar.q);
                            }
                        }
                        b();
                        fVar.f219b = true;
                        j();
                    } else if (defpackage.a.a.a(2)) {
                        this.D = moveFocus(1);
                        f fVar2 = (f) this.f225a.elementAt(this.D);
                        if (fVar2.j == 23 || fVar2.j == 21) {
                            fVar2.B = 2000;
                            if (defpackage.h.f249b.size() > 0 && fVar2.j == 23 && defpackage.h.m38a(this.q) != null) {
                                f213a.a(fVar2, defpackage.h.m37b(), fVar2.q);
                            }
                        }
                        b();
                        fVar2.f219b = true;
                        j();
                    }
                }
                int i = 0;
                while (i < this.f225a.size()) {
                    f fVar3 = (f) this.f225a.elementAt(i);
                    if (this.f227f || fVar3.j == 4) {
                        fVar3.a(true);
                    } else {
                        fVar3.a(i == this.D);
                    }
                    i++;
                }
                this.f219b = true;
            } else {
                if (this.j == 5) {
                    defpackage.c.b = 4;
                    if (defpackage.a.a.c(defpackage.c.m)) {
                        f213a.a(this, this.q, (String) null, 3);
                    } else if (defpackage.a.a.c(defpackage.c.n)) {
                        f213a.a(this, this.q, (String) null, 2);
                    }
                    this.f219b = true;
                    defpackage.a.a.d();
                    return;
                }
                if (this.j == 3 || this.j == 2 || this.j == 1) {
                    if (!defpackage.d.f49b) {
                        if (this.j == 1 && f213a.G == 256) {
                            defpackage.c.b = 3;
                        } else {
                            b();
                        }
                    }
                    defpackage.a.a.a(64);
                    if (defpackage.a.a.c(defpackage.c.n) && this.f221d) {
                        defpackage.c.e();
                        if (f213a.f100f) {
                            defpackage.h.o = f213a.k + 1;
                        } else {
                            f213a.j = f213a.k;
                            f213a.g = 3;
                        }
                        f213a.a(this, 0, (String) null, 1);
                        defpackage.c.b = 3;
                    }
                    if ((this.j == 1 || this.j == 3) && z2) {
                        if (defpackage.a.f4a != f213a.f194k) {
                            defpackage.c.m10a(1);
                        }
                        f213a.a(this, this.q, this.f222c[this.q], 0);
                        return;
                    }
                    if (this.j != 2 && defpackage.a.a.a(1)) {
                        if (this.j == 1) {
                            this.q--;
                            if (this.q < 0) {
                                this.q = this.t - 1;
                                this.y = this.t - this.z;
                            } else if (this.q < this.y) {
                                this.y--;
                            }
                            defpackage.c.m10a(0);
                            f213a.a(this, this.q, (String) null, 3);
                            this.f219b = true;
                        } else if (this.j == 3) {
                            if (this.f222c.length - this.z < this.z) {
                                this.y = 0;
                            } else {
                                this.y -= this.z;
                            }
                            if (this.y < 0) {
                                this.y = 0;
                            }
                            this.f219b = true;
                        } else if (this.y > 0) {
                            this.y--;
                            this.f219b = true;
                        }
                        defpackage.a.a.d();
                    }
                    if (this.j != 2 && defpackage.a.a.a(2)) {
                        if (this.j == 7) {
                            return;
                        }
                        if (this.j == 1) {
                            this.q++;
                            if (this.q >= this.t) {
                                this.q = 0;
                                this.y = 0;
                            } else if (this.q >= this.y + this.z) {
                                this.y++;
                            }
                            defpackage.c.m10a(0);
                            f213a.a(this, this.q, (String) null, 3);
                            this.f219b = true;
                        } else if (this.j == 3 && this.y + this.z < this.f222c.length) {
                            if (this.f222c.length - this.z >= this.z && (this.f222c.length - this.z) - this.y >= this.z) {
                                this.y += this.z;
                            } else {
                                this.y = this.f222c.length - this.z;
                            }
                            this.f219b = true;
                        } else if (this.y + this.z < this.f222c.length) {
                            this.y++;
                            this.f219b = true;
                        }
                        defpackage.a.a.d();
                    }
                }
            }
            if (this.j == 2) {
                if (this.y + this.z < this.f222c.length) {
                    if (defpackage.a.a.a(2)) {
                        this.y++;
                        this.f219b = true;
                        defpackage.a.a.d();
                    }
                } else if (defpackage.a.a.a(16) || z2) {
                    if (defpackage.d.a == 0) {
                        defpackage.c.e();
                    }
                    if (defpackage.d.a == 1 && this.f221d) {
                        f213a.j = f213a.k;
                        f213a.g = 3;
                    }
                    f213a.a(this, 0, (String) null, 1);
                    return;
                }
            } else if (this.j == 6) {
                byte b = -1;
                if (defpackage.a.a.a(1)) {
                    this.q--;
                    if (this.q < 0) {
                        this.q = this.t - 1;
                    }
                    this.f219b = true;
                    defpackage.c.m10a(0);
                } else if (defpackage.a.a.a(2)) {
                    this.q++;
                    if (this.q >= this.t) {
                        this.q = 0;
                    }
                    this.f219b = true;
                    defpackage.c.m10a(0);
                } else if (this.q != 2 || defpackage.c.f44d.length() > 2) {
                    if (defpackage.a.a.a(8) || defpackage.a.a.a(16)) {
                        b = this.q == 2 ? (byte) 4 : (byte) 8;
                    } else if (defpackage.a.a.a(4)) {
                        b = this.q == 2 ? (byte) 8 : (byte) 4;
                    }
                }
                if (b != -1) {
                    int i2 = 1;
                    if (this.q == 0) {
                        i2 = 1;
                    } else if (this.q == 1) {
                        i2 = 2;
                    } else if (this.q == 2) {
                        i2 = 5;
                    }
                    if (b == 4) {
                        int[] iArr = this.f232a;
                        int i3 = this.q;
                        iArr[i3] = iArr[i3] + 1;
                        if (this.f232a[this.q] > i2) {
                            this.f232a[this.q] = 0;
                        }
                    } else if (b == 8) {
                        int[] iArr2 = this.f232a;
                        int i4 = this.q;
                        iArr2[i4] = iArr2[i4] - 1;
                        if (this.f232a[this.q] < 0) {
                            this.f232a[this.q] = i2;
                        }
                    }
                    for (int i5 = 0; i5 < this.f232a.length; i5++) {
                        defpackage.c.f19a[i5] = this.f232a[i5];
                    }
                    defpackage.c.m10a(0);
                    this.f219b = true;
                }
            } else if (this.j == 4) {
                boolean z4 = false;
                boolean z5 = false;
                if (!this.f229g) {
                    if (defpackage.a.a.a(4)) {
                        z4 = true;
                    } else if (defpackage.a.a.a(8)) {
                        z5 = true;
                    }
                }
                if ((defpackage.a.a.c(114) && this.f229g) || z4) {
                    if (this.t > 1) {
                        this.r = this.q;
                        this.q = this.s;
                        this.s--;
                        if (this.s < 0) {
                            this.s = this.t - 1;
                        }
                        defpackage.c.m10a(0);
                        f213a.a(this, this.q, (String) null, 2);
                        this.f219b = true;
                    }
                } else if (((defpackage.a.a.c(122) && this.f229g) || z5) && this.t > 1) {
                    this.s = this.q;
                    this.q = this.r;
                    this.r++;
                    if (this.r >= this.t) {
                        this.r = 0;
                    }
                    defpackage.c.m10a(0);
                    f213a.a(this, this.q, (String) null, 3);
                    this.f219b = true;
                }
            } else if (this.j == 21 || this.j == 23) {
                if (this.B == -1 && this.f219b) {
                    f213a.a(this, this.q, (String) null, 2);
                }
                if (defpackage.a.a.a(4)) {
                    this.q += this.t - 1;
                    this.q %= this.t;
                    defpackage.c.m10a(0);
                    f213a.a(this, this.q, (String) null, 3);
                    this.B = 2000;
                    this.f219b = true;
                } else if (defpackage.a.a.a(8)) {
                    this.q++;
                    this.q %= this.t;
                    defpackage.c.m10a(0);
                    f213a.a(this, this.q, (String) null, 3);
                    this.B = 2000;
                    this.f219b = true;
                } else if (z2) {
                    f213a.a(this, this.q, (String) null, 0);
                    this.f219b = true;
                }
            } else if (this.j == 24) {
                boolean z6 = false;
                defpackage.c.b = 5;
                if (defpackage.a.a.a(4)) {
                    this.q--;
                    if (this.q < 0) {
                        this.q = this.t - 1;
                    }
                    if (this.t > 1) {
                        defpackage.c.m10a(0);
                    }
                    this.f219b = true;
                    z6 = true;
                } else if (defpackage.a.a.a(8)) {
                    this.q++;
                    if (this.q >= this.t) {
                        this.q = 0;
                    }
                    if (this.t > 1) {
                        defpackage.c.m10a(0);
                    }
                    this.f219b = true;
                    z6 = true;
                }
                if (z6) {
                    try {
                        b bVar = (b) this.f230b.elementAt(this.q);
                        this.f222c[0] = bVar.f7a;
                        if (bVar.f8a == 2) {
                            this.f222c[1] = c(154);
                        } else if (bVar.f8a == 1) {
                            this.f222c[1] = new StringBuffer().append(new StringBuffer().append("(").append(c(151 + bVar.q)).append(")").toString()).append(Integer.toString(bVar.r / 100)).append(".").append(Integer.toString((bVar.r / 10) % 10)).append(Integer.toString(bVar.r % 10)).append("cm").toString();
                        }
                        if (this.t > 0) {
                            this.f222c[2] = new StringBuffer().append("(").append(this.q + 1).append("/").append(this.t).append(")").toString();
                        } else {
                            this.f222c[2] = new StringBuffer().append("(0/").append(this.t).append(")").toString();
                        }
                        if (bVar.f8a == 1) {
                            this.f217c = defpackage.a.m4b(bVar.c);
                        } else if (bVar.f8a == 2) {
                            this.f217c = defpackage.a.m5c(bVar.c);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } else if (this.j == 25) {
                defpackage.c.b = 3;
                if (defpackage.a.a.a(4)) {
                    this.q--;
                    if (this.q < 0) {
                        this.q = 0;
                        this.y = 0;
                    } else if (this.q < this.y) {
                        this.y--;
                    }
                    defpackage.c.m10a(0);
                    f213a.a(this, this.q, (String) null, 3);
                    this.f219b = true;
                } else if (defpackage.a.a.a(8)) {
                    this.q++;
                    if (this.q >= this.t) {
                        this.q = this.t - 1;
                        this.y = this.t - this.z;
                    } else if (this.q >= this.y + this.z) {
                        this.y++;
                    }
                    defpackage.c.m10a(0);
                    f213a.a(this, this.q, (String) null, 3);
                    this.f219b = true;
                }
                if (z2) {
                    defpackage.c.m10a(1);
                    f213a.a(this, this.q, (String) null, 0);
                    this.f219b = true;
                }
            } else if (this.j == 26) {
                if (defpackage.a.a.a(4)) {
                    this.q--;
                    if (this.q < 0) {
                        this.q = 0;
                    }
                    if (this.t > 1) {
                        defpackage.c.m10a(0);
                    }
                    f213a.a(this, this.q, (String) null, 3);
                    this.f219b = true;
                } else if (defpackage.a.a.a(8)) {
                    this.q++;
                    if (this.q >= this.t) {
                        this.q = this.t - 1;
                    }
                    if (this.t > 1) {
                        defpackage.c.m10a(0);
                    }
                    f213a.a(this, this.q, (String) null, 3);
                    this.f219b = true;
                } else if (defpackage.a.a.a(1)) {
                    this.G += 2;
                    this.G %= 3;
                    defpackage.c.m10a(0);
                    f213a.a(this, this.G, (String) null, 2);
                    this.f219b = true;
                } else if (defpackage.a.a.a(2)) {
                    this.G++;
                    this.G %= 3;
                    defpackage.c.m10a(0);
                    f213a.a(this, this.G, (String) null, 2);
                    this.f219b = true;
                }
                if (z2) {
                    if (!this.f222c[4 + (this.G * 3)].equals(defpackage.a.c(30))) {
                        defpackage.c.m10a(1);
                        f213a.a(this, this.G, (String) null, 0);
                    }
                    this.f219b = true;
                }
            } else if (this.j == 27) {
                if (defpackage.a.a.a(2)) {
                    this.q += this.t - 1;
                    this.q %= this.t;
                    this.f222c[0] = Integer.toString(this.q);
                    defpackage.c.m10a(0);
                    this.f219b = true;
                } else if (defpackage.a.a.a(1)) {
                    this.q++;
                    this.q %= this.t;
                    this.f222c[0] = Integer.toString(this.q);
                    defpackage.c.m10a(0);
                    this.f219b = true;
                }
                if (z2 && this.q > 0) {
                    defpackage.c.m10a(1);
                    f213a.a(this, this.q, (String) null, 0);
                    this.f219b = true;
                }
                if (z3) {
                    this.q = 0;
                }
            } else if (this.j == 28) {
                if (defpackage.a.a.a(4)) {
                    this.q--;
                    if (this.q < 0) {
                        this.q = this.t - 1;
                    }
                    defpackage.c.m10a(0);
                    f213a.a(this, this.q, (String) null, 3);
                    this.f219b = true;
                } else if (defpackage.a.a.a(8)) {
                    this.q++;
                    if (this.q >= this.t) {
                        this.q = 0;
                    }
                    defpackage.c.m10a(0);
                    f213a.a(this, this.q, (String) null, 3);
                    this.f219b = true;
                }
            }
            if (z3) {
                defpackage.a.a.d();
                if (this.f215b != null) {
                    a(this.f215b);
                }
                if (this.f222c == null) {
                    f213a.a(this, -1, (String) null, 1);
                } else if (f213a.f94a == this) {
                    f213a.a(this, this.q, this.f222c[this.f222c.length - 1], 0);
                } else {
                    f213a.a(this, this.q, this.f222c[this.q], 1);
                }
            }
        }
    }

    public static final int a(int i, boolean z, int i2, int i3) {
        if (!z) {
            return i;
        }
        int i4 = (i & 16711680) >> 16;
        int i5 = (i & 65280) >> 8;
        int i6 = i & 255;
        int i7 = (i2 & 16711680) >> 16;
        int i8 = (i2 & 65280) >> 8;
        int i9 = i2 & 255;
        if (i3 >= 100) {
            i3 = 100;
        } else if (i3 <= 0) {
            i3 = 0;
        }
        return ((((i7 * i3) / 100) + ((i4 * (100 - i3)) / 100)) << 16) | ((((i8 * i3) / 100) + ((i5 * (100 - i3)) / 100)) << 8) | (((i9 * i3) / 100) + ((i6 * (100 - i3)) / 100));
    }

    public static final void a(Graphics graphics, int i, int i2, int i3, int i4) {
        if (i4 <= 2) {
            graphics.fillRect(i, i2, i3, i4);
        } else {
            graphics.fillRect(i, i2 + 1, i3, i4 - 2);
            graphics.fillRect(i + 1, i2, i3 - 2, i4);
        }
    }

    public static final void a(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        graphics.setColor(i6);
        a(graphics, i, i2, i3, i4);
        graphics.setColor(i7);
        a(graphics, i + i8, i2 + i8, i3 - i8, i4 - i8);
        graphics.setColor(i5);
        a(graphics, i + i8, i2 + i8, i3 - (i8 * 2), i4 - (i8 * 2));
    }

    @Override // defpackage.a
    public final void a(Graphics graphics) {
        a(graphics, false);
    }

    public final void a(Graphics graphics, boolean z) {
        if (this.f219b) {
            this.f219b = false;
            if (f4a == this && this.f220c) {
                f213a.a(graphics);
                if (this.f215b != null && this.f215b != f213a && (((((f) f4a).j == 3 || ((f) f4a).j == 7) && ((f) f4a).B != -1) || ((f) f4a).j == 5 || ((f) f4a).j == 27)) {
                    this.f215b.a(graphics);
                }
            }
            this.f220c = false;
            graphics.setClip(0, 0, T, U);
            if (this.f228a != null) {
                this.f228a.a(graphics);
            }
            int i = this.u;
            int i2 = this.v;
            if (this.j != 28) {
                a(graphics, i, i2, this.n, this.o, this.b, this.c, this.d, 1);
                graphics.setClip(0, 0, T, U);
            }
            int i3 = this.n;
            int i4 = this.o;
            if ((this.k & 1) == 0) {
                i4 -= 5;
                i2 += 5;
            }
            if ((this.k & 2) == 0) {
                i4 -= 5;
            }
            if ((this.k & 4) == 0) {
                i += 5;
                i3 -= 5;
            }
            if ((this.k & 8) == 0) {
                i3 -= 5;
            }
            graphics.translate(i, i2);
            if (this.f216b != null) {
                graphics.drawImage(this.f216b, this.g, this.h, this.f);
            }
            if (z && this.j == 3) {
                graphics.setColor(7373008);
                a(graphics, 0, 0, i3, i4);
            }
            switch (this.j) {
                case 0:
                    int i5 = 0;
                    while (i5 < this.f225a.size()) {
                        ((f) this.f225a.elementAt(i5)).a(graphics, i5 == this.D);
                        i5++;
                    }
                    b();
                    break;
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                    if (this.j == 5) {
                        defpackage.c.b = 4;
                    }
                    int i6 = i3 - this.A;
                    graphics.setClip(0, 0, i6, i4);
                    int i7 = 0;
                    int i8 = 0;
                    if (this.f224d != null) {
                        for (int i9 = 0; i9 < this.f224d.length; i9++) {
                            defpackage.i.a(graphics, this.f224d[i9], this.A + (i6 / 2), i8 + this.x, 17, 1);
                            i8 += this.p + this.w;
                        }
                        graphics.setColor(10463131);
                        graphics.drawLine(0, i8, i6 - 1, i8);
                        i7 = i8;
                    }
                    int i10 = this.y;
                    int i11 = this.y + this.z;
                    int i12 = i8 + this.C;
                    graphics.setClip(this.A, i7, i6, i4 - i7);
                    if (this.j != 7) {
                        int i13 = i6;
                        if (this.f218a) {
                            i13 -= 9;
                        }
                        int i14 = this.A + (i13 / 2);
                        if (this.j == 1 && this == f213a.f94a) {
                            if (this.f222c[0] != c(36)) {
                                this.f222c[0] = f213a.m20b();
                            }
                            if (defpackage.d.f205l) {
                                this.f222c[0] = c(22);
                                defpackage.d.f205l = false;
                            }
                        }
                        for (int i15 = i10; i15 < i11; i15++) {
                            int i16 = i12 + this.x;
                            int i17 = i14;
                            int i18 = this.j == 2 ? 20 : 17;
                            if (this.F >= 0) {
                                i17 = this.F;
                                i18 = 20;
                            }
                            if (this.j == 1 && i15 == this.q) {
                                defpackage.c.b = 3;
                                graphics.setColor(7373008);
                                if (f213a.f177j == this) {
                                    if (this.q == 0) {
                                        graphics.setColor(16711680);
                                    } else {
                                        graphics.setColor(7373008);
                                    }
                                    a(graphics, 0, ((i16 - this.x) - 34) + (i15 * 15), i13, this.p + this.w + 10);
                                    defpackage.i.a(graphics, this.f222c[i15], i17, (i16 - 35) + (i15 * 15) + ((2 - defpackage.i.a(this.f222c[i15], 160, 1)) * 6), 160, i18, 1, 0);
                                } else {
                                    a(graphics, 0, i16 - this.x, i13, this.p + this.w);
                                    defpackage.i.a(graphics, this.f222c[i15], i17, i16, i18, 1);
                                }
                            } else if (this.j == 3 && this.B != -1) {
                                defpackage.c.b = 5;
                                if (this.f222c.length < 2) {
                                    i16 += (defpackage.i.c + defpackage.c.h) / 2;
                                }
                                defpackage.i.a(graphics, this.f222c[i15], i17, i16, i18, 1);
                            } else if (f213a.f177j == this) {
                                defpackage.c.b = 3;
                                int iA = 2 - defpackage.i.a(this.f222c[i15], 160, 1);
                                if (i15 != this.q) {
                                    defpackage.i.a(graphics, this.f222c[i15], i17, (i16 - 35) + (i15 * 15) + (iA * 6), 160, i18, 1, 0);
                                }
                            } else {
                                defpackage.i.a(graphics, this.f222c[i15], i17, i16, i18, 1);
                                if (this.j == 2) {
                                    if (defpackage.d.f201R == 118) {
                                        defpackage.c.b = 1;
                                    } else if (i15 == i11 - 1) {
                                        a(1, true);
                                        if (i15 < this.f222c.length - 1) {
                                            a(graphics, 1, (i6 / 2) - 4, i4 - 4);
                                            defpackage.c.b = 6;
                                        } else {
                                            defpackage.c.b = 7;
                                        }
                                    }
                                }
                            }
                            i12 = i16 + this.p + this.x;
                        }
                        if (this.f218a) {
                            int i19 = (i4 - 18) - 2;
                            int i20 = i6 - 6;
                            if (i19 > 2) {
                                graphics.setColor(this.f212a);
                                a(graphics, i20, 10, 4, i19);
                                int i21 = ((i19 - 2) * this.z) / this.t;
                                int i22 = i21;
                                if (i21 < 1) {
                                    i22 = 1;
                                }
                                graphics.setColor(2370117);
                                a(graphics, i20 + 1, 9 + (((i19 - 2) * this.y) / this.t) + 2, 2, i22);
                                a(graphics, 0, i6 - 9, 0);
                                a(graphics, 1, i6 - 9, i4 - 9);
                            } else {
                                if (this.y > 0) {
                                    a(graphics, 0, i6 - 9, 0);
                                }
                                if (this.y + this.z < this.t) {
                                    a(graphics, 1, i6 - 9, i4 - 9);
                                }
                            }
                        }
                    }
                    break;
                case 4:
                    int i23 = (i4 - defpackage.i.c) >> 1;
                    defpackage.i.a(graphics, this.f222c[this.q], i3 >> 1, i23, 17, 1);
                    if (this.f229g) {
                        if (this.f222c.length >= 2) {
                            int i24 = i23 + 1;
                            a(graphics, 2, 3, i24);
                            defpackage.c.a(graphics, 19, i24, 1, 1, 8);
                            a(graphics, 3, (i3 - 9) - 3, i24);
                            defpackage.c.a(graphics, ((i3 - 9) - 3) - 8, i24, 3, 1, 4);
                        }
                    } else if (this.f222c.length >= 2) {
                        int i25 = i23 + 1;
                        a(graphics, 2, 3, i25);
                        a(graphics, 3, (i3 - 3) - 9, i25);
                    }
                    break;
                case 6:
                    int i26 = i3 >> 2;
                    int i27 = ((i4 >> 1) - (((defpackage.i.c + defpackage.c.h) * this.t) >> 1)) + (defpackage.c.h >> 1);
                    int i28 = defpackage.i.c + defpackage.c.h;
                    graphics.setColor(7373008);
                    a(graphics, 0, (i27 + (i28 * this.q)) - (defpackage.c.h >> 1), i3, defpackage.i.c + defpackage.c.h);
                    int i29 = 0;
                    while (i29 < this.t) {
                        defpackage.i.a(graphics, c(13 + i29), i26, i27 + (i28 * i29), 17, 1);
                        String strC = i29 == 1 ? c(19 + this.f232a[1]) : i29 == 2 ? defpackage.c.f18b[this.f232a[i29]] : c(17 + this.f232a[i29]);
                        if (i29 == this.q && (i29 != 2 || defpackage.c.f44d.length() > 2)) {
                            strC = new StringBuffer().append("< ").append(strC).append(" >").toString();
                        }
                        defpackage.i.a(graphics, strC, i26 + (i3 >> 1), i27 + (i28 * i29), 17, 1);
                        i29++;
                    }
                    defpackage.c.b = 3;
                    break;
                case 21:
                    defpackage.c.b = 5;
                    int iA2 = a(3158144, z, 16777215, 25);
                    int iA3 = a(iA2, true, 0, 50);
                    int iA4 = a(iA2, true, 16777215, 50);
                    int i30 = 0;
                    int i31 = 0;
                    int width = (i3 >> 1) - (this.f216b.getWidth() >> 1);
                    int height = (i4 >> 1) - (this.f216b.getHeight() >> 1);
                    for (int i32 = 0; i32 < this.f230b.size(); i32++) {
                        b bVar = (b) this.f230b.elementAt(i32);
                        if (i32 == this.q && z) {
                            int i33 = (width + f223a[defpackage.d.f46a][this.q][0]) - 11;
                            int i34 = (height + f223a[defpackage.d.f46a][this.q][1]) - 11;
                            i30 = i33;
                            i31 = i34 + 22;
                            a(graphics, i33, i34, 22, 22, 7373008, iA4, iA3, 1);
                            if (bVar != null) {
                                defpackage.c.b = 3;
                            }
                        }
                        if (bVar != null) {
                            graphics.drawImage(bVar.a, width + f223a[defpackage.d.f46a][i32][0], height + f223a[defpackage.d.f46a][i32][1], 3);
                            if (bVar.b == 5) {
                                defpackage.c.a(graphics, width + f223a[defpackage.d.f46a][i32][0] + 11, ((height + f223a[defpackage.d.f46a][i32][1]) + 11) - 7, bVar.m, 0, 8);
                            }
                        }
                    }
                    if (z) {
                        graphics.setClip(-i, -i2, T, U);
                        a(graphics, this.f222c, i30, i31, 16777215, defpackage.c.h, defpackage.c.h, i3, i4 - (defpackage.c.h * 2));
                    }
                    break;
                case 22:
                    int i35 = i3 >> 1;
                    int i36 = this.o;
                    int iA5 = a(1056864, true, 16777215, 50);
                    int iA6 = a(1056864, true, 0, 50);
                    int i37 = (this.o >> 1) - (i36 >> 1);
                    a(graphics, i35, i37, i35, i36, 1056864, iA5, iA6, 1);
                    if (this.H != -1) {
                        defpackage.c.a(graphics, (i3 - 5) - defpackage.c.h, i37 + 5, this.H, 0, 8);
                    }
                    graphics.setColor(16777215);
                    char c = 0;
                    if (this == f213a.f175h) {
                        c = 1;
                    } else if (this == f213a.f174g) {
                        c = 0;
                    } else if (this == f213a.f176i) {
                        c = 2;
                    }
                    if (defpackage.c.f25c[c] != null) {
                        defpackage.i.a(graphics, defpackage.c.f25c[c], i35 - (i3 >> 2), i37 + 3, 17, 1);
                    }
                    break;
                case 23:
                    int i38 = 0;
                    int i39 = 0;
                    int iA7 = a(3158144, false, 16777215, 25);
                    int iA8 = a(iA7, true, 0, 50);
                    int iA9 = a(iA7, true, 16777215, 50);
                    int i40 = defpackage.c.h;
                    for (int i41 = 0; i41 < this.M; i41++) {
                        int i42 = this.I;
                        for (int i43 = 0; i43 < this.N; i43++) {
                            int i44 = (i41 * this.N) + i43;
                            if (i44 == this.q && z) {
                                i38 = i42 + 11;
                                i39 = i40 + 22;
                                a(graphics, i42, i40, 22, 22, 7373008, iA9, iA8, 1);
                                if (i44 < this.f230b.size()) {
                                    defpackage.c.b = 3;
                                } else {
                                    defpackage.c.b = 5;
                                }
                            } else {
                                a(graphics, i42, i40, 22, 22, iA7, iA8, iA9, 1);
                            }
                            if (i44 < this.f230b.size()) {
                                b bVar2 = (b) this.f230b.elementAt(i44);
                                graphics.drawImage(bVar2.a, i42 + 11, i40 + 11, 3);
                                if (bVar2.b == 5 || bVar2.b == 9) {
                                    defpackage.c.a(graphics, (i42 + 22) - 2, ((i40 + 22) - 7) - 2, bVar2.m, 0, 8);
                                }
                            }
                            i42 += 22 + this.K;
                        }
                        i40 += 22 + this.L;
                    }
                    if (z) {
                        graphics.setClip(-T, -U, T << 1, U << 1);
                        a(graphics, this.f222c, i38, i39, 16777215, this.I, defpackage.c.h, (i3 - this.I) - this.K, i4 - (defpackage.c.h * 2));
                    }
                    break;
                case 24:
                    defpackage.c.b = 5;
                    int iA10 = a(3158144, false, 16777215, 25);
                    int iA11 = a(iA10, true, 0, 50);
                    int iA12 = a(iA10, true, 16777215, 50);
                    int i45 = defpackage.i.c + (defpackage.c.h * 2);
                    int i46 = this.n >> 1;
                    int i47 = this.o - ((defpackage.i.c + (defpackage.c.h * 2)) * 2);
                    a(graphics, 0, i47, i3, i45, iA10, iA12, iA11, 1);
                    defpackage.i.a(graphics, this.f222c[2], i46, i47 + defpackage.c.h, 17, 1);
                    int i48 = this.o - (defpackage.i.c + (defpackage.c.h * 2));
                    a(graphics, 0, i48, i3, i45, iA10, iA12, iA11, 1);
                    defpackage.i.a(graphics, this.f222c[3], i46, i48 + defpackage.c.h, 17, 1);
                    if (this.f217c != null) {
                        int i49 = this.n >> 1;
                        int i50 = this.o >> 1;
                        defpackage.d.a(graphics, i49, i50 - 22, 1);
                        if (defpackage.h.f248a.size() > 1) {
                            a(graphics, 2, (i49 - (this.n >> 1)) + 20, i50 - 47);
                            a(graphics, 3, ((i49 + (this.n >> 1)) - 20) - 9, i50 - 47);
                        }
                        graphics.drawImage(this.f217c, i49, i50 - 43, 3);
                        defpackage.i.a(graphics, this.f222c[0], i49, i50 - (defpackage.i.c >> 1), 17, 1);
                        defpackage.i.a(graphics, this.f222c[1], i49, (i50 + 21) - (defpackage.i.c >> 1), 17, 1);
                    }
                    break;
                case 25:
                    defpackage.c.b = 3;
                    int i51 = this.y;
                    int i52 = this.y + this.z;
                    int iA13 = a(3158144, false, 16777215, 25);
                    int iA14 = a(iA13, true, 0, 50);
                    int iA15 = a(iA13, true, 16777215, 50);
                    int i53 = this.K;
                    int i54 = (this.o >> 1) - 11;
                    for (int i55 = i51; i55 < i52; i55++) {
                        if (i55 == this.q && z) {
                            a(graphics, i53, i54, 22, 22, 7373008, iA15, iA14, 1);
                        } else {
                            a(graphics, i53, i54, 22, 22, iA13, iA14, iA15, 1);
                        }
                        if (i55 < this.f230b.size()) {
                            b bVar3 = (b) this.f230b.elementAt(i55);
                            graphics.drawImage(bVar3.a, i53 + 11, i54 + 11, 3);
                            if (bVar3.b == 5) {
                                defpackage.c.a(graphics, (i53 + 22) - 2, ((i54 + 22) - 7) - 2, bVar3.g, 0, 8);
                            }
                        }
                        i53 += 22 + this.K;
                    }
                    break;
                case 26:
                    defpackage.c.b = 3;
                    int iA16 = a(3158144, false, 16777215, 25);
                    int iA17 = a(iA16, true, 0, 50);
                    int iA18 = a(iA16, true, 16777215, 50);
                    int i56 = this.n >> 1;
                    int i57 = (this.h - 12) + 5;
                    defpackage.d.a(graphics, i56, i57 + 12, 0);
                    if (this.f217c != null) {
                        if (this.q > 0) {
                            a(graphics, 2, (i56 - (this.n >> 1)) + 20, i57 - 4);
                        }
                        if (this.q < this.t - 1) {
                            a(graphics, 3, ((i56 + (this.n >> 1)) - 20) - 9, i57 - 4);
                        }
                        graphics.drawImage(this.f217c, i56, i57, 3);
                    }
                    defpackage.i.a(graphics, this.f222c[12], i56, (i57 + 43) - (defpackage.i.c / 2), 17, 1);
                    int i58 = (this.n - 150) >> 1;
                    int i59 = (this.h * 2) + 5;
                    a(graphics, i58, i59, 150, (defpackage.i.c + defpackage.c.h) * 1, iA16, iA18, iA17, 1);
                    int i60 = i58 + 25;
                    int i61 = i59 + (defpackage.c.h >> 1);
                    defpackage.i.a(graphics, this.f222c[0], i60, i61, 17, 1);
                    int i62 = i60 + 50;
                    defpackage.i.a(graphics, this.f222c[1], i62, i61, 17, 1);
                    defpackage.i.a(graphics, this.f222c[2], i62 + 50, i61, 17, 1);
                    int i63 = (this.n - 150) >> 1;
                    for (int i64 = 0; i64 < 9; i64++) {
                        i63 += 50;
                        if (i64 % 3 == 0) {
                            int i65 = (this.n - 150) >> 1;
                            i61 += defpackage.i.c + defpackage.c.h;
                            i63 = i65 + 25;
                        }
                        if (i64 == this.G) {
                            int i66 = (this.n - 150) >> 1;
                            int i67 = (i61 - (defpackage.c.h >> 1)) + (this.G * (defpackage.i.c + defpackage.c.h));
                            graphics.setColor(7373008);
                            a(graphics, i66, i67, 150, defpackage.i.c + defpackage.c.h);
                        }
                        graphics.setColor(this.f212a);
                        if (i64 % 3 == 0) {
                            defpackage.i.a(graphics, this.f222c[3 + i64], i63, i61, 17, 1);
                        } else {
                            defpackage.i.a(graphics, this.f222c[3 + i64], i63 + (defpackage.i.b * (3 - (i64 % 3))), i61, 24, 1);
                        }
                    }
                    break;
                case 27:
                    int length = this.f222c[1].length() * 6;
                    int i68 = ((this.n - length) >> 1) - 5;
                    int i69 = (this.o >> 1) - ((defpackage.i.c + defpackage.c.h) >> 1);
                    a(graphics, 0, i68 + length + 3, ((i69 - defpackage.c.h) - 1) - 4);
                    a(graphics, 1, i68 + length + 3, ((i69 + defpackage.i.c) + defpackage.c.h) - 4);
                    graphics.setColor(this.f212a);
                    defpackage.i.a(graphics, this.f222c[0], i68 + length + 8, i69, 17, 1);
                    defpackage.i.a(graphics, this.f222c[1], i68, i69, 20, 1);
                    break;
                case 28:
                    defpackage.c.b = 5;
                    int i70 = this.n >> 1;
                    int i71 = this.h - 12;
                    defpackage.d.a(graphics, i70, i71 + 12, 0);
                    a(graphics, 2, (i70 - (this.n >> 1)) + 20, i71 - 4);
                    a(graphics, 3, ((i70 + (this.n >> 1)) - 20) - 9, i71 - 4);
                    graphics.drawImage(this.f217c, i70, i71, 3);
                    if (this.f222c != null) {
                        defpackage.i.a(graphics, this.f222c[0], i70, (i71 + 43) - (defpackage.i.c / 2), 17, 1);
                    }
                    break;
            }
            graphics.translate(-i, -i2);
            graphics.setClip(0, 0, T, U);
        }
    }

    public final void a(Graphics graphics, String[] strArr, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        if (this.B == -1 || strArr == null) {
            return;
        }
        int i9 = i - 64;
        int i10 = i2;
        if (i9 <= i4) {
            i9 = i4;
        } else if (i9 + 128 >= i4 + i6) {
            i9 = (i4 + i6) - 128;
        }
        if (i10 + 40 >= i5 + i7) {
            i10 -= 62;
        }
        defpackage.d.a(graphics, i9, i10);
        int i11 = i9 + 64;
        int i12 = strArr[0].length() > 20 ? 2 : 1;
        if (strArr[1] != null) {
            i12++;
        }
        if (i12 == 2) {
            i8 = ((i10 + 10) - (defpackage.i.c >> 1)) + 2;
        } else {
            i8 = i12 == 3 ? i10 + 3 : (i10 + 20) - (defpackage.i.c >> 1);
        }
        defpackage.i.a(graphics, strArr[1], i11, i8 + (defpackage.i.a(graphics, strArr[0], i11, i8, 124, 17, 1, 0) * 10) + 2, 17, 1);
    }

    public final void a(b[] bVarArr, int i) {
        this.q = i;
        this.t = bVarArr.length - 1;
        this.f226e = true;
        this.f230b = new Vector(bVarArr.length - 1);
        this.f230b.addElement(bVarArr[1]);
        this.f230b.addElement(bVarArr[0]);
        this.f230b.addElement(bVarArr[4]);
        this.f230b.addElement(bVarArr[2]);
        this.f230b.addElement(bVarArr[3]);
        f213a.a(this, this.f230b, i);
    }

    public final void a(int i, Image image, int i2, int i3) {
        this.H = i;
        this.n = i2;
        this.f216b = null;
        this.o = i3;
        this.g = this.n >> 2;
        this.h = this.o >> 1;
        this.f = 3;
    }

    public final void a(Vector vector) {
        this.f216b = null;
        this.f230b = vector;
        this.f226e = true;
        this.q = 0;
        this.t = 18;
        this.n = defpackage.d.b;
        this.B = 2000;
        this.N = this.t / 3;
        this.M = this.t / this.N;
        this.K = (defpackage.c.h >> 1) + 3;
        this.L = defpackage.c.h >> 1;
        this.J = (22 * this.N) + (this.K * (this.N + 1));
        this.I = this.n - this.J;
        this.o = (22 * this.M) + (this.L * (this.M + 1)) + defpackage.c.h;
        this.g = this.I >> 1;
        this.h = this.o >> 1;
        f213a.a(this, defpackage.h.m37b(), 0);
    }

    public final void a(Vector vector, int i, int i2) {
        this.f222c = new String[4];
        this.q = 0;
        this.O = i;
        this.t = vector.size();
        this.f230b = vector;
        this.f217c = null;
        if (this.t > 0) {
            b bVar = (b) vector.elementAt(this.q);
            this.f222c[0] = bVar.f7a;
            if (bVar.f8a == 1) {
                this.f217c = defpackage.a.m4b(bVar.c);
            } else if (bVar.f8a == 2) {
                this.f217c = defpackage.a.m5c(bVar.c);
            }
            if (bVar.f8a == 2) {
                this.f222c[1] = c(154);
            } else if (bVar.f8a == 1) {
                this.f222c[1] = new StringBuffer().append(new StringBuffer().append("(").append(c(151 + bVar.q)).append(")").toString()).append(Integer.toString(bVar.r / 100)).append(".").append(Integer.toString((bVar.r / 10) % 10)).append(Integer.toString(bVar.r % 10)).append("cm").toString();
            }
            this.f222c[2] = new StringBuffer().append("(").append(this.q + 1).append("/").append(this.t).append(")").toString();
        } else {
            this.f222c[2] = new StringBuffer().append("(0/").append(this.t).append(")").toString();
        }
        this.f222c[3] = new StringBuffer().append(defpackage.c.f29d[0]).append("(").append(this.t).append("/").append(this.O).append(")").toString();
        this.o = i2;
        this.n = defpackage.d.b;
        this.f216b = null;
        this.g = this.n >> 1;
        this.h = (this.o >> 1) - 20;
        this.f = 3;
    }

    public final void a(b[] bVarArr) {
        int length = bVarArr != null ? bVarArr.length : 5;
        this.f230b = new Vector(length);
        for (int i = 0; i < length; i++) {
            if (bVarArr != null && bVarArr[i] != null) {
                this.f230b.addElement(bVarArr[i]);
            }
        }
        System.gc();
        this.f226e = true;
        a(0, true);
        this.q = 0;
        this.t = length;
        this.y = 0;
        if (length > 5) {
            this.z = 5;
        } else {
            this.z = length;
        }
        this.M = 1;
        this.N = this.z;
        this.n = defpackage.d.b;
        this.o = 27;
        this.K = (this.n - (22 * this.N)) / (this.N + 1);
    }

    public final void a(int[][][] iArr, int i, int i2, Vector vector, int i3, int i4, int i5) {
        this.f217c = null;
        this.n = defpackage.d.b;
        this.o = i3;
        this.f216b = null;
        this.g = this.n >> 1;
        this.h = ((i3 - ((defpackage.i.c + defpackage.c.h) * 5)) >> 1) + ((defpackage.i.c + defpackage.c.h) >> 2);
        this.f = 3;
        int length = iArr.length;
        if (i == 0 || i == 2 || (i == 1 && defpackage.h.f238b[19] != 3)) {
            length -= 10;
        }
        this.f230b = new Vector();
        for (int i6 = 0; i6 < vector.size(); i6++) {
            boolean z = true;
            b bVar = (b) vector.elementAt(i6);
            for (int i7 = 0; i7 < this.f230b.size(); i7++) {
                b bVar2 = (b) this.f230b.elementAt(i7);
                if (bVar2.c <= length && bVar.f8a == bVar2.f8a && bVar.c == bVar2.c) {
                    int[] iArr2 = bVar2.f10a;
                    int i8 = bVar.q;
                    iArr2[i8] = iArr2[i8] + 1;
                    z = false;
                }
            }
            if (z && bVar != null) {
                b bVarA = defpackage.b.a(bVar.f8a, bVar.b, bVar.c, false);
                int i9 = bVarA.c;
                if (bVarA.f8a == 2) {
                    i9 += 29;
                }
                if (i9 < length) {
                    bVarA.q = -1;
                    bVarA.f11b = new int[3];
                    bVarA.f10a = new int[3];
                    bVarA.f11b[0] = iArr[i9][0][i2];
                    bVarA.f11b[1] = iArr[i9][1][i2];
                    bVarA.f11b[2] = iArr[i9][2][i2];
                    int[] iArr3 = bVarA.f10a;
                    int i10 = bVar.q;
                    iArr3[i10] = iArr3[i10] + 1;
                    this.f230b.addElement(bVarA);
                }
            }
        }
        this.f222c = new String[13];
        this.f222c[0] = defpackage.a.c(148);
        this.f222c[1] = defpackage.a.c(149);
        this.f222c[2] = defpackage.a.c(150);
        if (i4 >= this.f230b.size()) {
            i4 = this.f230b.size() - 1;
        }
        if (this.f230b.size() > 0) {
            b bVar3 = (b) this.f230b.elementAt(i4);
            if (bVar3.f8a == 1 && this.f217c == null) {
                this.f217c = defpackage.a.m4b(bVar3.c);
            } else if (bVar3.f8a == 2 && this.f217c == null) {
                this.f217c = defpackage.a.m5c(bVar3.c);
            }
            for (int i11 = 0; i11 <= 2; i11++) {
                this.f222c[3 + (i11 * 3)] = defpackage.a.c(151 + i11);
                if (bVar3.f11b[i11] != 0) {
                    this.f222c[4 + (i11 * 3)] = Integer.toString(bVar3.f11b[i11]);
                    this.f222c[5 + (i11 * 3)] = Integer.toString(bVar3.f10a[i11]);
                } else {
                    this.f222c[4 + (i11 * 3)] = defpackage.a.c(30);
                    this.f222c[5 + (i11 * 3)] = defpackage.a.c(30);
                }
            }
            this.f222c[12] = bVar3.f7a;
        } else {
            for (int i12 = 0; i12 <= 2; i12++) {
                this.f222c[3 + (i12 * 3)] = defpackage.a.c(151 + i12);
                this.f222c[4 + (i12 * 3)] = defpackage.a.c(30);
                this.f222c[5 + (i12 * 3)] = defpackage.a.c(30);
            }
            this.f222c[12] = defpackage.a.c(29);
        }
        this.q = i4;
        this.G = i5;
        this.t = this.f230b.size();
    }

    public final void a(b bVar, int i, a aVar) {
        this.f231a = bVar;
        this.G = i;
        this.q = 0;
        this.t = bVar.f10a[i] + 1;
        this.f222c = new String[2];
        this.f222c[0] = Integer.toString(this.q);
        this.f222c[1] = defpackage.a.c(156);
        this.n = defpackage.d.b;
        this.o = (defpackage.i.c + defpackage.c.h) * 3;
        a(0, true);
        a(1, true);
        b(aVar);
    }

    public final void a(boolean[] zArr, int i, int i2) {
        this.n = defpackage.d.b;
        this.o = i2;
        this.f216b = null;
        this.g = this.n >> 1;
        this.h = i2 >> 1;
        this.f = 3;
        this.q = i;
        this.t = 39;
        if (!zArr[i]) {
            this.f217c = defpackage.a.m4b(29);
            this.f222c = null;
        } else {
            if (i < 29) {
                this.f217c = defpackage.a.m4b(i);
            } else {
                this.f217c = defpackage.a.m5c(i - 29);
            }
            this.f222c = new String[]{defpackage.a.c(168 + i)};
        }
    }

    public final void a(int i, a aVar) {
        this.f232a = new int[3];
        for (int i2 = 0; i2 < this.f232a.length; i2++) {
            this.f232a[i2] = defpackage.c.f19a[i2];
        }
        this.n = i;
        this.o = (defpackage.i.c + defpackage.c.h) * 4;
        this.t = this.f232a.length;
        b(aVar);
    }

    public static final void a(Graphics graphics, int i, int i2, int i3) {
        graphics.setClip(i2, i3, 9, 9);
        graphics.drawImage(f214a, i2 - (i * 9), i3, 20);
        graphics.setClip(0, 0, T, U);
    }

    public final void b() {
        if (this == f213a.f194k) {
            if (defpackage.d.f192c.equals(c(10)) && f213a.f196a[this.D - 1].f222c[0] == c(29)) {
                defpackage.c.b = 5;
            } else {
                defpackage.c.b = 3;
            }
        }
    }

    static {
        e = U <= 143 ? 1 : 2;
        f223a = new short[][][]{new short[][]{new short[]{82, 21}, new short[]{26, 21}, new short[]{154, 40}, new short[]{110, 40}, new short[]{54, 40}}, new short[][]{new short[]{26, 21}, new short[]{82, 21}, new short[]{54, 40}, new short[]{110, 40}, new short[]{154, 40}}, new short[][]{new short[]{26, 21}, new short[]{82, 21}, new short[]{54, 40}, new short[]{110, 40}, new short[]{154, 40}}, new short[][]{new short[]{26, 21}, new short[]{82, 21}, new short[]{54, 40}, new short[]{110, 40}, new short[]{154, 40}}, new short[][]{new short[]{26, 21}, new short[]{82, 21}, new short[]{54, 40}, new short[]{110, 40}, new short[]{154, 40}}};
    }
}
