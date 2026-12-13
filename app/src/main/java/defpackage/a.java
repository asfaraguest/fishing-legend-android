package defpackage;

import java.io.InputStream;
import java.util.Random;
import com.fishinglegend.j2me.lcdui.Graphics;
import com.fishinglegend.j2me.lcdui.Image;
import com.fishinglegend.j2me.rms.RecordStore;

/* JADX INFO: loaded from: media_1797144881250_c5eabd6d.jar:a.class */
public class a implements e {
    public static c a;
    public static int T;
    public static int U;
    public static int V;
    public static int W;
    public static int X;
    public static int Y;
    public static int Z;
    public static int aa;
    public static int ab;
    public static int ac;
    public int ad;
    public int ae;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static a f4a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static String[] f6a;
    public static int af;
    public static int ag;
    public static int ah;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Random f5a = new Random();
    public static byte[] b = new byte[6000];
    private static byte[] lastLoadedBytes = null;
    private static boolean lastLoadedIs1x = false;

    public static void readFully(InputStream is, byte[] buf, int off, int len) throws java.io.IOException {
        int total = 0;
        while (total < len) {
            int r = is.read(buf, off + total, len - total);
            if (r < 0) break;
            total += r;
        }
    }

    public static void skipFully(InputStream is, long n) throws java.io.IOException {
        long rem = n;
        while (rem > 0) {
            long s = is.skip(rem);
            if (s <= 0) {
                if (is.read() < 0) break;
                rem--;
            } else {
                rem -= s;
            }
        }
    }

    public void j() {
    }

    public void a(int i, int i2) {
    }

    public void a() {
    }

    public void a(Graphics graphics) {
    }

    public static final void a(a aVar) {
        a.d();
        aVar.j();
        f4a = aVar;
    }

    public static final int a(int i) {
        return m2a(0, i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final int m2a(int i, int i2) {
        if (i2 == i) {
            return 0;
        }
        return i + (Math.abs(f5a.nextInt()) % (i2 - i));
    }

    public static final void a(String str, int i, byte[] bArr) {
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(str, true);
            int numRecords = recordStoreOpenRecordStore.getNumRecords();
            if (numRecords <= i) {
                for (int i2 = numRecords; i2 < i; i2++) {
                    recordStoreOpenRecordStore.addRecord((byte[]) null, 0, 0);
                }
                recordStoreOpenRecordStore.addRecord(bArr, 0, bArr.length);
            } else {
                recordStoreOpenRecordStore.setRecord(i + 1, bArr, 0, bArr.length);
            }
            recordStoreOpenRecordStore.closeRecordStore();
        } catch (Exception unused) {
        }
    }

    public static final byte[] a(String str, int i) {
        byte[] record = null;
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(str, false);
            record = recordStoreOpenRecordStore.getRecord(i + 1);
            recordStoreOpenRecordStore.closeRecordStore();
        } catch (Exception unused) {
        }
        return record;
    }

    public static final int a(InputStream inputStream) {
        int i = 0;
        try {
            i = (inputStream.read() << 24) | (inputStream.read() << 16) | (inputStream.read() << 8) | (inputStream.read() & 255);
        } catch (Exception unused) {
        }
        return i;
    }

    public static final int a(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = (bArr[i] & 255) << 24;
        int i4 = i2 + 1;
        return i3 | ((bArr[i2] & 255) << 16) | ((bArr[i4] & 255) << 8) | (bArr[i4 + 1] & 255);
    }

    public static final void l() {
        f6a = m3a(0, 39);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final String[] m3a(int i, int i2) {
        int iB = b(i);
        String strM8d = m8d(iB & 255);
        String[] strArr = new String[(i2 - i) + 1];
        InputStream inputStreamA = a(strM8d);
        try {
            inputStreamA.read();
            inputStreamA.read();
            int i3 = i - (iB >>> 16);
            int i4 = i2 - (iB >>> 16);
            int[] iArr = new int[(i4 - i3) + 2];
            inputStreamA.skip(i3 << 1);
            for (int i5 = 0; i5 < iArr.length; i5++) {
                iArr[i5] = inputStreamA.read() | (inputStreamA.read() << 8);
            }
            skipFully(inputStreamA, iArr[0] - ((i4 + 3) << 1));
            for (int i6 = 0; i6 < iArr.length - 1; i6++) {
                int i7 = iArr[i6 + 1] - iArr[i6];
                readFully(inputStreamA, b, 0, i7);
                strArr[i6] = new String(b, 0, i7, "UTF-8");
            }
            if (inputStreamA != null) {
                inputStreamA.close();
            }
        } catch (Exception unused) {
        }
        return strArr;
    }

    public static final String c(int i) {
        if (i < 40) {
            return f6a[i];
        }
        int iB = b(i);
        InputStream inputStreamA = a(m8d(iB & 255));
        int i2 = i - (iB >>> 16);
        String str = null;
        try {
            inputStreamA.read();
            inputStreamA.read();
            int[] iArr = new int[2];
            skipFully(inputStreamA, i2 << 1);
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = inputStreamA.read() | (inputStreamA.read() << 8);
            }
            skipFully(inputStreamA, iArr[0] - ((i2 + 3) << 1));
            int i4 = iArr[1] - iArr[0];
            readFully(inputStreamA, b, 0, i4);
            if (inputStreamA != null) {
                inputStreamA.close();
            }
            str = new String(b, 0, i4, "UTF-8");
        } catch (Exception unused) {
        }
        return str;
    }

    public static final int b(int i) {
        int i2 = 0;
        int[] iArr = {82, 121, 246, 336, 438, 737, 797, 840, 1000};
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i < iArr[i3]) {
                i2 = i3;
                break;
            }
        }
        if (i2 == 0) {
            return 0;
        }
        return (iArr[i2 - 1] << 16) | i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0079 A[PHI: r11 r15
      0x0079: PHI (r11v4 int) = (r11v1 int), (r11v2 int), (r11v3 int), (r11v6 int) binds: [B:11:0x0052, B:16:0x006a, B:17:0x006d, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0079: PHI (r15v4 int) = (r15v2 int), (r15v2 int), (r15v3 int), (r15v2 int) binds: [B:11:0x0052, B:16:0x006a, B:17:0x006d, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4 A[EDGE_INSN: B:36:0x00d4->B:44:0x00ff BREAK  A[LOOP:1: B:19:0x0082->B:43:0x00f9]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x011b A[LOOP:0: B:3:0x002b->B:47:0x011b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0121 A[EDGE_INSN: B:53:0x0121->B:48:0x0121 BREAK  A[LOOP:0: B:3:0x002b->B:47:0x011b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9 A[SYNTHETIC] */
    public static final String[] a(String str, int i, int i2) {
        if (str == null || str.isEmpty()) {
            return new String[]{""};
        }
        int i3;
        int i4;
        int i5;
        String[] strArr = new String[defpackage.i.a(str, i, i2)];
        int length = str.length();
        int i6 = 0;
        int i7 = Math.max(1, (i - 1) / defpackage.i.b);
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i6 < length) {
            if (str.charAt(i6) == ' ') {
                i6++;
                if (i6 >= length) {
                    break;
                }
                int i11 = i6 + 1;
                i3 = i11;
                for (i4 = i11; i4 <= length; i4++) {
                    i3 = i4;
                    if (i4 >= length) {
                        if (i4 - i6 <= i7 || i9 < 1) {
                            break;
                        }
                        i3 = i8;
                        break;
                    }
                    if (str.charAt(i4) == '\\') {
                        if (i4 - i6 <= i7 || i9 < 1) {
                            break;
                        }
                        i3 = i8;
                        break;
                    }
                    if (str.charAt(i4) == ' ') {
                        i9++;
                        if (i4 - i6 > i7) {
                            if (i9 <= 1) {
                                break;
                            }
                            i3 = i8;
                            break;
                        }
                        i8 = i4;
                    }
                }
                strArr[i10] = str.substring(i6, i3);
                i9 = 0;
                i5 = i3;
                i6 = i5;
                if (i5 >= length) {
                    break;
                }
                i10++;
            } else if (str.charAt(i6) == '\\') {
                i6++;
                if (i6 >= length) {
                    break;
                }
                if (str.charAt(i6) == '\\') {
                    i6++;
                    strArr[i10] = "";
                    i10++;
                }
                int i12 = i6 + 1;
                i3 = i12;
                for (i4 = i12; i4 <= length; i4++) {
                    i3 = i4;
                    if (i4 >= length) {
                        if (i4 - i6 <= i7) {
                            break;
                        }
                        i3 = i8;
                        break;
                    }
                    if (str.charAt(i4) == '\\') {
                        if (i4 - i6 <= i7) {
                            break;
                        }
                        i3 = i8;
                        break;
                    }
                    if (str.charAt(i4) == ' ') {
                        i9++;
                        if (i4 - i6 > i7) {
                            if (i9 <= 1) {
                                break;
                            }
                            i3 = i8;
                            break;
                        }
                        i8 = i4;
                    }
                }
                strArr[i10] = str.substring(i6, i3);
                i9 = 0;
                i5 = i3;
                i6 = i5;
                if (i5 >= length) {
                    break;
                }
                i10++;
            } else {
                int i13 = i6 + 1;
                i3 = i13;
                for (i4 = i13; i4 <= length; i4++) {
                    i3 = i4;
                    if (i4 >= length) {
                        if (i4 - i6 <= i7) {
                            break;
                        }
                        i3 = i8;
                        break;
                    }
                    if (str.charAt(i4) == '\\') {
                        if (i4 - i6 <= i7) {
                            break;
                        }
                        i3 = i8;
                        break;
                    }
                    if (str.charAt(i4) == ' ') {
                        i9++;
                        if (i4 - i6 > i7) {
                            if (i9 <= 1) {
                                break;
                            }
                            i3 = i8;
                            break;
                        }
                        i8 = i4;
                    }
                }
                strArr[i10] = str.substring(i6, i3);
                i9 = 0;
                i5 = i3;
                i6 = i5;
                if (i5 >= length) {
                    break;
                }
                i10++;
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static final Image m4b(int i) {
        return m5c(i + 10);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static final Image m5c(int i) {
        return a(defpackage.e.b[0], defpackage.e.f209d, i);
    }

    public static final Image d(int i) {
        return a(defpackage.e.b[1], defpackage.e.f210e, i);
    }

    public static final Image a(String str, short[] sArr, int i) {
        Image imageCreateImage = null;
        InputStream inputStreamA = a(str);
        if (inputStreamA == null) {
            return null;
        }
        try {
            int[] manifestOffsets = com.fishinglegend.engine.J2meContext.INSTANCE.getDatOffsets(str);
            int startOff = manifestOffsets != null ? manifestOffsets[i] : sArr[i];
            int endOff = manifestOffsets != null ? manifestOffsets[i + 1] : sArr[i + 1];
            if (startOff > 0) {
                skipFully(inputStreamA, startOff);
            }
            int i2 = endOff - startOff;
            byte[] buf = new byte[i2];
            readFully(inputStreamA, buf, 0, i2);
            imageCreateImage = Image.createImage(buf, 0, i2);
            inputStreamA.close();
        } catch (Exception unused) {
        }
        return imageCreateImage;
    }

    public static final void a(Image[] imageArr, String str, short[] sArr, int i, int i2) {
        InputStream inputStreamA = a(str);
        if (inputStreamA == null) {
            return;
        }
        try {
            int[] manifestOffsets = com.fishinglegend.engine.J2meContext.INSTANCE.getDatOffsets(str);
            int firstOff = manifestOffsets != null ? manifestOffsets[i] : sArr[i];
            if (firstOff > 0) {
                skipFully(inputStreamA, firstOff);
            }
            for (int i3 = i; i3 <= i2; i3++) {
                int startOff = manifestOffsets != null ? manifestOffsets[i3] : sArr[i3];
                int endOff = manifestOffsets != null ? manifestOffsets[i3 + 1] : sArr[i3 + 1];
                int i4 = endOff - startOff;
                byte[] buf = new byte[i4];
                readFully(inputStreamA, buf, 0, i4);
                imageArr[i3 - i] = Image.createImage(buf, 0, i4);
            }
            inputStreamA.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final Image m6a(String str, int i) {
        Image imageCreateImage = null;
        try {
            imageCreateImage = Image.createImage(new StringBuffer().append(str).append(i).append(".png").toString());
        } catch (Exception unused) {
        }
        return imageCreateImage;
    }

    public static final void a(String str, Image[] imageArr) {
        for (int i = 0; i < imageArr.length; i++) {
            imageArr[i] = m6a(str, i);
        }
        System.gc();
    }

    public static final void a(Graphics graphics, int i, int i2, Image image, int i3, int i4, int i5) {
        af = image.getWidth();
        ag = image.getHeight();
        if (i3 == 0) {
            graphics.drawImage(image, i - i4, i2 - i5, 20);
        } else {
            int i6 = (i - af) + i4;
            int i7 = i2 - i5;
            graphics.drawImageFlippedX(image, i6, i7);
        }
        graphics.setClip(0, 0, T, U);
    }

    public static final InputStream a(String str) {
        try {
            return com.fishinglegend.engine.J2meContext.INSTANCE.openAsset(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void b(String str, int i, byte[] bArr) {
        InputStream inputStreamA = a(str);
        lastLoadedIs1x = str != null && str.endsWith(".dat");
        if (inputStreamA == null) {
            lastLoadedBytes = null;
            ah = 0;
            return;
        }
        try {
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            byte[] tmp = new byte[4096];
            int r;
            while ((r = inputStreamA.read(tmp)) != -1) {
                baos.write(tmp, 0, r);
            }
            inputStreamA.close();
            lastLoadedBytes = baos.toByteArray();
            ah = lastLoadedBytes.length;
            if (bArr != null) {
                System.arraycopy(lastLoadedBytes, 0, bArr, 0, Math.min(lastLoadedBytes.length, bArr.length));
            }
        } catch (Exception unused) {
            lastLoadedBytes = null;
            ah = 0;
        }
    }

    public static final Image a(byte[] bArr, int i, int[][] iArr, int[][] iArr2, int i2, int i3) {
        byte[] src = (bArr == b && lastLoadedBytes != null) ? lastLoadedBytes : bArr;
        int len = (bArr == b && lastLoadedBytes != null) ? lastLoadedBytes.length : i;
        android.graphics.BitmapFactory.Options opts = new android.graphics.BitmapFactory.Options();
        opts.inScaled = false;
        opts.inMutable = true;
        opts.inPreferredConfig = android.graphics.Bitmap.Config.ARGB_8888;
        android.graphics.Bitmap bmp = android.graphics.BitmapFactory.decodeByteArray(src, 0, len, opts);
        if (bmp == null) {
            return null;
        }
        if (i2 != 0) {
            int w = bmp.getWidth();
            int h = bmp.getHeight();
            int[] pixels = new int[w * h];
            bmp.getPixels(pixels, 0, w, 0, 0, w, h);
            int fadeAlpha = Math.min(255, Math.max(0, i3));
            for (int p = 0; p < pixels.length; p++) {
                int argb = pixels[p];
                int alpha = (argb >>> 24) & 0xFF;
                if (alpha == 0) continue;
                int r = (argb >>> 16) & 0xFF;
                int g = (argb >>> 8) & 0xFF;
                int bl = argb & 0xFF;
                if ((i2 & 4) == 4 && (r != 244 || g != 244 || bl != 230)) {
                    int gray = (r + g + bl) / 3;
                    r = gray;
                    g = gray;
                    bl = gray;
                }
                if ((i2 & 8) == 8 && iArr != null && iArr2 != null) {
                    for (int k = 0; k < iArr.length; k++) {
                        if (iArr[k][0] == r && iArr[k][1] == g && iArr[k][2] == bl) {
                            r = iArr2[k][0] & 0xFF;
                            g = iArr2[k][1] & 0xFF;
                            bl = iArr2[k][2] & 0xFF;
                            break;
                        }
                    }
                }
                if (((i2 & 1) == 1 || (i2 & 2) == 2) && (r != 244 || g != 244 || bl != 230)) {
                    int target = (i2 == 2) ? 255 : 0;
                    r = ((target * fadeAlpha) / 255) + ((r * (255 - fadeAlpha)) / 255);
                    g = ((target * fadeAlpha) / 255) + ((g * (255 - fadeAlpha)) / 255);
                    bl = ((target * fadeAlpha) / 255) + ((bl * (255 - fadeAlpha)) / 255);
                }
                pixels[p] = (alpha << 24) | ((r & 0xFF) << 16) | ((g & 0xFF) << 8) | (bl & 0xFF);
            }
            bmp.setPixels(pixels, 0, w, 0, 0, w, h);
        }
        int scale = lastLoadedIs1x ? 1 : Math.max(1, com.fishinglegend.engine.J2meContext.INSTANCE.getAssetScale());
        return Image.createImage(bmp, scale);
    }

    public static final void a(byte[] bArr, int[][] iArr, int[][] iArr2, int i, int i2) {
        try {
            int i3 = 33;
            int length = bArr.length - 3;
            for (int i4 = 0; i4 < length; i4++) {
                if (bArr[i4] == 80 && bArr[i4 + 1] == 76 && bArr[i4 + 2] == 84) {
                    i3 = i4 - 4;
                    break;
                }
            }
            int iA = -1;
            int i5 = i3;
            int i6 = (((bArr[i5] & 255) << 24) | ((bArr[i5 + 1] & 255) << 16) | ((bArr[i5 + 2] & 255) << 8) | (bArr[i5 + 3] & 255)) & (-1);
            int i7 = i5 + 4;
            for (int i8 = 0; i8 < 4; i8++) {
                iA = a(bArr[i7 + i8], iA);
            }
            int i9 = i7 + 4;
            for (int i10 = i9; i10 < i9 + i6; i10 += 3) {
                int i11 = bArr[i10] & 255;
                int i12 = bArr[i10 + 1] & 255;
                int i13 = bArr[i10 + 2] & 255;
                if ((i & 4) == 4 && (i11 != 244 || i12 != 244 || i13 != 230)) {
                    int i14 = ((i11 + i12) + i13) / 3;
                    i11 = i14;
                    i12 = i14;
                    i13 = i14;
                    bArr[i10] = (byte) i11;
                    bArr[i10 + 1] = (byte) i12;
                    bArr[i10 + 2] = (byte) i13;
                }
                if ((i & 8) == 8 && iArr != null) {
                    for (int i15 = 0; i15 < iArr.length; i15++) {
                        if (iArr[i15][0] == i11 && iArr[i15][1] == i12 && iArr[i15][2] == i13) {
                            bArr[i10] = (byte) (iArr2[i15][0] & 255);
                            bArr[i10 + 1] = (byte) (iArr2[i15][1] & 255);
                            bArr[i10 + 2] = (byte) (iArr2[i15][2] & 255);
                            i11 = bArr[i10] & 255;
                            i12 = bArr[i10 + 1] & 255;
                            i13 = bArr[i10 + 2] & 255;
                            break;
                        }
                    }
                }
                if (((i & 1) == 1 || (i & 2) == 2) && (i11 != 244 || i12 != 244 || i13 != 230)) {
                    int i16 = 0;
                    if (i == 1) {
                        i16 = 0;
                    } else if (i == 2) {
                        i16 = 255;
                    }
                    if (i2 >= 255) {
                        i2 = 255;
                    }
                    bArr[i10] = (byte) (((i16 * i2) / 255) + ((i11 * (255 - i2)) / 255));
                    bArr[i10 + 1] = (byte) (((i16 * i2) / 255) + ((i12 * (255 - i2)) / 255));
                    bArr[i10 + 2] = (byte) (((i16 * i2) / 255) + ((i13 * (255 - i2)) / 255));
                }
                iA = a(bArr[i10 + 2], a(bArr[i10 + 1], a(bArr[i10], iA)));
            }
            int i17 = iA ^ (-1);
            int i18 = i3 + 8 + i6;
            bArr[i18] = (byte) (i17 >> 24);
            bArr[i18 + 1] = (byte) (i17 >> 16);
            bArr[i18 + 2] = (byte) (i17 >> 8);
            bArr[i18 + 3] = (byte) i17;
        } catch (Exception unused) {
        }
    }

    public static final int a(byte b2, int i) {
        int i2 = i ^ (b2 & 255);
        for (int i3 = 0; i3 < 8; i3++) {
            i2 = (i2 & 1) != 0 ? (i2 >>> 1) ^ (-306674912) : i2 >>> 1;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final int m7a(String str, int i) {
        int length = str.length() * (6 + (1 - i));
        return i == 0 ? length + 1 : length - 1;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public static final String m8d(int i) {
        return new StringBuffer().append("/t/").append(defpackage.c.f18b[defpackage.c.f19a[2]]).append(defpackage.e.b[4]).append(i).append(".t").toString();
    }
}
