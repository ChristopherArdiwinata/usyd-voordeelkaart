package h20;

import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: CCITTFaxDecoderStream.java */
/* JADX INFO: loaded from: classes5.dex */
final class d extends FilterInputStream {
    static final b A;
    static final b B;
    static final c C;
    static final c D;
    static final c E;
    static final c F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final short[][] f34067q = {new short[]{2, 3}, new short[]{2, 3}, new short[]{2, 3}, new short[]{3}, new short[]{4, 5}, new short[]{4, 5, 7}, new short[]{4, 7}, new short[]{24}, new short[]{23, 24, 55, 8, 15}, new short[]{23, 24, 40, 55, 103, 104, 108, 8, 12, 13}, new short[]{18, 19, 20, 21, 22, 23, 28, 29, 30, 31, 36, 39, 40, 43, 44, 51, 52, 53, 55, 56, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 200, 201, 202, 203, 204, 205, 210, 211, 212, 213, 214, 215, 218, 219}, new short[]{74, 75, 76, 77, 82, 83, 84, 85, 90, 91, 100, 101, 108, 109, 114, 115, 116, 117, 118, 119}};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final short[][] f34068r = {new short[]{3, 2}, new short[]{1, 4}, new short[]{6, 5}, new short[]{7}, new short[]{9, 8}, new short[]{10, 11, 12}, new short[]{13, 14}, new short[]{15}, new short[]{16, 17, 0, 18, 64}, new short[]{24, 25, 23, 22, 19, 20, 21, 1792, 1856, 1920}, new short[]{1984, 2048, 2112, 2176, 2240, 2304, 2368, 2432, 2496, 2560, 52, 55, 56, 59, 60, 320, 384, 448, 53, 54, 50, 51, 44, 45, 46, 47, 57, 58, 61, 256, 48, 49, 62, 63, 30, 31, 32, 33, 40, 41, 128, 192, 26, 27, 28, 29, 34, 35, 36, 37, 38, 39, 42, 43}, new short[]{640, 704, 768, 832, 1280, 1344, 1408, 1472, 1536, 1600, 1664, 1728, 512, 576, 896, 960, 1024, 1088, 1152, 1216}};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final short[][] f34069x = {new short[]{7, 8, 11, 12, 14, 15}, new short[]{18, 19, 20, 27, 7, 8}, new short[]{23, 24, 42, 43, 3, 52, 53, 7, 8}, new short[]{19, 23, 24, 36, 39, 40, 43, 3, 55, 4, 8, 12}, new short[]{18, 19, 20, 21, 22, 23, 26, 27, 2, 36, 37, 40, 41, 42, 43, 44, 45, 3, 50, 51, 52, 53, 54, 55, 4, 74, 75, 5, 82, 83, 84, 85, 88, 89, 90, 91, 100, 101, 103, 104, 10, 11}, new short[]{152, 153, 154, 155, 204, 205, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219}, new short[0], new short[]{8, 12, 13}, new short[]{18, 19, 20, 21, 22, 23, 28, 29, 30, 31}};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final short[][] f34070y = {new short[]{2, 3, 4, 5, 6, 7}, new short[]{128, 8, 9, 64, 10, 11}, new short[]{192, 1664, 16, 17, 13, 14, 15, 1, 12}, new short[]{26, 21, 28, 27, 18, 24, 25, 22, 256, 23, 20, 19}, new short[]{33, 34, 35, 36, 37, 38, 31, 32, 29, 53, 54, 39, 40, 41, 42, 43, 44, 30, 61, 62, 63, 0, 320, 384, 45, 59, 60, 46, 49, 50, 51, 52, 55, 56, 57, 58, 448, 512, 640, 576, 47, 48}, new short[]{1472, 1536, 1600, 1728, 704, 768, 832, 896, 960, 1024, 1088, 1152, 1216, 1280, 1344, 1408}, new short[0], new short[]{1792, 1856, 1920}, new short[]{1984, 2048, 2112, 2176, 2240, 2304, 2368, 2432, 2496, 2560}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f34072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f34073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f34074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f34075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f34076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f34077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f34078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f34079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f34080j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f34081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f34082l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f34083m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f34084n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f34085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f34086p;

    /* JADX INFO: compiled from: CCITTFaxDecoderStream.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b f34087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b f34088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f34089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f34090d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f34091e;

        private b() {
            this.f34090d = false;
            this.f34091e = false;
        }

        void a(boolean z11, b bVar) {
            if (z11) {
                this.f34088b = bVar;
            } else {
                this.f34087a = bVar;
            }
        }

        b b(boolean z11) {
            return z11 ? this.f34088b : this.f34087a;
        }

        public String toString() {
            return "[leaf=" + this.f34091e + ", value=" + this.f34089c + ", canBeFill=" + this.f34090d + "]";
        }
    }

    /* JADX INFO: compiled from: CCITTFaxDecoderStream.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f34092a;

        private c() {
            this.f34092a = new b();
        }

        void a(int i11, int i12, int i13) throws IOException {
            b bVar = this.f34092a;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = i11 - 1;
                boolean z11 = ((i12 >> (i15 - i14)) & 1) == 1;
                b bVarB = bVar.b(z11);
                if (bVarB == null) {
                    bVarB = new b();
                    if (i14 == i15) {
                        bVarB.f34089c = i13;
                        bVarB.f34091e = true;
                    }
                    if (i12 == 0) {
                        bVarB.f34090d = true;
                    }
                    bVar.a(z11, bVarB);
                } else if (bVarB.f34091e) {
                    throw new IOException("node is leaf, no other following");
                }
                bVar = bVarB;
            }
        }

        void b(int i11, int i12, b bVar) throws IOException {
            b bVar2 = this.f34092a;
            int i13 = 0;
            while (i13 < i11) {
                int i14 = i11 - 1;
                boolean z11 = ((i12 >> (i14 - i13)) & 1) == 1;
                b bVarB = bVar2.b(z11);
                if (bVarB == null) {
                    b bVar3 = i13 == i14 ? bVar : new b();
                    if (i12 == 0) {
                        bVar3.f34090d = true;
                    }
                    bVar2.a(z11, bVar3);
                    bVar2 = bVar3;
                } else {
                    if (bVarB.f34091e) {
                        throw new IOException("node is leaf, no other following");
                    }
                    bVar2 = bVarB;
                }
                i13++;
            }
        }
    }

    static {
        b bVar = new b();
        A = bVar;
        bVar.f34091e = true;
        bVar.f34089c = -2000;
        b bVar2 = new b();
        B = bVar2;
        bVar2.f34089c = -1000;
        bVar2.f34087a = bVar2;
        bVar2.f34088b = bVar;
        c cVar = new c();
        E = cVar;
        try {
            cVar.b(12, 0, bVar2);
            cVar.b(12, 1, bVar);
            C = new c();
            for (int i11 = 0; i11 < f34067q.length; i11++) {
                try {
                    int i12 = 0;
                    while (true) {
                        short[] sArr = f34067q[i11];
                        if (i12 < sArr.length) {
                            C.a(i11 + 2, sArr[i12], f34068r[i11][i12]);
                            i12++;
                        }
                    }
                } catch (IOException e11) {
                    throw new AssertionError(e11);
                }
            }
            c cVar2 = C;
            cVar2.b(12, 0, B);
            cVar2.b(12, 1, A);
            D = new c();
            for (int i13 = 0; i13 < f34069x.length; i13++) {
                try {
                    int i14 = 0;
                    while (true) {
                        short[] sArr2 = f34069x[i13];
                        if (i14 < sArr2.length) {
                            D.a(i13 + 4, sArr2[i14], f34070y[i13][i14]);
                            i14++;
                        }
                    }
                } catch (IOException e12) {
                    throw new AssertionError(e12);
                }
            }
            c cVar3 = D;
            cVar3.b(12, 0, B);
            cVar3.b(12, 1, A);
            c cVar4 = new c();
            F = cVar4;
            try {
                cVar4.a(4, 1, -3000);
                cVar4.a(3, 1, -4000);
                cVar4.a(1, 1, 0);
                cVar4.a(3, 3, 1);
                cVar4.a(6, 3, 2);
                cVar4.a(7, 3, 3);
                cVar4.a(3, 2, -1);
                cVar4.a(6, 2, -2);
                cVar4.a(7, 2, -3);
            } catch (IOException e13) {
                throw new AssertionError(e13);
            }
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }

    public d(InputStream inputStream, int i11, int i12, long j11, boolean z11) {
        super(inputStream);
        this.f34084n = 0;
        this.f34085o = -1;
        this.f34086p = -1;
        this.f34071a = i11;
        this.f34077g = i12;
        this.f34072b = new byte[(i11 + 7) / 8];
        int i13 = i11 + 2;
        this.f34080j = new int[i13];
        this.f34081k = new int[i13];
        if (i12 == 2) {
            this.f34076f = z11;
            this.f34073c = false;
            this.f34074d = false;
            this.f34075e = false;
            return;
        }
        if (i12 == 3) {
            this.f34076f = z11;
            this.f34073c = (1 & j11) != 0;
            this.f34074d = (4 & j11) != 0;
            this.f34075e = (j11 & 2) != 0;
            return;
        }
        if (i12 != 4) {
            throw new IllegalArgumentException("Illegal parameter: " + i12);
        }
        this.f34076f = z11;
        this.f34073c = false;
        this.f34074d = false;
        this.f34075e = (j11 & 2) != 0;
    }

    private void A() throws IOException {
        if (this.f34079i >= this.f34078h) {
            this.f34078h = 0;
            try {
                g();
            } catch (EOFException e11) {
                if (this.f34078h != 0) {
                    throw e11;
                }
                this.f34078h = -1;
            } catch (ArrayIndexOutOfBoundsException e12) {
                throw new IOException("Malformed CCITT stream", e12);
            }
            this.f34079i = 0;
        }
    }

    private int E(int i11, boolean z11) {
        int i12 = (this.f34084n & (-2)) + (!z11 ? 1 : 0);
        if (i12 > 2) {
            i12 -= 2;
        }
        if (i11 == 0) {
            return i12;
        }
        while (i12 < this.f34082l) {
            if (i11 < this.f34080j[i12]) {
                this.f34084n = i12;
                return i12;
            }
            i12 += 2;
        }
        return -1;
    }

    private boolean I() throws IOException {
        int i11 = this.f34086p;
        if (i11 < 0 || i11 > 7) {
            int i12 = ((FilterInputStream) this).in.read();
            this.f34085o = i12;
            if (i12 == -1) {
                throw new EOFException("Unexpected end of Huffman RLE stream");
            }
            this.f34086p = 0;
        }
        int i13 = this.f34085o;
        boolean z11 = (i13 & 128) != 0;
        this.f34085o = i13 << 1;
        this.f34086p++;
        return z11;
    }

    private void S() {
        this.f34086p = -1;
    }

    private void e() throws IOException {
        int iZ = 0;
        this.f34083m = 0;
        boolean z11 = true;
        do {
            iZ += z11 ? z(D) : z(C);
            int[] iArr = this.f34081k;
            int i11 = this.f34083m;
            this.f34083m = i11 + 1;
            iArr[i11] = iZ;
            z11 = !z11;
        } while (iZ < this.f34071a);
    }

    private void f() throws IOException {
        int i11;
        int i12;
        this.f34082l = this.f34083m;
        int[] iArr = this.f34081k;
        this.f34081k = this.f34080j;
        this.f34080j = iArr;
        int iZ = 0;
        this.f34083m = 0;
        boolean z11 = true;
        while (iZ < this.f34071a) {
            b bVarB = F.f34092a;
            while (true) {
                bVarB = bVarB.b(I());
                if (bVarB != null) {
                    if (bVarB.f34091e) {
                        int i13 = bVarB.f34089c;
                        if (i13 == -4000) {
                            int iZ2 = iZ + z(z11 ? D : C);
                            int[] iArr2 = this.f34081k;
                            int i14 = this.f34083m;
                            this.f34083m = i14 + 1;
                            iArr2[i14] = iZ2;
                            iZ = iZ2 + z(z11 ? C : D);
                            int[] iArr3 = this.f34081k;
                            int i15 = this.f34083m;
                            this.f34083m = i15 + 1;
                            iArr3[i15] = iZ;
                        } else if (i13 != -3000) {
                            int iE = E(iZ, z11);
                            if (iE >= this.f34082l || iE == -1) {
                                i11 = this.f34071a;
                                i12 = bVarB.f34089c;
                            } else {
                                i11 = this.f34080j[iE];
                                i12 = bVarB.f34089c;
                            }
                            iZ = i11 + i12;
                            int[] iArr4 = this.f34081k;
                            int i16 = this.f34083m;
                            iArr4[i16] = iZ;
                            this.f34083m = i16 + 1;
                            z11 = !z11;
                        } else {
                            int iE2 = E(iZ, z11) + 1;
                            iZ = iE2 >= this.f34082l ? this.f34071a : this.f34080j[iE2];
                        }
                    }
                }
            }
        }
    }

    private void g() throws IOException {
        int i11;
        int i12 = this.f34077g;
        if (i12 == 2) {
            k();
        } else if (i12 == 3) {
            s();
        } else {
            if (i12 != 4) {
                throw new IllegalArgumentException("Illegal parameter: " + this.f34077g);
            }
            u();
        }
        this.f34084n = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z11 = true;
        while (true) {
            int i15 = this.f34083m;
            if (i13 > i15) {
                break;
            }
            int i16 = this.f34071a;
            int i17 = i13 != i15 ? this.f34081k[i13] : i16;
            if (i17 <= i16) {
                i16 = i17;
            }
            int i18 = i14 / 8;
            while (true) {
                i11 = i14 % 8;
                if (i11 == 0 || i16 - i14 <= 0) {
                    break;
                }
                byte[] bArr = this.f34072b;
                bArr[i18] = (byte) ((z11 ? 0 : 1 << (7 - i11)) | bArr[i18]);
                i14++;
            }
            if (i11 == 0) {
                i18 = i14 / 8;
                byte b11 = (byte) (z11 ? 0 : 255);
                while (i16 - i14 > 7) {
                    this.f34072b[i18] = b11;
                    i14 += 8;
                    i18++;
                }
            }
            while (i16 - i14 > 0) {
                int i19 = i14 % 8;
                if (i19 == 0) {
                    this.f34072b[i18] = 0;
                }
                byte[] bArr2 = this.f34072b;
                bArr2[i18] = (byte) ((z11 ? 0 : 1 << (7 - i19)) | bArr2[i18]);
                i14++;
            }
            z11 = !z11;
            i13++;
        }
        if (i14 == this.f34071a) {
            this.f34078h = (i14 + 7) / 8;
            return;
        }
        throw new IOException("Sum of run-lengths does not equal scan line width: " + i14 + " > " + this.f34071a);
    }

    private void k() throws IOException {
        if (this.f34076f) {
            S();
        }
        e();
    }

    private void s() throws IOException {
        if (this.f34076f) {
            S();
        }
        loop0: while (true) {
            b bVarB = E.f34092a;
            do {
                bVarB = bVarB.b(I());
                if (bVarB == null) {
                    break;
                }
            } while (!bVarB.f34091e);
            if (this.f34073c || I()) {
                e();
            } else {
                f();
                return;
            }
        }
        if (this.f34073c) {
        }
        e();
    }

    private void u() throws IOException {
        if (this.f34076f) {
            S();
        }
        f();
    }

    private int z(c cVar) throws IOException {
        b bVarB = cVar.f34092a;
        int i11 = 0;
        while (true) {
            bVarB = bVarB.b(I());
            if (bVarB == null) {
                throw new IOException("Unknown code in Huffman RLE stream");
            }
            if (bVarB.f34091e) {
                int i12 = bVarB.f34089c;
                i11 += i12;
                if (i12 < 64) {
                    return i12 >= 0 ? i11 : this.f34071a;
                }
                bVarB = cVar.f34092a;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i11 = this.f34078h;
        if (i11 < 0) {
            return 0;
        }
        if (this.f34079i >= i11) {
            A();
            if (this.f34078h < 0) {
                return 0;
            }
        }
        byte[] bArr = this.f34072b;
        int i12 = this.f34079i;
        this.f34079i = i12 + 1;
        return bArr[i12] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        throw new IOException("mark/reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        int i11 = this.f34078h;
        if (i11 < 0) {
            return -1L;
        }
        if (this.f34079i >= i11) {
            A();
            if (this.f34078h < 0) {
                return -1L;
            }
        }
        int iMin = (int) Math.min(this.f34078h - this.f34079i, j11);
        this.f34079i += iMin;
        return iMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f34078h;
        if (i13 < 0) {
            Arrays.fill(bArr, i11, i11 + i12, (byte) 0);
            return i12;
        }
        if (this.f34079i >= i13) {
            A();
            if (this.f34078h < 0) {
                Arrays.fill(bArr, i11, i11 + i12, (byte) 0);
                return i12;
            }
        }
        int iMin = Math.min(this.f34078h - this.f34079i, i12);
        System.arraycopy(this.f34072b, this.f34079i, bArr, i11, iMin);
        this.f34079i += iMin;
        return iMin;
    }
}
