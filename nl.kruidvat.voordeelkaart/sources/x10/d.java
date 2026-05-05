package x10;

import android.util.Log;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CmapSubtable.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f85099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f85100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, List<Integer>> f85101e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<Integer, Integer> f85102f = new HashMap();

    /* JADX INFO: compiled from: CmapSubtable.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f85103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final short f85105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f85106d;

        /* JADX INFO: Access modifiers changed from: private */
        public int e() {
            return this.f85104b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int f() {
            return this.f85103a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public short g() {
            return this.f85105c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int h() {
            return this.f85106d;
        }

        private b(int i11, int i12, short s11, int i13) {
            this.f85103a = i11;
            this.f85104b = i12;
            this.f85105c = s11;
            this.f85106d = i13;
        }
    }

    private void c(int i11) {
        this.f85100d = i(i11 + 1);
        for (Map.Entry<Integer, Integer> entry : this.f85102f.entrySet()) {
            if (this.f85100d[entry.getValue().intValue()] == -1) {
                this.f85100d[entry.getValue().intValue()] = entry.getKey().intValue();
            } else {
                List<Integer> arrayList = this.f85101e.get(entry.getValue());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f85101e.put(entry.getValue(), arrayList);
                    arrayList.add(Integer.valueOf(this.f85100d[entry.getValue().intValue()]));
                    this.f85100d[entry.getValue().intValue()] = Integer.MIN_VALUE;
                }
                arrayList.add(entry.getKey());
            }
        }
    }

    private int d(int i11) {
        int[] iArr;
        if (i11 < 0 || (iArr = this.f85100d) == null || i11 >= iArr.length) {
            return -1;
        }
        return iArr[i11];
    }

    private int[] i(int i11) {
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    @Override // x10.c
    public List<Integer> a(int i11) {
        int iD = d(i11);
        if (iD == -1) {
            return null;
        }
        if (iD != Integer.MIN_VALUE) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(Integer.valueOf(iD));
            return arrayList;
        }
        List<Integer> list = this.f85101e.get(Integer.valueOf(i11));
        if (list == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(list);
        Collections.sort(arrayList2);
        return arrayList2;
    }

    @Override // x10.c
    public int b(int i11) {
        Integer num = this.f85102f.get(Integer.valueOf(i11));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int e() {
        return this.f85098b;
    }

    public int f() {
        return this.f85097a;
    }

    void g(c0 c0Var) throws IOException {
        this.f85097a = c0Var.d0();
        this.f85098b = c0Var.d0();
        this.f85099c = c0Var.b0();
    }

    void h(e eVar, int i11, c0 c0Var) throws IOException {
        c0Var.seek(eVar.c() + this.f85099c);
        int iD0 = c0Var.d0();
        if (iD0 < 8) {
            c0Var.d0();
            c0Var.d0();
        } else {
            c0Var.d0();
            c0Var.b0();
            c0Var.b0();
        }
        if (iD0 == 0) {
            j(c0Var);
            return;
        }
        if (iD0 == 2) {
            o(c0Var, i11);
            return;
        }
        if (iD0 == 4) {
            p(c0Var, i11);
            return;
        }
        if (iD0 == 6) {
            q(c0Var, i11);
            return;
        }
        if (iD0 == 8) {
            r(c0Var, i11);
            return;
        }
        if (iD0 == 10) {
            k(c0Var, i11);
            return;
        }
        switch (iD0) {
            case 12:
                l(c0Var, i11);
                return;
            case 13:
                m(c0Var, i11);
                return;
            case 14:
                n(c0Var, i11);
                return;
            default:
                throw new IOException("Unknown cmap format:" + iD0);
        }
    }

    void j(c0 c0Var) throws IOException {
        byte[] bArrG = c0Var.g(256);
        this.f85100d = i(256);
        this.f85102f = new HashMap(bArrG.length);
        for (int i11 = 0; i11 < bArrG.length; i11++) {
            int i12 = bArrG[i11] & 255;
            this.f85100d[i12] = i11;
            this.f85102f.put(Integer.valueOf(i11), Integer.valueOf(i12));
        }
    }

    void k(c0 c0Var, int i11) throws IOException {
        long jB0 = c0Var.b0();
        long jB02 = c0Var.b0();
        if (jB02 > 2147483647L) {
            throw new IOException("Invalid number of Characters");
        }
        if (jB0 >= 0 && jB0 <= 1114111) {
            long j11 = jB0 + jB02;
            if (j11 <= 1114111 && (j11 < 55296 || j11 > 57343)) {
                return;
            }
        }
        throw new IOException("Invalid character codes, " + String.format("startCode: 0x%X, numChars: %d", Long.valueOf(jB0), Long.valueOf(jB02)));
    }

    void l(c0 c0Var, int i11) throws IOException {
        long j11;
        int i12 = i11;
        long jB0 = c0Var.b0();
        this.f85100d = i(i12);
        this.f85102f = new HashMap(i12);
        if (i12 == 0) {
            Log.w("PdfBox-Android", "subtable has no glyphs");
            return;
        }
        long j12 = 0;
        int iMax = 0;
        long j13 = 0;
        while (j13 < jB0) {
            long jB02 = c0Var.b0();
            long jB03 = c0Var.b0();
            long jB04 = c0Var.b0();
            long j14 = j12;
            if (jB02 < j12 || jB02 > 1114111 || (jB02 >= 55296 && jB02 <= 57343)) {
                throw new IOException("Invalid character code " + String.format("0x%X", Long.valueOf(jB02)));
            }
            if ((jB03 > j14 && jB03 < jB02) || jB03 > 1114111 || (jB03 >= 55296 && jB03 <= 57343)) {
                throw new IOException("Invalid character code " + String.format("0x%X", Long.valueOf(jB03)));
            }
            long j15 = j14;
            while (true) {
                j11 = jB0;
                if (j15 <= jB03 - jB02) {
                    long j16 = jB04 + j15;
                    long j17 = j15;
                    if (j16 >= i12) {
                        Log.w("PdfBox-Android", "Format 12 cmap contains an invalid glyph index");
                        break;
                    }
                    long j18 = jB02 + j17;
                    if (j18 > 1114111) {
                        Log.w("PdfBox-Android", "Format 12 cmap contains character beyond UCS-4");
                    }
                    int i13 = (int) j16;
                    iMax = Math.max(iMax, i13);
                    this.f85102f.put(Integer.valueOf((int) j18), Integer.valueOf(i13));
                    j15 = j17 + 1;
                    i12 = i11;
                    jB0 = j11;
                }
            }
            j13++;
            i12 = i11;
            j12 = j14;
            jB0 = j11;
        }
        c(iMax);
    }

    void m(c0 c0Var, int i11) throws IOException {
        int i12 = i11;
        long jB0 = c0Var.b0();
        this.f85100d = i(i12);
        this.f85102f = new HashMap(i12);
        if (i12 == 0) {
            Log.w("PdfBox-Android", "subtable has no glyphs");
            return;
        }
        long j11 = 0;
        while (j11 < jB0) {
            long jB02 = c0Var.b0();
            long jB03 = c0Var.b0();
            long jB04 = c0Var.b0();
            if (jB04 > i12) {
                Log.w("PdfBox-Android", "Format 13 cmap contains an invalid glyph index");
                return;
            }
            if (jB02 < 0 || jB02 > 1114111 || (jB02 >= 55296 && jB02 <= 57343)) {
                throw new IOException("Invalid character code " + String.format("0x%X", Long.valueOf(jB02)));
            }
            if ((jB03 > 0 && jB03 < jB02) || jB03 > 1114111 || (jB03 >= 55296 && jB03 <= 57343)) {
                throw new IOException("Invalid character code " + String.format("0x%X", Long.valueOf(jB03)));
            }
            long j12 = 0;
            while (j12 <= jB03 - jB02) {
                long j13 = jB0;
                long j14 = jB02 + j12;
                if (j14 > 2147483647L) {
                    throw new IOException("Character Code greater than Integer.MAX_VALUE");
                }
                if (j14 > 1114111) {
                    Log.w("PdfBox-Android", "Format 13 cmap contains character beyond UCS-4");
                }
                int i13 = (int) jB04;
                int i14 = (int) j14;
                this.f85100d[i13] = i14;
                this.f85102f.put(Integer.valueOf(i14), Integer.valueOf(i13));
                j12++;
                jB0 = j13;
            }
            j11++;
            i12 = i11;
        }
    }

    void n(c0 c0Var, int i11) throws IOException {
        Log.w("PdfBox-Android", "Format 14 cmap table is not supported and will be ignored");
    }

    void o(c0 c0Var, int i11) throws IOException {
        b[] bVarArr;
        int[] iArr = new int[256];
        int iMax = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            int iD0 = c0Var.d0();
            iArr[i12] = iD0;
            iMax = Math.max(iMax, iD0 / 8);
        }
        b[] bVarArr2 = new b[iMax + 1];
        for (int i13 = 0; i13 <= iMax; i13++) {
            bVarArr2[i13] = new b(c0Var.d0(), c0Var.d0(), c0Var.A(), (c0Var.d0() - (((r2 - i13) - 1) * 8)) - 2);
        }
        long jE = c0Var.e();
        this.f85100d = i(i11);
        this.f85102f = new HashMap(i11);
        if (i11 == 0) {
            Log.w("PdfBox-Android", "subtable has no glyphs");
            return;
        }
        for (int i14 = 0; i14 <= iMax; i14++) {
            b bVar = bVarArr2[i14];
            int iF = bVar.f();
            int iH = bVar.h();
            short sG = bVar.g();
            int iE = bVar.e();
            c0Var.seek(((long) iH) + jE);
            int i15 = 0;
            while (i15 < iE) {
                int i16 = (i14 << 8) + iF + i15;
                int iD02 = c0Var.d0();
                if (iD02 > 0 && (iD02 = (iD02 + sG) % WXMediaMessage.THUMB_LENGTH_LIMIT) < 0) {
                    iD02 += WXMediaMessage.THUMB_LENGTH_LIMIT;
                }
                if (iD02 >= i11) {
                    StringBuilder sb2 = new StringBuilder();
                    bVarArr = bVarArr2;
                    sb2.append("glyphId ");
                    sb2.append(iD02);
                    sb2.append(" for charcode ");
                    sb2.append(i16);
                    sb2.append(" ignored, numGlyphs is ");
                    sb2.append(i11);
                    Log.w("PdfBox-Android", sb2.toString());
                } else {
                    bVarArr = bVarArr2;
                    this.f85100d[iD02] = i16;
                    this.f85102f.put(Integer.valueOf(i16), Integer.valueOf(iD02));
                }
                i15++;
                bVarArr2 = bVarArr;
            }
        }
    }

    void p(c0 c0Var, int i11) throws IOException {
        int i12;
        int i13;
        int[] iArr;
        int iD0 = c0Var.d0() / 2;
        c0Var.d0();
        c0Var.d0();
        c0Var.d0();
        int[] iArrH0 = c0Var.h0(iD0);
        c0Var.d0();
        int[] iArrH02 = c0Var.h0(iD0);
        int[] iArrH03 = c0Var.h0(iD0);
        long jE = c0Var.e();
        int[] iArrH04 = c0Var.h0(iD0);
        this.f85102f = new HashMap(i11);
        int i14 = 0;
        int iMax = 0;
        while (i14 < iD0) {
            int i15 = iArrH02[i14];
            int i16 = iArrH0[i14];
            int i17 = iArrH03[i14];
            int i18 = iArrH04[i14];
            int i19 = iD0;
            int[] iArr2 = iArrH0;
            long j11 = (((long) i14) * 2) + jE + ((long) i18);
            int i21 = 65535;
            if (i15 != 65535 && i16 != 65535) {
                int i22 = i15;
                while (i22 <= i16) {
                    if (i18 == 0) {
                        i12 = i21;
                        int i23 = (i22 + i17) & i12;
                        iMax = Math.max(i23, iMax);
                        i13 = i22;
                        iArr = iArrH02;
                        this.f85102f.put(Integer.valueOf(i13), Integer.valueOf(i23));
                    } else {
                        i12 = i21;
                        i13 = i22;
                        iArr = iArrH02;
                        c0Var.seek(j11 + (((long) (i13 - i15)) * 2));
                        int iD02 = c0Var.d0();
                        if (iD02 != 0) {
                            int i24 = (iD02 + i17) & i12;
                            int iMax2 = Math.max(i24, iMax);
                            this.f85102f.put(Integer.valueOf(i13), Integer.valueOf(i24));
                            iMax = iMax2;
                        }
                    }
                    i22 = i13 + 1;
                    i21 = i12;
                    iArrH02 = iArr;
                }
            }
            i14++;
            iD0 = i19;
            iArrH0 = iArr2;
            iArrH02 = iArrH02;
        }
        if (this.f85102f.isEmpty()) {
            Log.w("PdfBox-Android", "cmap format 4 subtable is empty");
        } else {
            c(iMax);
        }
    }

    void q(c0 c0Var, int i11) throws IOException {
        int iD0 = c0Var.d0();
        int iD02 = c0Var.d0();
        if (iD02 == 0) {
            return;
        }
        this.f85102f = new HashMap(i11);
        int[] iArrH0 = c0Var.h0(iD02);
        int iMax = 0;
        for (int i12 = 0; i12 < iD02; i12++) {
            iMax = Math.max(iMax, iArrH0[i12]);
            this.f85102f.put(Integer.valueOf(iD0 + i12), Integer.valueOf(iArrH0[i12]));
        }
        c(iMax);
    }

    void r(c0 c0Var, int i11) throws IOException {
        int i12;
        c0 c0Var2 = c0Var;
        int[] iArrA0 = c0Var2.a0(8192);
        long jB0 = c0Var2.b0();
        if (jB0 > 65536) {
            throw new IOException("CMap ( Subtype8 ) is invalid");
        }
        this.f85100d = i(i11);
        this.f85102f = new HashMap(i11);
        if (i11 == 0) {
            Log.w("PdfBox-Android", "subtable has no glyphs");
            return;
        }
        long j11 = 0;
        long j12 = 0;
        while (j12 < jB0) {
            long jB02 = c0Var2.b0();
            long jB03 = c0Var2.b0();
            long jB04 = c0Var2.b0();
            if (jB02 > jB03 || j11 > jB02) {
                throw new IOException("Range invalid");
            }
            long j13 = jB02;
            while (j13 <= jB03) {
                if (j13 > 2147483647L) {
                    throw new IOException("[Sub Format 8] Invalid character code " + j13);
                }
                long j14 = jB0;
                int i13 = (int) j13;
                int i14 = i13 / 8;
                if (i14 >= iArrA0.length) {
                    throw new IOException("[Sub Format 8] Invalid character code " + j13);
                }
                if ((iArrA0[i14] & (1 << (i13 % 8))) == 0) {
                    i12 = i13;
                } else {
                    long j15 = ((((j13 >> 10) + 55232) << 10) + ((1023 & j13) + 56320)) - 56613888;
                    if (j15 > 2147483647L) {
                        throw new IOException("[Sub Format 8] Invalid character code " + j15);
                    }
                    i12 = (int) j15;
                }
                int[] iArr = iArrA0;
                long j16 = jB04 + (j13 - jB02);
                int i15 = i12;
                if (j16 > i11 || j16 > 2147483647L) {
                    throw new IOException("CMap contains an invalid glyph index");
                }
                int i16 = (int) j16;
                this.f85100d[i16] = i15;
                this.f85102f.put(Integer.valueOf(i15), Integer.valueOf(i16));
                j13++;
                iArrA0 = iArr;
                jB0 = j14;
            }
            j12++;
            c0Var2 = c0Var;
            j11 = 0;
        }
    }

    public String toString() {
        return "{" + f() + " " + e() + "}";
    }
}
