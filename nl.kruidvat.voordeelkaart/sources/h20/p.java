package h20;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: Predictor.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: compiled from: Predictor.java */
    private static final class a extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f34105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f34106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f34107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f34108d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f34109e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f34110f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f34111g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte[] f34112h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f34113i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f34114j;

        a(OutputStream outputStream, int i11, int i12, int i13, int i14) {
            super(outputStream);
            this.f34113i = 0;
            this.f34114j = false;
            this.f34105a = i11;
            this.f34106b = i12;
            this.f34107c = i13;
            this.f34108d = i14;
            int iB = p.b(i12, i13, i14);
            this.f34109e = iB;
            this.f34110f = i11 >= 10;
            this.f34111g = new byte[iB];
            this.f34112h = new byte[iB];
        }

        private void e() throws IOException {
            p.c(this.f34105a, this.f34106b, this.f34107c, this.f34108d, this.f34111g, this.f34112h);
            ((FilterOutputStream) this).out.write(this.f34111g);
            f();
        }

        private void f() {
            byte[] bArr = this.f34112h;
            this.f34112h = this.f34111g;
            this.f34111g = bArr;
            this.f34113i = 0;
            this.f34114j = false;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            int i11 = this.f34113i;
            if (i11 > 0) {
                Arrays.fill(this.f34111g, i11, this.f34109e, (byte) 0);
                e();
            }
            super.flush();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            write(bArr, 0, bArr.length);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = i12 + i11;
            while (i11 < i13) {
                if (this.f34110f && this.f34113i == 0 && !this.f34114j) {
                    this.f34105a = bArr[i11] + 10;
                    i11++;
                    this.f34114j = true;
                } else {
                    int iMin = Math.min(this.f34109e - this.f34113i, i13 - i11);
                    System.arraycopy(bArr, i11, this.f34111g, this.f34113i, iMin);
                    int i14 = this.f34113i + iMin;
                    this.f34113i = i14;
                    i11 += iMin;
                    if (i14 == this.f34111g.length) {
                        e();
                    }
                }
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i11) throws IOException {
            throw new UnsupportedOperationException("Not supported");
        }
    }

    static int a(int i11, int i12, int i13, int i14) {
        int i15 = (1 << i13) - 1;
        return (i11 & (~(i15 << i12))) | ((i14 & i15) << i12);
    }

    static int b(int i11, int i12, int i13) {
        return ((i13 * (i11 * i12)) + 7) / 8;
    }

    static void c(int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2) {
        if (i11 == 1) {
            return;
        }
        int i15 = ((i12 * i13) + 7) / 8;
        int length = bArr.length;
        int i16 = 0;
        if (i11 != 2) {
            switch (i11) {
                case 11:
                    for (int i17 = i15; i17 < length; i17++) {
                        bArr[i17] = (byte) (bArr[i17] + bArr[i17 - i15]);
                    }
                    return;
                case 12:
                    break;
                case 13:
                    for (int i18 = 0; i18 < length; i18++) {
                        int i19 = i18 - i15;
                        bArr[i18] = (byte) (((bArr[i18] & 255) + (((i19 >= 0 ? bArr[i19] & 255 : 0) + (bArr2[i18] & 255)) / 2)) & 255);
                    }
                    return;
                case 14:
                    for (int i21 = 0; i21 < length; i21++) {
                        int i22 = bArr[i21] & 255;
                        int i23 = i21 - i15;
                        int i24 = i23 >= 0 ? bArr[i23] & 255 : 0;
                        int i25 = bArr2[i21] & 255;
                        int i26 = i23 >= 0 ? bArr2[i23] & 255 : 0;
                        int i27 = (i24 + i25) - i26;
                        int iAbs = Math.abs(i27 - i24);
                        int iAbs2 = Math.abs(i27 - i25);
                        int iAbs3 = Math.abs(i27 - i26);
                        if (iAbs <= iAbs2 && iAbs <= iAbs3) {
                            bArr[i21] = (byte) ((i22 + i24) & 255);
                        } else if (iAbs2 <= iAbs3) {
                            bArr[i21] = (byte) ((i22 + i25) & 255);
                        } else {
                            bArr[i21] = (byte) ((i22 + i26) & 255);
                        }
                    }
                    return;
                default:
                    return;
            }
            while (i16 < length) {
                bArr[i16] = (byte) (((bArr[i16] & 255) + (bArr2[i16] & 255)) & 255);
                i16++;
            }
            return;
        }
        if (i13 == 8) {
            for (int i28 = i15; i28 < length; i28++) {
                bArr[i28] = (byte) ((bArr[i28] & 255) + (bArr[i28 - i15] & 255));
            }
            return;
        }
        if (i13 == 16) {
            for (int i29 = i15; i29 < length - 1; i29 += 2) {
                int i31 = i29 + 1;
                int i32 = i29 - i15;
                int i33 = ((bArr[i29] & 255) << 8) + (bArr[i31] & 255) + ((bArr[i32] & 255) << 8) + (bArr[i32 + 1] & 255);
                bArr[i29] = (byte) ((i33 >> 8) & 255);
                bArr[i31] = (byte) (i33 & 255);
            }
            return;
        }
        if (i13 != 1 || i12 != 1) {
            int i34 = i14 * i12;
            for (int i35 = i12; i35 < i34; i35++) {
                int i36 = i35 * i13;
                int i37 = i36 / 8;
                int i38 = (8 - (i36 % 8)) - i13;
                int i39 = (i35 - i12) * i13;
                bArr[i37] = (byte) a(bArr[i37], i38, i13, d(bArr[i37], i38, i13) + d(bArr[i39 / 8], (8 - (i39 % 8)) - i13, i13));
            }
            return;
        }
        while (i16 < length) {
            int i41 = 7;
            while (i41 >= 0) {
                int i42 = bArr[i16];
                int i43 = (i42 >> i41) & 1;
                if (i16 != 0 || i41 != 7) {
                    if (((i43 + ((i41 == 7 ? bArr[i16 - 1] : i42 >> (i41 + 1)) & 1)) & 1) == 0) {
                        bArr[i16] = (byte) (i42 & (~(1 << i41)));
                    } else {
                        bArr[i16] = (byte) (i42 | (1 << i41));
                    }
                }
                i41--;
            }
            i16++;
        }
    }

    static int d(int i11, int i12, int i13) {
        return (i11 >>> i12) & ((1 << i13) - 1);
    }

    static OutputStream e(OutputStream outputStream, g20.d dVar) {
        int iB2 = dVar.b2(g20.i.G8);
        return iB2 > 1 ? new a(outputStream, iB2, Math.min(dVar.c2(g20.i.f31070r3, 1), 32), dVar.c2(g20.i.f31014m2, 8), dVar.c2(g20.i.f31091t3, 1)) : outputStream;
    }
}
