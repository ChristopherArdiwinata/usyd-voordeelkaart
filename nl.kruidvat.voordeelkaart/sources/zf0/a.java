package zf0;

import java.io.IOException;
import ti0.g;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
class a {

    /* JADX INFO: renamed from: zf0.a$a, reason: collision with other inner class name */
    private static abstract class AbstractC1358a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f93370a = new byte[4];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f93371b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f93372c;

        protected AbstractC1358a() {
        }

        public void a() {
            long j11 = this.f93372c << 3;
            byte b11 = -128;
            while (true) {
                f(b11);
                if (this.f93371b == 0) {
                    c(j11);
                    b();
                    return;
                }
                b11 = 0;
            }
        }

        protected abstract void b();

        protected abstract void c(long j11);

        protected abstract void d(byte[] bArr, int i11);

        public void e() {
            this.f93372c = 0L;
            this.f93371b = 0;
            int i11 = 0;
            while (true) {
                byte[] bArr = this.f93370a;
                if (i11 >= bArr.length) {
                    return;
                }
                bArr[i11] = 0;
                i11++;
            }
        }

        public void f(byte b11) {
            byte[] bArr = this.f93370a;
            int i11 = this.f93371b;
            int i12 = i11 + 1;
            this.f93371b = i12;
            bArr[i11] = b11;
            if (i12 == bArr.length) {
                d(bArr, 0);
                this.f93371b = 0;
            }
            this.f93372c++;
        }

        public void g(byte[] bArr, int i11, int i12) {
            while (this.f93371b != 0 && i12 > 0) {
                f(bArr[i11]);
                i11++;
                i12--;
            }
            while (i12 > this.f93370a.length) {
                d(bArr, i11);
                byte[] bArr2 = this.f93370a;
                i11 += bArr2.length;
                i12 -= bArr2.length;
                this.f93372c += (long) bArr2.length;
            }
            while (i12 > 0) {
                f(bArr[i11]);
                i11++;
                i12--;
            }
        }
    }

    private static class b extends AbstractC1358a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f93373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f93374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f93375f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f93376g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f93377h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int[] f93378i = new int[80];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f93379j;

        public b() {
            e();
        }

        private int i(int i11, int i12, int i13) {
            return ((~i11) & i13) | (i12 & i11);
        }

        private int j(int i11, int i12, int i13) {
            return (i11 & (i12 | i13)) | (i12 & i13);
        }

        private int l(int i11, int i12, int i13) {
            return (i11 ^ i12) ^ i13;
        }

        @Override // zf0.a.AbstractC1358a
        protected void b() {
            for (int i11 = 16; i11 < 80; i11++) {
                int[] iArr = this.f93378i;
                int i12 = ((iArr[i11 - 3] ^ iArr[i11 - 8]) ^ iArr[i11 - 14]) ^ iArr[i11 - 16];
                iArr[i11] = (i12 >>> 31) | (i12 << 1);
            }
            int iL = this.f93373d;
            int iL2 = this.f93374e;
            int i13 = this.f93375f;
            int i14 = this.f93376g;
            int i15 = this.f93377h;
            int i16 = 0;
            for (int i17 = 0; i17 < 4; i17++) {
                int i18 = i15 + ((iL << 5) | (iL >>> 27)) + i(iL2, i13, i14) + this.f93378i[i16] + 1518500249;
                int i19 = (iL2 >>> 2) | (iL2 << 30);
                int i21 = i14 + ((i18 << 5) | (i18 >>> 27)) + i(iL, i19, i13) + this.f93378i[i16 + 1] + 1518500249;
                int i22 = (iL >>> 2) | (iL << 30);
                int i23 = i13 + ((i21 << 5) | (i21 >>> 27)) + i(i18, i22, i19) + this.f93378i[i16 + 2] + 1518500249;
                i15 = (i18 >>> 2) | (i18 << 30);
                int i24 = i16 + 4;
                iL2 = i19 + ((i23 << 5) | (i23 >>> 27)) + i(i21, i15, i22) + this.f93378i[i16 + 3] + 1518500249;
                i14 = (i21 >>> 2) | (i21 << 30);
                i16 += 5;
                iL = i22 + ((iL2 << 5) | (iL2 >>> 27)) + i(i23, i14, i15) + this.f93378i[i24] + 1518500249;
                i13 = (i23 >>> 2) | (i23 << 30);
            }
            for (int i25 = 0; i25 < 4; i25++) {
                int iL3 = i15 + ((iL << 5) | (iL >>> 27)) + l(iL2, i13, i14) + this.f93378i[i16] + 1859775393;
                int i26 = (iL2 >>> 2) | (iL2 << 30);
                int iL4 = i14 + ((iL3 << 5) | (iL3 >>> 27)) + l(iL, i26, i13) + this.f93378i[i16 + 1] + 1859775393;
                int i27 = (iL >>> 2) | (iL << 30);
                int iL5 = i13 + ((iL4 << 5) | (iL4 >>> 27)) + l(iL3, i27, i26) + this.f93378i[i16 + 2] + 1859775393;
                i15 = (iL3 >>> 2) | (iL3 << 30);
                int i28 = i16 + 4;
                iL2 = i26 + ((iL5 << 5) | (iL5 >>> 27)) + l(iL4, i15, i27) + this.f93378i[i16 + 3] + 1859775393;
                i14 = (iL4 >>> 2) | (iL4 << 30);
                i16 += 5;
                iL = i27 + ((iL2 << 5) | (iL2 >>> 27)) + l(iL5, i14, i15) + this.f93378i[i28] + 1859775393;
                i13 = (iL5 >>> 2) | (iL5 << 30);
            }
            for (int i29 = 0; i29 < 4; i29++) {
                int iJ = i15 + (((((iL << 5) | (iL >>> 27)) + j(iL2, i13, i14)) + this.f93378i[i16]) - 1894007588);
                int iJ2 = i14 + (((((iJ << 5) | (iJ >>> 27)) + j(iL, r2, i13)) + this.f93378i[i16 + 1]) - 1894007588);
                int iJ3 = i13 + (((((iJ2 << 5) | (iJ2 >>> 27)) + j(iJ, r1, r2)) + this.f93378i[i16 + 2]) - 1894007588);
                i15 = (iJ >>> 2) | (iJ << 30);
                int i31 = i16 + 4;
                iL2 = ((iL2 >>> 2) | (iL2 << 30)) + (((((iJ3 << 5) | (iJ3 >>> 27)) + j(iJ2, i15, r1)) + this.f93378i[i16 + 3]) - 1894007588);
                i14 = (iJ2 >>> 2) | (iJ2 << 30);
                i16 += 5;
                iL = ((iL >>> 2) | (iL << 30)) + (((((iL2 << 5) | (iL2 >>> 27)) + j(iJ3, i14, i15)) + this.f93378i[i31]) - 1894007588);
                i13 = (iJ3 >>> 2) | (iJ3 << 30);
            }
            for (int i32 = 0; i32 <= 3; i32++) {
                int iL6 = i15 + (((((iL << 5) | (iL >>> 27)) + l(iL2, i13, i14)) + this.f93378i[i16]) - 899497514);
                int iL7 = i14 + (((((iL6 << 5) | (iL6 >>> 27)) + l(iL, r2, i13)) + this.f93378i[i16 + 1]) - 899497514);
                int iL8 = i13 + (((((iL7 << 5) | (iL7 >>> 27)) + l(iL6, r1, r2)) + this.f93378i[i16 + 2]) - 899497514);
                i15 = (iL6 >>> 2) | (iL6 << 30);
                int i33 = i16 + 4;
                iL2 = ((iL2 >>> 2) | (iL2 << 30)) + (((((iL8 << 5) | (iL8 >>> 27)) + l(iL7, i15, r1)) + this.f93378i[i16 + 3]) - 899497514);
                i14 = (iL7 >>> 2) | (iL7 << 30);
                i16 += 5;
                iL = ((iL >>> 2) | (iL << 30)) + (((((iL2 << 5) | (iL2 >>> 27)) + l(iL8, i14, i15)) + this.f93378i[i33]) - 899497514);
                i13 = (iL8 >>> 2) | (iL8 << 30);
            }
            this.f93373d += iL;
            this.f93374e += iL2;
            this.f93375f += i13;
            this.f93376g += i14;
            this.f93377h += i15;
            this.f93379j = 0;
            for (int i34 = 0; i34 < 16; i34++) {
                this.f93378i[i34] = 0;
            }
        }

        @Override // zf0.a.AbstractC1358a
        protected void c(long j11) {
            if (this.f93379j > 14) {
                b();
            }
            int[] iArr = this.f93378i;
            iArr[14] = (int) (j11 >>> 32);
            iArr[15] = (int) j11;
        }

        @Override // zf0.a.AbstractC1358a
        protected void d(byte[] bArr, int i11) {
            int i12 = (bArr[i11 + 3] & 255) | (bArr[i11] << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
            int[] iArr = this.f93378i;
            int i13 = this.f93379j;
            iArr[i13] = i12;
            int i14 = i13 + 1;
            this.f93379j = i14;
            if (i14 == 16) {
                b();
            }
        }

        @Override // zf0.a.AbstractC1358a
        public void e() {
            super.e();
            this.f93373d = 1732584193;
            this.f93374e = -271733879;
            this.f93375f = -1732584194;
            this.f93376g = 271733878;
            this.f93377h = -1009589776;
            this.f93379j = 0;
            int i11 = 0;
            while (true) {
                int[] iArr = this.f93378i;
                if (i11 == iArr.length) {
                    return;
                }
                iArr[i11] = 0;
                i11++;
            }
        }

        public int h(byte[] bArr, int i11) {
            a();
            g.c(this.f93373d, bArr, i11);
            g.c(this.f93374e, bArr, i11 + 4);
            g.c(this.f93375f, bArr, i11 + 8);
            g.c(this.f93376g, bArr, i11 + 12);
            g.c(this.f93377h, bArr, i11 + 16);
            e();
            return 20;
        }

        public int k() {
            return 20;
        }
    }

    static byte[] a(f fVar) {
        b bVar = new b();
        byte[] bArr = new byte[bVar.k()];
        try {
            byte[] bArrG = fVar.g("DER");
            bVar.g(bArrG, 0, bArrG.length);
            bVar.h(bArr, 0);
            return bArr;
        } catch (IOException unused) {
            return new byte[0];
        }
    }
}
