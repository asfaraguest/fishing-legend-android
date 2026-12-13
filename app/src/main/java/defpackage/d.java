package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.util.Vector;
import com.fishinglegend.j2me.lcdui.Graphics;
import com.fishinglegend.j2me.lcdui.Image;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:d.class */
public final class d extends a {
    public static int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f45a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static byte f46a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static String f47a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static d f48a;
    public static int b;
    public static int c;
    public static int d;
    public static int e;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static boolean f49b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static boolean f50c;
    public static int f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int[] f51a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public boolean f52d;
    public int g;
    public int p;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private String[] f53c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static Image f54c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private Image f56d;
    public static int q;
    public static int r;
    private static int aj;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private f f57m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private f f58n;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private f f59o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private f f60p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private f f61q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private f f62r;
    private f s;
    private f t;
    private f u;
    private f v;
    private f w;
    private f x;
    private f y;
    private f z;
    private f A;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static String f63b;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    public static int f64s;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    public static int f65t;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private Image[] f67c;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private boolean f68m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private boolean f69n;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private boolean f70o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private boolean f71p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private boolean f72q;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private Image[] f73d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static Image[] f74e;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private String[] f75d;
    private int ak;
    private int al;
    private int am;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private b f76b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Vector f77a;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private Image f78e;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Vector f79b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b[] f80a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private Vector f81c;
    private int an;
    private int ao;
    private int ap;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private boolean f82r;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private Image f83f;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private String[] f84e;
    private int aq;
    private int ar;
    private int as;
    private int at;
    private int au;
    private int av;
    private int aw;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image f86a;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static Image[] f87f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static Image f88g;
    private static int ax;
    private static int ay;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static Image[] f89g;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private String[] f90f;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int[][][] f91b;
    private static int az;
    private static int aA;
    private int aB;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    private boolean f92t;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private Image f93h;
    private f B;
    private f C;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public f f94a;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private String[] f95g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private String[] f96h;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int[][] f97c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static int[] f98b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int[] f99c;
    private int aC;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public boolean f100f;

    /* JADX INFO: renamed from: u, reason: collision with other field name */
    private boolean f103u;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static Image f104i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static Image f105j;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private Image[] f106h;
    private static int aD;
    private static int aE;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static boolean f107g;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static Image[] f108i;
    private int aF;
    private int aG;
    private int aH;

    /* JADX INFO: renamed from: v, reason: collision with other field name */
    private boolean f109v;
    private int aI;
    private int aJ;
    private int aK;
    private int aL;
    private int aM;
    private int aN;

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    private boolean f110w;
    private int aO;
    private int aP;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private b f111c;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private int[][] f112e;

    /* JADX INFO: renamed from: u, reason: collision with other field name */
    public int f113u;

    /* JADX INFO: renamed from: v, reason: collision with other field name */
    public int f114v;

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    public int f115w;

    /* JADX INFO: renamed from: x, reason: collision with other field name */
    public int f116x;

    /* JADX INFO: renamed from: y, reason: collision with other field name */
    public int f117y;

    /* JADX INFO: renamed from: z, reason: collision with other field name */
    public int f118z;

    /* JADX INFO: renamed from: A, reason: collision with other field name */
    public int f119A;

    /* JADX INFO: renamed from: B, reason: collision with other field name */
    public int f120B;

    /* JADX INFO: renamed from: C, reason: collision with other field name */
    public int f121C;
    public int D;
    public int E;
    public int F;
    public int G;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int[][][] f123c;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static Image[] f124j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private static Image f125k;
    private int aQ;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private int[][] f126f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private int[][] f127g;

    /* JADX INFO: renamed from: x, reason: collision with other field name */
    private static boolean f128x;
    private static int aR;
    private static int aS;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static Image f129l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private static Image f130m;
    private static int aT;
    private static int aU;
    private static int aV;

    /* JADX INFO: renamed from: y, reason: collision with other field name */
    private static boolean f133y;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private static Image[] f134k;
    private static int aW;
    private static int aX;
    private static int aY;

    /* JADX INFO: renamed from: z, reason: collision with other field name */
    private static boolean f135z;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private Image f136n;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private int[] f140f;
    private int aZ;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private b[] f141b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private b[] f142c;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static Image[] f144l;
    private static int ba;
    private static int bb;

    /* JADX INFO: renamed from: A, reason: collision with other field name */
    private static boolean f145A;
    private static int bc;

    /* JADX INFO: renamed from: B, reason: collision with other field name */
    private static boolean f146B;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private static Image[] f147m;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private Image f148o;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private Image[] f149n;
    private int bd;
    private int be;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private Image f150p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private Image f151q;
    public int H;
    private int bf;
    private int bg;
    private int bh;
    private int bi;
    private int bj;
    public int I;
    public int J;
    private int bk;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int[][] f152b;
    private int bl;
    private int bm;
    private int bn;
    private int bo;
    private int bp;
    private int bq;
    private int br;
    private int bs;
    private int bt;
    private int bu;

    /* JADX INFO: renamed from: C, reason: collision with other field name */
    private boolean f153C;
    private int bv;
    private int bw;

    /* JADX INFO: renamed from: D, reason: collision with other field name */
    private static boolean f154D;
    private static int bx;
    private static int by;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static byte[] f155g;
    private static int bz;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static byte[] f156h;
    private static int bA;

    /* JADX INFO: renamed from: E, reason: collision with other field name */
    private boolean f157E;
    private int bB;
    private int bC;
    private int bD;

    /* JADX INFO: renamed from: F, reason: collision with other field name */
    private boolean f158F;
    private int bE;
    private int bF;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public b f159a;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private int[][] f161j;
    private int bG;
    private int bH;
    private int bI;

    /* JADX INFO: renamed from: G, reason: collision with other field name */
    private boolean f162G;
    public static int K;
    private int bJ;
    private int bK;
    private int bL;
    private int bM;
    private int bN;
    private int bO;
    private int bP;
    private int bQ;
    private int bR;
    private int bS;
    private int bT;
    private int bU;
    private int bV;
    private int bW;
    private int bX;
    private int bY;
    private int bZ;
    private static int cb;
    private static int cc;
    private static int cd;
    private static int ce;
    private static int cf;
    private static int cg;
    private static int ch;
    private static int ci;
    private static int cj;
    private static int ck;
    private static int cl;
    public static int L;
    public static int M;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private static Image f165r;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public f f166b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public f f167c;
    public int N;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public boolean f168h;
    private int cm;
    private int cn;
    private int co;
    private int cp;
    private int cq;
    private int cr;
    public static int O;
    public static int P;
    private int cs;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public f f170d;

    /* JADX INFO: renamed from: D, reason: collision with other field name */
    private f f171D;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public f f172e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public f f173f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public f f174g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public f f175h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public f f176i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public f f177j;

    /* JADX INFO: renamed from: E, reason: collision with other field name */
    private f f178E;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private String[] f179i;

    /* JADX INFO: renamed from: F, reason: collision with other field name */
    private f f180F;

    /* JADX INFO: renamed from: G, reason: collision with other field name */
    private f f181G;

    /* JADX INFO: renamed from: H, reason: collision with other field name */
    private f f182H;

    /* JADX INFO: renamed from: I, reason: collision with other field name */
    private f f183I;

    /* JADX INFO: renamed from: J, reason: collision with other field name */
    private f f184J;

    /* JADX INFO: renamed from: K, reason: collision with other field name */
    private f f185K;

    /* JADX INFO: renamed from: L, reason: collision with other field name */
    private f f186L;

    /* JADX INFO: renamed from: M, reason: collision with other field name */
    private f f187M;

    /* JADX INFO: renamed from: N, reason: collision with other field name */
    private f f188N;

    /* JADX INFO: renamed from: O, reason: collision with other field name */
    private f f189O;
    private int ct;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private int[] f190g;

    /* JADX INFO: renamed from: P, reason: collision with other field name */
    private f f191P;
    private f Q;
    private f R;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static String f192c;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static String[] f193j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public f f194k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public f f195l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public f[] f196a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static DataInputStream f197a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static byte[] f198a;

    /* JADX INFO: renamed from: Q, reason: collision with other field name */
    public static int f199Q;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public static boolean f200j;

    /* JADX INFO: renamed from: R, reason: collision with other field name */
    public static int f201R;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public static boolean f202k;
    public static int S;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image[] f203a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Image f204b;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public static boolean f205l;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static Image[] f55b = new Image[6];
    private static int ai = -2;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static boolean f66e = true;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int[][] f101d = {new int[]{0, 0, 0}, new int[]{20, 400, 2000}, new int[]{100, 800, 5000}, new int[]{140, 1500, 10000}, new int[]{240, 2000, 15000}};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static short[] f102a = {40, 197, 201, 201, 39, 92, 82, 59, 37, 37};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final int[][] f122a = {new int[]{70, 90, 99, 100}, new int[]{20, 90, 98, 99, 100}, new int[]{10, 25, 95, 96, 97, 100}};

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int[] f131d = new int[6];

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean[] f132a = new boolean[3];

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static int[][] f137h = new int[6][2];

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static boolean[] f138b = new boolean[6];

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static int[] f139e = new int[6];

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static b[] f143d = new b[10];

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static int[][] f160i = {new int[]{3, 60, 0}, new int[]{19, 60, 1}, new int[]{19, 65, 1}, new int[]{15, 65, 2}, new int[]{15, 70, 2}, new int[]{15, 70, 2}, new int[]{31, 75, 3}, new int[]{31, 75, 3}, new int[]{31, 80, 3}, new int[]{31, 85, 4}, new int[]{30, 40, 50, 50}, new int[]{40, 55, 70, 70}, new int[]{55, 75, 85, 85}, new int[]{75, 85, 95, 95}, new int[]{100}};
    private static int ca = -1;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static final int[][][] f163d = {new int[][]{new int[]{144, 196, 242}, new int[]{45, 135, 205}, new int[]{60, 146, 216}, new int[]{27, 125, 198}, new int[]{99, 164, 232}, new int[]{75, 154, 218}, new int[]{60, 146, 216}}, new int[][]{new int[]{140, 161, 241}, new int[]{57, 95, 226}, new int[]{78, 110, 233}, new int[]{44, 85, 220}, new int[]{94, 124, 232}, new int[]{71, 106, 225}, new int[]{75, 109, 222}}, new int[][]{new int[]{248, 198, 142}, new int[]{113, 68, 32}, new int[]{142, 88, 44}, new int[]{176, 114, 62}, new int[]{212, 159, 116}, new int[]{113, 68, 32}, new int[]{113, 68, 32}}, new int[][]{new int[]{146, 177, 231}, new int[]{77, 127, 175}, new int[]{77, 127, 175}, new int[]{37, 104, 158}, new int[]{126, 160, 217}, new int[]{126, 160, 217}, new int[]{126, 160, 217}}, new int[][]{new int[]{148, 138, 123}, new int[]{145, 134, 119}, new int[]{132, 118, 100}, new int[]{119, 103, 82}, new int[]{148, 138, 123}, new int[]{148, 138, 123}, new int[]{132, 118, 100}}};

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static final int[][][] f164e = {new int[][]{new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}, new int[]{0, 0, 0, 0}}, new int[][]{new int[]{-47, -33, -24, -22}, new int[]{0, 0, 0, 0}, new int[]{6, -4, 3, -2}, new int[]{14, -8, 6, -4}, new int[]{22, -11, 10, -5}, new int[]{30, -13, 15, -6}, new int[]{38, -14, 19, -7}, new int[]{46, -14, 23, -7}, new int[]{54, -14, 27, -7}, new int[]{62, -13, 31, -6}, new int[]{70, -11, 36, -5}, new int[]{78, -8, 40, -4}, new int[]{86, -4, 43, -2}, new int[]{92, 0, 46, 0}}, new int[][]{new int[]{-47, -36, -24, -25}, new int[]{0, 0, 0, 0}, new int[]{6, -4, 3, -2}, new int[]{14, -8, 6, -4}, new int[]{22, -11, 10, -5}, new int[]{30, -13, 15, -6}, new int[]{38, -14, 19, -7}, new int[]{46, -14, 23, -7}, new int[]{54, -14, 27, -7}, new int[]{62, -13, 31, -6}, new int[]{70, -11, 36, -5}, new int[]{78, -8, 40, -4}, new int[]{86, -4, 43, -2}, new int[]{92, 0, 46, 0}}, new int[][]{new int[]{-47, -36, -24, -25}, new int[]{0, 0, 0, 0}, new int[]{6, -4, 3, -2}, new int[]{14, -8, 6, -4}, new int[]{22, -11, 10, -5}, new int[]{30, -13, 15, -6}, new int[]{38, -14, 19, -7}, new int[]{46, -14, 23, -7}, new int[]{54, -14, 27, -7}, new int[]{62, -13, 31, -6}, new int[]{70, -11, 36, -5}, new int[]{78, -8, 40, -4}, new int[]{86, -4, 43, -2}, new int[]{92, 0, 46, 0}}, new int[][]{new int[]{-47, -33, -24, -22}, new int[]{0, 0, 0, 0}, new int[]{6, -4, 3, -2}, new int[]{14, -8, 6, -4}, new int[]{22, -11, 10, -5}, new int[]{30, -13, 15, -6}, new int[]{38, -14, 19, -7}, new int[]{46, -14, 23, -7}, new int[]{54, -14, 27, -7}, new int[]{62, -13, 31, -6}, new int[]{70, -11, 36, -5}, new int[]{78, -8, 40, -4}, new int[]{86, -4, 43, -2}, new int[]{92, 0, 46, 0}}};

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static boolean f169i = false;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    private boolean f85s = false;

    @Override // defpackage.a
    public final void a(int i, int i2) {
        switch (this.ad) {
            case 4096:
                c(i, i2);
                break;
        }
        if (defpackage.c.f41h) {
            if (f4a == this && this.ad == 3) {
                if (i == 114) {
                    defpackage.a.a.d();
                    defpackage.h.e(10);
                } else if (i == 122) {
                    defpackage.a.a.d();
                    defpackage.h.d(100);
                } else if (i == 110) {
                    defpackage.a.a.d();
                    defpackage.h.c(100000);
                }
            } else if (f4a == this && this.ad == 4 && this.H == 7 && defpackage.a.a.a(128)) {
                K = 2;
                Q();
                defpackage.a.a.d();
            }
        }
        if (defpackage.c.f40g && f4a == this && this.ad == 3 && i == 109) {
            defpackage.c.f41h = !defpackage.c.f41h;
        }
    }

    @Override // defpackage.a
    public final void a() {
        if (!f49b) {
            d();
            if (this.f85s) {
                s();
                return;
            }
            switch (this.ad) {
                case 1:
                    o();
                    break;
                case 2:
                case 5:
                    t();
                    break;
                case 3:
                    u();
                    break;
                case 4:
                    F();
                    break;
                case 6:
                    q();
                    break;
                case 7:
                    n();
                    break;
                case 256:
                    break;
                case 512:
                case 1025:
                case 1026:
                case 1028:
                case 1032:
                case 1040:
                    break;
                case 2048:
                    x();
                    break;
                case 4096:
                    B();
                    break;
            }
            return;
        }
        defpackage.c.e();
        defpackage.a.a.d();
        if (f50c) {
            n(f);
            return;
        }
        switch (this.ad) {
            case 1:
                e(f);
                break;
            case 2:
            case 5:
                h(f);
                break;
            case 3:
                j(f);
                break;
            case 4:
                l(this.aC);
                if (f200j) {
                    b();
                    f200j = false;
                }
                break;
            case 6:
                g(f);
                break;
            case 256:
            case 512:
            case 1025:
            case 1026:
            case 1028:
            case 1032:
            case 1040:
            case 2048:
            case 4096:
                k(az);
                break;
        }
        this.f85s = false;
        defpackage.a.a.d();
    }

    @Override // defpackage.a
    public final void a(Graphics graphics) {
        if (f49b) {
            defpackage.a.a.d();
        }
        if (this.f85s) {
            return;
        }
        switch (this.ad) {
            case 1:
                e(graphics);
                break;
            case 2:
            case 5:
                g(graphics);
                break;
            case 3:
                h(graphics);
                break;
            case 4:
                l(graphics);
                break;
            case 6:
                f(graphics);
                break;
            case 7:
                d(graphics);
                break;
            case 256:
                i(graphics);
                break;
            case 512:
            case 1025:
            case 1026:
            case 1028:
            case 1032:
            case 1040:
                a(graphics, 1056864);
                break;
            case 2048:
                j(graphics);
                break;
            case 4096:
                k(graphics);
                break;
        }
    }

    public final void b() {
        this.f51a = null;
        this.f51a = new int[10];
        for (int i = 0; i < defpackage.h.f238b.length; i++) {
            if (defpackage.h.f238b[i] == 2 && defpackage.h.f239a[i][5] != -1) {
                defpackage.h.f238b[i] = 1;
            }
            if (defpackage.h.f238b[i] == 1) {
                int i2 = defpackage.h.f239a[i][6];
                int i3 = defpackage.h.f239a[i][7];
                int i4 = defpackage.h.f239a[i][8];
                int i5 = defpackage.h.f239a[i][9];
                int i6 = defpackage.h.f239a[i][10];
                int i7 = defpackage.h.f239a[i][12];
                int i8 = 0;
                int i9 = i6 == -1 ? -1 : 0;
                if (defpackage.h.f239a[i][5] == 3) {
                    int size = defpackage.h.m37b().size();
                    for (int i10 = 0; i10 < size; i10++) {
                        b bVarM38a = defpackage.h.m38a(i10);
                        if (bVarM38a.b == i2 && bVarM38a.c == i3) {
                            i8 = (bVarM38a.b == 9 || bVarM38a.b == 5) ? bVarM38a.m : i8 + 1;
                        }
                        if (bVarM38a.b == i2 && bVarM38a.c == i6 && i9 != -1) {
                            i9++;
                        }
                    }
                } else {
                    Vector vectorM36a = defpackage.h.m36a();
                    for (int i11 = 0; i11 < vectorM36a.size(); i11++) {
                        b bVar = (b) vectorM36a.elementAt(i11);
                        if (bVar.f8a == defpackage.h.f239a[i][5] && bVar.c == i3 && (i4 == -1 || bVar.q == i4)) {
                            i8++;
                        }
                    }
                }
                if (i8 >= i5 && i9 >= i7) {
                    defpackage.h.f238b[i] = 2;
                }
            } else if (defpackage.h.f238b[i] == 0 && this.ad == 3 && ((defpackage.h.f239a[i][1] == -1 || defpackage.h.f238b[defpackage.h.f239a[i][1]] == 3) && (defpackage.h.f239a[i][0] == 0 || (defpackage.h.f239a[i][0] == 1 && defpackage.h.m33e() >= defpackage.h.f239a[i][2])))) {
                int i12 = defpackage.h.f239a[i][3];
                if (i12 >= 256) {
                    for (int i13 = 0; i13 < 5; i13++) {
                        if ((i12 >> i13) == 256 && this.f51a[i13] != 2) {
                            this.f51a[i13] = 1;
                        }
                    }
                } else if (i12 < 256) {
                    for (int i14 = 0; i14 < 5; i14++) {
                        if ((i12 >> i14) == 1 && this.f51a[i14 + 5] != 2) {
                            this.f51a[i14 + 5] = 1;
                        }
                    }
                }
            }
            if (defpackage.h.f238b[i] == 2) {
                int i15 = defpackage.h.f239a[i][4];
                if (i15 >= 256) {
                    for (int i16 = 0; i16 < 5; i16++) {
                        if ((i15 >> i16) == 256) {
                            if ((defpackage.h.f237a[0] == 9 && i16 == 3) || (defpackage.h.f237a[0] == 5 && i16 == 1)) {
                                this.f51a[i16] = 0;
                            } else {
                                this.f51a[i16] = 2;
                            }
                        }
                    }
                } else if (i15 < 256) {
                    for (int i17 = 0; i17 < 5; i17++) {
                        if ((i15 >> i17) == 1) {
                            this.f51a[i17 + 5] = 2;
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        for (int i = 0; i < defpackage.h.f239a.length; i++) {
            if (defpackage.h.f238b[i] != 2 || this.ad == 4) {
                if (defpackage.h.f238b[i] == 0 && this.ad != 4) {
                    if (defpackage.h.f239a[i][0] == 0) {
                        if ((defpackage.h.f239a[i][1] == -1 || defpackage.h.f238b[defpackage.h.f239a[i][1]] == 3) && defpackage.h.f239a[i][3] == this.G) {
                            this.h = 0;
                            this.f52d = true;
                            this.g = 0;
                            defpackage.h.d = i;
                            defpackage.h.f235a = true;
                            break;
                        }
                    } else {
                        if (defpackage.h.f239a[i][0] == 1 && ((defpackage.h.f239a[i][1] == -1 || defpackage.h.f238b[defpackage.h.f239a[i][1]] == 3) && defpackage.h.m33e() >= defpackage.h.f239a[i][2] && defpackage.h.f239a[i][3] == this.G)) {
                            this.h = 0;
                            this.f52d = false;
                            this.g = 0;
                            defpackage.h.d = i;
                            defpackage.h.f235a = true;
                            break;
                        }
                    }
                }
            } else {
                if (defpackage.h.f239a[i][0] == 0) {
                    this.f52d = true;
                } else if (defpackage.h.f239a[i][0] == 1) {
                    this.f52d = false;
                }
                if (defpackage.h.f239a[i][4] == this.G) {
                    this.h = 0;
                    defpackage.h.d = i;
                    defpackage.h.f236b = true;
                    if (defpackage.h.f239a[i][2] != 0 || !this.f52d) {
                        break;
                    } else {
                        this.h = 1;
                        break;
                    }
                }
                this.f52d = false;
                defpackage.h.f236b = false;
            }
        }
        if ((defpackage.h.f235a || defpackage.h.f236b) && defpackage.c.u == -1) {
            defpackage.c.u = defpackage.c.f15a;
            defpackage.c.a(7, true);
        }
    }

    public final void d() {
        if (defpackage.h.f235a || defpackage.h.f236b) {
            if (defpackage.h.f236b) {
                switch (this.h) {
                    case 0:
                        this.o = this.f93h.getHeight() + ((U - this.f93h.getHeight()) / 20);
                        this.m = T - (T / 10);
                        this.n = (U - this.f93h.getHeight()) - ((U - this.f93h.getHeight()) / 10);
                        this.j = 408 + defpackage.h.d;
                        this.i = 347 + defpackage.h.d;
                        String strA = formatNpcText(this.j);
                        this.l = this.p;
                        f fVarA = a(this.i, c(this.i), strA, this.l != -1 ? m18a(this.l) : null, this.o, this.m, this.n);
                        if (this.l != -1) {
                            if (this.l == 0) {
                                fVarA.g = (V + (V >> 1)) - (T / 20);
                            } else {
                                fVarA.g = (V - (V >> 1)) - (T / 20);
                            }
                            fVarA.h -= (U - this.f93h.getHeight()) / 20;
                        }
                        this.h++;
                        break;
                    case 1:
                        int i = defpackage.h.f239a[defpackage.h.d][14];
                        int i2 = defpackage.h.f239a[defpackage.h.d][15];
                        int i3 = defpackage.h.f239a[defpackage.h.d][16];
                        boolean zC = true;
                        if (i2 == 11 || i2 == 0) {
                            defpackage.h.c(i3);
                        } else if (i2 == 12) {
                            this.f85s = true;
                        } else {
                            b bVarA = defpackage.b.a(3, i2, i3, true);
                            if (bVarA.b == 5) {
                                bVarA.m = 2;
                            }
                            zC = defpackage.h.c(bVarA);
                        }
                        if (!zC) {
                            a((String) null, c(107), W, (a) this.B, 2000, true);
                            if (defpackage.c.u != -1) {
                                defpackage.c.u = -1;
                            }
                            break;
                        } else {
                            defpackage.h.d(i);
                            defpackage.h.f238b[defpackage.h.d] = 3;
                            int i4 = defpackage.h.f239a[defpackage.h.d][6];
                            int i5 = defpackage.h.f239a[defpackage.h.d][7];
                            int i6 = defpackage.h.f239a[defpackage.h.d][8];
                            int i7 = defpackage.h.f239a[defpackage.h.d][10];
                            byte b2 = i7 == -1 ? (byte) -1 : (byte) 0;
                            if (defpackage.h.f239a[defpackage.h.d][5] == 3) {
                                int i8 = 0;
                                int i9 = 0;
                                Vector vectorM37b = defpackage.h.m37b();
                                int i10 = 0;
                                while (i10 < vectorM37b.size()) {
                                    b bVarM38a = defpackage.h.m38a(i10);
                                    if (bVarM38a.b == i4 && bVarM38a.c == i5 && i8 < defpackage.h.f239a[defpackage.h.d][9]) {
                                        if (bVarM38a.b == 9 || bVarM38a.b == 5) {
                                            bVarM38a.m -= defpackage.h.f239a[defpackage.h.d][9];
                                            if (bVarM38a.m <= 0) {
                                                vectorM37b.removeElement(bVarM38a);
                                                i10--;
                                            }
                                        } else {
                                            vectorM37b.removeElement(bVarM38a);
                                            i10--;
                                            i8++;
                                        }
                                    }
                                    if (bVarM38a.b == i4 && bVarM38a.c == i7 && b2 != -1 && i9 < defpackage.h.f239a[defpackage.h.d][12]) {
                                        vectorM37b.removeElement(bVarM38a);
                                        i10--;
                                        i9++;
                                    }
                                    i10++;
                                }
                            } else {
                                int i11 = 0;
                                Vector vectorM36a = defpackage.h.m36a();
                                int i12 = 0;
                                while (i12 < vectorM36a.size()) {
                                    b bVar = (b) vectorM36a.elementAt(i12);
                                    if (bVar.f8a == defpackage.h.f239a[defpackage.h.d][5] && bVar.c == i5 && i11 < defpackage.h.f239a[defpackage.h.d][9] && (i6 == -1 || bVar.q == i6)) {
                                        if (bVar.f8a != 2 || bVar.c != 5) {
                                            vectorM36a.removeElement(bVar);
                                            i12--;
                                        }
                                        i11++;
                                    }
                                    i12++;
                                }
                            }
                            if (this.f52d) {
                                defpackage.h.f237a[0] = -1;
                            } else {
                                for (int i13 = 0; i13 < defpackage.h.f237a.length; i13++) {
                                    if (defpackage.h.f237a[i13] == defpackage.h.d) {
                                        defpackage.h.f237a[i13] = -1;
                                    }
                                }
                            }
                            this.h = 0;
                            defpackage.h.f236b = false;
                            if (this.f52d) {
                                c();
                            }
                            if (this.B != null && !defpackage.h.f235a) {
                                if (this.aB != -1) {
                                    this.aB += 90;
                                }
                                if (defpackage.c.u != -1) {
                                    defpackage.c.u = -1;
                                }
                                a((a) this.B);
                                break;
                            }
                        }
                        break;
                }
            }
            if (defpackage.h.f235a) {
                switch (this.h) {
                    case 0:
                        this.o = this.f93h.getHeight() + ((U - this.f93h.getHeight()) / 20);
                        this.m = T - (T / 10);
                        this.n = (U - this.f93h.getHeight()) - ((U - this.f93h.getHeight()) / 10);
                        this.i = 347 + defpackage.h.d;
                        this.j = 0;
                        switch (defpackage.h.d) {
                            case 0:
                                this.j = 455;
                                break;
                            case 1:
                                this.j = 479;
                                break;
                            case 2:
                                this.j = 507;
                                break;
                            case 3:
                                this.j = 521;
                                break;
                            case 4:
                                this.j = 531;
                                break;
                            case 5:
                                this.j = 545;
                                break;
                            case 6:
                                this.j = 556;
                                break;
                            case 7:
                                this.j = 567;
                                break;
                            case 8:
                                this.j = 581;
                                break;
                            case 9:
                                this.j = 595;
                                break;
                            case 10:
                                this.j = 603;
                                break;
                            case 11:
                                this.j = 617;
                                break;
                            case 12:
                                this.j = 628;
                                break;
                            case 13:
                                this.j = 634;
                                break;
                            case 14:
                                this.j = 640;
                                break;
                            case 15:
                                this.j = 647;
                                break;
                            case 16:
                                this.j = 655;
                                break;
                            case 17:
                                this.j = 662;
                                break;
                            case 18:
                                this.j = 668;
                                break;
                            case 19:
                                this.j = 673;
                                break;
                            case 20:
                                this.j = 679;
                                break;
                            case 21:
                                this.j = 688;
                                break;
                            case 22:
                                this.j = 693;
                                break;
                            case 23:
                                this.j = 701;
                                break;
                            case 24:
                                this.j = 707;
                                break;
                            case 25:
                                this.j = 712;
                                break;
                            case 26:
                                this.j = 717;
                                break;
                            case 27:
                                this.j = 721;
                                break;
                            case 28:
                                this.j = 727;
                                break;
                            case 29:
                                this.j = 731;
                                break;
                        }
                        a = 0;
                        int i14 = this.j;
                        this.j = i14 + 1;
                        formatNpcText(i14);
                        a = this.p;
                        this.k = this.j + this.p;
                        Image imageM18a = null;
                        int i15 = this.j;
                        this.j = i15 + 1;
                        String strA2 = formatNpcText(i15);
                        this.l = this.p;
                        if (this.l != -1 && this.f52d) {
                            imageM18a = m18a(this.l);
                        }
                        f fVarA2 = a(this.i, c(this.i), strA2, imageM18a, this.o, this.m, this.n);
                        fVarA2.f221d = true;
                        if (this.l != -1 && this.f52d) {
                            if (this.l == 0) {
                                fVarA2.g = (V + (V >> 1)) - (T / 20);
                            } else {
                                fVarA2.g = (V - (V >> 1)) - (T / 20);
                            }
                            fVarA2.h -= (U - this.f93h.getHeight()) / 20;
                        }
                        this.h++;
                        break;
                    case 1:
                        if (this.j < this.k) {
                            Image imageM18a2 = null;
                            int i16 = this.j;
                            this.j = i16 + 1;
                            String strA3 = formatNpcText(i16);
                            this.l = this.p;
                            if (this.l != -1 && this.f52d) {
                                imageM18a2 = m18a(this.l);
                            }
                            f fVarA3 = a(this.i, c(this.i), strA3, imageM18a2, this.o, this.m, this.n);
                            fVarA3.f221d = true;
                            if (this.l != -1 && this.f52d) {
                                if (this.l == 0) {
                                    fVarA3.g = (V + (V >> 1)) - (T / 20);
                                } else {
                                    fVarA3.g = (V - (V >> 1)) - (T / 20);
                                }
                                fVarA3.h -= (U - this.f93h.getHeight()) / 20;
                            }
                            if (this.j >= this.k) {
                                this.g = 3;
                            }
                        } else if (this.j >= this.k) {
                            defpackage.c.e();
                            if (this.f52d) {
                                this.g = 1;
                            }
                            this.h++;
                            defpackage.c.b = 3;
                        }
                        break;
                    case 2:
                        boolean z = true;
                        if (this.f52d) {
                            defpackage.h.f237a[0] = defpackage.h.d;
                            if (defpackage.h.f239a[defpackage.h.d][5] == -1) {
                                defpackage.h.f238b[defpackage.h.d] = 2;
                            } else {
                                defpackage.h.f238b[defpackage.h.d] = 1;
                            }
                            if (defpackage.h.d == 8) {
                                int size = defpackage.h.m37b().size();
                                for (int i17 = 0; i17 < size; i17++) {
                                    b bVarM38a2 = defpackage.h.m38a(i17);
                                    if (bVarM38a2.f8a == 3 && bVarM38a2.b == 10 && bVarM38a2.c == 0) {
                                        defpackage.h.m37b().removeElement(bVarM38a2);
                                    }
                                }
                            }
                            z = false;
                        } else {
                            for (int i18 = 1; i18 < defpackage.h.f237a.length; i18++) {
                                if (defpackage.h.f237a[i18] == -1 && this.g == 1) {
                                    defpackage.h.f237a[i18] = defpackage.h.d;
                                    if (defpackage.h.f239a[defpackage.h.d][5] == -1) {
                                        defpackage.h.f238b[defpackage.h.d] = 2;
                                    } else {
                                        defpackage.h.f238b[defpackage.h.d] = 1;
                                    }
                                    z = false;
                                }
                            }
                        }
                        if (this.g != 1) {
                            z = false;
                        }
                        this.h = 0;
                        this.f52d = false;
                        this.g = 0;
                        defpackage.h.f235a = false;
                        defpackage.h.d = -1;
                        if (this.B != null && !defpackage.h.f235a && !defpackage.h.f236b) {
                            if (this.aB != -1) {
                                this.aB += 90;
                            }
                            if (defpackage.c.u != -1) {
                                defpackage.c.u = -1;
                            }
                            if (z) {
                                a((String) null, c(101), W, (a) this.B, 2000, true);
                            } else {
                                a((a) this.B);
                            }
                            break;
                        }
                        break;
                }
            }
        }
    }

    public final String formatNpcText(int i) {
        byte[] bytes = c(i).getBytes();
        try {
            this.p = Integer.parseInt(new String(bytes, 0, 2));
        } catch (Exception unused) {
            this.p = -1;
        }
        if (this.p < 0) {
            this.p = -1;
            return new String(bytes, 0, bytes.length);
        }
        return new StringBuffer().append(c(336 + this.p)).append(new String(bytes, 2, bytes.length - 2)).toString();
    }

    private void a(int i, boolean z, int i2) {
        if (i == -1 || i == 4) {
            this.f53c = null;
            f54c = null;
            k();
            this.f62r = null;
            this.s = null;
            this.t = null;
        } else if (i == 1) {
            f54c = null;
        }
        if (z) {
            f = i2;
        }
        f49b = z;
        System.gc();
    }

    private void e(int i) {
        if (i == 1) {
            defpackage.a.a("/i/intB", f55b);
            try {
                f54c = Image.createImage("/i/intro.png");
            } catch (Exception unused) {
            }
            System.gc();
            f63b = c(108);
            f46a = (byte) 4;
            q = 1;
            defpackage.a.a.d();
        } else if (i == 4) {
            defpackage.a.a("/i/intB", f55b);
            if (defpackage.c.f42i) {
                this.f53c = new String[]{c(2), c(10), c(4), c(3), c(5), c(6), c(7)};
            } else {
                this.f53c = new String[]{c(2), c(10), c(4), c(3), c(5), c(7)};
            }
        }
        System.gc();
        f49b = false;
    }

    private void m() {
        defpackage.c.e();
        D();
        b(false, -1);
        a(-1, false, -1);
        c(-1, true, 4);
        defpackage.h.v = 1;
        this.ad = 1;
        q = 4;
    }

    private void n() {
        if (ai <= 0) {
            if (defpackage.a.a.a(-1)) {
                aj = 3000;
            } else {
                aj += defpackage.c.f32k;
            }
            if (aj >= 2500) {
                aj = 0;
                if (ai < 0) {
                    if (ai != -2 || defpackage.c.f39f) {
                        ai++;
                        return;
                    } else {
                        ai = 0;
                        return;
                    }
                }
                if (f74e != null) {
                    f74e[0] = null;
                    f74e[1] = null;
                    f74e[2] = null;
                    f74e = null;
                }
                if (!defpackage.c.f43j || defpackage.c.f44d.length() < 3) {
                    this.f53c = a(c(853), T - 20, 0);
                    ai = 2;
                } else {
                    ai = 1;
                }
                System.gc();
                return;
            }
            return;
        }
        if (ai == 1) {
            if (defpackage.a.a.a(4)) {
                defpackage.c.i += 5;
                defpackage.c.i %= 6;
                return;
            }
            if (defpackage.a.a.a(8)) {
                defpackage.c.i++;
                defpackage.c.i %= 6;
                return;
            } else {
                if (defpackage.a.a.a(16) || defpackage.a.a.c(defpackage.c.m)) {
                    defpackage.c.f19a[2] = defpackage.c.i;
                    defpackage.c.f19a[4] = 1;
                    h();
                    this.f53c = a(c(853), T - 20, 0);
                    ai = 2;
                    return;
                }
                return;
            }
        }
        if (ai == 2) {
            boolean z = false;
            if (defpackage.a.a.a(16) || defpackage.a.a.c(defpackage.c.m)) {
                defpackage.c.f19a[0] = 1;
                h();
                z = true;
            } else if (defpackage.a.a.c(defpackage.c.n)) {
                defpackage.c.f19a[0] = 0;
                h();
                z = true;
            }
            if (z) {
                this.f53c = null;
                a(-1, false, 0);
                e(1);
                this.ad = 1;
            }
        }
    }

    private void d(Graphics graphics) {
        if (ai == -2) {
            graphics.setColor(16777215);
            graphics.fillRect(0, 0, T, defpackage.c.g);
            if (f74e != null && f74e[2] != null) {
                graphics.drawImage(f74e[2], V, W, 3);
            }
            return;
        }
        if (ai == -1) {
            graphics.setColor(16777215);
            graphics.fillRect(0, 0, T, defpackage.c.g);
            if (f74e != null && f74e[1] != null) {
                graphics.drawImage(f74e[1], V + 10, W, 3);
            }
            return;
        }
        if (ai == 0) {
            graphics.setColor(16777215);
            graphics.fillRect(0, 0, T, defpackage.c.g);
            if (f74e != null && f74e[0] != null) {
                graphics.drawImage(f74e[0], V, W, 3);
            }
            return;
        }
        if (ai == 1) {
            graphics.setColor(0);
            graphics.fillRect(0, 0, T, defpackage.c.g);
            defpackage.i.a(graphics, new StringBuffer().append("[").append(c(15)).append("]").toString(), V, W - 20, 17, 0);
            defpackage.i.a(graphics, new StringBuffer().append("<< ").append(defpackage.c.f18b[defpackage.c.i]).append(" >>").toString(), V, W, 17, 0);
            defpackage.a.a.a(graphics, 0, 0, true);
            return;
        }
        if (ai == 2) {
            graphics.setColor(0);
            graphics.fillRect(0, 0, T, defpackage.c.g);
            if (this.f53c != null) {
                for (int i = 0; i < this.f53c.length; i++) {
                    defpackage.i.a(graphics, this.f53c[i], V, (W - 10) + (i * 15), 17, 0);
                }
            }
            defpackage.a.a.a(graphics, 3, 0, true);
            defpackage.a.a.a(graphics, 4, 2, false);
        }
    }

    private void o() {
        switch (q) {
            case 3:
                if (!defpackage.g.f234a) {
                    defpackage.c.a(16, true);
                }
                if (defpackage.a.a.a(16)) {
                    m();
                }
                break;
            case 4:
                defpackage.c.b = 1;
                if (defpackage.a.a.a(1)) {
                    r--;
                    if (r < 0) {
                        r = this.f53c.length - 1;
                    }
                    defpackage.c.m10a(0);
                } else if (defpackage.a.a.a(2)) {
                    r++;
                    if (r >= this.f53c.length) {
                        r = 0;
                    }
                    defpackage.c.m10a(0);
                } else if (defpackage.a.a.a(16)) {
                    defpackage.c.m10a(1);
                    a((f) null, r, this.f53c[r], 0);
                }
                break;
        }
        defpackage.a.a.d();
    }

    private void e(Graphics graphics) {
        graphics.setColor(16, 32, 99);
        graphics.fillRect(0, 0, T, U);
        int topY = Math.max(0, (U - 240) >> 1);
        switch (q) {
            case 1:
            case 2:
            case 3:
                q = 3;
                if (f64s < 6) {
                    f64s++;
                }
                if (q == 3) {
                    graphics.drawImage(f54c, V, topY, 17);
                }
                if (q == 3) {
                    f65t = (f65t + 1) % 3;
                    if (f65t != 0) {
                        defpackage.i.a(graphics, f63b, V, U - 24, 17, 0);
                    }
                }
                break;
            case 4:
                for (int i = 0; i < f55b.length; i++) {
                    graphics.drawImage(f55b[i], 0, topY + (i * 40), 20);
                }
                if (f66e && this.f53c != null) {
                    for (int i2 = 0; i2 < this.f53c.length; i2++) {
                        if (i2 == r) {
                            graphics.setColor(33, 56, 140);
                            graphics.fillRect(V - 60, ((W - 60) + (i2 * 20)) - 1, 120, 15);
                            graphics.setColor(16777215);
                            graphics.drawRect((V - 60) - 1, (((W - 60) + (i2 * 20)) - 1) - 1, 121, 16);
                        }
                        defpackage.i.a(graphics, this.f53c[i2], V, (W - 60) + (i2 * 20), 17, 0);
                    }
                }
                break;
        }
    }

    private void b(int i, boolean z, int i2) {
        if (i == -1 || i == 3) {
            this.f67c = null;
            this.f73d = null;
            this.f68m = false;
            this.f69n = false;
            this.f70o = false;
            this.f71p = false;
            this.f72q = false;
            this.f75d = null;
            this.f76b = null;
            this.f77a = null;
            this.f78e = null;
            this.f79b = null;
            this.f80a = null;
            this.f81c = null;
            this.f82r = false;
            this.am = -1;
        } else if (i == 0 || i == 1) {
            this.f76b = null;
            this.f77a = null;
            this.f78e = null;
        } else if (i == 2) {
            this.f67c = null;
            this.f80a = null;
        }
        f49b = z;
        if (f49b) {
            f = i2;
        }
        System.gc();
    }

    private void f(int i) {
        this.f67c = new Image[9];
        a(this.f67c, "/i/aqua.dat", defpackage.e.f211f, 11, 19);
        if (i == 4) {
            this.an = 0;
            this.ao = 0;
            this.f82r = false;
            this.ap = 6;
            this.f80a = new b[5];
            this.f80a = defpackage.b.a(3, 8, -1, -1, false);
            Image[] imageArr = new Image[5];
            a(imageArr, defpackage.e.b[1], defpackage.e.f210e, 4, 8);
            for (int i2 = 0; i2 < imageArr.length; i2++) {
                this.f80a[i2].a = imageArr[i2];
            }
            this.f81c = new Vector(12, 0);
            for (int i3 = 0; i3 < defpackage.h.m37b().size(); i3++) {
                b bVarM38a = defpackage.h.m38a(i3);
                if (bVarM38a.b == 8) {
                    this.f81c.addElement(bVarM38a);
                }
            }
        }
    }

    private void g(int i) {
        boolean z = false;
        if (i == -1) {
            defpackage.h.z = 0;
            defpackage.h.x = 0;
            for (int i2 = 0; i2 < defpackage.h.y; i2++) {
                if (defpackage.h.f250d[i2] >= 0) {
                    defpackage.h.z++;
                }
                if (defpackage.h.f250d[i2] == 1) {
                    this.f69n = true;
                } else if (defpackage.h.f250d[i2] == 0) {
                    this.f70o = true;
                } else if (defpackage.h.f250d[i2] == 2) {
                    this.f71p = true;
                } else if (defpackage.h.f250d[i2] == 3) {
                    this.f68m = true;
                } else if (defpackage.h.f250d[i2] == 4) {
                    this.f72q = true;
                }
            }
            for (int i3 = 0; i3 < defpackage.h.w; i3++) {
                if (defpackage.h.f251b[i3] != null) {
                    defpackage.h.x++;
                }
            }
            this.ak = 0;
            this.f73d = new Image[11];
            a(this.f73d, "/i/aqua.dat", defpackage.e.f211f, 0, 10);
            f(0);
            this.f75d = new String[]{c(31), c(32), c(33), new StringBuffer().append(c(82)).append(defpackage.h.x).append("/").append(defpackage.h.w).toString(), new StringBuffer().append(c(83)).append(defpackage.h.z).append("/").append(defpackage.h.y).toString()};
            this.f79b = new Vector(1, 1);
            for (int i4 = 0; i4 < defpackage.h.w; i4++) {
                this.f76b = defpackage.h.f251b[i4];
                if (this.f76b != null) {
                    int iA = defpackage.a.m2a(4, T - 4);
                    int iA2 = defpackage.a.m2a(16, this.f67c[0].getHeight() - 16);
                    if (this.f76b.c == 0) {
                        iA2 = this.f67c[0].getHeight() - (16 + defpackage.a.m2a(0, 8));
                    }
                    this.f76b.s = iA;
                    this.f76b.t = iA2;
                    this.f76b.f12a = false;
                    this.f79b.addElement(this.f76b);
                    a(this.f76b);
                }
            }
            this.f76b = null;
        }
        if (i == 3) {
            f(0);
        } else if (i == 0) {
            this.f77a = new Vector();
            Vector vectorM36a = defpackage.h.m36a();
            for (int i5 = 0; i5 < vectorM36a.size(); i5++) {
                b bVar = (b) vectorM36a.elementAt(i5);
                if (bVar.f8a == 2) {
                    this.f77a.addElement(bVar);
                }
            }
            if (this.f77a.size() > 0) {
                this.al = 0;
                this.f76b = (b) this.f77a.elementAt(this.al);
                this.f78e = m5c(this.f76b.c);
                z = true;
            }
        } else if (i == 1) {
            this.f77a = new Vector(defpackage.h.f251b.length);
            for (int i6 = 0; i6 < defpackage.h.f251b.length; i6++) {
                if (defpackage.h.f251b[i6] != null) {
                    this.f77a.addElement(defpackage.h.f251b[i6]);
                }
            }
            if (this.f77a.size() > 0) {
                this.al = 0;
                this.f76b = (b) this.f77a.elementAt(this.al);
                this.f78e = m5c(this.f76b.c);
                z = true;
            }
        } else if (i == 2) {
            f(4);
            z = true;
        }
        this.am = 3;
        if (z) {
            this.am = this.ak;
        } else if (i == 0) {
            a((String) null, c(104), this.f67c[0].getHeight() / 2, (a) this, 2000, true);
        }
        f49b = false;
        System.gc();
    }

    private void p() {
        this.am = 3;
        this.ad = 6;
        b(false, -1);
        b(-1, true, -1);
    }

    private void q() {
        defpackage.c.b = 3;
        if (this.am != 2) {
            for (int i = 0; i < this.f79b.size(); i++) {
                b bVar = (b) this.f79b.elementAt(i);
                if (bVar.p == 0) {
                    bVar.f12a = false;
                }
                bVar.s += bVar.n;
                bVar.t += bVar.o;
                bVar.p--;
                a(bVar);
            }
        }
        if (this.am == 3) {
            if (defpackage.a.a.a(2)) {
                this.ak++;
                if (this.ak > this.f75d.length - 3) {
                    this.ak = 0;
                }
                defpackage.c.m10a(0);
            } else if (defpackage.a.a.a(1)) {
                this.ak--;
                if (this.ak < 0) {
                    this.ak = this.f75d.length - 3;
                }
                defpackage.c.m10a(0);
            } else if (defpackage.a.a.a(16)) {
                if (this.ak == 0 && defpackage.h.w > 0) {
                    b(0, true, 0);
                } else if (this.ak == 1) {
                    if (defpackage.h.x > 0) {
                        b(1, true, 1);
                    } else {
                        a((String) null, c(105), this.f67c[0].getHeight() / 2, (a) this, 2000, true);
                    }
                } else if (this.ak == 2) {
                    if (defpackage.h.y > 0) {
                        b(2, true, 2);
                    } else {
                        a((String) null, c(110), this.f67c[0].getHeight() / 2, (a) this, 2000, true);
                    }
                }
                defpackage.c.m10a(1);
            } else if (defpackage.a.a.a(64)) {
                b(-1, true, az);
                this.ad = 256;
            }
        } else if (this.am == 0 || this.am == 1) {
            if (defpackage.a.a.a(8)) {
                defpackage.c.m10a(0);
                this.al++;
                if (this.al > this.f77a.size() - 1) {
                    this.al = 0;
                }
                this.f76b = (b) this.f77a.elementAt(this.al);
                this.f78e = m5c(this.f76b.c);
            } else if (defpackage.a.a.a(4)) {
                defpackage.c.m10a(0);
                this.al--;
                if (this.al < 0) {
                    this.al = this.f77a.size() - 1;
                }
                this.f76b = (b) this.f77a.elementAt(this.al);
                this.f78e = m5c(this.f76b.c);
            } else if (defpackage.a.a.a(16)) {
                defpackage.c.m10a(1);
                if (this.am == 0) {
                    if (defpackage.h.a(this.f76b) == 1) {
                        this.f77a.removeElement(this.f76b);
                        if (this.al > this.f77a.size() - 1) {
                            this.al = this.f77a.size() - 1;
                        }
                        int iA = defpackage.a.m2a(4, T - 4);
                        int iA2 = defpackage.a.m2a(16, this.f67c[0].getHeight() - 16);
                        if (this.f76b.c == 0) {
                            iA2 = this.f67c[0].getHeight() - (16 + defpackage.a.m2a(0, 8));
                        }
                        this.f76b.s = iA;
                        this.f76b.t = iA2;
                        this.f76b.f12a = false;
                        this.f79b.addElement(this.f76b);
                        a(this.f76b);
                        if (this.f77a.size() > 0) {
                            this.f76b = (b) this.f77a.elementAt(this.al);
                            this.f78e = m5c(this.f76b.c);
                        } else {
                            b(this.am, false, -1);
                            this.am = 3;
                        }
                        this.f75d[3] = new StringBuffer().append(c(82)).append(defpackage.h.x).append("/").append(defpackage.h.w).toString();
                    } else if (defpackage.h.a(this.f76b) == 0) {
                        a((String) null, c(103), this.f67c[0].getHeight() / 2, (a) this, 2000, true);
                    } else {
                        a((String) null, c(102), this.f67c[0].getHeight() / 2, (a) this, 2000, true);
                    }
                } else if (this.am == 1 && defpackage.h.m26a(this.f76b)) {
                    if (defpackage.h.b(this.f76b)) {
                        this.f77a.removeElement(this.f76b);
                        if (this.al > this.f77a.size() - 1) {
                            this.al = this.f77a.size() - 1;
                        }
                        for (int i2 = 0; i2 < this.f79b.size(); i2++) {
                            b bVar2 = (b) this.f79b.elementAt(i2);
                            if (bVar2.c == this.f76b.c) {
                                this.f79b.removeElement(bVar2);
                            }
                        }
                        if (this.f77a.size() > 0) {
                            this.f76b = (b) this.f77a.elementAt(this.al);
                            this.f78e = m5c(this.f76b.c);
                        } else {
                            b(this.am, false, -1);
                            this.am = 3;
                        }
                    } else {
                        defpackage.h.a(this.f76b);
                        a((String) null, c(95), this.f67c[0].getHeight() / 2, (a) this, 2000, true);
                    }
                    this.f75d[3] = new StringBuffer().append(c(82)).append(defpackage.h.x).append("/").append(defpackage.h.w).toString();
                }
            } else if (defpackage.a.a.a(64)) {
                b(this.am, false, -1);
                this.am = 3;
            }
        } else if (this.am == 2) {
            if (defpackage.a.a.a(8)) {
                if (this.f82r) {
                    this.an++;
                    if (this.an >= defpackage.h.y) {
                        this.an = 0;
                    }
                } else {
                    this.ao++;
                    if (this.ao >= this.ap * 2) {
                        this.ao = 0;
                    }
                }
            } else if (defpackage.a.a.a(4)) {
                if (this.f82r) {
                    this.an--;
                    if (this.an < 0) {
                        this.an = defpackage.h.y - 1;
                    }
                } else {
                    this.ao--;
                    if (this.ao < 0) {
                        this.ao = (this.ap * 2) - 1;
                    }
                }
            } else if (defpackage.a.a.a(1) || defpackage.a.a.a(2)) {
                this.f82r = !this.f82r;
            } else if (defpackage.a.a.a(16)) {
                if (this.f82r && defpackage.h.f250d[this.an] != -1) {
                    this.f81c.addElement(this.f80a[defpackage.h.f250d[this.an]]);
                    defpackage.h.c(this.f80a[defpackage.h.f250d[this.an]]);
                    defpackage.h.z--;
                    if (defpackage.h.f250d[this.an] == 1) {
                        this.f69n = false;
                    } else if (defpackage.h.f250d[this.an] == 0) {
                        this.f70o = false;
                    } else if (defpackage.h.f250d[this.an] == 2) {
                        this.f71p = false;
                    } else if (defpackage.h.f250d[this.an] == 3) {
                        this.f68m = false;
                    } else if (defpackage.h.f250d[this.an] == 4) {
                        this.f72q = false;
                    }
                    defpackage.h.f250d[this.an] = -1;
                    this.f75d[4] = new StringBuffer().append(c(83)).append(defpackage.h.z).append("/").append(defpackage.h.y).toString();
                }
                if (!this.f82r && this.ao < this.f81c.size()) {
                    for (int i3 = 0; i3 < defpackage.h.y; i3++) {
                        if (defpackage.h.f250d[i3] == -1) {
                            boolean z = true;
                            b bVar3 = (b) this.f81c.elementAt(this.ao);
                            if (bVar3.c == 1 && !this.f69n) {
                                this.f69n = true;
                            } else if (bVar3.c == 0 && !this.f70o) {
                                this.f70o = true;
                            } else if (bVar3.c == 2 && !this.f71p) {
                                this.f71p = true;
                            } else if (bVar3.c == 3 && !this.f68m) {
                                this.f68m = true;
                            } else if (bVar3.c != 4 || this.f72q) {
                                z = false;
                            } else {
                                this.f72q = true;
                            }
                            if (!z) {
                                a((String) null, new StringBuffer().append(c(307 + bVar3.c)).append(c(106)).toString(), this.f67c[0].getHeight() / 2, (a) this, 2000, true);
                                break;
                            }
                            defpackage.h.z++;
                            defpackage.h.f250d[i3] = bVar3.c;
                            this.f81c.removeElementAt(this.ao);
                            defpackage.h.m37b().removeElement(bVar3);
                            this.f75d[4] = new StringBuffer().append(c(83)).append(defpackage.h.z).append("/").append(defpackage.h.y).toString();
                            break;
                        }
                    }
                }
            } else if (defpackage.a.a.a(64)) {
                b(2, true, 3);
                this.am = 3;
            }
        }
        defpackage.a.a.d();
    }

    private void f(Graphics graphics) {
        int height = this.f67c[0].getHeight();
        int height2 = (U - this.f67c[0].getHeight()) - 1;
        graphics.setColor(4741542);
        graphics.fillRect(0, height, T, height2);
        graphics.setColor(1319526);
        graphics.drawRect(0, height, T, height2);
        if (defpackage.h.w > 0) {
            graphics.drawImage(this.f67c[0], 0, 0, 20);
            a(graphics, V, 0, this.f67c[0], 1, this.f67c[0].getWidth(), 0);
            if (this.f69n) {
                graphics.drawImage(this.f67c[1], -defpackage.e.f206b[2], -defpackage.e.f206b[3], 20);
            }
            if (this.f72q) {
                graphics.drawImage(this.f67c[8], -defpackage.e.f206b[16], -defpackage.e.f206b[17], 20);
            }
            if (this.f71p) {
                graphics.drawImage(this.f67c[3], -defpackage.e.f206b[6], -defpackage.e.f206b[7], 20);
            }
            if (this.f70o) {
                graphics.drawImage(this.f67c[2], -defpackage.e.f206b[4], -defpackage.e.f206b[5], 20);
            }
            if (this.am != 2) {
                for (int i = 0; i < this.f79b.size(); i++) {
                    b bVar = (b) this.f79b.elementAt(i);
                    int i2 = bVar.c;
                    if (bVar.c == 0) {
                        i2 = 10 * defpackage.c.c;
                    }
                    a(graphics, bVar.s, bVar.t, this.f73d[i2], bVar.f13b ? 1 : 0, this.f73d[i2].getWidth() >> 1, this.f73d[i2].getHeight());
                }
            }
            if (this.f68m) {
                graphics.drawImage(this.f67c[4], -defpackage.e.f206b[8], -defpackage.e.f206b[9], 20);
                graphics.setClip(-defpackage.e.f206b[10], -defpackage.e.f206b[11], 30, 90);
                graphics.drawImage(this.f67c[5 + ((defpackage.c.d % 6) >> 1)], -defpackage.e.f206b[10], -defpackage.e.f206b[11], 20);
                graphics.setClip(0, 0, T, defpackage.c.g);
            }
        }
        if (this.am == 3) {
            int i3 = ((height + (height2 >> 1)) - 20) - 20;
            for (int i4 = 0; i4 < 3; i4++) {
                defpackage.i.a(graphics, this.f75d[i4], V, i3 - (defpackage.i.c >> 1), 17, 1);
                if (i4 == this.ak) {
                    graphics.setColor(140, 154, 206);
                    graphics.drawRect(V - 65, i3 - 11, 129, 21);
                    graphics.drawRect(V - 63, i3 - 9, 125, 17);
                    graphics.setColor(214, 219, 247);
                    graphics.drawRect(V - 64, i3 - 10, 127, 19);
                }
                i3 += 20;
            }
            int i5 = (U - ((defpackage.i.c + defpackage.c.h) * 2)) - 10;
            defpackage.i.a(graphics, this.f75d[3], V, i5, 17, 1);
            defpackage.i.a(graphics, this.f75d[4], V, i5 + defpackage.i.c + defpackage.c.h, 17, 1);
            return;
        }
        if (this.am == 0 || this.am == 1) {
            int i6 = V;
            int i7 = ((height + ((height2 - 96) / 4)) + 48) - 1;
            a(graphics, i6, i7, 0);
            defpackage.i.a(graphics, "<", i6 - 50, i7 - 17, 17, 1);
            defpackage.i.a(graphics, ">", i6 + 50, i7 - 17, 17, 1);
            graphics.drawImage(this.f78e, i6, i7 - 11, 3);
            defpackage.i.a(graphics, this.f76b.f7a, i6, (i7 + 31) - (defpackage.i.c >> 1), 17, 1);
            defpackage.i.a(graphics, this.f75d[3], i6, (U - defpackage.i.c) - (defpackage.c.h >> 1), 17, 1);
            return;
        }
        if (this.am == 2) {
            int i8 = (T - 8) / (defpackage.h.y + 1);
            int i9 = 4 + i8;
            int height3 = (this.f67c[0].getHeight() - 16) - 12;
            int iA = defpackage.f.a(3158144, false, 16777215, 25);
            int iA2 = defpackage.f.a(iA, true, 0, 50);
            int iA3 = defpackage.f.a(iA, true, 16777215, 50);
            for (int i10 = 0; i10 < defpackage.h.y; i10++) {
                if (i10 == this.an && this.f82r) {
                    defpackage.f.a(graphics, i9 - 12, height3 - 12, 24, 24, 7373008, iA3, iA3, 1);
                } else {
                    defpackage.f.a(graphics, i9 - 12, height3 - 12, 24, 24, iA, iA2, iA3, 1);
                }
                if (defpackage.h.f250d[i10] != -1) {
                    graphics.drawImage(this.f80a[defpackage.h.f250d[i10]].a, i9, height3, 3);
                }
                i9 += i8;
            }
            int height4 = U - this.f67c[0].getHeight();
            int i11 = b / 7;
            int height5 = this.f67c[0].getHeight() + (height4 >> 2);
            defpackage.f.a(graphics, ab + 4, this.f67c[0].getHeight() + (height4 / 10), b - 8, height4 - (height4 / 5), 4741542, 3158144, 3158144, 1);
            for (int i12 = 0; i12 < 2; i12++) {
                int i13 = ab + i11;
                for (int i14 = 0; i14 < 6; i14++) {
                    int i15 = (i12 * 6) + i14;
                    if (i15 != this.ao || this.f82r) {
                        defpackage.f.a(graphics, i13 - 12, height5, 24, 24, iA, iA2, iA3, 1);
                    } else {
                        defpackage.f.a(graphics, i13 - 12, height5, 24, 24, 7373008, iA3, iA3, 1);
                    }
                    if (i15 < this.f81c.size()) {
                        graphics.drawImage(((b) this.f81c.elementAt(i15)).a, i13, height5 + 12, 3);
                    }
                    i13 += i11;
                }
                height5 += i11;
            }
            defpackage.c.b = 5;
            if (this.f82r && defpackage.h.f250d[this.an] != -1) {
                defpackage.c.b = 3;
            } else {
                if (this.f82r || this.ao >= this.f81c.size()) {
                    return;
                }
                defpackage.c.b = 3;
            }
        }
    }

    private void a(b bVar) {
        int i = bVar.s;
        int height = bVar.t;
        int width = this.f73d[bVar.c].getWidth() >> 1;
        int height2 = this.f73d[bVar.c].getHeight();
        if (bVar.s <= 4 + width) {
            i = 4 + width;
        } else if (bVar.s >= T - (4 + width)) {
            i = T - (4 + width);
        }
        if (bVar.t >= this.f67c[0].getHeight() - 16) {
            height = this.f67c[0].getHeight() - 16;
        } else if (bVar.t <= 16 + height2) {
            height = 16 + height2;
        }
        if (i == bVar.s && height == bVar.t && bVar.f12a) {
            return;
        }
        bVar.n = defpackage.a.m2a(-4, 6);
        bVar.o = defpackage.a.m2a(-2, 3);
        if (bVar.n == 0) {
            bVar.o = 2;
        }
        bVar.p = defpackage.a.m2a(20, 45);
        if (bVar.c == 0) {
            bVar.o = 0;
        }
        if (bVar.n > 0) {
            bVar.f13b = true;
        } else if (bVar.n < 0) {
            bVar.f13b = false;
        }
        bVar.s = i;
        bVar.t = height;
        bVar.f12a = true;
    }

    private void r() {
        a(-1, false, -1);
        a(true, 0);
        this.ad = 2;
    }

    private void s() {
        defpackage.a.a.d();
        defpackage.c.e();
        D();
        b(false, -1);
        a(-1, false, -1);
        c(-1, true, 2);
        this.ad = 5;
    }

    private void a(boolean z, int i) {
        aA = 0;
        this.f83f = null;
        this.f84e = null;
        f49b = z;
        if (z) {
            f = i;
        }
        System.gc();
    }

    private void h(int i) {
        System.gc();
        if (i == 0) {
            f202k = true;
        }
        if (i <= 1) {
            defpackage.h.a();
            b(i, 848 + i);
        } else if (i >= 2) {
            b(i, 848 + i);
        }
        f49b = false;
        setLoadProgress(100);
    }

    private void b(int i, int i2) {
        if (i != 1) {
            this.f83f = defpackage.a.m6a("/i/prolog_ending_", i);
        } else {
            f87f = new Image[6];
            for (int i3 = 0; i3 < 3; i3++) {
                f87f[i3] = defpackage.a.m6a("/i/town", i3);
            }
        }
        this.f84e = a(c(i2), T - (T / 10), 0);
        this.aq = i;
        this.aw = 0;
        this.ar = defpackage.i.c + defpackage.c.h;
        this.at = 0;
        if (i != 1) {
            this.av = this.f83f.getHeight();
        }
        this.at += (U - this.av) / this.ar;
        this.au = 0;
        this.as = U - this.ar;
    }

    private void t() {
        if (!defpackage.g.f234a) {
            if (f <= 1) {
                if (f == 0) {
                    defpackage.c.a(10, true);
                } else {
                    defpackage.c.a(6, true);
                }
            } else if (f >= 2) {
                defpackage.c.a(17, true);
            }
        }
        int i = this.av;
        this.aw += defpackage.c.f32k;
        if (this.aw > 150) {
            this.aw -= 150;
            this.as -= 2;
            if (this.av < 0) {
                i += this.av;
            }
        }
        if (this.as < i) {
            this.as = (this.av + this.ar) - (this.av - this.as);
            this.au++;
        }
        if (this.au < this.f84e.length && defpackage.a.a.c(defpackage.c.l)) {
            this.as -= 10;
        }
        if (this.au >= this.f84e.length || defpackage.a.a.c(defpackage.c.n)) {
            defpackage.c.e();
            if (this.aq != 1) {
                if (this.aq == 3) {
                    m();
                    return;
                } else {
                    a(true, this.aq + 1);
                    return;
                }
            }
            a(false, az);
            az = 0;
            this.ae = aA;
            this.ad = 256;
            defpackage.c.b = 7;
            k(az);
            if (this.aB != -1) {
                this.aB -= 90;
            }
        }
    }

    private void g(Graphics graphics) {
        graphics.setColor(1056864);
        graphics.fillRect(0, 0, T, U);
        defpackage.c.b = 7;
        int i = this.as;
        int i2 = U - this.ar;
        if (this.aq == 1) {
            for (int i3 = 0; i3 < 3; i3++) {
                graphics.drawImage(f87f[i3], V, 40 * i3, 17);
            }
        } else {
            graphics.drawImage(this.f83f, V, 0, 17);
        }
        graphics.setColor(1056864);
        graphics.fillRect(0, this.av, T, U - this.av);
        graphics.setClip(0, this.av, T, U - this.av);
        if (this.f84e != null) {
            for (int i4 = this.au; i4 < this.au + this.at && i4 < this.f84e.length && i < i2; i4++) {
                defpackage.i.a(graphics, this.f84e[i4], V, i + 3, 17, 0);
                i += this.ar;
            }
        }
    }

    private void i(int i) {
        D();
        b(false, -1);
        c(-1, true, i);
        this.ad = 3;
        aA = i;
    }

    private void c(int i, boolean z, int i2) {
        defpackage.c.e();
        if (i == -1) {
            f89g = null;
            f87f = null;
            f88g = null;
            this.f91b = (int[][][]) null;
            this.f90f = null;
            this.f178E = null;
        } else {
            f87f = null;
            this.f90f = null;
        }
        f49b = z;
        if (z) {
            f = i2;
        }
        System.gc();
    }

    private void j(int i) {
        defpackage.c.e();
        if (f89g == null) {
            defpackage.h.a();
            char[] cArr = {'\n', '0', '\r'};
            f89g = new Image[2];
            defpackage.a.a("/i/quest_mark_", f89g);
            try {
                f88g = Image.createImage("/i/vil_p.png");
            } catch (Exception unused) {
            }
            ax = 0;
            ay = U;
            int[][][][] iArr = (int[][][][]) null;
            try {
                InputStream inputStreamA = defpackage.a.a("/village_postion.dat");
                inputStreamA.skip(7L);
                int iA = defpackage.a.a(inputStreamA);
                int iA2 = defpackage.a.a(inputStreamA);
                int iA3 = defpackage.a.a(inputStreamA);
                int iA4 = defpackage.a.a(inputStreamA);
                iArr = new int[iA][][][];
                for (int i2 = 0; i2 < iArr.length; i2++) {
                    iArr[i2] = new int[iA2][][];
                    for (int i3 = 0; i3 < iArr[i2].length; i3++) {
                        iArr[i2][i3] = new int[iA3][];
                        for (int i4 = 0; i4 < iArr[i2][i3].length; i4++) {
                            iArr[i2][i3][i4] = new int[iA4];
                            for (int i5 = 0; i5 < iArr[i2][i3][i4].length; i5++) {
                                iArr[i2][i3][i4][i5] = defpackage.a.a(inputStreamA);
                            }
                        }
                    }
                }
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
            } catch (Exception unused2) {
            }
            this.f91b = iArr[f46a];
        }
        this.ad = 3;
        aA = i;
        this.ae = i;
        b();
        f87f = null;
        f87f = new Image[6];
        for (int i6 = 0; i6 < 6; i6++) {
            f87f[i6] = defpackage.a.m6a("/i/town", (i * 6) + i6);
        }
        if (i == 0) {
            this.f190g = new int[5];
            for (int i7 = 0; i7 < 5; i7++) {
                this.f190g[i7] = defpackage.a.m2a(0, 3);
            }
            if (!f50c) {
                a("fishsave", 2, m16a());
            }
            f193j[2] = m14a(2, defpackage.h.m33e(), defpackage.h.m31c(), this.ad, aA, defpackage.h.r);
            this.f90f = new String[]{c(158), c(159), c(160), c(161), c(162)};
        } else {
            this.f90f = new String[]{c(163), c(164), c(165), c(166), c(167)};
        }
        f49b = false;
        System.gc();
    }

    private void u() {
        if (aA == 0) {
            defpackage.c.b = 2;
            if (!defpackage.g.f234a) {
                defpackage.c.a(6, true);
            }
        } else if (aA == 1) {
            defpackage.c.b = 8;
            if (!defpackage.g.f234a) {
                defpackage.c.a(2, true);
            }
        }
        if (defpackage.a.a.a(2) || defpackage.a.a.a(8)) {
            if (aA == 0) {
                az++;
            } else if (aA == 1) {
                az += 4;
            }
            az %= 5;
        } else if (defpackage.a.a.a(1) || defpackage.a.a.a(4)) {
            if (aA == 0) {
                az += 4;
            } else if (aA == 1) {
                az++;
            }
            az %= 5;
        } else if (defpackage.a.a.a(16)) {
            int i = 0;
            if (aA == 0) {
                i = 256 << az;
            } else if (aA == 1) {
                i = 1024 | (1 << az);
            }
            switch (i & 65280) {
                case 256:
                case 512:
                case 2048:
                case 4096:
                    c(-1, true, az);
                    this.ad = i;
                    defpackage.c.b = 3;
                    break;
                case 1024:
                    if (aA == 0) {
                        c(0, true, 1);
                        az = 0;
                    } else if (aA == 1) {
                        defpackage.c.b = 3;
                        boolean z = this.f51a[az + 5] == 1 || this.f51a[az + 5] == 2;
                        if (!z) {
                            switch (1 << az) {
                                case 2:
                                    if (defpackage.h.f238b[13] == 3) {
                                        z = true;
                                    }
                                    break;
                                case 4:
                                    if (defpackage.h.f238b[15] == 3) {
                                        z = true;
                                    }
                                    break;
                                case 16:
                                    if (defpackage.h.f238b[20] == 3) {
                                        z = true;
                                    }
                                    break;
                                default:
                                    z = true;
                                    break;
                            }
                        }
                        if (!z) {
                            a((String) null, new StringBuffer().append(c(163 + az)).append("\\").append(c(93)).toString(), W, (a) this, 2000, true);
                        } else {
                            c(-1, true, az);
                            this.ad = 1024 + (1 << az);
                        }
                    }
                    break;
            }
        } else if (defpackage.a.a.c(defpackage.c.m)) {
            m12a(3);
        } else if (defpackage.a.a.c(defpackage.c.n) && aA == 1) {
            c(1, true, 0);
            az = 2;
            System.gc();
        }
        if (defpackage.a.a.a(128)) {
            m12a(0);
        }
        defpackage.a.a.d();
    }

    private void h(Graphics graphics) {
        graphics.setColor(16, 32, 99);
        graphics.fillRect(0, 0, T, U);
        int villageTop = Math.max(0, (U - 228) >> 1);
        int villageBottom = villageTop + 228;
        if (villageTop > 0) {
            graphics.setColor(79, 168, 232);
            graphics.fillRect(0, 0, T, villageTop);
        }
        if (f87f != null) {
            for (int i = 0; i < f87f.length; i++) {
                graphics.drawImage(f87f[i], 0, villageTop + (i * 40), 20);
            }
        }
        if (aA == 1) {
            graphics.drawImage(f88g, ax + this.f91b[aA][az][2], (ay - U + villageBottom) + this.f91b[aA][az][3] + f88g.getHeight(), 33);
        }
        for (int i2 = 0; i2 < 5; i2++) {
            if (this.f51a[i2 + (aA * 5)] >= 1) {
                graphics.drawImage(f89g[this.f51a[i2 + (aA * 5)] - 1], this.f91b[aA][i2][0], (villageBottom + this.f91b[aA][i2][1]) - (((defpackage.c.d % 4) >> 1) << 1), 33);
            }
        }
        int iA = defpackage.a.m7a(this.f90f[az], 0);
        int i3 = this.f91b[aA][az][2] - ((iA >> 1) + 5);
        int i4 = i3;
        if (i3 < 0) {
            i4 = 0;
        }
        if (defpackage.a.f4a == this) {
            if (i4 + iA + 10 >= T) {
                i4 = T - (iA + 10);
            } else if (i4 < 0) {
                i4 = 0;
            }
            a(graphics, i4, (villageBottom + this.f91b[aA][az][3]) - 10, iA + 10, 20);
            defpackage.i.a(graphics, this.f90f[az], i4 + (iA >> 1) + 5, ((villageBottom + this.f91b[aA][az][3]) - (defpackage.i.c >> 1)) - 1, 17, 0);
        }
        b(graphics, U - 10);
        a(graphics, true);
    }

    private void a(Graphics graphics, boolean z) {
        int i = U;
        if (z) {
            int i2 = i - 10;
            b(graphics, i2);
            defpackage.f.a(graphics, 20, i2 + 3, (defpackage.h.m32d() * 298) / 100, 4, 2224963, 7536521, 47646, 1);
        }
    }

    private void b(boolean z, int i) {
        defpackage.c.e();
        this.aB = -1;
        this.f94a = null;
        this.C = null;
        this.B = null;
        this.f93h = null;
        this.f92t = false;
        defpackage.h.f235a = false;
        defpackage.h.f236b = false;
        w();
        z();
        f49b = z;
        if (z) {
            f = i;
        }
        System.gc();
    }

    private void k(int i) {
        this.aB = -1;
        this.f92t = true;
        int i2 = 0;
        try {
            if (aA == 0) {
                i2 = 256;
                this.ad = 256 << az;
                this.f93h = Image.createImage(new StringBuffer().append("/i/bg_").append(i).append(".png").toString());
            } else if (aA == 1) {
                i2 = 1;
                this.ad = 1024 + (1 << az);
                this.f93h = Image.createImage(new StringBuffer().append("/i/center_bg_").append(i).append(".png").toString());
            }
        } catch (Exception unused) {
        }
        this.o = this.f93h.getHeight() + ((U - this.f93h.getHeight()) / 20);
        this.m = T - (T / 10);
        this.n = (U - this.f93h.getHeight()) - ((U - this.f93h.getHeight()) / 10);
        this.G = i2 << az;
        switch (this.G) {
            case 1:
            case 2:
            case 4:
            case 8:
            case 16:
                C();
                defpackage.c.f15a = 5;
                break;
            case 256:
                C();
                this.aB = 1;
                defpackage.c.f15a = 0;
                break;
            case 512:
                C();
                this.aB = 2;
                defpackage.c.f15a = 1;
                break;
            case 2048:
                v();
                this.aB = 3;
                defpackage.c.f15a = 3;
                break;
            case 4096:
                this.f92t = false;
                y();
                defpackage.c.f15a = 4;
                break;
        }
        defpackage.c.f16a = true;
        if (this.aq == 1) {
            this.aq = -1;
            c();
        } else if (this.G == 4096 && defpackage.h.n != 99) {
            int i3 = (defpackage.i.c + defpackage.c.h) * 4;
            int i4 = U - i3;
            defpackage.h.n = 99;
            a(828, (String) null, c(828), (Image) null, i4, T, i3);
            defpackage.c.b = 7;
        } else if (this.B != null) {
            if (this.G != 2048 || defpackage.h.o == 99) {
                a((a) this.B);
            } else {
                this.o = this.f93h.getHeight() + ((U - this.f93h.getHeight()) / 20);
                this.m = T - (T / 10);
                this.n = (U - this.f93h.getHeight()) - ((U - this.f93h.getHeight()) / 10);
                this.aB -= 90;
                int i5 = defpackage.h.o;
                defpackage.h.o = i5 + 1;
                a(811 + i5);
                defpackage.c.b = 7;
                this.f100f = true;
                this.k = this.p;
            }
        }
        defpackage.c.a(defpackage.c.f15a, true);
        f49b = false;
        System.gc();
    }

    private void a(Graphics graphics, int i) {
        if (this.f92t) {
            graphics.setColor(i);
            graphics.fillRect(0, this.f93h.getHeight(), T, U - this.f93h.getHeight());
            defpackage.f.a(graphics, V - (this.m >> 1), this.o, this.m, this.n, 4741542, 16777215, 0, 1);
            f86a = null;
        }
        graphics.drawImage(this.f93h, V, 0, 17);
        if (f86a == null) {
            f86a = m18a(this.aB);
        }
        if (this.aB >= 0) {
            graphics.drawImage(f86a, V >> 1, this.f93h.getHeight(), 33);
        }
    }

    private void i(Graphics graphics) {
        a(graphics, 1056864);
    }

    private void v() {
        String[] strArr = {c(128), c(129), c(130), c(131), c(132), c(127), c(125), c(133)};
        String[] strArr2 = {c(140), c(141), c(142), c(143), c(144)};
        this.aC = 0;
        this.f97c = f101d;
        this.f95g = strArr;
        this.f96h = strArr2;
        this.f99c = new int[3];
        if (defpackage.h.m33e() < this.f97c[this.aC][0]) {
            this.f99c[0] = 16711680;
        }
        if (defpackage.h.m31c() < this.f97c[this.aC][1]) {
            this.f99c[1] = 16711680;
        }
        if (defpackage.h.m30b() < this.f97c[this.aC][2]) {
            this.f99c[2] = 16711680;
        }
        f98b = new int[]{defpackage.h.m33e(), defpackage.h.m31c(), defpackage.h.m30b()};
        if (f88g == null) {
            try {
                f88g = Image.createImage("/i/vil_p.png");
            } catch (Exception unused) {
            }
        }
        ax = 0;
        ay = U;
        int[][][][] iArr = (int[][][][]) null;
        try {
            InputStream inputStreamA = defpackage.a.a("/village_postion.dat");
            inputStreamA.skip(7L);
            int iA = defpackage.a.a(inputStreamA);
            int iA2 = defpackage.a.a(inputStreamA);
            int iA3 = defpackage.a.a(inputStreamA);
            int iA4 = defpackage.a.a(inputStreamA);
            iArr = new int[iA][][][];
            for (int i = 0; i < iArr.length; i++) {
                iArr[i] = new int[iA2][][];
                for (int i2 = 0; i2 < iArr[i].length; i2++) {
                    iArr[i][i2] = new int[iA3][];
                    for (int i3 = 0; i3 < iArr[i][i2].length; i3++) {
                        iArr[i][i2][i3] = new int[iA4];
                        for (int i4 = 0; i4 < iArr[i][i2][i3].length; i4++) {
                            iArr[i][i2][i3][i4] = defpackage.a.a(inputStreamA);
                        }
                    }
                }
            }
            if (inputStreamA != null) {
                inputStreamA.close();
            }
        } catch (Exception unused2) {
        }
        this.f91b = iArr[f46a];
        C();
    }

    private void w() {
        this.f97c = (int[][]) null;
        this.f99c = null;
        f98b = null;
        this.f95g = null;
        this.f96h = null;
        f88g = null;
        this.f91b = (int[][][]) null;
    }

    private void x() {
        if (defpackage.h.o != 99 && defpackage.h.o <= this.k) {
            Image imageM18a = null;
            int i = defpackage.h.o;
            defpackage.h.o = i + 1;
            String strA = formatNpcText(811 + i);
            this.l = this.p;
            if (this.l != -1) {
                imageM18a = m18a(this.l);
            }
            f fVarA = a(811 + defpackage.h.o, (String) null, strA, imageM18a, this.o, this.m, this.n);
            if (this.l != -1) {
                if (this.l == 0) {
                    fVarA.g = (V + (V >> 1)) - (T / 20);
                } else {
                    fVarA.g = (V - (V >> 1)) - (T / 20);
                }
                fVarA.h -= (U - this.f93h.getHeight()) / 20;
                return;
            }
            return;
        }
        if (defpackage.h.o != 99 && defpackage.h.o > this.k) {
            defpackage.c.e();
            this.aB += 90;
            this.f100f = false;
            defpackage.h.o = 99;
            defpackage.c.b = 3;
            a((a) this.B);
            return;
        }
        if (this.aB == -1) {
            if (defpackage.a.a.a(1)) {
                if (this.aC >= this.f96h.length - 1) {
                    this.aC = 0;
                } else {
                    this.aC++;
                }
            } else if (defpackage.a.a.a(2)) {
                if (this.aC <= 0) {
                    this.aC = this.f96h.length - 1;
                } else {
                    this.aC--;
                }
            }
            if (defpackage.h.m33e() < this.f97c[this.aC][0]) {
                this.f99c[0] = 16711680;
            } else {
                this.f99c[0] = 0;
            }
            if (defpackage.h.m31c() < this.f97c[this.aC][1]) {
                this.f99c[1] = 16711680;
            } else {
                this.f99c[1] = 0;
            }
            if (defpackage.h.m30b() < this.f97c[this.aC][2]) {
                this.f99c[2] = 16711680;
            } else {
                this.f99c[2] = 0;
            }
            if (!defpackage.a.a.a(16)) {
                if (defpackage.a.a.a(64)) {
                    this.aB = 3;
                    a((a) this.B);
                    return;
                }
                return;
            }
            if (this.f99c[0] != 0 || this.f99c[1] != 0 || this.f99c[2] != 0) {
                a((String) null, c(830), W, (a) this, 2000, true);
                return;
            }
            defpackage.h.c(this.f97c[this.aC][2] * (-1));
            b(true, this.aC);
            this.ad = 4;
        }
    }

    private void j(Graphics graphics) {
        a(graphics, 1056864);
        if (U <= 220) {
            graphics.setColor(66, 85, 173);
            graphics.fillRect(0, this.f93h.getHeight(), T, U - this.f93h.getHeight());
        }
        if (this.aB == -1) {
            graphics.drawImage(f88g, f102a[this.aC] + 45, f102a[this.aC + 5], 33);
            int i = 14;
            int i2 = 3;
            if (U <= 220) {
                i = 13;
                i2 = 2;
            }
            int i3 = V - 85;
            int height = (this.f93h.getHeight() + ((U - this.f93h.getHeight()) / 2)) - ((((i + i2) * 6) - i2) / 2);
            graphics.setColor(16, 32, 99);
            defpackage.f.a(graphics, i3, height, 170, i);
            defpackage.i.a(graphics, this.f96h[this.aC], V, height + 2, 17, 1);
            int i4 = 0 + i + i2;
            defpackage.f.a(graphics, i3, height + i4, 170, i);
            defpackage.i.a(graphics, this.f95g[this.aC], V, height + i4 + 2, 17, 1);
            int i5 = i4 + i + i2;
            for (int i6 = 0; i6 < 4; i6++) {
                int i7 = height + i5;
                graphics.setColor(16, 32, 99);
                defpackage.f.a(graphics, i3 + 76 + 6 + 47, i7, 41, i);
                if (i6 == 0) {
                    defpackage.f.a(graphics, i3 + 76 + 3, i7, 47, i);
                    graphics.setColor(16777215);
                    defpackage.i.a(graphics, defpackage.c.f29d[10], i3 + 79 + 23 + 1, i7 + 2, 17, 1);
                    defpackage.i.a(graphics, defpackage.c.f29d[11], i3 + 79 + 47 + 3 + 20 + 1, i7 + 2, 17, 1);
                } else {
                    if (f98b[i6 - 1] < this.f97c[this.aC][i6 - 1]) {
                        graphics.setColor(16711680);
                    }
                    defpackage.f.a(graphics, i3 + 76 + 3, i7, 47, i);
                    graphics.setColor(16, 32, 99);
                    defpackage.f.a(graphics, i3, i7, 76, i);
                    defpackage.i.a(graphics, this.f95g[(5 + i6) - 1], i3 + 38, i7 + 2, 17, 1);
                    defpackage.i.a(graphics, Integer.toString(f98b[i6 - 1]), i3 + 82 + 39, i7 + 2, 24, 1);
                    defpackage.i.a(graphics, Integer.toString(this.f97c[this.aC][i6 - 1]), i3 + 82 + 36 + 47, i7 + 2, 24, 1);
                }
                i5 += i + i2;
            }
        }
    }

    private void y() {
        this.aI = 25;
        this.aJ = this.aI * 3;
        this.f161j = new int[10][];
        f104i = this.f93h;
        try {
            f105j = Image.createImage("/i/bait_bar.png");
        } catch (Exception unused) {
        }
        this.f106h = new Image[3];
        defpackage.a.a("/i/bait_worm_", this.f106h);
        f108i = new Image[4];
        defpackage.a.a("/i/bait_p", f108i);
        this.aH = 0;
        this.aF = 0;
        this.f109v = false;
        this.aG = -1;
        this.aK = U - 17;
        this.aP = 0;
        if (f46a == 1) {
            this.f113u = 104;
            this.f114v = 26;
            this.f115w = 120;
            this.f118z = 52;
            this.f119A = 6;
            this.f120B = 33;
            this.f121C = 12;
            this.D = 15;
            this.E = 20;
        } else if (f46a == 3) {
            this.f113u = 166;
            this.f114v = 56;
            this.f115w = 166;
            this.f118z = 72;
            this.f119A = 8;
            this.f120B = 42;
            this.f121C = 16;
            this.D = 18;
            this.E = 28;
        } else if (f46a == 4) {
            this.f113u = 103;
            this.f114v = 34;
            this.f115w = 254;
            this.f118z = 111;
            this.f119A = 10;
            this.f120B = 69;
            this.f121C = 18;
            this.D = 30;
            this.E = 32;
        }
        this.aL = V;
        this.aM = U - this.f113u;
        this.f116x = 0;
        this.f117y = U - this.f113u;
    }

    private void z() {
        this.f161j = (int[][]) null;
        f104i = null;
        f105j = null;
        this.f106h = null;
        f108i = null;
        f107g = false;
        this.f112e = (int[][]) null;
    }

    private void c(int i, int i2) {
        if (i2 == 16 && f107g) {
            defpackage.a.a.d();
            int i3 = this.f112e[1][0] + 7;
            int i4 = -1;
            if (i3 <= aD && i3 + 15 >= aD && !this.f109v && this.aG >= 0) {
                this.f109v = true;
                i4 = 0;
                this.aF++;
                this.aG = this.aJ - (1000 / defpackage.c.f32k);
                this.f103u = true;
                if (this.aF < 3) {
                    defpackage.c.m10a(4);
                } else {
                    defpackage.c.m10a(6);
                }
                defpackage.a.a.c();
                defpackage.a.a.serviceRepaints();
            } else if ((i3 > aD || i3 + 15 < aD) && !this.f109v && this.aG >= 0) {
                this.f103u = false;
                if (this.aH < 2) {
                    i4 = 1;
                    this.f109v = true;
                    this.aH++;
                    this.aG = this.aJ - (1000 / defpackage.c.f32k);
                    defpackage.c.m10a(5);
                }
            }
            if (i4 != -1) {
                for (int i5 = 0; i5 < this.f161j.length; i5++) {
                    if (this.f161j[i5] == null) {
                        this.f161j[i5] = new int[2];
                        this.f161j[i5][0] = i4;
                        this.f161j[i5][1] = 0;
                        return;
                    }
                }
            }
        }
    }

    private void A() {
        int i = 0;
        int iA = defpackage.a.m2a(0, 100) + 1;
        for (int i2 = 0; i2 < f122a[this.F].length; i2++) {
            if (iA <= f122a[this.F][i2]) {
                i = i2;
                break;
            }
        }
        this.f111c = defpackage.b.a(3, 5, i, true);
        if (i < 3) {
            this.aN = defpackage.a.m2a(0, 3) + 1;
        } else {
            this.aN = 1;
        }
        this.aO = this.f111c.c;
        this.f112e = new int[4][4];
        this.f112e[0][0] = V - 50;
        this.f112e[0][1] = V + 49;
        this.f112e[0][2] = 0;
        this.f112e[0][3] = 0;
        this.f112e[1][0] = V - (f105j.getWidth() >> 1);
        this.f112e[1][1] = V + (f105j.getWidth() >> 1);
        this.f112e[1][2] = 0;
        this.f112e[1][3] = 0;
        this.f112e[2][0] = 128;
        this.f112e[2][1] = this.f112e[2][0] + 21;
        this.f112e[2][2] = 0;
        this.f112e[2][3] = 0;
    }

    private void B() {
        if (f107g) {
            if (!this.f109v) {
                if (this.aO > 0) {
                    if (this.f112e[0][3] == 0) {
                        if (this.f112e[0][2] == 0) {
                            int[] iArr = this.f112e[0];
                            iArr[0] = iArr[0] - 2;
                            int[] iArr2 = this.f112e[0];
                            iArr2[1] = iArr2[1] + 2;
                            if (this.f112e[0][0] <= V - 70) {
                                this.f112e[0][2] = 1;
                            }
                        } else {
                            int[] iArr3 = this.f112e[0];
                            iArr3[0] = iArr3[0] + 2;
                            int[] iArr4 = this.f112e[0];
                            iArr4[1] = iArr4[1] - 2;
                            if (this.f112e[0][0] >= V - 50) {
                                this.f112e[0][2] = 0;
                            }
                        }
                        this.f112e[0][3] = 1;
                    } else {
                        this.f112e[0][3] = 0;
                    }
                }
                if (this.f112e[1][2] == 1) {
                    int[] iArr5 = this.f112e[1];
                    iArr5[0] = iArr5[0] - 3;
                    if (this.f112e[1][0] <= this.f112e[0][0] + 2) {
                        this.f112e[1][0] = this.f112e[0][0] + 2;
                        this.f112e[1][2] = 0;
                    }
                } else {
                    int[] iArr6 = this.f112e[1];
                    iArr6[0] = iArr6[0] + 3;
                    if (this.f112e[1][0] >= this.f112e[0][1] - ((f105j.getWidth() - 13) + 2)) {
                        this.f112e[1][0] = this.f112e[0][1] - ((f105j.getWidth() - 13) + 2);
                        this.f112e[1][2] = 1;
                    }
                }
                this.f112e[1][1] = this.f112e[1][0] + f105j.getWidth();
                this.f103u = false;
                if (this.f112e[2][2] == 0) {
                    aD += this.f112e[2][0];
                    if (aD >= this.f112e[0][1] - 11) {
                        this.f112e[2][2] = 1;
                        aD = this.f112e[0][1] - 11;
                    }
                } else {
                    aD -= this.f112e[2][0];
                    if (aD - 11 <= this.f112e[0][0]) {
                        this.f112e[2][2] = 0;
                        aD = this.f112e[0][0] + 11;
                    }
                }
                if (this.aO == 2) {
                    this.aP += defpackage.c.f32k;
                    if (this.aP >= 5000) {
                        this.f112e[2][0] = 6 + a(5);
                    }
                }
            }
            int i = this.aG;
            this.aG = i + 1;
            if (i < this.aJ || this.aG == -1) {
                return;
            }
            if (this.f109v && this.aF < 3 && this.aH < 2) {
                this.f109v = false;
                this.aG = ((1000 / defpackage.c.f32k) / 2) * (-1);
                this.f112e[2][0] = 6;
                return;
            }
            this.aG = -1;
            f107g = false;
            if (this.aF >= 3) {
                this.f111c.m = this.aN;
                this.f110w = defpackage.h.c(this.f111c);
                if (this.f110w) {
                    a((String) null, new StringBuffer().append(c(290 + this.aO)).append(':').append(this.aN).toString(), W, (a) this, 2000, true);
                } else {
                    a((String) null, c(85), W, (a) this, 2000, true);
                }
            } else {
                a((String) null, c(100), W, (a) this, 2000, true);
            }
            System.gc();
            return;
        }
        if (m17a()) {
            return;
        }
        defpackage.c.b = 8;
        if (defpackage.a.a.a(8) || defpackage.a.a.b(8)) {
            if (this.aL + 13 < T) {
                this.aL += 6;
                return;
            }
            return;
        }
        if (defpackage.a.a.a(4) || defpackage.a.a.b(4)) {
            if (this.aM < this.f117y + this.f119A) {
                this.f116x = this.f118z;
            } else if (this.aM >= this.f117y + this.f119A && this.aM < this.f117y + this.f121C) {
                this.f116x = this.f120B;
            } else if (this.aM >= this.f117y + this.f121C && this.aM < this.f117y + this.E) {
                this.f116x = this.D;
            } else if (this.aM >= this.f117y + this.E) {
                this.f116x = 0;
            }
            if (this.aL - 13 > this.f116x) {
                this.aL -= 6;
            }
            this.f116x = 0;
            return;
        }
        if (defpackage.a.a.a(2) || defpackage.a.a.b(2)) {
            if (this.aM < U - 14) {
                this.aM += 6;
                return;
            }
            return;
        }
        if (defpackage.a.a.a(1) || defpackage.a.a.b(1)) {
            this.f117y = U - this.f113u;
            if (this.aM < this.f117y + this.f119A && this.aL - 13 < this.f118z && this.aL - 13 > this.f120B) {
                this.f117y += this.f119A;
            } else if (this.aM >= this.f117y + this.f119A && this.aM < this.f117y + this.f121C && this.aL - 13 <= this.f120B && this.aL - 13 > this.D) {
                this.f117y += this.f121C;
            } else if (this.aM >= this.f117y + this.f121C && this.aM < this.f117y + this.E && this.aL - 13 <= this.D && this.aL - 13 >= -10) {
                this.f117y += this.E;
            }
            if (this.aM > this.f117y) {
                this.aM -= 6;
            }
            this.f117y = U - this.f113u;
            return;
        }
        if (!defpackage.a.a.a(16)) {
            if (defpackage.a.a.a(128)) {
                m12a(0);
                return;
            }
            if (defpackage.a.a.a(64)) {
                i(0);
                return;
            } else {
                if (defpackage.a.a.c(defpackage.c.m)) {
                    defpackage.c.e();
                    m12a(3);
                    return;
                }
                return;
            }
        }
        defpackage.c.b = 1;
        boolean z = true;
        this.F = 0;
        this.aI = 25;
        if (this.aL >= this.f115w && this.aM < U - this.f114v) {
            this.aI = 20;
            this.F = 1;
            z = defpackage.h.m33e() >= 100;
        } else if (this.aL >= 0 && this.aM >= U - this.f114v) {
            this.aI = 15;
            this.F = 2;
            z = defpackage.h.m33e() >= 200;
        }
        this.aJ = this.aI * 3;
        if (!z) {
            a((String) null, c(94), W, (a) this, 2000, true);
            return;
        }
        A();
        this.f109v = false;
        this.aH = 0;
        this.aF = 0;
        this.aG = 0;
        this.f112e[2][0] = 6;
        this.f112e[1][2] = a(2);
        this.f112e[2][2] = this.f112e[1][2] == 0 ? 1 : 0;
        f107g = true;
        aD = V + (a(15) * this.f112e[2][2]);
        aE = this.aK;
    }

    private void k(Graphics graphics) {
        graphics.drawImage(f104i, V, U, 33);
        if (!f107g) {
            int i = (defpackage.c.d % 4) / 2;
            byte[] bArr = {11, 41, 14, 41};
            graphics.drawImage(f108i[2 + i], this.aL - bArr[i << 1], this.aM - bArr[(i << 1) + 1], 20);
            a(graphics, false);
            return;
        }
        graphics.drawImage(f108i[(defpackage.c.d % 4) / 2], this.aL - new byte[]{17, 12}[(defpackage.c.d % 4) / 2], this.aM - 35, 20);
        graphics.setColor(220, 170, 99);
        graphics.fillRoundRect(this.f112e[0][0], this.aK - 17, this.f112e[0][1] - this.f112e[0][0], 17, 5, 5);
        graphics.setColor(33, 158, 132);
        graphics.drawRoundRect(this.f112e[0][0] + 1, this.aK - 16, (this.f112e[0][1] - this.f112e[0][0]) - 3, 14, 5, 5);
        graphics.setColor(8, 85, 66);
        graphics.drawRoundRect(this.f112e[0][0], this.aK - 17, (this.f112e[0][1] - this.f112e[0][0]) - 1, 16, 5, 5);
        int i2 = defpackage.c.c;
        if (this.f103u) {
            i2 = 2;
        }
        a(graphics, aD, (aE - this.f106h[i2].getHeight()) - 2, this.f106h[i2], this.f112e[2][2], 11, 0);
        graphics.drawImage(f105j, this.f112e[1][0], (this.aK - 17) - 20, 20);
        for (int i3 = 0; i3 < this.f161j.length; i3++) {
            if (this.f161j[i3] != null) {
                b(graphics, this.f161j[i3][0], this.f112e[1][0] + 20, this.aK - this.f161j[i3][1]);
                int[] iArr = this.f161j[i3];
                iArr[1] = iArr[1] + 10;
                if (this.f161j[i3][1] >= 50) {
                    this.f161j[i3] = null;
                }
            }
        }
    }

    private void C() {
        String[] strArr;
        if (this.G == 256) {
            strArr = new String[]{c(22), c(28), c(25), c(26), c(27)};
        } else if (this.G == 2048) {
            strArr = new String[]{c(22), c(23), c(27)};
        } else {
            strArr = new String[]{c(22), c(24), c(27)};
            if (this.G != 512) {
                this.ct = 0;
                if (this.G == 4) {
                    this.ct = 1;
                } else if (this.G == 16) {
                    this.ct = 2;
                }
                try {
                    InputStream inputStreamA = defpackage.a.a("/shop_sell_data.dat");
                    inputStreamA.skip(7L);
                    int iA = defpackage.a.a(inputStreamA);
                    int iA2 = defpackage.a.a(inputStreamA);
                    int iA3 = defpackage.a.a(inputStreamA);
                    int iA4 = defpackage.a.a(inputStreamA);
                    this.f123c = new int[iA2][iA3][iA4];
                    int[] iArr = new int[iA];
                    for (int i = 0; i < iA2; i++) {
                        for (int i2 = 0; i2 < iA3; i2++) {
                            for (int i3 = 0; i3 < iA4; i3++) {
                                for (int i4 = 0; i4 < iArr.length; i4++) {
                                    iArr[i4] = defpackage.a.a(inputStreamA);
                                }
                                this.f123c[i][i2][i3] = iArr[this.ct];
                            }
                        }
                    }
                    if (inputStreamA != null) {
                        inputStreamA.close();
                    }
                } catch (Exception unused) {
                }
                System.gc();
            }
        }
        this.f94a = new f(1, 0);
        this.f94a.a(strArr, 0, 0, 80, -1, 0, 0);
        this.f94a.b(this);
        int i5 = V + (V >> 2);
        int height = (this.f93h.getHeight() >> 1) - (this.f94a.o >> 1);
        if (this.am == -1) {
            this.f94a.q = 2;
            this.am = 0;
        }
        this.o = this.f93h.getHeight() + ((U - this.f93h.getHeight()) / 20);
        this.m = T - (T / 10);
        this.n = (U - this.f93h.getHeight()) - ((U - this.f93h.getHeight()) / 10);
        this.C = new f(3, 0);
        this.C.a(" ", " ", this.m, this.n);
        this.C.a(V, this.o, 17);
        this.B = new f(0, 15);
        this.B.a(this.f94a, i5, height, 1);
        this.B.a(this.C, V, this.o, 17);
        this.B.b(this);
        this.f94a.a(0, true);
        this.f94a.a(1, true);
        this.B.a(1, false);
        System.gc();
    }

    private void l(int i) {
        f202k = true;
        try {
            if (f199Q == 0) {
                setLoadProgress(0);
                this.N = 0;
                L = 0;
                M = 0;
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                defpackage.h.a = (int) (jCurrentTimeMillis / 86400);
                long j = jCurrentTimeMillis - ((long) ((defpackage.h.a * 3600) * 24));
                defpackage.h.b = (int) (j / 3600);
                defpackage.h.c = (int) ((j - ((long) (defpackage.h.b * 3600))) / 60);
                this.bf = 0;
                if ((65536 << i) != 1048576 && defpackage.h.c >= 40) {
                    L = 140;
                    M = L - 40;
                    this.bf = 1;
                }
                f152b = f164e[f46a];
                this.f161j = new int[10][];
                defpackage.h.a(i);
                setLoadProgress(15);
                if (defpackage.h.m != 99) {
                    defpackage.h.m = 0;
                }
                f199Q = 1;
                S = 10;
                return;
            }
            if (f199Q == 1) {
                f124j = new Image[2];
                String string = new StringBuffer().append("/i/fishing_spot_bg_").append(i).append("_").toString();
                short[] sArr = {1729, 1682, 1833, 3710, 1970, 2194, 1236, 2648, 1873, 4906};
                for (int i2 = 0; i2 < f124j.length; i2++) {
                    if (i2 == 0) {
                        b("/see_below.dat", 1437, defpackage.a.b);
                        f124j[0] = a(defpackage.a.b, ah, defpackage.e.a[1], defpackage.e.a[i], 9, L);
                    } else {
                        b(new StringBuffer().append(string).append(i2).append(".png").toString(), sArr[(i << 1) + i2], defpackage.a.b);
                        f124j[i2] = a(defpackage.a.b, ah, (int[][]) null, (int[][]) null, 1, L);
                    }
                    System.gc();
                }
                f199Q = 2;
                S = 20;
                return;
            }
            if (f199Q == 2) {
                b("/i/spot_wave.png", 804, defpackage.a.b);
                f129l = a(defpackage.a.b, ah, f163d[1], f163d[i], 9, M);
                b("/i/trash.png", 399, defpackage.a.b);
                f130m = a(defpackage.a.b, ah, (int[][]) null, (int[][]) null, 1, L);
                f199Q = 3;
                S = 30;
                return;
            }
            if (f199Q == 3) {
                f134k = new Image[4];
                int[] iArr = {175, 174, 170, 189};
                for (int i3 = 0; i3 < 4; i3++) {
                    b(new StringBuffer().append("/i/object_fish_").append(i3).append(".png").toString(), iArr[i3], defpackage.a.b);
                    f134k[i3] = a(defpackage.a.b, ah, (int[][]) null, (int[][]) null, 1, L);
                }
                b("/i/object_wave.png", 227, defpackage.a.b);
                this.f136n = a(defpackage.a.b, ah, f163d[1], f163d[i], 9, L);
                f125k = Image.createImage("/i/wind_course.png");
                f199Q = 4;
                S = 40;
                return;
            }
            if (f199Q == 4) {
                this.f141b = defpackage.b.a(1, defpackage.h.m29a());
                this.f142c = defpackage.b.a(2, defpackage.h.m29a());
                if (defpackage.h.m29a() == 65536) {
                    f143d[0] = defpackage.b.a(3, 3, 1, false);
                    f143d[1] = defpackage.b.a(3, 4, 1, false);
                    f143d[2] = defpackage.b.a(3, 4, 2, false);
                    f143d[9] = defpackage.b.a(3, 5, 7, false);
                } else if (defpackage.h.m29a() == 131072) {
                    f143d[0] = defpackage.b.a(3, 3, 2, false);
                    f143d[1] = defpackage.b.a(3, 4, 3, false);
                    f143d[2] = defpackage.b.a(3, 4, 4, false);
                    f143d[9] = defpackage.b.a(3, 5, 8, false);
                } else if (defpackage.h.m29a() == 262144) {
                    f143d[0] = null;
                    f143d[1] = defpackage.b.a(3, 3, 3, false);
                    f143d[2] = defpackage.b.a(3, 4, 5, false);
                    f143d[9] = defpackage.b.a(3, 5, 9, false);
                } else if (defpackage.h.m29a() == 524288) {
                    f143d[0] = null;
                    f143d[1] = defpackage.b.a(3, 3, 4, false);
                    f143d[2] = defpackage.b.a(3, 4, 6, false);
                    f143d[9] = defpackage.b.a(3, 5, 10, false);
                } else if (defpackage.h.m29a() == 1048576) {
                    f143d[0] = defpackage.b.a(3, 1, 1, false);
                    f143d[1] = defpackage.b.a(3, 2, 1, false);
                    f143d[2] = defpackage.b.a(3, 3, 5, false);
                }
                if (f143d[3] == null) {
                    f143d[3] = defpackage.b.a(3, 8, 0, false);
                    f143d[4] = defpackage.b.a(3, 8, 1, false);
                    f143d[5] = defpackage.b.a(3, 8, 2, false);
                    f143d[6] = defpackage.b.a(3, 3, 6, false);
                    f143d[7] = defpackage.b.a(3, 2, 2, false);
                    f143d[8] = defpackage.b.a(3, 1, 2, false);
                }
                f199Q = 5;
                S = 60;
                return;
            }
            if (f199Q == 5) {
                f144l = new Image[11];
                a(f144l, defpackage.e.b[3], defpackage.e.g, 6, 16);
                f147m = new Image[13];
                a(f147m, defpackage.e.b[3], defpackage.e.g, 26, 38);
                this.f148o = a(defpackage.e.b[3], defpackage.e.g, 5);
                f199Q = 6;
                S = 70;
                return;
            }
            if (f199Q == 6) {
                this.f149n = new Image[7];
                a(this.f149n, defpackage.e.b[3], defpackage.e.g, 18, 24);
                this.f150p = a(defpackage.e.b[3], defpackage.e.g, 25);
                this.f151q = a(defpackage.e.b[3], defpackage.e.g, 17);
                f199Q = 7;
                S = 80;
                return;
            }
            if (f199Q == 7) {
                aT = 0;
                aU = 0;
                f128x = false;
                this.f140f = new int[6];
                for (int i4 = 0; i4 < 6; i4++) {
                    this.f140f[i4] = a(10000);
                    f137h[i4][0] = -50;
                    f137h[i4][1] = -50;
                    f138b[i4] = false;
                }
                this.aZ = a(10000);
                aX = -50;
                aY = -50;
                f135z = false;
                this.bg = 0;
                this.bh = 60;
                this.bi = T * 100;
                this.bj = 10000;
                this.I = this.bi / 13;
                this.J = this.bj / 10;
                ba = V;
                bb = U - defpackage.i.c;
                this.f56d = defpackage.a.d(49);
                f154D = false;
                f199Q = 8;
                S = 90;
                return;
            }
            if (f199Q != 8) {
                if (f199Q == 9) {
                    f49b = false;
                    f199Q = 0;
                    f202k = false;
                    return;
                }
                return;
            }
            InputStream inputStreamA = defpackage.a.a(new StringBuffer().append("/fishing_spot_").append(i).append(".dat").toString());
            inputStreamA.skip(7L);
            this.aQ = defpackage.a.a(inputStreamA);
            this.f126f = new int[inputStreamA.read()][];
            for (int i5 = 0; i5 < this.f126f.length; i5++) {
                this.f126f[i5] = new int[inputStreamA.read()];
                for (int i6 = 0; i6 < this.f126f[i5].length; i6++) {
                    if (i6 % 3 == 0) {
                        this.f126f[i5][i6] = inputStreamA.read();
                    } else {
                        byte b2 = (byte) inputStreamA.read();
                        if (b2 >= 0) {
                            this.f126f[i5][i6] = b2 * 100;
                        } else {
                            this.f126f[i5][i6] = -1;
                        }
                    }
                }
            }
            this.f127g = new int[inputStreamA.read()][];
            for (int i7 = 0; i7 < this.f127g.length; i7++) {
                this.f127g[i7] = new int[inputStreamA.read()];
                for (int i8 = 0; i8 < this.f127g[i7].length; i8++) {
                    byte b3 = (byte) inputStreamA.read();
                    if (b3 >= 0) {
                        this.f127g[i7][i8] = b3 * 100;
                    } else {
                        this.f127g[i7][i8] = -1;
                    }
                }
            }
            if (inputStreamA != null) {
                inputStreamA.close();
            }
            this.cp = 0;
            this.co = defpackage.a.m2a(10000, 15000);
            this.cm = defpackage.a.m2a(0, 5);
            this.cn = defpackage.a.m2a(1, 10);
            this.bv = -1;
            this.bw = -1;
            this.ad = 4;
            this.H = 0;
            K = 0;
            f199Q = 9;
            S = 100;
        } catch (Exception unused) {
        }
    }

    private void D() {
        f152b = (int[][]) null;
        this.f161j = (int[][]) null;
        defpackage.h.b();
        f124j = null;
        f129l = null;
        f130m = null;
        f134k = null;
        f125k = null;
        this.f141b = null;
        this.f142c = null;
        f143d[0] = null;
        f143d[1] = null;
        f143d[2] = null;
        f143d[9] = null;
        f144l = null;
        f147m = null;
        this.f148o = null;
        this.f149n = null;
        this.f150p = null;
        this.f151q = null;
        aT = 0;
        aU = 0;
        f134k = null;
        f135z = false;
        this.f136n = null;
        this.f140f = null;
        this.aZ = 0;
        this.f157E = false;
        this.f126f = (int[][]) null;
        this.f127g = (int[][]) null;
        this.f178E = null;
        this.f179i = null;
        this.f171D = null;
        this.f173f = null;
        this.f172e = null;
        this.f170d = null;
        this.f174g = null;
        this.f175h = null;
        this.f176i = null;
        this.f56d = null;
        System.gc();
    }

    private void E() {
        if (defpackage.h.m == 99) {
            this.N = 18;
            f165r = null;
            return;
        }
        int i = T;
        int i2 = ((defpackage.i.c + defpackage.c.h) * 3) + 15;
        int i3 = U - i2;
        switch (this.N) {
            case 0:
                this.f166b = a((String) null, c(112), W, 16777215, this);
                this.f166b.q = 1;
                break;
            case 5:
                this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                defpackage.h.m++;
                this.N++;
                break;
            case 6:
                boolean z = true;
                b[] bVarArrM35a = defpackage.h.m35a();
                if (bVarArrM35a != null) {
                    for (b bVar : bVarArrM35a) {
                        if (bVar == null) {
                            z = false;
                        }
                    }
                }
                if (z) {
                    this.N++;
                }
                break;
            case 7:
                this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                defpackage.h.m++;
                this.N++;
                break;
            case 8:
                if (this.H == 1) {
                    this.f168h = true;
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 9:
                if (this.H == 2) {
                    this.f168h = true;
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 10:
                if (this.H == 3) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 11:
                if (f154D) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 12:
                if (!f154D && K == 0 && this.H == 7) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 13:
                this.bC += defpackage.c.f32k;
                if (this.bR == 2 && this.bC >= 500) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 14:
                if (this.bR == 1) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 15:
                if (this.bR == 16) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 16:
                if (defpackage.h.C >= 8) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                if (K == 1 && defpackage.h.C < 8) {
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 17:
                if (!f154D && K == 1 && this.H == 7) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 18:
                if (!f154D && K == 2) {
                    this.f166b = a(797 + defpackage.h.m, (String) null, c(797 + defpackage.h.m), f165r, i3, i, i2);
                    defpackage.h.m++;
                    this.N++;
                }
                break;
            case 19:
                defpackage.h.m = 99;
                h();
                break;
        }
        if (f154D || K != 3 || this.f168h) {
            return;
        }
        this.f168h = true;
        this.f166b = new f(5, 0);
        this.f166b.a((String) null, c(810), b, -1);
        this.f166b.a(V, W, 3);
        this.f166b.f212a = 16777215;
        this.f166b.b = 5078174;
        this.f166b.c = 13362422;
        this.f166b.d = 1391446;
        this.f166b.f215b = this;
        this.f166b.q = 1;
        a((a) this.f166b);
    }

    private void F() {
        E();
        for (int i = 0; i < 6; i++) {
            if (!f138b[i]) {
                if (this.f140f[i] == 0) {
                    this.f140f[i] = defpackage.a.m2a(500, 12500);
                } else {
                    int[] iArr = this.f140f;
                    int i2 = i;
                    iArr[i2] = iArr[i2] - defpackage.c.f32k;
                    if (this.f140f[i] <= 0) {
                        this.f140f[i] = 0;
                        int iA = defpackage.a.m2a(1, 12);
                        int iA2 = defpackage.a.m2a(1, 10);
                        int i3 = ((iA * this.I) + (this.I >> 1)) / 100;
                        int i4 = (iA2 * this.J) / 100;
                        f137h[i][0] = i3;
                        f137h[i][1] = i4;
                        f138b[i] = true;
                        f139e[i] = 0;
                    }
                }
            }
        }
        if (!f135z) {
            if (this.aZ == 0) {
                this.aZ = defpackage.a.m2a(5000, 12500);
            } else {
                this.aZ -= defpackage.c.f32k;
                if (this.aZ <= 0) {
                    this.aZ = 0;
                    int iA3 = defpackage.a.m2a(1, 12);
                    int iA4 = defpackage.a.m2a(1, 10);
                    aX = ((iA3 * this.I) + (this.I >> 1)) / 100;
                    aY = (iA4 * this.J) / 100;
                    f135z = true;
                }
            }
        }
        H();
        G();
        defpackage.h.b(this.H);
        switch (this.H) {
            case 0:
                I();
                break;
            case 1:
                J();
                break;
            case 2:
                K();
                break;
            case 3:
                L();
                break;
            case 4:
                M();
                break;
            case 5:
                N();
                break;
            case 6:
                O();
                break;
            case 7:
                P();
                break;
            case 8:
                R();
                break;
        }
    }

    private void l(Graphics graphics) {
        int waterExtend = Math.max(93, U - 183);
        for (int i = 0; i < waterExtend; i += 10) {
            graphics.setClip(0, 183 + i, T, 10);
            graphics.drawImage(f124j[0], 0, 53 + i, 20);
        }
        graphics.setClip(0, 0, T, U);
        graphics.drawImage(f124j[0], V, 53, 17);
        graphics.drawImage(f124j[1], V, 0, 17);
        if (f128x) {
            int i2 = (aR + this.bg) - 35;
            int i3 = (aS + this.bh) - 11;
            graphics.setClip(i2, i3, 70, 22);
            graphics.drawImage(f129l, i2, i3 - ((defpackage.c.d % 6) * 22), 20);
            graphics.setClip(0, 0, T, U);
            for (int i4 = 0; i4 < f132a.length; i4++) {
                if (f132a[i4]) {
                    int i5 = (f131d[i4 << 1] + this.bg) - 12;
                    int i6 = (f131d[(i4 << 1) + 1] + this.bh) - 7;
                    graphics.setClip(i5, i6, 25, 15);
                    graphics.drawImage(f130m, (i5 - (i4 * 50)) - (25 * ((defpackage.c.d % 4) >> 1)), i6, 20);
                }
            }
            graphics.setClip(0, 0, T, U);
        }
        for (int i7 = 0; i7 < 6; i7++) {
            if (f138b[i7]) {
                int i8 = (f137h[i7][0] + this.bg) - 21;
                int i9 = (f137h[i7][1] + this.bh) - 3;
                graphics.setClip(i8, i9, 43, 6);
                graphics.drawImage(this.f136n, i8, i9 - (f139e[i7] * 6), 20);
                graphics.setClip(0, 0, T, U);
                int[] iArr = f139e;
                int i10 = i7;
                iArr[i10] = iArr[i10] + 1;
                if (f139e[i7] >= 12) {
                    f139e[i7] = 0;
                    f138b[i7] = false;
                }
            }
        }
        if (f135z) {
            byte[] bArr = {0, 1, 2, 1, 2, 1, 2, 3, 3, 3};
            graphics.drawImage(f134k[bArr[aW]], (aX + this.bg) - (aW * 3), (aY + this.bh) - (aW < 6 ? aW * 6 : 30 + ((aW - 5) * (-6))), 20);
            aW++;
            if (aW >= bArr.length) {
                aW = 0;
                f135z = false;
            }
        }
        if (this.f159a == null) {
            defpackage.h.a(graphics, this.H, this.bv, this.bw);
        } else {
            defpackage.h.a(graphics, this.H, this.f159a.s, this.f159a.t);
        }
        switch (this.H) {
            case 1:
            case 2:
                int i11 = this.bn + f152b[this.bl + 1][0];
                int i12 = this.bo + f152b[this.bl + 1][1];
                int i13 = this.bp + f152b[this.bl + 1][2];
                int i14 = this.bq + f152b[this.bl + 1][3];
                if (this.f153C) {
                    int i15 = 0;
                    if (this.f168h && this.f166b != null) {
                        i15 = this.f166b.o;
                    }
                    graphics.drawImage(f144l[0], ba - 50, ((bb + this.br) - i15) - 53, 20);
                    graphics.setColor(70, 255, 80);
                    graphics.drawLine(i11, ((i12 + this.br) - i15) - 3, i13, ((i14 + this.br) - i15) - 3);
                    graphics.drawLine(i11 + 1, ((i12 + this.br) - i15) - 3, i13 + 1, ((i14 + this.br) - i15) - 3);
                    if (f145A) {
                        graphics.drawImage(f144l[bc], ba - defpackage.e.c[bc << 1], ((bb + this.br) - i15) - defpackage.e.c[(bc << 1) + 1], 20);
                    }
                    if (this.cm != 4) {
                        int i16 = (ba - 5) - (this.cn >= 10 ? 4 : 0);
                        int i17 = ((((bb + this.br) - (f46a != 3 ? 16 : 19)) - i15) - 4) - 3;
                        graphics.setClip(i16, i17, 7, 7);
                        graphics.drawImage(f125k, i16 - (this.cm * 7), i17, 20);
                        graphics.setClip(0, 0, T, U);
                        defpackage.c.a(graphics, ba + 3, ((((bb + this.br) - (f46a != 3 ? 17 : 20)) - i15) - 3) - 3, this.cn, 0, 4);
                    } else {
                        defpackage.c.a(graphics, ba, ((((bb + this.br) - (f46a != 3 ? 17 : 20)) - i15) - 3) - 3, 0, 0, 4);
                    }
                }
                break;
            case 4:
                if (f154D) {
                    c(graphics);
                }
                break;
            case 5:
                c(graphics);
                if (this.f157E) {
                    graphics.setClip(O - 12, P + 15, 25, 15);
                    graphics.drawImage(this.f148o, (O - 12) - (25 * defpackage.c.c), P + 15, 20);
                }
                break;
            case 6:
                defpackage.i.a(graphics, defpackage.c.f29d[9], V - 1, W, 17, 0);
                break;
            case 7:
                graphics.drawImage(this.f149n[0], this.bd - defpackage.e.f207c[0], this.be - defpackage.e.f207c[1], 20);
                a(graphics, ch, ci, cj, 8, 5622811, 10548855, 7465526, 4433426, 2847240);
                a(graphics, cc, cd, ce, 8, 14300448, 16682367, 16728617, 11086361, 9708051);
                graphics.drawImage(this.f149n[1], (this.bd - cj) - defpackage.e.f207c[2], this.be - defpackage.e.f207c[3], 20);
                graphics.drawImage(this.f149n[2], (this.bd + ce) - defpackage.e.f207c[4], this.be - defpackage.e.f207c[5], 20);
                graphics.drawImage(this.f149n[3], this.bd - defpackage.e.f207c[6], this.be - defpackage.e.f207c[7], 20);
                graphics.setClip(V - 9, 12, 17, 16);
                graphics.drawImage(this.f150p, (V - 9) - (this.bk * 17), 12, 20);
                graphics.setClip(0, 0, T, U);
                if (K == 0) {
                    byte[] bArr2 = {10, 8, 7, 8, 8, 10, 8, 7, 9, 8};
                    int i18 = this.f159a.s;
                    int i19 = this.f159a.t;
                    int i20 = -1;
                    if (this.bR == 2) {
                        i18 += 17;
                        i20 = 1;
                    } else if (this.bR == 1) {
                        i18 -= 17;
                        i20 = 0;
                    } else if (this.bR == 4) {
                        i19 -= 17;
                        i20 = 2;
                    } else if (this.bR == 8) {
                        i19 += 17;
                        i20 = 3;
                    } else if (this.bR == 16) {
                        i20 = 4;
                    }
                    int i21 = i18 - bArr2[i20 << 1];
                    int i22 = i19 - bArr2[(i20 << 1) + 1];
                    if (i20 >= 0) {
                        graphics.setClip(i21, i22, 17, 17);
                        graphics.drawImage(this.f151q, i21 - (17 * i20), i22, 20);
                        graphics.setClip(0, 0, T, U);
                    }
                }
                for (int i23 = 0; i23 < this.f161j.length; i23++) {
                    if (this.f161j[i23] != null) {
                        b(graphics, this.f161j[i23][0], this.f159a.s, this.f159a.t - this.f161j[i23][1]);
                        int[] iArr2 = this.f161j[i23];
                        iArr2[1] = iArr2[1] + 10;
                        if (this.f161j[i23][1] >= 50) {
                            this.f161j[i23] = null;
                        }
                    }
                }
                graphics.setColor(125, 150, 250);
                int i24 = T - 40;
                int height = ((U - 20) - this.f56d.getHeight()) + 10;
                defpackage.f.a(graphics, i24 - 13, height + 3, 50, 8);
                defpackage.f.a(graphics, i24 - 13, height + 3, 5 * defpackage.h.C, 8, 15605337, 15255752, 11877693, 1);
                graphics.drawImage(this.f56d, (i24 - 10) - this.f56d.getWidth(), height - 2, 20);
                if (K == 1) {
                    int i25 = W - this.be;
                    graphics.drawImage(this.f149n[4], (this.bd + this.bT) - defpackage.e.f207c[8], i25 - defpackage.e.f207c[9], 20);
                    graphics.drawImage(this.f149n[6], (this.bd + this.bT) - defpackage.e.f207c[12], (i25 + this.bU) - defpackage.e.f207c[13], 20);
                    graphics.drawImage(this.f149n[5], (this.bd + this.bT) - defpackage.e.f207c[10], (i25 + this.bV) - defpackage.e.f207c[11], 20);
                    int height2 = (W + this.bV) - (this.f149n[5].getHeight() >> 1);
                    int height3 = this.f149n[5].getHeight();
                    int height4 = (W + this.bU) - (this.f149n[6].getHeight() >> 1);
                    int height5 = this.f149n[6].getHeight();
                    if (height4 < height2 || height4 > height2 + height3 || height4 + height5 < height2 || height4 + height5 > height2 + height3) {
                        defpackage.c.a(graphics, this.bd + this.bT + 5, height4 - 10, this.bX / 100, 0, 8);
                    }
                } else if (K == 2) {
                    aV = -1;
                    defpackage.i.a(graphics, defpackage.c.f29d[7], V - 1, W, 17, 0);
                } else if (K == 3) {
                    defpackage.i.a(graphics, defpackage.c.f29d[8], V - 1, W, 17, 0);
                }
                break;
            case 8:
                a(graphics, V, W - 20, 2);
                graphics.drawImage(this.f159a.a, V, W - 43, 3);
                if (this.f159a.f8a == 1 || this.f159a.f8a == 2) {
                    int i26 = 0;
                    if (this.f159a.f8a == 1) {
                        defpackage.i.a(graphics, this.f159a.f14b, V, W + 7, 17, 1);
                    } else {
                        i26 = 7;
                    }
                    defpackage.i.a(graphics, this.f159a.f7a, V, (W - 5) + i26, 17, 1);
                    if (this.f159a.f8a == 1 && (this.f159a.c == 2 || this.f159a.c == 9 || this.f159a.c == 13 || this.f159a.c == 19)) {
                        defpackage.i.a(graphics, new StringBuffer().append("1.").append(defpackage.c.f29d[0]).append(" 2.").append(defpackage.c.f29d[1]).toString(), V, W + 19, 17, 1);
                        defpackage.i.a(graphics, new StringBuffer().append("3.").append(defpackage.c.f29d[2]).toString(), V, W + 31, 17, 1);
                    } else {
                        defpackage.i.a(graphics, new StringBuffer().append("1.").append(defpackage.c.f29d[0]).toString(), V, W + 19, 17, 1);
                        defpackage.i.a(graphics, new StringBuffer().append("2.").append(defpackage.c.f29d[2]).toString(), V, W + 31, 17, 1);
                    }
                } else {
                    defpackage.i.a(graphics, this.f159a.f14b, V, W - (defpackage.i.c >> 1), 17, 1);
                    defpackage.i.a(graphics, new StringBuffer().append("1.").append(defpackage.c.f29d[3]).toString(), V, (W - (defpackage.i.c >> 1)) + 22, 17, 1);
                    defpackage.i.a(graphics, new StringBuffer().append("2.").append(defpackage.c.f29d[4]).toString(), V, (W - (defpackage.i.c >> 1)) + 34, 17, 1);
                }
                break;
        }
        graphics.setClip(0, 0, T, U);
        a(graphics, true);
    }

    public final void e() {
        defpackage.a.a.d();
        defpackage.c.e();
        this.f159a = null;
        defpackage.h.c();
        b();
        f154D = false;
        K = 0;
        this.H = 0;
        this.f168h = false;
    }

    private void G() {
        this.cp += defpackage.c.f32k;
        if (this.cp < this.co || this.H == 1 || this.H == 2) {
            return;
        }
        this.cp = 0;
        this.co = defpackage.a.m2a(15000, 25000);
        this.cm = defpackage.a.m2a(0, 5);
        this.cn = defpackage.a.m2a(1, 11);
    }

    private void H() {
        if (f128x) {
            if (this.H == 0 || this.H == 8 || this.H == 7) {
                aT += defpackage.c.f32k;
                if (aT > aU || aV <= 0) {
                    f128x = false;
                    f132a[0] = false;
                    f132a[1] = false;
                    f132a[2] = false;
                    aT = 0;
                    aV = 0;
                    aU = defpackage.a.m2a(5000, 10000);
                    return;
                }
                return;
            }
            return;
        }
        aT += defpackage.c.f32k;
        if (aT > aU) {
            int iA = defpackage.a.m2a(1, 12);
            int iA2 = defpackage.a.m2a(1, 10);
            int i = ((iA * this.I) + (this.I >> 1)) / 100;
            int i2 = (iA2 * this.J) / 100;
            aT = 0;
            aU = 20000;
            aR = i;
            aS = i2;
            f128x = true;
            int iA3 = defpackage.a.m2a(0, 100);
            if ((iA3 >= 10 && iA3 < 90) || defpackage.h.m != 99) {
                f132a[0] = false;
                f132a[1] = false;
                f132a[2] = false;
                aV = 4;
                f133y = true;
                return;
            }
            f131d[0] = i - defpackage.a.m2a(0, 17);
            f131d[1] = i2 - defpackage.a.m2a(0, 5);
            f131d[2] = i + defpackage.a.m2a(0, 17);
            f131d[3] = i2 + defpackage.a.m2a(-2, 2);
            f131d[4] = i + defpackage.a.m2a(-8, 8);
            f131d[5] = i2 + defpackage.a.m2a(0, 5);
            for (int i3 = 0; i3 < 3; i3++) {
                f132a[i3] = defpackage.a.m2a(0, 2) == 0;
            }
            aV = 2;
            if (!f132a[0] && !f132a[1] && !f132a[2]) {
                f132a[defpackage.a.m2a(0, 3)] = true;
            }
            f133y = false;
        }
    }

    private void I() {
        defpackage.c.b = 9;
        if (!defpackage.g.f234a) {
            defpackage.c.b(7, true);
        }
        if (!defpackage.a.a.a(16) || 797 + defpackage.h.m < 799) {
            if (defpackage.a.a.a(128)) {
                m12a(0);
                return;
            }
            if (defpackage.a.a.c(defpackage.c.n)) {
                f45a = false;
                this.f167c = a((String) null, c(111), W, 16777215, this);
                this.f167c.q = 1;
                return;
            } else {
                if (defpackage.a.a.c(defpackage.c.m)) {
                    m12a(3);
                    return;
                }
                return;
            }
        }
        boolean z = true;
        if (defpackage.h.m32d() <= 2) {
            z = false;
            a((String) null, c(96), W, (a) this, 2000, true);
        } else if (defpackage.h.f246a[0] == null || defpackage.h.f246a[1] == null || defpackage.h.f246a[3] == null || defpackage.h.f246a[2] == null || defpackage.h.f246a[4] == null) {
            z = false;
            a((String) null, c(97), W, (a) this, 2000, true);
        }
        if (z) {
            this.f153C = true;
            this.bt = -1;
            defpackage.h.C = 0;
            defpackage.h.D = 16777215;
            this.br = 0;
            this.bn = ba + f152b[0][0];
            this.bo = bb + f152b[0][1];
            this.bp = ba + f152b[0][2];
            this.bq = bb + f152b[0][3];
            this.bl = 0;
            this.bm = 1;
            this.H = 1;
            defpackage.c.e();
        }
    }

    private void J() {
        if (m17a()) {
            return;
        }
        defpackage.c.b = 2;
        if (!defpackage.g.f234a) {
            defpackage.c.b(12, true);
        }
        if (this.bm == 1) {
            this.bl++;
            if (this.bl >= f152b.length - 2) {
                this.bl = f152b.length - 2;
                this.bm = -1;
            }
        } else if (this.bm == -1) {
            this.bl--;
            if (this.bl <= 0) {
                this.bl = 0;
                this.bm = 1;
            }
        }
        if (defpackage.a.a.a(16)) {
            defpackage.a.a.d();
            f145A = true;
            bc = 1;
            f146B = true;
            this.H = 2;
        }
    }

    private void K() {
        int i;
        int i2;
        if (m17a()) {
            return;
        }
        defpackage.c.b = 2;
        if (this.bv == -1 && this.bw == -1 && !defpackage.g.f234a) {
            defpackage.c.b(12, true);
        }
        if (this.bt != -1) {
            this.bt += defpackage.c.f32k;
            this.bu += defpackage.c.f32k;
            if (this.bu >= 500) {
                this.br += f144l[0].getHeight() / (500 / defpackage.c.f32k);
                if (this.br > f144l[0].getHeight()) {
                    defpackage.a.a.d();
                    this.bu = 0;
                    this.f153C = false;
                    f145A = false;
                    defpackage.h.d();
                    this.H = 3;
                }
            }
        } else if (f146B) {
            bc++;
            if (bc == 10) {
                f146B = false;
            }
        } else {
            bc--;
            if (bc == 1) {
                f146B = true;
            }
        }
        if (defpackage.a.a.a(16) && this.bt == -1) {
            defpackage.a.a.d();
            f169i = true;
            this.bs = bc - 1;
            this.bu = 0;
            this.bt = 0;
            int i3 = ((((this.I * 2) + (this.J >> 1)) * this.cn) * this.bs) / 100;
            if (this.cm == 3) {
                i = 1;
            } else {
                i = this.cm == 2 ? -1 : 0;
            }
            this.cq = i3 * i;
            int i4 = (((this.J + (this.J >> 1)) * this.cn) * this.bs) / 100;
            if (this.cm == 0) {
                i2 = 1;
            } else {
                i2 = this.cm == 1 ? -1 : 0;
            }
            this.cr = i4 * i2;
            this.bv = this.bg + ((((this.I * this.bl) + (this.I >> 1)) + this.cq) / 100);
            this.bw = this.bh + ((this.bj - (((this.J * this.bs) + (this.J >> 1)) + this.cr)) / 100);
            if (this.bv >= T) {
                this.bv = T;
            } else if (this.bv <= 0) {
                this.bv = 0;
            }
        }
    }

    private void L() {
        if (f169i) {
            defpackage.c.e();
            f169i = false;
        }
        defpackage.c.b = -1;
        if (defpackage.h.m27a()) {
            O = this.bv >= (this.bi >> 1) / 100 ? (this.bi >> 2) / 100 : (this.bi - (this.bi >> 2)) / 100;
            P = this.bh;
            this.f159a = null;
            this.bF = 0;
            this.bE = 0;
            this.f158F = false;
            ca = -1;
            cb = -1;
            defpackage.h.g(-2);
            bx = O;
            by = P;
            bz = 0;
            f155g = defpackage.e.f208a[0];
            f154D = false;
            bA = 0;
            f156h = defpackage.e.f208a[1];
            this.H = 4;
        }
    }

    private void M() {
        if (m17a()) {
            return;
        }
        if (defpackage.c.f41h) {
            f154D = true;
        }
        defpackage.c.b = 11;
        if (f154D) {
            f();
            this.f157E = false;
            defpackage.h.C = 0;
            defpackage.h.D = 16777215;
            int iA = defpackage.a.m2a(0, 4);
            bz = 0;
            f155g = defpackage.e.f208a[6 + iA];
            bA = 0;
            f156h = defpackage.e.f208a[2 + iA];
            this.H = 5;
        } else {
            this.bE += defpackage.c.f32k;
            if (this.bE >= 3000 && this.bF < 60000) {
                this.bF += defpackage.c.f32k;
                if (this.bF >= 2000 && defpackage.h.h() != 0 && (defpackage.h.i() < 7 || ((defpackage.h.i() == 7 && (defpackage.h.r == 2 || defpackage.h.r == 3)) || (defpackage.h.i() >= 8 && defpackage.h.r == 4)))) {
                    this.bF = 0;
                    if (defpackage.a.m2a(0, 3) == 1) {
                        f154D = true;
                        this.cs = 6 + defpackage.a.m2a(0, 4);
                        defpackage.c.m10a(14);
                    }
                }
            }
        }
        if (this.bE >= 60000 && !f154D) {
            e();
        }
        if (!defpackage.a.a.a(64)) {
            defpackage.a.a.d();
            return;
        }
        defpackage.a.a.d();
        if (f154D) {
            return;
        }
        e();
    }

    private void N() {
        if (m17a()) {
            return;
        }
        if (bz == 0) {
            int iA = defpackage.a.m2a(0, 4);
            bz = 0;
            f155g = defpackage.e.f208a[6 + iA];
            bA = 0;
            f156h = defpackage.e.f208a[2 + iA];
        }
        bz = (bz + 1) % f155g.length;
        bA = (bA + 1) % f156h.length;
        if (f155g[bz] == 0 && !this.f157E) {
            this.f157E = true;
            bA = 0;
            f156h = defpackage.e.f208a[2];
        } else if (f155g[bz] != 0 && this.f157E) {
            this.cs--;
            if (this.cs < 0) {
                f154D = false;
                this.f157E = false;
                this.H = 7;
                K = 3;
                Q();
            }
            this.f157E = false;
        }
        if (this.f157E) {
            defpackage.c.b = 8;
        } else {
            defpackage.c.b = 11;
        }
        if (defpackage.a.a.a(64)) {
            e();
            return;
        }
        if (!defpackage.a.a.a(16)) {
            defpackage.a.a.d();
            return;
        }
        defpackage.a.a.d();
        if (f155g[bz] == 0) {
            this.H = 6;
            this.bB = 0;
            defpackage.c.e();
        } else {
            f154D = false;
            this.f157E = false;
            this.H = 7;
            K = 3;
            Q();
        }
    }

    private void O() {
        this.bB += defpackage.c.f32k;
        if (this.bB >= 1000) {
            f154D = false;
            this.f157E = false;
            this.H = 7;
            defpackage.g.f234a = false;
        }
    }

    private void P() {
        if (!defpackage.g.f234a && K != 2 && K != 3) {
            defpackage.c.a(10, true);
        }
        this.bk = 0;
        if (K == 0) {
            if (m17a()) {
                return;
            }
            defpackage.c.b = 10;
            S();
            if (defpackage.a.a.a(8) || defpackage.a.a.b(8)) {
                defpackage.h.e = 7;
                m(8);
                return;
            }
            if (defpackage.a.a.a(4) || defpackage.a.a.b(4)) {
                defpackage.h.e = 6;
                m(4);
                return;
            }
            if (defpackage.a.a.a(1) || defpackage.a.a.b(1)) {
                defpackage.h.e = 8;
                m(1);
                return;
            }
            if (defpackage.a.a.a(2) || defpackage.a.a.b(2)) {
                defpackage.h.e = 8;
                m(2);
                return;
            }
            if (defpackage.a.a.a(16) || defpackage.a.a.b(16)) {
                defpackage.h.e = 8;
                m(16);
                return;
            }
            defpackage.h.e = 5;
            defpackage.h.A += defpackage.c.f32k;
            if (defpackage.h.A < defpackage.h.B || defpackage.h.f252d) {
                return;
            }
            defpackage.h.A = 0;
            defpackage.h.C--;
            if (defpackage.h.C < 0) {
                defpackage.h.C = 0;
            }
            defpackage.h.D = defpackage.f.a(16777215, true, 16711680, defpackage.h.C * 10);
            return;
        }
        if (K != 1) {
            if (K == 2) {
                if (defpackage.c.d > 20) {
                    defpackage.h.f242c = true;
                    defpackage.h.e = 0;
                    this.H = 8;
                    defpackage.a.a.d();
                    return;
                }
                return;
            }
            if (K == 3) {
                defpackage.c.b = 1;
                if (defpackage.c.d <= 20 || !defpackage.a.a.a(16)) {
                    return;
                }
                e();
                return;
            }
            return;
        }
        int height = (W + this.bV) - (this.f149n[5].getHeight() >> 1);
        int height2 = this.f149n[5].getHeight();
        int height3 = (W + this.bU) - (this.f149n[6].getHeight() >> 1);
        int height4 = this.f149n[6].getHeight();
        if ((height3 < height || height3 > height + height2) && (height3 + height4 < height || height3 + height4 > height + height2)) {
            this.bZ = 0;
        } else {
            this.bZ += defpackage.c.f32k;
            if (defpackage.h.m29a() == 65536) {
                this.bX = 7000;
            } else if (defpackage.h.m29a() == 131072) {
                this.bX = 6500;
            } else if (defpackage.h.m29a() == 262144) {
                this.bX = 6000;
            } else if (defpackage.h.m29a() == 524288 || defpackage.h.m29a() == 1048576) {
                this.bX = 5500;
            }
            if (this.bZ >= 3000) {
                this.bW++;
                if (this.bW == 3) {
                    K = 2;
                    Q();
                } else if (this.bW == 2) {
                    this.bV = -50;
                } else {
                    this.bV = defpackage.a.m2a(-40, 41);
                }
                this.bZ = 0;
                this.bY = 0;
            }
        }
        this.bX -= defpackage.c.f32k;
        if (this.bX <= 0) {
            this.bX = 0;
            K = 3;
            Q();
            return;
        }
        defpackage.c.b = 1;
        if (defpackage.a.a.a(16)) {
            defpackage.h.e = defpackage.a.m2a(5, 8) + 1;
            this.bY = 0;
            this.bU -= 5;
            if (this.bU <= -50) {
                this.bU = -50;
                return;
            }
            return;
        }
        defpackage.h.e = 5;
        this.bY += defpackage.c.f32k;
        if (this.bY >= 100) {
            this.bY -= 100;
            this.bU += 3;
            if (this.bU >= 50) {
                this.bU = 50;
            }
        }
    }

    private void Q() {
        if (K == 2 || K == 3) {
            defpackage.c.d = 0;
        }
        if (this.f159a.f8a == 3) {
            defpackage.h.g(-5);
        } else if (K == 3) {
            defpackage.h.g(-3);
        } else {
            defpackage.h.m28a(this.f159a);
            if (this.f159a.f8a == 2) {
                defpackage.h.f240a[29 + this.f159a.c] = true;
            } else if (this.f159a.f8a == 1) {
                defpackage.h.f240a[this.f159a.c] = true;
            }
            if (this.f159a.q == 2 || this.f159a.f8a == 2) {
                defpackage.h.g(-6);
            } else if (this.f159a.q == 0) {
                defpackage.h.g(-4);
            } else if (this.f159a.q == 1) {
                defpackage.h.g(-5);
            }
        }
        defpackage.h.e = 0;
        if (K == 2) {
            defpackage.g.f234a = false;
            defpackage.c.a(13, false);
        } else if (K == 3) {
            defpackage.g.f234a = false;
            defpackage.c.a(15, false);
        }
        defpackage.a.a.d();
    }

    private void R() {
        defpackage.c.b = -1;
        if (defpackage.a.a.c(114)) {
            if (this.f159a.f8a != 1 && this.f159a.f8a != 2) {
                if (defpackage.h.c(this.f159a)) {
                    e();
                    return;
                } else {
                    a((String) null, c(85), W, (a) this, 2000, true);
                    return;
                }
            }
            if (!defpackage.h.b(this.f159a)) {
                a((String) null, c(95), W, (a) this, 2000, true);
                return;
            } else {
                this.f159a.a = null;
                e();
                return;
            }
        }
        if (!defpackage.a.a.c(116)) {
            if (defpackage.a.a.c(122) && this.f159a.f8a == 1) {
                if (this.f159a.c == 2 || this.f159a.c == 9 || this.f159a.c == 13 || this.f159a.c == 19) {
                    e();
                    defpackage.h.d(2);
                    a((String) null, c(109), W, this, 4000);
                    return;
                }
                return;
            }
            return;
        }
        if (this.f159a.f8a == 1 && (this.f159a.c == 2 || this.f159a.c == 9 || this.f159a.c == 13 || this.f159a.c == 19)) {
            b bVarA = null;
            if (this.f159a.c == 2) {
                bVarA = a(3, 5, 7, 0, 0, 0);
            } else if (this.f159a.c == 9) {
                bVarA = a(3, 5, 8, 0, 0, 0);
            } else if (this.f159a.c == 13) {
                bVarA = a(3, 5, 9, 0, 0, 0);
            } else if (this.f159a.c == 19) {
                bVarA = a(3, 5, 10, 0, 0, 0);
            }
            defpackage.h.c(bVarA);
        } else if (this.f159a.f8a == 1 || this.f159a.f8a == 2) {
            defpackage.h.d(2);
            a((String) null, c(109), W, this, 4000);
        }
        e();
    }

    public final void f() {
        try {
            if (f128x && !this.f158F) {
                int i = (this.bg + aR) - 35;
                int i2 = (this.bh + aS) - 11;
                int i3 = i + 70;
                int i4 = i2 + 22;
                if (this.bv < i || this.bv > i3 || this.bw < i2 || this.bw > i4) {
                    this.f158F = false;
                } else {
                    this.f158F = true;
                    aV--;
                }
            }
            if (this.bf == 1) {
                ca = 18;
            } else if (this.bf == 0) {
                ca = 0;
            }
            if (!this.f158F) {
                ca += 9;
            }
            if (defpackage.h.h() == 5) {
                ca += 6;
                if (defpackage.h.i() == 10) {
                    ca = 40 + this.bf;
                } else {
                    ca += defpackage.h.i() - 7;
                }
            } else if (defpackage.h.m33e() >= this.aQ) {
                ca += 3;
            }
            switch (defpackage.h.h()) {
                case 1:
                case 2:
                case 3:
                    ca += defpackage.h.h() - 1;
                    break;
                case 4:
                    ca = 36 + this.bf;
                    break;
            }
            if (!f133y && this.f158F && defpackage.h.h() <= 3) {
                ca = 38 + this.bf;
            }
            defpackage.h.h(-1);
            this.bk = 0;
            this.bd = defpackage.a.V;
            this.be = 20;
            cc = this.bd + 12;
            cd = this.be - 4;
            cf = 0;
            ce = (cf * 60) / 10000;
            ch = this.bd - 12;
            ci = this.be - 4;
            ck = 0;
            cj = (ck * 60) / 10000;
            ch -= cj;
            cb = defpackage.a.m2a(0, 10000);
            for (int i5 = 0; i5 < this.f126f[ca].length; i5 += 3) {
                if (cb >= this.f126f[ca][i5 + 1] && cb < this.f126f[ca][i5 + 2]) {
                    int iM2a = defpackage.a.m2a(0, 10000);
                    int i6 = this.f126f[ca][i5 + 0];
                    int i7 = 0;
                    if (i6 >= 19) {
                        i7 = 2;
                    } else if (i6 <= 14) {
                        i7 = i6 / 5;
                    }
                    for (int i8 = 0; i8 < this.f127g[i6].length; i8 += 2) {
                        if (iM2a >= this.f127g[i6][i8] && iM2a < this.f127g[i6][i8 + 1]) {
                            b bVar = null;
                            if (i6 <= 14) {
                                bVar = this.f141b[i8 >> 1];
                            } else if (i6 == 15 || i6 == 16) {
                                bVar = this.f142c[i8 >> 1];
                            } else if (i6 == 17 || i6 == 18) {
                                bVar = f143d[i8 >> 1];
                            } else if (i6 == 19 || i6 == 20) {
                                bVar = this.f141b[i8 >> 1];
                            }
                            if (defpackage.h.m != 99) {
                                i7 = 2;
                                this.f159a = a(bVar.f8a, bVar.b, 1, 2, this.bv, this.bw);
                            } else {
                                this.f159a = a(bVar.f8a, bVar.b, bVar.c, i7, this.bv, this.bw);
                            }
                            this.f159a.q = i7;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b a(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        b bVarA = defpackage.b.a(i, i2, i3, true);
        if (bVarA.f8a == 3) {
            bVarA.m = bVarA.g;
            i7 = this.f141b[3].b;
        } else {
            i7 = bVarA.b;
        }
        if (bVarA.f8a == 1) {
            bVarA.q = i4;
            bVarA.r = defpackage.a.m2a(bVarA.f9a[i4][0] * 100, bVarA.f9a[i4][1] * 100);
            bVarA.f14b = new StringBuffer().append(c(145 + i4)).append("(").append(Integer.toString(bVarA.r / 100)).append(".").append(Integer.toString((bVarA.r / 10) % 10)).append(Integer.toString(bVarA.r % 10)).append("cm)").toString();
        } else if (bVarA.f8a == 2) {
            bVarA.q = 0;
            bVarA.r = 0;
            bVarA.f14b = bVarA.f7a;
        } else {
            if (bVarA.d == 524288 || bVarA.d == 1048576) {
                bVarA.q = 2;
            } else {
                bVarA.q = 1;
            }
            bVarA.r = 0;
            bVarA.f14b = bVarA.f7a;
        }
        bVarA.s = i5;
        bVarA.t = i6;
        this.bG = 0;
        this.f162G = false;
        this.bH = 0;
        K = 0;
        int i8 = 10 + f160i[i7 - 1][2];
        int objArrVal = (defpackage.h.m != 99) ? 1 : 0;
        this.bO = f160i[i7 - 1][1];
        this.bL = f160i[i8][objArrVal];
        this.bM = (this.bL * this.bO) / 100;
        this.bN = this.bL - this.bM;
        this.bP = 0;
        this.bQ = 0;
        cg = 10000 / this.bN;
        cl = 10000 / this.bM;
        this.bJ = 0;
        if (this.N == 12) {
            this.bR = 2;
        }
        if (this.N == 13) {
            this.bR = 2;
        } else if (this.N == 14) {
            if (this.bD >= 1) {
                this.bR = 1;
            }
        } else if (this.N != 15) {
            do {
                this.bR = 1 << defpackage.a.m2a(0, 5);
            } while ((f160i[i7 - 1][0] & this.bR) != this.bR);
        } else if (this.bD >= 2) {
            this.bR = 16;
        }
        this.bS = f160i[i7 - 1][0] & (this.bR ^ (-1));
        if (objArrVal == 3) {
            this.bK = 400;
        } else if (objArrVal == 2) {
            this.bK = 800;
        } else if (objArrVal == 1) {
            this.bK = 1200;
        } else {
            this.bK = 1600;
        }
        this.bI = 150;
        return bVarA;
    }

    private void S() {
        int i = this.f159a.f8a == 3 ? this.f141b[3].b : this.f159a.b;
        this.bH += defpackage.c.f32k;
        if (this.bG == 0 && this.bH >= this.bI) {
            this.bG = 1;
            this.bH = 0;
            defpackage.h.f252d = false;
        }
        this.bJ += defpackage.c.f32k;
        if (this.bJ < this.bK) {
            if (defpackage.h.m != 99) {
                i++;
            }
            if (this.bR == 2) {
                this.f159a.s += this.I / 500;
                if (this.f159a.s >= (this.bi / 100) - (this.I / 100)) {
                    this.f159a.s = (this.bi / 100) - (this.I / 100);
                    this.bS = f160i[i - 1][0] & (-3);
                    return;
                }
                return;
            }
            if (this.bR == 1) {
                this.f159a.s -= this.I / 500;
                if (this.f159a.s <= this.bg + (this.I / 100)) {
                    this.f159a.s = this.bg + (this.I / 100);
                    this.bS = f160i[i - 1][0] & (-2);
                    return;
                }
                return;
            }
            if (this.bR == 4) {
                this.f159a.t -= this.J / 400;
                if (this.f159a.t <= this.bh) {
                    this.f159a.t = this.bh;
                    this.bS = f160i[i - 1][0] & (-5);
                    return;
                }
                return;
            }
            if (this.bR != 8) {
                if (this.bR == 16) {
                    this.bS = f160i[i - 1][0] & (-17);
                    return;
                }
                return;
            } else {
                this.f159a.t += this.J / 400;
                if (this.f159a.t >= this.bh + (this.bj / 100)) {
                    this.f159a.t = this.bh + (this.bj / 100);
                    this.bS = f160i[i - 1][0] & (-9);
                    return;
                }
                return;
            }
        }
        if (this.bG == 1 && !this.f162G) {
            this.bQ++;
            cf += cg;
            ce = (cf * 60) / 10000;
        }
        if (this.bP >= this.bM) {
            if (this.f159a.q == 2) {
                this.bX = 6000;
                if (defpackage.h.m29a() == 65536) {
                    this.bX = 7000;
                } else if (defpackage.h.m29a() == 131072) {
                    this.bX = 6500;
                } else if (defpackage.h.m29a() == 262144) {
                    this.bX = 6000;
                } else if (defpackage.h.m29a() == 524288 || defpackage.h.m29a() == 1048576) {
                    this.bX = 5500;
                }
                this.bW = 0;
                this.bZ = 0;
                this.bY = 0;
                this.bV = defpackage.a.m2a(-40, 21);
                this.bT = this.f159a.s >= V ? -(V >> 1) : V >> 1;
                this.bU = this.bV >= 0 ? defpackage.a.m2a(-50, -20) : defpackage.a.m2a(20, 51);
                K = 1;
            } else {
                K = 2;
                Q();
            }
        } else if (this.bQ >= this.bN) {
            K = 3;
            Q();
        }
        this.f162G = false;
        this.bH = 0;
        this.bG = 0;
        defpackage.h.A = 0;
        defpackage.h.B = this.bI;
        defpackage.h.f252d = false;
        if (this.N == 13) {
            this.bR = 2;
        } else if (this.N == 14) {
            if (this.bD >= 1) {
                this.bR = 1;
            }
        } else if (this.N != 15) {
            do {
                this.bR = 1 << defpackage.a.m2a(0, 4);
            } while ((this.bS & this.bR) != this.bR);
        } else if (this.bD >= 2) {
            this.bR = 16;
        }
        this.bJ = 0;
    }

    private void m(int i) {
        int i2 = defpackage.h.g + defpackage.h.f245b[defpackage.h.e - 5][0] + defpackage.h.i;
        int i3 = defpackage.h.h + defpackage.h.f245b[defpackage.h.e - 5][1] + defpackage.h.j;
        int i4 = this.I / 500;
        int i5 = this.J / 500;
        if (this.bG != 1) {
            return;
        }
        defpackage.h.f252d = true;
        defpackage.h.A = 0;
        defpackage.h.C++;
        if (defpackage.h.C >= 10) {
            defpackage.h.C = 10;
            defpackage.h.f252d = false;
            K = 3;
            Q();
        }
        defpackage.h.D = defpackage.f.a(16777215, true, 16711680, defpackage.h.C * 10);
        if ((this.N == 14 && i == 4) || (this.N == 15 && i == 8)) {
            this.bD++;
        }
        if (i == 8 && this.bR == 1) {
            if (this.f159a.s < i2) {
                this.f159a.s += i4;
            } else if (this.f159a.s > i2) {
                this.f159a.s -= i4 >> 1;
            }
            if (this.f159a.t < i3) {
                this.f159a.t += i5;
            } else if (this.f159a.t > i3) {
                this.f159a.t -= i5;
            }
            this.bG = 2;
        } else if (i == 4 && this.bR == 2) {
            if (this.f159a.s < i2) {
                this.f159a.s += i4 >> 1;
            }
            if (this.f159a.s > i2) {
                this.f159a.s -= i4;
            }
            if (this.f159a.t < i3) {
                this.f159a.t += i5;
            } else if (this.f159a.t > i3) {
                this.f159a.t -= i5;
            }
            this.bG = 2;
        } else if (i == 1 && this.bR == 8) {
            if (this.f159a.s < i2) {
                this.f159a.s += i4 >> 1;
            } else if (this.f159a.s > i2) {
                this.f159a.s -= i4 >> 1;
            }
            if (this.f159a.t < i3) {
                this.f159a.t += i5;
            } else if (this.f159a.t > i3) {
                this.f159a.t -= i5;
            }
            this.bG = 2;
        } else if (i == 2 && this.bR == 4) {
            if (this.f159a.s < i2) {
                this.f159a.s += i4 >> 1;
            } else if (this.f159a.s > i2) {
                this.f159a.s -= i4 >> 1;
            }
            if (this.f159a.t < i3) {
                this.f159a.t += i5 >> 1;
            } else if (this.f159a.t > i3) {
                this.f159a.t -= i5 >> 1;
            }
            this.bG = 2;
        } else if (i == 16 && this.bR == 16) {
            this.bG = 2;
        } else {
            this.bG = 3;
        }
        ce = (cf * 60) / 10000;
        cj = (ck * 60) / 10000;
        ch = (this.bd - 12) - cj;
        if (this.bG == 2) {
            if (this.bP < this.bM) {
                this.bP++;
                ck += cl;
            }
            this.bk = 1;
        } else if (this.bG == 3) {
            if (this.bQ < this.bN) {
                this.bQ++;
                cf += cg;
            }
            this.bk = 2;
        }
        this.f162G = true;
        this.bH = 0;
        for (int i6 = 0; i6 < this.f161j.length; i6++) {
            if (this.f161j[i6] == null) {
                this.f161j[i6] = new int[2];
                this.f161j[i6][0] = this.bG - 2;
                this.f161j[i6][1] = 0;
                break;
            }
        }
        this.bG = 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final void m12a(int i) {
        if (this.f179i == null) {
            this.f179i = new String[]{c(121), c(122), c(123)};
        }
        this.f170d = null;
        defpackage.c.e();
        if (i != 3) {
            try {
                this.f170d = new f(0, 15);
            } catch (Exception unused) {
                return;
            }
        }
        if (i == 0) {
            this.f171D = new f(4, 15);
            this.f173f = new f(21, 15);
            f fVar = new f(3, 15);
            this.f174g = new f(22, 15);
            this.f175h = new f(22, 15);
            this.f176i = new f(22, 15);
            this.f172e = new f(23, 15);
            this.f171D.a(this.f179i, b, -1, i, true);
            this.f173f.a(defpackage.h.m35a(), 0);
            this.f172e.a(defpackage.h.m37b());
            int i2 = (c - ((this.f171D.o + this.f173f.o) + this.f172e.o)) / 3;
            this.f174g.a(defpackage.h.m33e(), (Image) null, (b >> 1) + (b >> 2), i2);
            this.f175h.a(defpackage.h.m31c(), (Image) null, (b >> 1) + (b >> 2), i2);
            this.f176i.a(defpackage.h.m30b(), (Image) null, (b >> 1) + (b >> 2), i2);
            fVar.n = b - this.f174g.n;
            fVar.o = i2 * 3;
            fVar.f216b = m18a(0);
            fVar.g = 0;
            fVar.h = 0;
            fVar.f = 0;
            int i3 = ac + this.f171D.o;
            this.f170d.a(this.f171D, V, ac, 1);
            this.f170d.a(fVar, ab, i3, 0);
            this.f170d.a(this.f174g, ab + (b >> 2), i3, 0);
            int i4 = i3 + this.f174g.o;
            this.f170d.a(this.f175h, ab + (b >> 2), i4, 0);
            int i5 = i4 + this.f175h.o;
            this.f170d.a(this.f176i, ab + (b >> 2), i5, 0);
            int i6 = i5 + this.f176i.o;
            this.f170d.a(this.f173f, V, i6, 1);
            this.f170d.a(this.f172e, V, i6 + this.f173f.o, 1);
            this.f173f.a(0, true);
            this.f172e.a(0, true);
            this.f170d.D = 5;
            this.f170d.f227f = false;
        } else if (i == 1) {
            this.f170d = new f(0, 15);
            f fVar2 = new f(24, 15);
            fVar2.a(defpackage.h.m36a(), defpackage.h.g(), c - this.f171D.o);
            this.f170d.a(this.f171D, V, ac, 1);
            this.f170d.a(fVar2, V, ac + this.f171D.o, 1);
        } else if (i == 2) {
            this.f177j = new f(1, 0);
            int i7 = c - this.f171D.o;
            String[] strArr = new String[defpackage.h.f237a.length];
            for (int i8 = 0; i8 < defpackage.h.f237a.length; i8++) {
                strArr[i8] = c(347 + defpackage.h.f237a[i8]);
            }
            this.f177j.a(strArr, 0, 0, b, i7, 0, 3);
            this.f170d.a(this.f171D, V, ac, 1);
            this.f170d.a(this.f177j, V, ac + this.f171D.o, 1);
        } else if (i == 3) {
            defpackage.c.e();
            String[] strArr2 = this.ad == 4 ? new String[]{c(8), c(11), c(9), c(10), c(4), c(3), c(12)} : new String[]{c(8), c(9), c(10), c(4), c(3), c(12)};
            defpackage.i.a(1);
            this.f178E = new f(1, 0);
            this.f178E.a(strArr2, 0, 0, this.f178E.n + (this.f178E.n >> 1), -1, 0, 3);
            this.f178E.a(V, W, 3);
            this.f178E.a(0, true);
            this.f178E.b(this);
            a((a) this.f178E);
        }
        if (i != 3) {
            this.f170d.b(this);
            this.f170d.a(1, true);
            a((a) this.f170d);
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private String m13e(int i) {
        if (defpackage.h.f237a[i] == -1) {
            return "";
        }
        int i2 = defpackage.h.f239a[defpackage.h.f237a[i]][5];
        int i3 = defpackage.h.f239a[defpackage.h.f237a[i]][6];
        int i4 = defpackage.h.f239a[defpackage.h.f237a[i]][7];
        int i5 = defpackage.h.f239a[defpackage.h.f237a[i]][8];
        int i6 = defpackage.h.f239a[defpackage.h.f237a[i]][9];
        int i7 = 0;
        int i8 = defpackage.h.f239a[defpackage.h.f237a[i]][10];
        int i9 = defpackage.h.f239a[defpackage.h.f237a[i]][12];
        int i10 = i8 == -1 ? -1 : 0;
        if (i2 == 1 || i2 == 2) {
            Vector vectorM36a = defpackage.h.m36a();
            for (int i11 = 0; i11 < vectorM36a.size(); i11++) {
                b bVar = (b) vectorM36a.elementAt(i11);
                if (i2 == bVar.f8a && i4 == bVar.c && (i5 == -1 || i5 == bVar.q)) {
                    i7++;
                }
            }
            if (i7 >= i6) {
                i7 = i6;
            }
            if (i5 != -1) {
                return new StringBuffer().append("\\").append(c(867)).append(":\\").append(c(151 + i5)).append(" ").append(c(i4 + (i2 == 1 ? 168 : 197))).append(" ").append(i7).append("/").append(i6).toString();
            }
            return new StringBuffer().append("\\").append(c(867)).append(":\\").append(c(i4 + (i2 == 1 ? 168 : 197))).append(" ").append(i7).append("/").append(i6).toString();
        }
        if (i2 != 3) {
            return "";
        }
        Vector vectorM37b = defpackage.h.m37b();
        for (int i12 = 0; i12 < vectorM37b.size(); i12++) {
            b bVar2 = (b) vectorM37b.elementAt(i12);
            if (i3 == bVar2.b && i4 == bVar2.c) {
                i7 = (bVar2.b == 9 || bVar2.b == 5) ? bVar2.m : i7 + 1;
            }
            if (i3 == bVar2.b && i8 == bVar2.c) {
                i10++;
            }
            if (i7 >= i6) {
                i7 = i6;
            }
            if (i10 >= i9) {
                i10 = i9;
            }
        }
        int i13 = 0;
        switch (i3) {
            case 1:
                i13 = 247;
                break;
            case 2:
                i13 = 258;
                break;
            case 3:
                i13 = 270;
                break;
            case 4:
                i13 = 280;
                break;
            case 5:
                i13 = 290;
                break;
            case 6:
                i13 = 332;
                break;
            case 7:
                i13 = 302;
                break;
            case 8:
                i13 = 307;
                break;
            case 9:
                i13 = 312;
                break;
        }
        return i8 == -1 ? new StringBuffer().append("\\").append(c(867)).append(":\\").append(c(i13 + i4)).append(" ").append(i7).append("/").append(i6).toString() : new StringBuffer().append("\\").append(c(867)).append(":\\").append(c(i13 + i4)).append(" ").append(i7).append("/").append(i6).append("\\").append(c(i13 + i8)).append(" ").append(i10).append(" / ").append(i9).toString();
    }

    public final void a(f fVar, Vector vector, int i) {
        b bVar = null;
        if (vector.size() > i) {
            bVar = (b) vector.elementAt(i);
        }
        if (bVar == null) {
            fVar.f222c = null;
            return;
        }
        fVar.f222c = new String[2];
        fVar.f222c[0] = bVar.f7a;
        if (bVar.k <= 0) {
            fVar.f222c[1] = null;
            return;
        }
        if (bVar.j == 3) {
            fVar.f222c[1] = new StringBuffer().append(defpackage.c.f25c[0]).append("(").append(bVar.k).append(")").toString();
        } else if (bVar.j == 4) {
            fVar.f222c[1] = new StringBuffer().append(defpackage.c.f28c).append("(+").append(bVar.k).append(")").toString();
        } else {
            fVar.f222c[1] = null;
        }
    }

    private void T() {
        this.f179i = defpackage.a.m3a(869, 875);
        this.f176i = null;
        this.f172e = null;
        this.f180F = new f(0, 15);
        this.f181G = new f(4, 15);
        this.f182H = new f(25, 15);
        this.f183I = new f(3, 15);
        this.f172e = new f(23, 15);
        this.f174g = new f(22, 15);
        this.f176i = new f(22, 15);
        b[] bVarArrA = defpackage.b.a(42, 47, false);
        Image[] imageArr = new Image[6];
        a(imageArr, defpackage.e.b[1], defpackage.e.f210e, 66, 71);
        for (int i = 0; i < imageArr.length; i++) {
            bVarArrA[i].a = imageArr[i];
        }
        this.f181G.a(this.f179i, b, -1, 0, true);
        this.f182H.a(bVarArrA);
        this.f172e.a(defpackage.h.m37b());
        this.f174g.a(defpackage.h.m33e(), (Image) null, b, defpackage.i.c + (defpackage.c.h * 2));
        this.f176i.a(defpackage.h.m30b(), (Image) null, b, defpackage.i.c + (defpackage.c.h * 2));
        int i2 = c - ((this.f181G.o + this.f172e.o) + (this.f174g.o * 2));
        int i3 = ac + this.f181G.o;
        this.f183I.a((String) null, m21a(bVarArrA[0]), b, i2 - this.f182H.o);
        this.f180F.a(this.f181G, V, ac, 1);
        this.f180F.a(this.f182H, V, i3, 1);
        this.f180F.a(this.f183I, V, i3 + this.f182H.o, 1);
        int i4 = i3 + i2;
        this.f180F.a(this.f172e, V, i4, 1);
        int i5 = i4 + this.f172e.o;
        this.f180F.a(this.f174g, V, i5, 1);
        this.f180F.a(this.f176i, V, i5 + this.f174g.o, 1);
        this.f180F.b(this.B);
        this.f180F.a(1, true);
        this.f172e.a(0, true);
        this.f180F.D = 1;
        this.f180F.f227f = false;
        a((a) this.f180F);
    }

    public final void handleVillageSubMenu(int i) {
        switch (i) {
            case 1:
            case 4:
            case 8:
            case 16:
                this.f187M = new f(0, 15);
                this.f188N = new f(26, 15);
                this.f176i = new f(22, 15);
                this.f176i.a(defpackage.h.m30b(), (Image) null, b, defpackage.i.c + (defpackage.c.h * 2));
                this.f188N.a(this.f123c, this.ct, this.f190g[az], defpackage.h.m36a(), c - this.f176i.o, 0, 0);
                int i2 = ac + (c - this.f176i.o);
                this.f187M.a(this.f188N, V, ac, 1);
                this.f187M.a(this.f176i, V, i2, 1);
                this.f187M.b(this.B);
                this.f188N.a(0, true);
                this.f187M.a(1, true);
                a((a) this.f187M);
                break;
            case 2:
                this.f176i = null;
                this.f172e = null;
                this.f184J = new f(0, 15);
                this.f185K = new f(25, 15);
                this.f186L = new f(3, 15);
                this.f172e = new f(23, 15);
                this.f174g = new f(22, 15);
                this.f176i = new f(22, 15);
                b[] bVarArrA = defpackage.b.a(102, 110, false);
                Image[] imageArr = new Image[9];
                a(imageArr, defpackage.e.b[1], defpackage.e.f210e, 33, 41);
                for (int i3 = 0; i3 < imageArr.length; i3++) {
                    bVarArrA[i3].a = imageArr[i3];
                }
                if (defpackage.h.f238b[16] != 3) {
                    b[] bVarArr = new b[bVarArrA.length - 3];
                    for (int i4 = 0; i4 < bVarArr.length; i4++) {
                        bVarArr[i4] = bVarArrA[i4];
                        bVarArr[i4].m = bVarArr[i4].g;
                    }
                    bVarArrA = bVarArr;
                }
                this.f185K.a(bVarArrA);
                this.f172e.a(defpackage.h.m37b());
                this.f174g.a(defpackage.h.m33e(), (Image) null, b, defpackage.i.c + (defpackage.c.h * 2));
                this.f176i.a(defpackage.h.m30b(), (Image) null, b, defpackage.i.c + (defpackage.c.h * 2));
                int i5 = c - (this.f172e.o + (this.f174g.o * 2));
                int i6 = ac;
                this.f186L.a((String) null, new String[]{bVarArrA[0].f7a, c(321 + bVarArrA[0].c), new StringBuffer().append("(").append(defpackage.c.f28c).append("+").append(bVarArrA[0].k).append(")").toString(), new StringBuffer().append(c(852)).append(":").append(bVarArrA[0].h).toString()}, b, i5 - this.f185K.o);
                this.f184J.a(this.f185K, V, i6, 1);
                this.f184J.a(this.f186L, V, i6 + this.f185K.o, 1);
                int i7 = i6 + i5;
                this.f184J.a(this.f172e, V, i7, 1);
                int i8 = i7 + this.f172e.o;
                this.f184J.a(this.f174g, V, i8, 1);
                this.f184J.a(this.f176i, V, i8 + this.f174g.o, 1);
                this.f184J.b(this.B);
                this.f184J.a(1, true);
                this.f172e.a(0, true);
                this.f184J.D = 0;
                this.f184J.f227f = false;
                a((a) this.f184J);
                break;
        }
    }

    private void a(f fVar) {
        this.f191P = new f(0, 15);
        this.Q = new f(28, 15);
        this.R = new f(3, 15);
        int height = this.f93h.getHeight() + ((U - this.f93h.getHeight()) / 20);
        int i = T - (T / 10);
        int height2 = (U - this.f93h.getHeight()) - ((U - this.f93h.getHeight()) / 10);
        this.Q.a(defpackage.h.f240a, 0, this.f93h.getHeight());
        this.R.a((String) null, a(m19b(0), i - 10, 1), i, height2);
        this.f191P.a(this.Q, V, this.f93h.getHeight() >> 1, 3);
        this.f191P.a(this.R, V, height, 17);
        this.f191P.b(fVar);
        a((a) this.f191P);
    }

    private void showSaveSlotMenu(String str) {
        int i = str.equals(c(9)) ? 2 : 3;
        f192c = str;
        this.f194k = new f(0, 15);
        f fVar = new f(3, 0);
        fVar.a((String) null, str, b, c - 165);
        this.f196a = new f[i];
        int i2 = (c - fVar.o) / i;
        this.f194k.a(fVar, V, ac, 1);
        int i3 = ac + fVar.o;
        for (int i4 = 0; i4 < i; i4++) {
            this.f196a[i4] = new f(3, 0);
            this.f196a[i4].a((String) null, f193j[i4], b, i2);
            this.f196a[i4].f226e = true;
            this.f194k.a(this.f196a[i4], V, i3, 1);
            this.f196a[i4].a(0, true);
            i3 += i2;
        }
        a aVar = this;
        if (this.f170d != null) {
            aVar = this.f170d;
        } else if (this.f178E != null) {
            aVar = this.f178E;
        }
        this.f194k.b(aVar);
        this.f194k.D = 1;
        this.f194k.f227f = false;
        a((a) this.f194k);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m14a(int i, int i2, int i3, int i4, int i5, int i6) {
        String string = new StringBuffer().append(c(127)).append(":").append(i2).append(" / ").append(c(125)).append(":").append(i3).toString();
        if (i == 2) {
            string = new StringBuffer().append(c(16)).append("\\").append(string).toString();
        }
        return string;
    }

    private void n(int i) {
        f202k = true;
        try {
            if (f199Q == 0) {
                f198a = null;
                f198a = defpackage.a.a("fishsave", i);
                S = 20;
                f199Q = 1;
            } else if (f199Q == 1) {
                f197a = null;
                f197a = new DataInputStream(new ByteArrayInputStream(f198a));
                this.ad = a(f197a);
                aA = a(f197a);
                az = a(f197a);
                defpackage.h.r = a(f197a);
                defpackage.h.m = a(f197a);
                defpackage.h.n = a(f197a);
                defpackage.h.o = a(f197a);
                az = az;
                defpackage.h.t = a(f197a);
                defpackage.h.s = a(f197a);
                defpackage.h.p = a(f197a);
                defpackage.h.u = a(f197a);
                defpackage.h.f(a(f197a));
                defpackage.h.w = a(f197a);
                defpackage.h.y = a(f197a);
                defpackage.h.f251b = new b[10];
                defpackage.h.f250d = new int[5];
                for (int i2 = 0; i2 < defpackage.h.f250d.length; i2++) {
                    defpackage.h.f250d[i2] = a(f197a);
                }
                S = 30;
                f199Q = 2;
            } else if (f199Q == 2) {
                for (int i3 = 0; i3 < defpackage.h.f251b.length; i3++) {
                    int iA = a(f197a);
                    if (iA == 1) {
                        int iA2 = a(f197a);
                        int iA3 = a(f197a);
                        int iA4 = a(f197a);
                        int iA5 = a(f197a);
                        b bVarA = defpackage.b.a(iA2, iA3, iA4, false);
                        bVarA.q = iA5;
                        bVarA.r = 0;
                        bVarA.f14b = bVarA.f7a;
                        defpackage.h.f251b[i3] = bVarA;
                    } else if (iA == 0) {
                        defpackage.h.f251b[i3] = null;
                    }
                }
                S = 50;
                f199Q = 3;
            } else if (f199Q == 3) {
                defpackage.h.f249b = new Vector(18, 0);
                int iA6 = a(f197a);
                for (int i4 = 0; i4 < iA6; i4++) {
                    int iA7 = a(f197a);
                    int iA8 = a(f197a);
                    int iA9 = a(f197a);
                    int iA10 = a(f197a);
                    b bVarA2 = defpackage.b.a(iA7, iA8, iA9, a(f197a) == 1);
                    bVarA2.m = iA10;
                    defpackage.h.f249b.addElement(bVarA2);
                }
                defpackage.h.f246a = new b[6];
                defpackage.h.f247c = new int[6];
                for (int i5 = 0; i5 < defpackage.h.f246a.length; i5++) {
                    int iA11 = a(f197a);
                    if (iA11 > -1) {
                        int iA12 = a(f197a);
                        int iA13 = a(f197a);
                        int iA14 = a(f197a);
                        boolean z = a(f197a) == 1;
                        defpackage.h.f247c[i5] = a(f197a);
                        b bVarA3 = defpackage.b.a(iA11, iA12, iA13, z);
                        bVarA3.m = iA14;
                        defpackage.h.f246a[i5] = bVarA3;
                    }
                }
                defpackage.h.t -= defpackage.h.f();
                defpackage.h.f248a = new Vector(defpackage.h.f246a[5].k, 0);
                int iA15 = a(f197a);
                for (int i6 = 0; i6 < iA15; i6++) {
                    int iA16 = a(f197a);
                    int iA17 = a(f197a);
                    int iA18 = a(f197a);
                    int iA19 = a(f197a);
                    int iA20 = a(f197a);
                    b bVarA4 = defpackage.b.a(iA16, iA17, iA18, false);
                    bVarA4.q = iA19;
                    bVarA4.r = iA20;
                    bVarA4.f14b = new StringBuffer().append(c(145 + iA19)).append(bVarA4.f7a).append(" (").append(Integer.toString(bVarA4.r / 100)).append(".").append(Integer.toString((bVarA4.r / 10) % 10)).append(Integer.toString(bVarA4.r % 10)).append("cm)").toString();
                    defpackage.h.f248a.addElement(bVarA4);
                }
                S = 70;
                f199Q = 4;
            } else if (f199Q == 4) {
                defpackage.h.f237a = new int[5];
                defpackage.h.f238b = new int[30];
                defpackage.h.f240a = new boolean[39];
                for (int i7 = 0; i7 < defpackage.h.f240a.length; i7++) {
                    defpackage.h.f240a[i7] = a(f197a) == 1;
                }
                for (int i8 = 0; i8 < defpackage.h.f237a.length; i8++) {
                    defpackage.h.f237a[i8] = a(f197a);
                }
                for (int i9 = 0; i9 < defpackage.h.f238b.length; i9++) {
                    defpackage.h.f238b[i9] = a(f197a);
                }
                defpackage.h.f235a = false;
                defpackage.h.f236b = false;
                defpackage.h.v = 2;
                if (f197a != null) {
                    f197a.close();
                    f197a = null;
                }
                f198a = null;
                S = 80;
                f199Q = 5;
            } else if (f199Q == 5) {
                InputStream inputStreamA = defpackage.a.a("/quest.dat");
                inputStreamA.skip(7L);
                int iA21 = defpackage.a.a(inputStreamA);
                int iA22 = defpackage.a.a(inputStreamA);
                defpackage.h.f239a = new int[iA21][iA22];
                for (int i10 = 0; i10 < iA21; i10++) {
                    for (int i11 = 0; i11 < iA22; i11++) {
                        defpackage.h.f239a[i10][i11] = defpackage.a.a(inputStreamA);
                    }
                }
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                S = 100;
                f199Q = 6;
            } else if (f199Q == 6) {
                f200j = false;
                f198a = null;
                if (this.ad == 3) {
                    boolean z2 = aA == 1;
                    j(0);
                    if (z2) {
                        aA = 1;
                        j(aA);
                    }
                } else {
                    if (this.ad == 4) {
                        f200j = true;
                        f50c = false;
                        f199Q = 0;
                        this.aC = defpackage.h.r;
                        System.gc();
                        return;
                    }
                    if (this.ad == 4096) {
                        k(az);
                    }
                }
                b();
                f50c = false;
                f49b = false;
                S = 100;
                f202k = false;
                f199Q = 0;
            }
        } catch (Exception unused) {
        }
        System.gc();
    }

    private boolean a(b bVar, boolean z) {
        boolean z2 = false;
        byte b2 = -1;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = 0;
        switch (bVar.c) {
            case 0:
                b2 = 1;
                i = 4;
                i2 = 2;
                i3 = 2;
                break;
            case 1:
                b2 = 1;
                i = 2;
                i2 = 0;
                i3 = 4;
                break;
            case 2:
                b2 = 1;
                i = 11;
                i2 = 2;
                i3 = 2;
                break;
            case 3:
                b2 = 1;
                i = 18;
                i2 = 0;
                i3 = 1;
                break;
            case 4:
                b2 = 1;
                i = 19;
                i2 = 0;
                i3 = 1;
                break;
            case 5:
                b2 = 1;
                i = 26;
                i2 = 2;
                i3 = 1;
                break;
            case 6:
                b2 = 3;
                i2 = 8;
                i = 0;
                i3 = 1;
                break;
            case 7:
                b2 = 3;
                i2 = 8;
                i = 1;
                i3 = 1;
                break;
            case 8:
                b2 = 3;
                i2 = 8;
                i = 2;
                i3 = 1;
                break;
        }
        if (b2 == 1) {
            Vector vectorM36a = defpackage.h.m36a();
            int size = vectorM36a.size();
            for (int i5 = 0; i5 < size; i5++) {
                b bVar2 = (b) vectorM36a.elementAt(i5);
                if (bVar2.c == i && bVar2.q == i2) {
                    i4++;
                }
            }
        } else {
            Vector vectorM37b = defpackage.h.m37b();
            int size2 = vectorM37b.size();
            for (int i6 = 0; i6 < size2; i6++) {
                b bVar3 = (b) vectorM37b.elementAt(i6);
                if (bVar3.c == i && bVar3.b == i2) {
                    i4++;
                }
            }
        }
        if (i4 >= i3) {
            z2 = true;
            if (z) {
                if (b2 == 1) {
                    Vector vectorM36a2 = defpackage.h.m36a();
                    int size3 = vectorM36a2.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        b bVar4 = (b) vectorM36a2.elementAt(i7);
                        if (bVar4.c == i && bVar4.q == i2 && i3 > 0) {
                            vectorM36a2.removeElement(bVar4);
                            i7--;
                            size3--;
                            i3--;
                        }
                        i7++;
                    }
                } else {
                    Vector vectorM37b2 = defpackage.h.m37b();
                    int size4 = vectorM37b2.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        b bVar5 = (b) vectorM37b2.elementAt(i8);
                        if (bVar5.c == i && bVar5.b == i2 && i3 > 0) {
                            vectorM37b2.removeElement(bVar5);
                            i8--;
                            size4--;
                            i3--;
                        }
                        i8++;
                    }
                }
            }
        }
        return z2;
    }

    private f a(int i, String str, String str2, Image image, int i2, int i3, int i4) {
        f201R = i;
        f fVar = new f(2, 0);
        if (i == 828 || (i >= 812 && i <= 827)) {
            fVar.f221d = true;
        }
        fVar.a(str, str2, i3, i4, image);
        fVar.a(V, i2, 17);
        fVar.a(0, true);
        a((a) fVar);
        if (f201R == 118) {
            defpackage.c.b = 1;
        } else {
            defpackage.c.b = 7;
        }
        return fVar;
    }

    private f a(String str, String str2, int i, int i2, a aVar) {
        f fVarA = a(5, 0, str, str2, i, 3, i2, 0, aVar, -1, false, true, true);
        fVarA.b = 5078174;
        fVarA.c = 13362422;
        fVarA.d = 1391446;
        defpackage.c.b = 4;
        return fVarA;
    }

    public final f a(String str, String str2, int i, a aVar, int i2, boolean z) {
        f fVarA = a(3, 0, str, str2, i, 3, 16777215, 1002082, aVar, i2, false, true, z);
        if (fVarA.f222c.length < 2) {
            fVarA.o += defpackage.i.c + defpackage.c.h;
        }
        fVarA.b = 6596805;
        fVarA.c = 13297651;
        fVarA.d = 1002082;
        defpackage.c.b = 5;
        return fVarA;
    }

    private f a(String str, String str2, int i, a aVar, int i2) {
        f fVarA = a(3, 0, str, str2, i, 3, 16777215, -1, aVar, i2, false, true, true);
        if (fVarA.f222c.length < 2) {
            fVarA.o += defpackage.i.c + defpackage.c.h;
        }
        fVarA.b = 5078174;
        fVarA.c = 13362422;
        fVarA.d = 1391446;
        defpackage.c.b = 5;
        return fVarA;
    }

    private f a(int i, int i2, String str, String str2, int i3, int i4, int i5, int i6, a aVar, int i7, boolean z, boolean z2, boolean z3) {
        f fVar = new f(i, i2);
        fVar.a(str, str2, b, -1);
        fVar.a(V, i3, i4);
        fVar.a(0, z);
        fVar.a(1, z2);
        fVar.B = i7;
        fVar.f212a = i5;
        fVar.f215b = aVar;
        fVar.q = 0;
        if (z3) {
            a((a) fVar);
        }
        System.gc();
        return fVar;
    }

    public final void a(f fVar, int i, String str, int i2) {
        if (fVar != null) {
            a(fVar, i, i2);
        }
        if (str == null || i2 != 0) {
            return;
        }
        if (str.equals(c(2))) {
            r();
            a(this);
            return;
        }
        if (str.equals(c(9))) {
            a(str);
            return;
        }
        if (str.equals(c(10))) {
            defpackage.c.b = 3;
            a(str);
            return;
        }
        if (str.equals(c(3))) {
            defpackage.c.b = 3;
            String[] strArr = {c(34), c(35), c(36)};
            this.u = new f(0, 15);
            if (f54c != null) {
                this.v = new f(3, 15);
                this.v.g = this.v.n >> 1;
                this.v.h = this.v.o >> 1;
                this.v.f = 3;
            } else {
                this.v = new f(3, 0);
                this.v.a((String) null, str, b, -1);
            }
            this.w = new f(1, 0);
            this.w.a(strArr, V, aa, b, -1, 3, 0);
            int i3 = ac + ((c - (this.v.o + this.w.o)) >> 1) + this.v.o;
            this.u.a(this.w, Z, i3, 17);
            this.u.a(this.v, Z, i3 - this.v.o, 17);
            this.u.f227f = true;
            if (this.f178E != null) {
                this.u.b(this.f178E);
            } else {
                this.u.b(this);
            }
            this.w.a(0, true);
            a((a) this.u);
            return;
        }
        if (str.equals(c(4))) {
            a aVar = this;
            this.s = new f(0, 15);
            this.t = new f(3, 0);
            this.t.a((String) null, str, b, -1);
            this.f62r = new f(6, 0);
            this.f62r.a(b, this);
            int i4 = W - ((this.f62r.o + this.t.o) / 2);
            this.s.a(this.f62r, Z, i4 + this.t.o, 17);
            this.s.a(this.t, Z, i4, 17);
            if (this.f170d != null) {
                aVar = this.f170d;
            } else if (this.f178E != null) {
                aVar = this.f178E;
            }
            this.f62r.b(aVar);
            a((a) this.s);
            return;
        }
        if (str.equals(c(5))) {
            this.f59o = new f(0, 15);
            this.f61q = new f(3, 0);
            this.f61q.a((String) null, str, b, -1);
            defpackage.c.b = 5;
            this.f60p = new f(3, 15);
            this.f60p.a((String) null, c(39), b, c - this.f61q.o);
            this.f60p.f222c[1] = new StringBuffer().append(this.f60p.f222c[1]).append(" ").append(defpackage.c.f20a.getAppProperty("MIDlet-Version")).toString();
            int i5 = ac;
            this.f59o.a(this.f60p, Z, i5 + this.f61q.o, 17);
            this.f59o.a(this.f61q, Z, i5, 17);
            this.f59o.b(this);
            a((a) this.f59o);
            return;
        }
        if (str.equals(c(6))) {
            defpackage.c.e();
            return;
        }
        if (str.equals(c(7)) && this.ad == 1) {
            f66e = false;
            this.f57m = a((String) null, c(116), W, 16777215, this);
            this.f57m.q = 1;
            return;
        }
        if (str.equals(c(12))) {
            this.f58n = a((String) null, c(117), W, 16777215, this.f178E);
            this.f58n.q = 1;
            this.f58n.b(this);
            a((a) this.f58n);
            return;
        }
        if (str.equals(c(22))) {
            c();
            if (defpackage.h.f235a || defpackage.h.f236b) {
                a(this);
                if (this.aB != -1) {
                    this.aB -= 90;
                    return;
                }
                return;
            }
            String strM15a = m15a();
            defpackage.c.b = 5;
            this.C.a(f47a, strM15a, this.m, this.n);
            this.C.a(1, true);
            a((a) this.C);
            return;
        }
        if (str.equals(c(27))) {
            i(this.ae);
            a(fVar.f215b);
            return;
        }
        if (str.equals(c(23))) {
            a(this);
            this.aC = 0;
            this.aB = -1;
            return;
        }
        if (str.equals(c(25))) {
            p();
            a(this);
            return;
        }
        if (str.equals(c(28))) {
            defpackage.h.f(100);
            a((String) null, c(84), this.f93h.getHeight() >> 1, this.B, 2000);
            return;
        }
        if (str.equals(c(26))) {
            a(this.B);
            return;
        }
        if (str.equals(c(8))) {
            a(this);
            this.f178E = null;
            defpackage.g.f234a = false;
            defpackage.c.e();
            System.gc();
            return;
        }
        if (str.equals(c(11))) {
            f45a = true;
            this.f167c = a((String) null, c(111), W, 16777215, this);
            this.f167c.q = 1;
            this.f167c.f215b = this;
            a((a) this.f167c);
            return;
        }
        if (str.equals(c(24))) {
            if (this.G == 512) {
                T();
                return;
            }
            if (this.G == 1 || this.G == 8 || ((this.G == 2 && defpackage.h.f238b[13] == 3) || ((this.G == 4 && defpackage.h.f238b[15] == 3) || (this.G == 16 && defpackage.h.f238b[20] == 3)))) {
                b(this.G);
            } else {
                a((a) this.B);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final String m15a() {
        String strC = null;
        if (this.G >= 256 && this.G != 4096) {
            strC = c(defpackage.a.m2a(841, 848));
        } else if (this.G < 256) {
            strC = c(defpackage.a.m2a(829, 836));
        }
        return strC;
    }

    private void a(f fVar, int i, int i2) {
        b[] bVarArrA;
        if (fVar.j == 2) {
            if (defpackage.h.f235a && this.g == 3 && !this.f52d) {
                a((String) null, new StringBuffer().append(c(347 + defpackage.h.d)).append("\\").append(c(115)).toString(), this.f93h.getHeight(), 16777215, fVar).q = 1;
            } else {
                a(this);
                System.gc();
            }
            this.f168h = false;
            return;
        }
        if (fVar.j == 5) {
            if (i2 == 3) {
                boolean z = false;
                if (defpackage.h.f235a) {
                    defpackage.c.e();
                    this.g = 1;
                    fVar.f215b = this;
                } else if (fVar == this.f57m) {
                    defpackage.a.a.b();
                } else if (fVar == this.f58n) {
                    fVar.f215b = this;
                    m();
                } else if (fVar == this.f166b) {
                    if (defpackage.h.m == 0) {
                        this.N = 5;
                    }
                } else if (fVar == this.f167c) {
                    i(0);
                    az = 3;
                } else if (fVar.f215b == this.f184J) {
                    b bVar = (b) this.f185K.f230b.elementAt(this.f185K.q);
                    b bVarA = defpackage.b.a(bVar.f8a, bVar.b, bVar.c, true);
                    bVarA.m = bVarA.g;
                    if (defpackage.h.c(bVarA)) {
                        defpackage.h.c(bVarA.h * (-1));
                        a(bVarA, true);
                    } else {
                        z = true;
                    }
                    this.f176i.a(defpackage.h.m30b(), this.f176i.f216b, b, this.f176i.o);
                } else if (fVar.f215b == this.f180F) {
                    f fVar2 = (f) ((f) fVar.f215b).f225a.elementAt(i);
                    if (fVar2 == this.f182H) {
                        b bVar2 = (b) this.f182H.f230b.elementAt(this.f182H.q);
                        b bVarA2 = defpackage.b.a(bVar2.f8a, bVar2.b, bVar2.c, true);
                        bVarA2.m = bVarA2.g;
                        if (bVarA2.b == 6) {
                            defpackage.h.m34a(bVarA2);
                            defpackage.h.c(bVarA2.h * (-1));
                            this.f174g.a(defpackage.h.m33e(), this.f174g.f216b, b, this.f174g.o);
                            this.f176i.a(defpackage.h.m30b(), this.f176i.f216b, b, this.f176i.o);
                        } else if (bVarA2.b == 7) {
                            defpackage.h.w = bVarA2.j;
                            defpackage.h.y = bVarA2.k;
                            defpackage.h.c(bVarA2.h * (-1));
                            this.f174g.a(defpackage.h.m33e(), this.f174g.f216b, b, this.f174g.o);
                            this.f176i.a(defpackage.h.m30b(), this.f176i.f216b, b, this.f176i.o);
                        } else if (defpackage.h.c(bVarA2)) {
                            defpackage.h.c(bVarA2.h * (-1));
                            this.f174g.a(defpackage.h.m33e(), this.f174g.f216b, b, this.f174g.o);
                            this.f176i.a(defpackage.h.m30b(), this.f176i.f216b, b, this.f176i.o);
                        } else {
                            z = true;
                        }
                    } else if (fVar2 == this.f172e) {
                        b bVar3 = (b) defpackage.h.m37b().elementAt(this.f172e.q);
                        defpackage.h.m39b(bVar3);
                        if (bVar3.b == 5) {
                            defpackage.h.c(bVar3.i * bVar3.m);
                        } else {
                            defpackage.h.c(bVar3.i);
                        }
                        this.f174g.a(defpackage.h.m33e(), this.f174g.f216b, b, this.f174g.o);
                        this.f176i.a(defpackage.h.m30b(), this.f176i.f216b, b, this.f176i.o);
                    }
                    a(this.f172e, defpackage.h.m37b(), this.f172e.q);
                } else if (fVar == this.f195l) {
                    d(this.f194k.D - 1);
                }
                if (z) {
                    fVar.f215b = a((String) null, c(85), W, fVar.f215b, 2000, false);
                }
            } else if (i2 == 2) {
                if (defpackage.h.f235a) {
                    this.g = 2;
                    f205l = true;
                    f fVarA = a(118, c(this.i), c(118), (Image) null, this.o, this.m, this.n);
                    defpackage.c.b = 1;
                    fVar.f215b = fVarA;
                } else if (fVar == this.f166b) {
                    if (defpackage.h.m == 0) {
                        defpackage.h.m = 99;
                        this.N = 18;
                    } else {
                        defpackage.h.m = 0;
                        this.N = 0;
                        i(0);
                    }
                } else if (fVar == this.f58n) {
                    fVar.f215b = this.f178E;
                } else if (fVar == this.f167c) {
                    if (f45a) {
                        fVar.f215b = this.f178E;
                    }
                } else if (fVar == this.f57m) {
                    f66e = true;
                }
            }
            a(fVar.f215b);
            this.f166b = null;
            this.f57m = null;
            this.f58n = null;
            this.f167c = null;
            this.f59o = null;
            this.f60p = null;
            this.f61q = null;
            this.f195l = null;
            System.gc();
            return;
        }
        if (this.f196a != null) {
            int i3 = this.f194k.D - 1;
            if (fVar == this.f196a[i3] && i2 == 0) {
                String str = this.f196a[i3].f222c[0];
                if (f192c.equals(c(9))) {
                    defpackage.c.m10a(1);
                    if (str.equals(c(29))) {
                        d(i3);
                    } else {
                        this.f195l = a((String) null, c(120), W, 16777215, this.f194k);
                    }
                } else if (f192c.equals(c(10)) && !str.equals(c(29))) {
                    f54c = null;
                    this.f53c = null;
                    k();
                    a(-1, false, -1);
                    a(false, 0);
                    D();
                    b(false, -1);
                    c(-1, false, aA);
                    defpackage.h.f251b = null;
                    defpackage.h.f250d = null;
                    defpackage.h.f249b = null;
                    defpackage.h.f246a = null;
                    defpackage.h.f247c = null;
                    defpackage.h.f248a = null;
                    defpackage.h.f237a = null;
                    defpackage.h.f238b = null;
                    defpackage.h.f240a = null;
                    defpackage.h.f239a = (int[][]) null;
                    f49b = true;
                    f50c = true;
                    f = i3;
                    a(this);
                    System.gc();
                }
            }
        }
        if (fVar == this.f59o) {
            this.f59o = null;
            this.f60p = null;
            this.f61q = null;
            defpackage.c.b = 1;
            return;
        }
        if (fVar == this.s || fVar == this.f62r) {
            if (i2 == 1) {
                for (int i4 = 0; i4 < this.f62r.f232a.length; i4++) {
                    defpackage.c.f19a[i4] = this.f62r.f232a[i4];
                }
                h();
                this.f62r = null;
                this.s = null;
                this.t = null;
                return;
            }
            return;
        }
        if (fVar == this.u) {
            this.u = null;
            this.w = null;
            this.v = null;
            this.x = null;
            this.y = null;
            this.z = null;
            this.A = null;
            return;
        }
        if (fVar == this.w) {
            if (i2 == 0) {
                defpackage.c.m10a(1);
                defpackage.c.b = 5;
                this.x = null;
                this.y = null;
                this.z = null;
                this.A = null;
                String[] strArr = null;
                int i5 = 0;
                if (i == 0) {
                    strArr = new String[1];
                    for (int i6 = 0; i6 < strArr.length; i6++) {
                        strArr[i6] = c(42);
                    }
                    i5 = 43;
                } else if (i == 1) {
                    strArr = new String[7];
                    for (int i7 = 0; i7 < strArr.length; i7++) {
                        strArr[i7] = new StringBuffer().append(c(44 + i7)).append("(").append(i7 + 1).append("/").append(strArr.length).append(")").toString();
                    }
                    i5 = 51;
                } else if (i == 2) {
                    strArr = new String[12];
                    for (int i8 = 0; i8 < strArr.length; i8++) {
                        strArr[i8] = new StringBuffer().append(c(58 + i8)).append("(").append(i8 + 1).append("/").append(strArr.length).append(")").toString();
                    }
                    i5 = 70;
                }
                this.x = new f(0, 15);
                this.y = new f(4, 15);
                this.z = new f(3, 0);
                this.y.a(strArr, b, -1, 0, false);
                this.z.a((String) null, c(i5), b, (c - this.v.o) - this.y.o);
                int i9 = ac + this.v.o + this.y.o;
                if (i < 4) {
                    this.x.a(this.z, Z, i9, 17);
                } else {
                    this.x.a(this.A, Z, i9, 17);
                }
                this.x.a(this.y, Z, ac + this.v.o, 17);
                this.x.a(this.v, Z, ac, 17);
                this.x.f227f = true;
                this.x.a(0, false);
                this.x.b(this.u);
                a((a) this.x);
                return;
            }
            return;
        }
        if (fVar == this.x) {
            defpackage.c.b = 3;
            this.x = null;
            this.y = null;
            this.z = null;
            this.v.a(Z, ac + ((c - (this.v.o + this.w.o)) >> 1), 17);
            return;
        }
        if (fVar == this.y) {
            if (i2 == 2 || i2 == 3) {
                int i10 = this.w.q;
                int i11 = i;
                if (i10 == 1) {
                    i11 += 51;
                } else if (i10 == 2) {
                    i11 += 70;
                } else if (i10 == 3) {
                    i11 += 39;
                }
                if (i10 < 4 && i10 != 0) {
                    this.z.a((String) null, c(i11), b, (c - this.v.o) - this.y.o);
                }
                this.x.j();
                return;
            }
            return;
        }
        if (fVar == this.f178E) {
            if (i2 == 1) {
                a(this);
                this.f178E = null;
                defpackage.c.e();
                defpackage.g.f234a = false;
                System.gc();
                return;
            }
            return;
        }
        if (fVar == this.f170d) {
            if (i2 == 1) {
                this.f179i = null;
                this.f171D = null;
                this.f172e = null;
                this.f173f = null;
                this.f170d = null;
                this.f174g = null;
                this.f175h = null;
                this.f176i = null;
                defpackage.c.e();
                System.gc();
                return;
            }
            return;
        }
        if (fVar == this.f171D) {
            if (i2 == 2 || i2 == 3) {
                m12a(i);
                this.f170d.j();
                return;
            }
            return;
        }
        if (fVar == this.f177j) {
            if (i2 == 0) {
                String string = new StringBuffer().append(c(378 + defpackage.h.f237a[i])).append(m13e(i)).toString();
                String string2 = string;
                if (string.length() < 10) {
                    string2 = new StringBuffer().append(string2).append("\\").toString();
                }
                a(this.f177j.f222c[i], string2, W, this.f170d, 2000000);
                return;
            }
            return;
        }
        if (fVar == this.f173f) {
            if (i2 == 2 || i2 == 3) {
                a(this.f173f, this.f173f.f230b, i);
                this.f170d.j();
                return;
            }
            if (i2 == 0) {
                int[] iArr = {1, 0, 4, 2, 3};
                b[] bVarArrM35a = defpackage.h.m35a();
                b bVar4 = bVarArrM35a[iArr[i]];
                if (bVar4 != null) {
                    defpackage.c.m10a(1);
                    if (!defpackage.h.c(bVar4)) {
                        a((String) null, c(85), W, (a) this.f170d, 2000, true);
                        return;
                    }
                    bVarArrM35a[iArr[i]] = null;
                    defpackage.h.f247c[iArr[i]] = 0;
                    this.f173f.a(defpackage.h.m35a(), i);
                    this.f174g.a(defpackage.h.m33e(), (Image) null, this.f174g.n, this.f174g.o);
                    this.f170d.j();
                    return;
                }
                return;
            }
            return;
        }
        if (fVar == this.f172e) {
            if (i2 == 2 || i2 == 3) {
                a(this.f172e, defpackage.h.m37b(), i);
                if (this.f170d != null) {
                    this.f170d.j();
                }
                if (this.f180F != null) {
                    this.f180F.j();
                }
                if (this.f184J != null) {
                    this.f184J.j();
                    return;
                }
                return;
            }
            if (i2 != 0 || defpackage.h.m37b().size() <= i) {
                return;
            }
            defpackage.c.m10a(1);
            boolean z2 = false;
            b bVar5 = (b) defpackage.h.m37b().elementAt(i);
            if (this.f180F != null) {
                String string3 = new StringBuffer().append(bVar5.f7a).append("\\").append(defpackage.c.f26a).append(":").toString();
                a((String) null, bVar5.b == 5 ? new StringBuffer().append(string3).append(bVar5.i * bVar5.m).append(c(114)).toString() : new StringBuffer().append(string3).append(bVar5.i).append(c(114)).toString(), W, 16777215, this.f180F).q = this.f180F.D;
            } else if (this.f170d != null) {
                boolean z3 = true;
                b bVarM34a = null;
                if (bVar5.b >= 1 && bVar5.b <= 5) {
                    bVarM34a = defpackage.h.m34a(bVar5);
                    if (bVar5.b != 5) {
                        bVar5.m--;
                    }
                    this.f173f.a(defpackage.h.m35a(), this.f173f.q);
                } else if (bVar5.b == 9) {
                    if (bVar5.j == 3) {
                        defpackage.h.e(bVar5.k);
                    } else if (bVar5.j == 4) {
                        defpackage.h.g(bVar5.k);
                    }
                    bVar5.m--;
                    if (bVar5.m > 0) {
                        z3 = false;
                    }
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (z3) {
                    defpackage.h.m37b().removeElementAt(i);
                }
                if (bVarM34a != null) {
                    defpackage.h.m37b().insertElementAt(bVarM34a, i);
                }
                a(this.f172e, defpackage.h.m37b(), i);
                this.f174g.a(defpackage.h.m33e(), (Image) null, this.f174g.n, this.f174g.o);
                this.f175h.a(defpackage.h.m31c(), (Image) null, this.f174g.n, this.f174g.o);
                this.f176i.a(defpackage.h.m30b(), (Image) null, this.f174g.n, this.f174g.o);
            }
            if (z2) {
                a((String) null, c(98), W, (a) this.f170d, 2000, true);
                return;
            }
            if (this.f170d != null) {
                this.f170d.j();
            }
            if (this.f180F != null) {
                this.f180F.j();
                return;
            }
            return;
        }
        if (fVar == this.f180F) {
            if (i2 == 1) {
                this.f179i = null;
                this.f180F = null;
                this.f181G = null;
                this.f182H = null;
                this.f183I = null;
                this.f172e = null;
                this.f174g = null;
                this.f176i = null;
                System.gc();
                return;
            }
            return;
        }
        if (fVar == this.f181G) {
            if (i2 == 3 || i2 == 2) {
                int[] iArr2 = {42, 47, 52, 57, 67, 68, 76, 77, 78, 80, 99, 101, 89, 92};
                if (i == 4) {
                    b[] bVarArr = new b[4];
                    bVarArrA = bVarArr;
                    bVarArr[0] = defpackage.b.a(78, false);
                    bVarArrA[1] = defpackage.b.a(79, false);
                    bVarArrA[2] = defpackage.b.a(80, false);
                    bVarArrA[3] = defpackage.b.a(84, false);
                } else if (i == 6) {
                    bVarArrA = new b[6];
                    for (int i12 = 0; i12 < 4; i12++) {
                        bVarArrA[i12] = defpackage.b.a(89 + i12, false);
                    }
                    bVarArrA[4] = defpackage.b.a(96, false);
                    bVarArrA[5] = defpackage.b.a(97, false);
                } else {
                    bVarArrA = defpackage.b.a(iArr2[i * 2], iArr2[(i * 2) + 1], false);
                }
                byte[] bArr = {66, 71, 55, 60, 31, 32, 49, 50, 9, 11, 21, 23, 0, 3};
                byte b2 = bArr[i << 1];
                byte b3 = bArr[(i << 1) + 1];
                Image[] imageArr = new Image[(b3 - b2) + 1];
                a(imageArr, defpackage.e.b[1], defpackage.e.f210e, b2, b3);
                for (int i13 = 0; i13 < imageArr.length; i13++) {
                    bVarArrA[i13].a = imageArr[i13];
                }
                if (i == 4) {
                    bVarArrA[3].a = defpackage.a.d(15);
                } else if (i == 6) {
                    bVarArrA[4].a = defpackage.a.d(7);
                    bVarArrA[5].a = defpackage.a.d(8);
                }
                this.f182H.a(bVarArrA);
                this.f183I.a((String) null, m21a(bVarArrA[0]), b, this.f183I.o);
                this.f180F.j();
                return;
            }
            return;
        }
        if (fVar == this.f182H) {
            if (i2 == 3 || i2 == 2) {
                this.f183I.a((String) null, m21a((b) this.f182H.f230b.elementAt(i)), b, this.f183I.o);
                this.f183I.j();
                return;
            }
            if (i2 == 0) {
                b bVar6 = (b) this.f182H.f230b.elementAt(i);
                boolean z4 = false;
                if (bVar6.b == 6) {
                    if (defpackage.h.f246a[5].k >= bVar6.k) {
                        z4 = true;
                    }
                } else if (bVar6.b == 7 && defpackage.h.w >= bVar6.j) {
                    z4 = true;
                }
                if (z4) {
                    a((String) null, c(890), W, (a) this.f180F, 6000, true);
                    return;
                } else if (defpackage.h.m30b() >= bVar6.h) {
                    a((String) null, new StringBuffer().append(bVar6.f7a).append("\\").append(defpackage.c.f26a).append(":").append(bVar6.h).append(c(113)).toString(), W, 16777215, this.f180F).q = this.f180F.D;
                    return;
                } else {
                    a((String) null, c(86), W, (a) this.f180F, 6000, true);
                    return;
                }
            }
            return;
        }
        if (fVar == this.f188N) {
            if (i2 != 3) {
                if (i2 == 0) {
                    b bVar7 = (b) fVar.f230b.elementAt(fVar.q);
                    if (bVar7.f10a[fVar.G] > 0) {
                        this.f189O = new f(27, 15);
                        this.f189O.a(bVar7, fVar.G, this.f187M);
                        this.f189O.a(V, ac + (c >> 1), 3);
                        this.f189O.b(this.f187M);
                        this.f189O.b = 5078174;
                        this.f189O.c = 13362422;
                        this.f189O.d = 1391446;
                        a((a) this.f189O);
                        return;
                    }
                    return;
                }
                return;
            }
            if (fVar.f230b.size() > 0) {
                b bVar8 = (b) fVar.f230b.elementAt(i);
                if (bVar8.f8a == 1) {
                    fVar.f217c = defpackage.a.m4b(bVar8.c);
                } else if (bVar8.f8a == 2) {
                    fVar.f217c = defpackage.a.m5c(bVar8.c);
                }
                for (int i14 = 0; i14 <= 2; i14++) {
                    fVar.f222c[3 + (i14 * 3)] = c(151 + i14);
                    if (bVar8.f11b[i14] != 0) {
                        fVar.f222c[4 + (i14 * 3)] = Integer.toString(bVar8.f11b[i14]);
                        fVar.f222c[5 + (i14 * 3)] = Integer.toString(bVar8.f10a[i14]);
                    } else {
                        fVar.f222c[4 + (i14 * 3)] = c(30);
                        fVar.f222c[5 + (i14 * 3)] = c(30);
                    }
                }
                fVar.f222c[12] = bVar8.f7a;
                System.gc();
                fVar.j();
                return;
            }
            return;
        }
        if (fVar == this.f189O) {
            if (i2 != 0) {
                if (i2 == 1) {
                    this.f189O = null;
                    a(fVar.f215b);
                    return;
                }
                return;
            }
            b bVar9 = this.f189O.f231a;
            int i15 = bVar9.f11b[fVar.G] * i;
            int i16 = i * 2;
            int[] iArr3 = bVar9.f10a;
            int i17 = fVar.G;
            iArr3[i17] = iArr3[i17] - i;
            defpackage.h.c(i15);
            defpackage.h.d(i16);
            f fVarA2 = a((String) null, new StringBuffer().append(bVar9.f7a).append(" ").append(i).append(c(87)).append(i16).append(c(88)).append(i15).append(c(89)).toString(), W, fVar.f215b, -1);
            defpackage.a.a.repaint(ab, W - (fVarA2.o / 2), b, fVarA2.o);
            defpackage.a.a.serviceRepaints();
            int i18 = 0;
            Vector vectorM36a = defpackage.h.m36a();
            int i19 = 0;
            while (i19 < vectorM36a.size()) {
                b bVar10 = (b) vectorM36a.elementAt(i19);
                if (bVar9.f8a == bVar10.f8a && bVar9.c == bVar10.c && bVar10.q == fVar.G) {
                    vectorM36a.removeElementAt(i19);
                    i18++;
                    i19--;
                    if (i18 == i) {
                        break;
                    }
                }
                i19++;
            }
            this.f176i.a(defpackage.h.m30b(), this.f176i.f216b, this.f176i.n, this.f176i.o);
            this.f188N.a(this.f123c, this.ct, this.f190g[az], defpackage.h.m36a(), this.f188N.o, this.f188N.q, fVar.G);
            this.f189O = null;
            return;
        }
        if (fVar == this.f185K) {
            if (i2 == 3 || i2 == 2) {
                b bVar11 = (b) this.f185K.f230b.elementAt(i);
                String[] strArr2 = {bVar11.f7a, c(321 + bVar11.c), "", new StringBuffer().append(c(852)).append(':').append(bVar11.h).toString()};
                if (i < 6) {
                    strArr2[2] = new StringBuffer().append('(').append(defpackage.c.f28c).append('+').append(bVar11.k).append(')').toString();
                } else {
                    strArr2[2] = new StringBuffer().append('(').append(defpackage.c.f25c[0]).append('+').append(bVar11.k).append(')').toString();
                }
                this.f186L.a((String) null, strArr2, b, this.f186L.o);
                this.f186L.j();
                return;
            }
            if (i2 == 0) {
                b bVar12 = (b) this.f185K.f230b.elementAt(i);
                boolean zA = a(bVar12, false);
                if (defpackage.h.m30b() >= bVar12.h && zA) {
                    a((String) null, new StringBuffer().append(bVar12.f7a).append(c(321 + bVar12.c)).append("\\").append(c(852)).append(bVar12.h).append(c(113)).toString(), W, 16777215, this.f184J).q = this.f184J.D;
                    return;
                } else {
                    if (defpackage.h.m30b() < bVar12.h || !zA) {
                        a((String) null, zA ? c(86) : c(90), W, (a) this.f184J, 2000, true);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (fVar == this.f191P) {
            if (i2 == 1) {
                defpackage.c.b = 3;
                this.R = null;
                this.Q = null;
                this.f191P = null;
                System.gc();
                return;
            }
            return;
        }
        if (fVar == this.Q) {
            if (i2 == 3) {
                this.Q.a(defpackage.h.f240a, i, this.f93h.getHeight());
                this.R.a((String) null, a(m19b(i), this.R.n - 10, 1), this.R.n, this.R.o);
                this.f191P.j();
                return;
            }
            return;
        }
        if (fVar == this.C && i2 == 1) {
            defpackage.c.b = 3;
            this.C.a(" ", " ", this.m, this.n);
            this.C.a(1, false);
            a((a) this.B);
        }
    }

    public static final void setLoadProgress(int i) {
        if (f202k) {
            S = i;
            if (S >= 100) {
                System.gc();
                f202k = false;
            }
        }
    }

    public static final void b(Graphics graphics) {
        int i = b - (b / 10);
        int i2 = W - 7;
        defpackage.f.a(graphics, ab, W - 18, b, 36, 6596805, 13297651, 1002082, 1);
        defpackage.f.a(graphics, (V - (i >> 1)) - 1, i2, i + 2, 12, 6596805, 1002082, 13297651, 1);
        graphics.setColor(0, 0, 132);
        defpackage.f.a(graphics, V - (i >> 1), i2 + 1, (S * i) / 100, 10);
        defpackage.i.a(graphics, c(1), V, (i2 + 12) - 1, 33, 1);
    }

    public static final void a(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        graphics.setColor(i5);
        graphics.fillRect(i, i2, i3, 1);
        graphics.fillRect(i, i2 + 3, i3, 2);
        graphics.setColor(i6);
        graphics.fillRect(i, i2 + 1, i3, 1);
        graphics.setColor(i7);
        graphics.fillRect(i, i2 + 2, i3, 1);
        graphics.setColor(i8);
        graphics.fillRect(i, i2 + 5, i3, 2);
        graphics.setColor(i9);
        graphics.fillRect(i, i2 + 7, i3, 1);
    }

    public static final void g() {
        try {
            byte[] bArrA = defpackage.a.a("fishSetting", 0);
            for (int i = 0; i < bArrA.length; i++) {
                defpackage.c.f19a[i] = bArrA[i];
            }
        } catch (Exception unused) {
            defpackage.c.f43j = true;
        }
    }

    public static final void h() {
        try {
            byte[] bArr = new byte[defpackage.c.f19a.length];
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) (defpackage.c.f19a[i] & 255);
            }
            a("fishSetting", 0, bArr);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final byte[] m16a() {
        byte[] byteArray = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(this.ad);
            dataOutputStream.writeInt(aA);
            dataOutputStream.writeInt(az);
            dataOutputStream.writeInt(defpackage.h.r);
            dataOutputStream.writeInt(defpackage.h.m);
            dataOutputStream.writeInt(defpackage.h.n);
            dataOutputStream.writeInt(defpackage.h.o);
            dataOutputStream.writeInt(defpackage.h.m33e());
            dataOutputStream.writeInt(defpackage.h.m31c());
            dataOutputStream.writeInt(defpackage.h.m30b());
            dataOutputStream.writeInt(defpackage.h.u);
            dataOutputStream.writeInt(defpackage.h.m32d());
            dataOutputStream.writeInt(defpackage.h.w);
            dataOutputStream.writeInt(defpackage.h.y);
            for (int i = 0; i < defpackage.h.f250d.length; i++) {
                dataOutputStream.writeInt(defpackage.h.f250d[i]);
            }
            for (int i2 = 0; i2 < defpackage.h.f251b.length; i2++) {
                b bVar = defpackage.h.f251b[i2];
                if (bVar != null) {
                    dataOutputStream.writeInt(1);
                    dataOutputStream.writeInt(bVar.f8a);
                    dataOutputStream.writeInt(bVar.b);
                    dataOutputStream.writeInt(bVar.c);
                    dataOutputStream.writeInt(bVar.q);
                } else {
                    dataOutputStream.writeInt(0);
                }
            }
            Vector vectorM37b = defpackage.h.m37b();
            dataOutputStream.writeInt(vectorM37b.size());
            for (int i3 = 0; i3 < vectorM37b.size(); i3++) {
                b bVar2 = (b) vectorM37b.elementAt(i3);
                if (bVar2 != null) {
                    dataOutputStream.writeInt(bVar2.f8a);
                    dataOutputStream.writeInt(bVar2.b);
                    dataOutputStream.writeInt(bVar2.c);
                    dataOutputStream.writeInt(bVar2.m);
                    dataOutputStream.writeInt(bVar2.a != null ? 1 : -1);
                }
            }
            b[] bVarArrM35a = defpackage.h.m35a();
            for (int i4 = 0; i4 < bVarArrM35a.length; i4++) {
                if (bVarArrM35a[i4] != null) {
                    dataOutputStream.writeInt(bVarArrM35a[i4].f8a);
                    dataOutputStream.writeInt(bVarArrM35a[i4].b);
                    dataOutputStream.writeInt(bVarArrM35a[i4].c);
                    dataOutputStream.writeInt(bVarArrM35a[i4].m);
                    dataOutputStream.writeInt(bVarArrM35a[i4].a != null ? 1 : -1);
                    dataOutputStream.writeInt(defpackage.h.f247c[i4]);
                } else {
                    dataOutputStream.writeInt(-1);
                }
            }
            Vector vectorM36a = defpackage.h.m36a();
            dataOutputStream.writeInt(vectorM36a.size());
            for (int i5 = 0; i5 < vectorM36a.size(); i5++) {
                b bVar3 = (b) vectorM36a.elementAt(i5);
                if (bVar3 != null) {
                    dataOutputStream.writeInt(bVar3.f8a);
                    dataOutputStream.writeInt(bVar3.b);
                    dataOutputStream.writeInt(bVar3.c);
                    dataOutputStream.writeInt(bVar3.q);
                    dataOutputStream.writeInt(bVar3.r);
                }
            }
            for (int i6 = 0; i6 < defpackage.h.f240a.length; i6++) {
                dataOutputStream.writeInt(defpackage.h.f240a[i6] ? 1 : -1);
            }
            for (int i7 = 0; i7 < defpackage.h.f237a.length; i7++) {
                dataOutputStream.writeInt(defpackage.h.f237a[i7]);
            }
            for (int i8 = 0; i8 < defpackage.h.f238b.length; i8++) {
                dataOutputStream.writeInt(defpackage.h.f238b[i8]);
            }
            byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            dataOutputStream.close();
        } catch (Exception unused) {
        }
        return byteArray;
    }

    public d() {
        g();
        defpackage.a.a.f();
        h();
        l();
        f47a = c(840);
        f48a = this;
        defpackage.f.f213a = f48a;
        Image imageCreateImage = null;
        r = 0;
        try {
            f193j = new String[3];
            for (int i = 0; i < 3; i++) {
                byte[] bArrA = null;
                try {
                    bArrA = defpackage.a.a("fishsave", i);
                } catch (Exception unused) {
                }
                if (bArrA == null || bArrA.length == 0) {
                    f193j[i] = c(29);
                } else {
                    DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrA));
                    int iA = a(dataInputStream);
                    int iA2 = a(dataInputStream);
                    dataInputStream.skip(4L);
                    int iA3 = a(dataInputStream);
                    dataInputStream.skip(12L);
                    int iA4 = a(dataInputStream);
                    int iA5 = a(dataInputStream);
                    dataInputStream.close();
                    f193j[i] = m14a(i, iA4, iA5, iA, iA2, iA3);
                    r = 1;
                }
            }
            imageCreateImage = Image.createImage("/i/ox.png");
            f204b = imageCreateImage;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        f74e = new Image[3];
        defpackage.a.a("/f/lo", f74e);
        System.gc();
        this.ad = 7;
    }

    public static final void i() {
        if (T < 220) {
            f46a = (byte) 1;
        } else if (T < 320) {
            f46a = (byte) 3;
        } else {
            f46a = (byte) 4;
        }
        X = T;
        Y = U;
        Z = X >> 1;
        aa = Y >> 1;
        b = X;
        c = Y;
        if (f46a >= 1) {
            b = 176;
            if (f46a >= 3) {
                c = Math.min(Math.max(200, U - 24), Math.max(200, (U * 2) / 3));
            }
        }
        d = b >> 1;
        e = c >> 1;
        ab = Z - d;
        ac = aa - e;
    }

    @Override // defpackage.a
    public final void j() {
    }

    public static final void a(Graphics graphics, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        if (i3 == 2) {
            i4 = i - 75;
            i5 = i2 - 57;
            i6 = 35;
        } else {
            i4 = i - 75;
            i5 = i2 - (48 + (i3 * 9));
            i6 = i3 * 22;
        }
        a(graphics, i4 + 1, i5 + 1, 148, 94 + i6, 1);
        graphics.setColor(72, 89, 166);
        graphics.fillRect(i4 + 20, i5 + 4, 110, 63);
        graphics.setColor(41, 58, 140);
        graphics.fillRect(i4, i5 + 71, 150, 15 + i6);
        graphics.setColor(20, 34, 102);
        graphics.drawRect(i4, i5 + 70, 149, 16 + i6);
        graphics.drawRect(i4 + 1, i5, 147, 95 + i6);
        graphics.drawRect(i4, i5 + 1, 149, 93 + i6);
        graphics.drawRect(i4 + 20, i5 + 4, 109, 63);
    }

    public static final void a(Graphics graphics, int i, int i2, int i3, int i4, int i5) {
        if (f203a == null) {
            try {
                f203a = new Image[2];
                f203a[0] = Image.createImage("/i/b0.png");
                f203a[1] = Image.createImage("/i/b1.png");
            } catch (Exception unused) {
            }
        }
        graphics.setClip(i, i2, i3, i4);
        for (int i6 = 0; i6 < i3; i6 += 10) {
            for (int i7 = 0; i7 < i4; i7 += 10) {
                graphics.drawImage(f203a[i5], i + i6, i2 + i7, 20);
            }
        }
        graphics.setClip(-100, -100, T + 100, U + 100);
    }

    public static final void a(Graphics graphics, int i, int i2) {
        graphics.setColor(16, 32, 99);
        graphics.fillRect(i, i2, 128, 40);
        graphics.setColor(16777215);
        graphics.drawRect(i, i2, 127, 39);
    }

    public static final void a(Graphics graphics, int i, int i2, int i3, int i4) {
        a(graphics, i, i2, i3, i4, 0);
        graphics.setColor(0);
        graphics.drawRect(i, i2, i3 - 1, i4 - 1);
    }

    public static final void c(Graphics graphics) {
        int width = (bx - (f147m[12].getWidth() / 2)) + 3;
        int height = (by - (f147m[12].getHeight() / 2)) + 3;
        int width2 = f147m[12].getWidth() - 6;
        int height2 = f147m[12].getHeight() - 6;
        int clipX = graphics.getClipX();
        int clipY = graphics.getClipY();
        int clipWidth = graphics.getClipWidth();
        int clipHeight = graphics.getClipHeight();
        graphics.setClip(width, height, width2, height2);
        graphics.drawImage(f124j[0], bx, by + (f147m[12].getHeight() >> 1), 33);
        graphics.setClip(clipX, clipY, clipWidth, clipHeight);
        graphics.drawImage(f147m[12], bx, by, 3);
        byte b2 = f155g[bz];
        graphics.drawImage(f147m[b2], bx - defpackage.e.f[b2 << 1], by - defpackage.e.f[(b2 << 1) + 1], 20);
        byte b3 = f156h[bA];
        graphics.drawImage(f147m[b3], bx - defpackage.e.f[b3 << 1], by - defpackage.e.f[(b3 << 1) + 1], 20);
    }

    private static void b(Graphics graphics, int i) {
        graphics.setColor(83, 98, 108);
        graphics.fillRect(0, i, T, 10);
        graphics.setColor(20, 20, 20);
        graphics.drawRect(0, i, T - 1, 9);
        graphics.setColor(61, 70, 76);
        graphics.drawRect(20, i + 2, 297, 5);
        graphics.drawRect(19, i + 3, 299, 3);
        graphics.setColor(0);
        graphics.fillRect(20, i + 3, 298, 4);
        defpackage.i.a(graphics, defpackage.c.f28c, 3, i - 2, 20, 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean m17a() {
        boolean z = false;
        if (defpackage.a.a.c(defpackage.c.m)) {
            defpackage.c.b = 3;
            m12a(3);
            defpackage.a.a.d();
            z = true;
        }
        return z;
    }

    public final void saveToSlot(int i) {
        a("fishsave", i, m16a());
        f193j[i] = m14a(i, defpackage.h.m33e(), defpackage.h.m31c(), this.ad, aA, defpackage.h.r);
        this.f196a[i].a((String) null, f193j[i], this.f196a[i].n, this.f196a[i].o);
        this.f196a[i].j();
    }

    public final void b(Graphics graphics, int i, int i2, int i3) {
        graphics.setClip(i2 - 9, i3 - 15, 17, 16);
        graphics.drawImage(f204b, (i2 - 9) - (i * 17), i3 - 15, 20);
        graphics.setClip(0, 0, T, defpackage.c.g);
    }

    public static final void k() {
        for (int i = 0; i < f55b.length; i++) {
            f55b[i] = null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final Image m18a(int i) {
        Image imageCreateImage = null;
        try {
            imageCreateImage = Image.createImage(new StringBuffer().append("/i/portrait_").append(i).append(".png").toString());
        } catch (Exception unused) {
        }
        return imageCreateImage;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static final String m19b(int i) {
        return defpackage.h.f240a[i] ? c(207 + i) : c(889);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final String m20b() {
        return c(22);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final String[] m21a(b bVar) {
        String[] strArr = new String[3];
        strArr[0] = bVar.f7a;
        if (bVar.j == 3 && (bVar.b <= 5 || bVar.b >= 9)) {
            strArr[1] = new StringBuffer().append('(').append(defpackage.c.f25c[0]).append('+').append(bVar.k).append(')').toString();
        } else if (bVar.b == 6) {
            strArr[1] = new StringBuffer().append('(').append(defpackage.c.f27b).append(':').append(bVar.k).append(')').toString();
        } else {
            if (bVar.b != 7) {
                return new String[]{strArr[0], new StringBuffer().append(defpackage.c.f26a).append(':').append(bVar.h).toString()};
            }
            strArr[1] = new StringBuffer().append('(').append(defpackage.c.f27b).append(':').append(bVar.j).append("/").append(bVar.k).append(')').toString();
        }
        strArr[2] = new StringBuffer().append(defpackage.c.f26a).append(':').append(bVar.h).toString();
        return strArr;
    }

    static {
        int[] iArr = {0, 80, 0, 140, 80};
    }
}
