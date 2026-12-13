package defpackage;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Vector;
import com.fishinglegend.j2me.lcdui.Image;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:b.class */
public final class b {
    public Image a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f7a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f8a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int[][] f9a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int[] f10a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int[] f11b;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f12a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f13b;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f14b;

    public b() {
    }

    private b(int i, int i2, int i3, int i4) {
        this.f8a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static final b[] a(int i, int i2) {
        return a(i, -1, -1, i2, false);
    }

    public static final b a(int i, int i2, int i3, boolean z) {
        return a(i, i2, i3, -1, z)[0];
    }

    public static final b[] a(int i, int i2, int i3, int i4, boolean z) {
        InputStream inputStream = null;
        Vector vector = new Vector();
        try {
            InputStream inputStreamA = defpackage.a.a("/fishing_data.dat");
            inputStream = inputStreamA;
            defpackage.a.skipFully(inputStreamA, 7L);
            int iA = defpackage.a.a(inputStream);
            for (int i5 = 0; i5 < iA; i5++) {
                defpackage.a.readFully(inputStream, defpackage.a.b, 0, 20);
                int iA2 = defpackage.a.a(defpackage.a.b, 0);
                int iA3 = defpackage.a.a(defpackage.a.b, 4);
                int iA4 = defpackage.a.a(defpackage.a.b, 8);
                int iA5 = defpackage.a.a(defpackage.a.b, 12);
                int iA6 = defpackage.a.a(defpackage.a.b, 16);
                if (((iA6 & i4) == i4 || i4 == -1) && (iA3 & i) == i && ((iA4 == i2 || i2 == -1) && (iA5 == i3 || i3 == -1))) {
                    defpackage.a.readFully(inputStream, defpackage.a.b, 0, (iA2 * 4) - 16);
                    vector.addElement(a(defpackage.a.b, iA3, iA4, iA5, iA6, z));
                } else {
                    defpackage.a.skipFully(inputStream, (iA2 * 4) - 16);
                }
            }
        } catch (Exception unused) {
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused2) {
            }
        }
        b[] bVarArr = new b[vector.size()];
        vector.copyInto(bVarArr);
        return bVarArr;
    }

    public static final b a(int i, boolean z) {
        return a(i, i, z)[0];
    }

    public static final b[] a(int i, int i2, boolean z) {
        b[] bVarArr = new b[(i2 - i) + 1];
        try {
            DataInputStream dataInputStream = new DataInputStream(defpackage.a.a("/fishing_data.dat"));
            defpackage.a.skipFully(dataInputStream, 11L);
            for (int i3 = 0; i3 < i; i3++) {
                defpackage.a.skipFully(dataInputStream, defpackage.a.a(dataInputStream) << 2);
            }
            for (int i4 = i; i4 <= i2; i4++) {
                defpackage.a.readFully(dataInputStream, defpackage.a.b, 0, 20);
                int iA = defpackage.a.a(defpackage.a.b, 0);
                int iA2 = defpackage.a.a(defpackage.a.b, 4);
                int iA3 = defpackage.a.a(defpackage.a.b, 8);
                int iA4 = defpackage.a.a(defpackage.a.b, 12);
                int iA5 = defpackage.a.a(defpackage.a.b, 16);
                defpackage.a.readFully(dataInputStream, defpackage.a.b, 0, (iA * 4) - 16);
                bVarArr[i4 - i] = a(defpackage.a.b, iA2, iA3, iA4, iA5, z);
            }
            dataInputStream.close();
        } catch (Exception unused) {
        }
        return bVarArr;
    }

    public static final b a(byte[] bArr, int i, int i2, int i3, int i4, boolean z) {
        b bVar = new b(i, i2, i3, i4);
        if (i == 1 || i == 2) {
            bVar.e = defpackage.a.a(bArr, 0);
            bVar.f = defpackage.a.a(bArr, 4);
            int i5 = 0 + 4 + 4;
            if (i == 1) {
                bVar.f9a = new int[3][2];
                for (int i6 = 0; i6 < 3; i6++) {
                    for (int i7 = 0; i7 < 2; i7++) {
                        bVar.f9a[i6][i7] = defpackage.a.a(bArr, i5);
                        i5 += 4;
                    }
                }
            } else {
                bVar.f9a = (int[][]) null;
            }
        } else if (i == 3) {
            bVar.g = defpackage.a.a(defpackage.a.b, 0);
            bVar.h = defpackage.a.a(defpackage.a.b, 4);
            bVar.i = defpackage.a.a(defpackage.a.b, 8);
            bVar.j = defpackage.a.a(defpackage.a.b, 12);
            bVar.k = defpackage.a.a(defpackage.a.b, 16);
            if (i2 == 5) {
                bVar.l = defpackage.a.a(bArr, 20);
            }
        }
        int i8 = -1;
        int i9 = 0;
        if (i == 1) {
            i8 = i3;
            i9 = 168;
        } else if (i == 2) {
            i8 = i3;
            i9 = 197;
        } else if (i2 == 1) {
            i8 = 63;
            i9 = 247;
        } else if (i2 == 2) {
            i8 = 52;
            i9 = 258;
        } else if (i2 == 4) {
            i8 = 42;
            i9 = 280;
        } else if (i2 == 3) {
            i8 = 24;
            i9 = 270;
        } else if (i2 == 5) {
            i8 = 9;
            i9 = 290;
        } else if (i2 == 6) {
            i8 = 20;
            i9 = 332;
        } else if (i2 == 7) {
            i8 = 0;
            i9 = 302;
        } else if (i2 == 8) {
            i8 = 4;
            i9 = 307;
        } else if (i2 == 9) {
            i8 = 33;
            i9 = 312;
        } else if (i2 == 10) {
            i8 = 51;
            i9 = 330;
        }
        bVar.f7a = defpackage.a.c(i9 + i3);
        if (i8 >= 0 && z) {
            if (i == 1) {
                bVar.a = defpackage.a.m4b(i3);
            } else if (i == 2) {
                bVar.a = defpackage.a.m5c(i3);
            } else {
                bVar.a = defpackage.a.d(i8 + i3);
            }
        }
        return bVar;
    }
}
