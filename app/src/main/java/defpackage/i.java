package defpackage;

import com.fishinglegend.j2me.lcdui.Graphics;
import com.fishinglegend.j2me.lcdui.Image;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:i.class */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f253a;
    public static int b;
    public static int c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static c f254a;
    public static int d;
    public static int e;
    public static int f;
    public static Image[] a = new Image[2];
    public static int g = 0;
    public static int h = 0;

    public i(c cVar) {
        f254a = cVar;
        e = f254a.getWidth();
        f = f254a.getHeight();
        try {
            a[0] = Image.createImage("/f/L.png");
            a[1] = Image.createImage("/f/S.png");
        } catch (Exception unused) {
        }
    }

    public static final void a(int i) {
        if (i == 0) {
            f253a = 8;
            b = 7;
            c = 12;
        } else if (i == 1) {
            f253a = 5;
            b = 6;
            c = 10;
        }
    }

    public static final void a(Graphics graphics, int i, int i2, String str, int i3, int i4) {
        int length = str.length();
        if (str == null) {
            return;
        }
        int i5 = (i3 & 1) == 1 ? i - ((length * b) >> 1) : (i3 & 8) == 8 ? i - (length * b) : i;
        int i6 = i2;
        if ((i3 & 32) == 32) {
            i6 -= c;
        }
        for (int i7 = 0; i7 < length; i7++) {
            a(str.charAt(i7));
            a(graphics, i5 + (i7 * b), i6, a[i4], g * f253a, h * c, f253a, c);
        }
        graphics.setClip(0, 0, e, f);
    }

    public static final void a(char c2) {
        if (c2 >= ' ' && c2 <= '?') {
            g = c2 - ' ';
            h = 0;
            return;
        }
        if (c2 >= '@' && c2 <= '_') {
            g = c2 - '@';
            h = 1;
            return;
        }
        if (c2 >= '`' && c2 <= 127) {
            g = c2 - '`';
            h = 2;
            return;
        }
        if (c2 >= 160 && c2 <= 191) {
            g = c2 - 160;
            h = 3;
            return;
        }
        if (c2 >= 192 && c2 <= 223) {
            g = c2 - 192;
            h = 4;
        } else if (c2 >= 224 && c2 <= 255) {
            g = c2 - 224;
            h = 5;
        } else {
            if (c2 < 8352 || c2 > 8383) {
                return;
            }
            g = c2 - 8352;
            h = 6;
        }
    }

    public static final void a(Graphics graphics, int i, int i2, Image image, int i3, int i4, int i5, int i6) {
        graphics.setClip(i, i2, i5, i6);
        graphics.drawImage(image, i - i3, i2 - i4, 20);
    }

    public static final void a(Graphics graphics, String str, int i, int i2, int i3, int i4) {
        if (str == null) {
            return;
        }
        a(i4);
        a(graphics, i, i2, str, i3, i4);
        graphics.setClip(0, 0, e, f);
        a(1);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0043 A[PHI: r16
      0x0043: PHI (r16v2 int) = (r16v1 int), (r16v4 int) binds: [B:6:0x0033, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x006d  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c9 A[LOOP:0: B:3:0x0024->B:28:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf A[EDGE_INSN: B:33:0x00cf->B:29:0x00cf BREAK  A[LOOP:0: B:3:0x0024->B:28:0x00c9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0098 A[SYNTHETIC] */
    public static final int a(Graphics graphics, String str, int i, int i2, int i3, int i4, int i5, int i6) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        int i7;
        int i8;
        a(i5);
        int length = str.length();
        int i9 = 0;
        int i10 = 0;
        int i11 = Math.max(1, (i3 - 1) / b);
        int i12 = 0;
        while (i9 < length) {
            if (str.charAt(i9) == ' ') {
                i9++;
                if (i9 >= length) {
                    break;
                }
                d = i9 + 1;
                for (i7 = d; i7 <= length; i7++) {
                    d = i7;
                    if (i7 < length) {
                        if (str.charAt(i7) != ' ') {
                            continue;
                        } else {
                            if (i7 - i9 > i11) {
                                d = i10;
                                break;
                            }
                            i10 = i7;
                        }
                    } else {
                        if (i7 - i9 > i11) {
                            d = i10;
                            break;
                        }
                    }
                }
                a(graphics, str.substring(i9, d), i, i2 + ((c + i6) * i12), i4, i5);
                i8 = d;
                i9 = i8;
                if (i8 >= length) {
                    break;
                }
                i12++;
            } else {
                d = i9 + 1;
                for (i7 = d; i7 <= length; i7++) {
                    d = i7;
                    if (i7 < length) {
                        if (str.charAt(i7) != ' ') {
                            continue;
                        } else {
                            if (i7 - i9 > i11) {
                                d = i10;
                                break;
                            }
                            i10 = i7;
                        }
                    } else {
                        if (i7 - i9 > i11) {
                            d = i10;
                            break;
                        }
                    }
                }
                a(graphics, str.substring(i9, d), i, i2 + ((c + i6) * i12), i4, i5);
                i8 = d;
                i9 = i8;
                if (i8 >= length) {
                    break;
                }
                i12++;
            }
        }
        return i12 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0066 A[PHI: r7 r10
      0x0066: PHI (r7v4 int) = (r7v1 int), (r7v2 int), (r7v3 int), (r7v6 int) binds: [B:11:0x0046, B:16:0x005d, B:17:0x0060, B:8:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r10v5 int) = (r10v2 int), (r10v2 int), (r10v4 int), (r10v2 int) binds: [B:11:0x0046, B:16:0x005d, B:17:0x0060, B:8:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4 A[EDGE_INSN: B:36:0x00c4->B:44:0x00f1 BREAK  A[LOOP:1: B:19:0x0072->B:43:0x00eb]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x0101 A[LOOP:0: B:3:0x0021->B:47:0x0101, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0107 A[EDGE_INSN: B:53:0x0107->B:48:0x0107 BREAK  A[LOOP:0: B:3:0x0021->B:47:0x0101], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb A[SYNTHETIC] */
    public static final int a(String str, int i, int i2) {
        if (str == null || str.isEmpty()) {
            return 1;
        }
        int i3;
        int i4;
        a(i2);
        int length = str.length();
        int i5 = 0;
        int i6 = Math.max(1, (i - 1) / b);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i5 < length) {
            if (str.charAt(i5) == ' ') {
                i5++;
                if (i5 >= length) {
                    break;
                }
                d = i5 + 1;
                for (i3 = d; i3 <= length; i3++) {
                    d = i3;
                    if (i3 >= length) {
                        if (i3 - i5 <= i6 || i8 < 1) {
                            break;
                        }
                        d = i7;
                        break;
                    }
                    if (str.charAt(i3) == '\\') {
                        if (i3 - i5 <= i6 || i8 < 1) {
                            break;
                        }
                        d = i7;
                        break;
                    }
                    if (str.charAt(i3) == ' ') {
                        i8++;
                        if (i3 - i5 > i6) {
                            if (i8 <= 1) {
                                break;
                            }
                            d = i7;
                            break;
                        }
                        i7 = i3;
                    }
                }
                i8 = 0;
                i4 = d;
                i5 = i4;
                if (i4 >= length) {
                    break;
                }
                i9++;
            } else if (str.charAt(i5) == '\\') {
                i5++;
                if (i5 >= length) {
                    break;
                }
                if (str.charAt(i5) == '\\') {
                    i5++;
                    i9++;
                }
                d = i5 + 1;
                for (i3 = d; i3 <= length; i3++) {
                    d = i3;
                    if (i3 >= length) {
                        if (i3 - i5 <= i6) {
                            break;
                        }
                        d = i7;
                        break;
                    }
                    if (str.charAt(i3) == '\\') {
                        if (i3 - i5 <= i6) {
                            break;
                        }
                        d = i7;
                        break;
                    }
                    if (str.charAt(i3) == ' ') {
                        i8++;
                        if (i3 - i5 > i6) {
                            if (i8 <= 1) {
                                break;
                            }
                            d = i7;
                            break;
                        }
                        i7 = i3;
                    }
                }
                i8 = 0;
                i4 = d;
                i5 = i4;
                if (i4 >= length) {
                    break;
                }
                i9++;
            } else {
                d = i5 + 1;
                for (i3 = d; i3 <= length; i3++) {
                    d = i3;
                    if (i3 >= length) {
                        if (i3 - i5 <= i6) {
                            break;
                        }
                        d = i7;
                        break;
                    }
                    if (str.charAt(i3) == '\\') {
                        if (i3 - i5 <= i6) {
                            break;
                        }
                        d = i7;
                        break;
                    }
                    if (str.charAt(i3) == ' ') {
                        i8++;
                        if (i3 - i5 > i6) {
                            if (i8 <= 1) {
                                break;
                            }
                            d = i7;
                            break;
                        }
                        i7 = i3;
                    }
                }
                i8 = 0;
                i4 = d;
                i5 = i4;
                if (i4 >= length) {
                    break;
                }
                i9++;
            }
        }
        return i9 + 1;
    }
}
