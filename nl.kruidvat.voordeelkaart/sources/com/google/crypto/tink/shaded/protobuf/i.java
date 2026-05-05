package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f18792f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f18795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    j f18796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18797e;

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class b extends i {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f18798g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f18799h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f18800i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f18801j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f18802k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f18803l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f18804m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f18805n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f18806o;

        private void M() {
            int i11 = this.f18800i + this.f18801j;
            this.f18800i = i11;
            int i12 = i11 - this.f18803l;
            int i13 = this.f18806o;
            if (i12 <= i13) {
                this.f18801j = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f18801j = i14;
            this.f18800i = i11 - i14;
        }

        private void P() throws IOException {
            if (this.f18800i - this.f18802k >= 10) {
                Q();
            } else {
                R();
            }
        }

        private void Q() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f18798g;
                int i12 = this.f18802k;
                this.f18802k = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void R() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (F() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public String A() throws IOException {
            int iJ = J();
            if (iJ > 0) {
                int i11 = this.f18800i;
                int i12 = this.f18802k;
                if (iJ <= i11 - i12) {
                    String strE = p1.e(this.f18798g, i12, iJ);
                    this.f18802k += iJ;
                    return strE;
                }
            }
            if (iJ == 0) {
                return "";
            }
            if (iJ <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int B() throws IOException {
            if (e()) {
                this.f18804m = 0;
                return 0;
            }
            int iJ = J();
            this.f18804m = iJ;
            if (q1.a(iJ) != 0) {
                return this.f18804m;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int C() throws IOException {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long D() throws IOException {
            return K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public boolean E(int i11) throws IOException {
            int iB = q1.b(i11);
            if (iB == 0) {
                P();
                return true;
            }
            if (iB == 1) {
                O(8);
                return true;
            }
            if (iB == 2) {
                O(J());
                return true;
            }
            if (iB == 3) {
                N();
                a(q1.c(q1.a(i11), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            O(4);
            return true;
        }

        public byte F() throws IOException {
            int i11 = this.f18802k;
            if (i11 == this.f18800i) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f18798g;
            this.f18802k = i11 + 1;
            return bArr[i11];
        }

        public byte[] G(int i11) throws IOException {
            if (i11 > 0) {
                int i12 = this.f18800i;
                int i13 = this.f18802k;
                if (i11 <= i12 - i13) {
                    int i14 = i11 + i13;
                    this.f18802k = i14;
                    return Arrays.copyOfRange(this.f18798g, i13, i14);
                }
            }
            if (i11 > 0) {
                throw InvalidProtocolBufferException.m();
            }
            if (i11 == 0) {
                return z.f18940d;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int H() throws IOException {
            int i11 = this.f18802k;
            if (this.f18800i - i11 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f18798g;
            this.f18802k = i11 + 4;
            return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
        }

        public long I() throws IOException {
            int i11 = this.f18802k;
            if (this.f18800i - i11 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f18798g;
            this.f18802k = i11 + 8;
            return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
        }

        public int J() throws IOException {
            int i11;
            int i12 = this.f18802k;
            int i13 = this.f18800i;
            if (i13 != i12) {
                byte[] bArr = this.f18798g;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f18802k = i14;
                    return b11;
                }
                if (i13 - i14 >= 9) {
                    int i15 = i12 + 2;
                    int i16 = (bArr[i14] << 7) ^ b11;
                    if (i16 < 0) {
                        i11 = i16 ^ (-128);
                    } else {
                        int i17 = i12 + 3;
                        int i18 = (bArr[i15] << 14) ^ i16;
                        if (i18 >= 0) {
                            i11 = i18 ^ 16256;
                        } else {
                            int i19 = i12 + 4;
                            int i21 = i18 ^ (bArr[i17] << 21);
                            if (i21 < 0) {
                                i11 = (-2080896) ^ i21;
                            } else {
                                i17 = i12 + 5;
                                byte b12 = bArr[i19];
                                int i22 = (i21 ^ (b12 << 28)) ^ 266354560;
                                if (b12 < 0) {
                                    i19 = i12 + 6;
                                    if (bArr[i17] < 0) {
                                        i17 = i12 + 7;
                                        if (bArr[i19] < 0) {
                                            i19 = i12 + 8;
                                            if (bArr[i17] < 0) {
                                                i17 = i12 + 9;
                                                if (bArr[i19] < 0) {
                                                    int i23 = i12 + 10;
                                                    if (bArr[i17] >= 0) {
                                                        i15 = i23;
                                                        i11 = i22;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i22;
                                }
                                i11 = i22;
                            }
                            i15 = i19;
                        }
                        i15 = i17;
                    }
                    this.f18802k = i15;
                    return i11;
                }
            }
            return (int) L();
        }

        public long K() throws IOException {
            long j11;
            long j12;
            long j13;
            int i11 = this.f18802k;
            int i12 = this.f18800i;
            if (i12 != i11) {
                byte[] bArr = this.f18798g;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f18802k = i13;
                    return b11;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b11;
                    if (i15 < 0) {
                        j11 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            j11 = i17 ^ 16256;
                            i14 = i16;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                long j14 = (-2080896) ^ i19;
                                i14 = i18;
                                j11 = j14;
                            } else {
                                long j15 = i19;
                                i14 = i11 + 5;
                                long j16 = j15 ^ (((long) bArr[i18]) << 28);
                                if (j16 >= 0) {
                                    j13 = 266354560;
                                } else {
                                    int i21 = i11 + 6;
                                    long j17 = j16 ^ (((long) bArr[i14]) << 35);
                                    if (j17 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        i14 = i11 + 7;
                                        j16 = j17 ^ (((long) bArr[i21]) << 42);
                                        if (j16 >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            i21 = i11 + 8;
                                            j17 = j16 ^ (((long) bArr[i14]) << 49);
                                            if (j17 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                i14 = i11 + 9;
                                                long j18 = (j17 ^ (((long) bArr[i21]) << 56)) ^ 71499008037633920L;
                                                if (j18 < 0) {
                                                    int i22 = i11 + 10;
                                                    if (bArr[i14] >= 0) {
                                                        i14 = i22;
                                                    }
                                                }
                                                j11 = j18;
                                            }
                                        }
                                    }
                                    j11 = j17 ^ j12;
                                    i14 = i21;
                                }
                                j11 = j16 ^ j13;
                            }
                        }
                    }
                    this.f18802k = i14;
                    return j11;
                }
            }
            return L();
        }

        long L() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bF = F();
                j11 |= ((long) (bF & 127)) << i11;
                if ((bF & 128) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void N() throws IOException {
            int iB;
            do {
                iB = B();
                if (iB == 0) {
                    return;
                }
            } while (E(iB));
        }

        public void O(int i11) throws IOException {
            if (i11 >= 0) {
                int i12 = this.f18800i;
                int i13 = this.f18802k;
                if (i11 <= i12 - i13) {
                    this.f18802k = i13 + i11;
                    return;
                }
            }
            if (i11 >= 0) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f18804m != i11) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int d() {
            return this.f18802k - this.f18803l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public boolean e() throws IOException {
            return this.f18802k == this.f18800i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public void k(int i11) {
            this.f18806o = i11;
            M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int l(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iD = i11 + d();
            if (iD < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i12 = this.f18806o;
            if (iD > i12) {
                throw InvalidProtocolBufferException.m();
            }
            this.f18806o = iD;
            M();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public boolean m() throws IOException {
            return K() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public h n() throws IOException {
            int iJ = J();
            if (iJ > 0) {
                int i11 = this.f18800i;
                int i12 = this.f18802k;
                if (iJ <= i11 - i12) {
                    h hVarD = (this.f18799h && this.f18805n) ? h.D(this.f18798g, i12, iJ) : h.g(this.f18798g, i12, iJ);
                    this.f18802k += iJ;
                    return hVarD;
                }
            }
            return iJ == 0 ? h.f18756b : h.C(G(iJ));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public double o() throws IOException {
            return Double.longBitsToDouble(I());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int p() throws IOException {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int q() throws IOException {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long r() throws IOException {
            return I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public float s() throws IOException {
            return Float.intBitsToFloat(H());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int t() throws IOException {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long u() throws IOException {
            return K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int v() throws IOException {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long w() throws IOException {
            return I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int x() throws IOException {
            return i.b(J());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long y() throws IOException {
            return i.c(K());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public String z() throws IOException {
            int iJ = J();
            if (iJ > 0) {
                int i11 = this.f18800i;
                int i12 = this.f18802k;
                if (iJ <= i11 - i12) {
                    String str = new String(this.f18798g, i12, iJ, z.f18938b);
                    this.f18802k += iJ;
                    return str;
                }
            }
            if (iJ == 0) {
                return "";
            }
            if (iJ < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        private b(byte[] bArr, int i11, int i12, boolean z11) {
            super();
            this.f18806o = Integer.MAX_VALUE;
            this.f18798g = bArr;
            this.f18800i = i12 + i11;
            this.f18802k = i11;
            this.f18803l = i11;
            this.f18799h = z11;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class c extends i {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f18807g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f18808h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f18809i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f18810j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f18811k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f18812l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f18813m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f18814n;

        private static int F(InputStream inputStream) throws IOException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e11) {
                e11.j();
                throw e11;
            }
        }

        private static int G(InputStream inputStream, byte[] bArr, int i11, int i12) throws IOException {
            try {
                return inputStream.read(bArr, i11, i12);
            } catch (InvalidProtocolBufferException e11) {
                e11.j();
                throw e11;
            }
        }

        private h H(int i11) throws IOException {
            byte[] bArrK = K(i11);
            if (bArrK != null) {
                return h.f(bArrK);
            }
            int i12 = this.f18811k;
            int i13 = this.f18809i;
            int length = i13 - i12;
            this.f18813m += i13;
            this.f18811k = 0;
            this.f18809i = 0;
            List<byte[]> listL = L(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f18808h, i12, bArr, 0, length);
            for (byte[] bArr2 : listL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return h.C(bArr);
        }

        private byte[] J(int i11, boolean z11) throws IOException {
            byte[] bArrK = K(i11);
            if (bArrK != null) {
                return z11 ? (byte[]) bArrK.clone() : bArrK;
            }
            int i12 = this.f18811k;
            int i13 = this.f18809i;
            int length = i13 - i12;
            this.f18813m += i13;
            this.f18811k = 0;
            this.f18809i = 0;
            List<byte[]> listL = L(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f18808h, i12, bArr, 0, length);
            for (byte[] bArr2 : listL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] K(int i11) throws IOException {
            if (i11 == 0) {
                return z.f18940d;
            }
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i12 = this.f18813m;
            int i13 = this.f18811k;
            int i14 = i12 + i13 + i11;
            if (i14 - this.f18795c > 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i15 = this.f18814n;
            if (i14 > i15) {
                V((i15 - i12) - i13);
                throw InvalidProtocolBufferException.m();
            }
            int i16 = this.f18809i - i13;
            int i17 = i11 - i16;
            if (i17 >= 4096 && i17 > F(this.f18807g)) {
                return null;
            }
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f18808h, this.f18811k, bArr, 0, i16);
            this.f18813m += this.f18809i;
            this.f18811k = 0;
            this.f18809i = 0;
            while (i16 < i11) {
                int iG = G(this.f18807g, bArr, i16, i11 - i16);
                if (iG == -1) {
                    throw InvalidProtocolBufferException.m();
                }
                this.f18813m += iG;
                i16 += iG;
            }
            return bArr;
        }

        private List<byte[]> L(int i11) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i11 > 0) {
                int iMin = Math.min(i11, 4096);
                byte[] bArr = new byte[iMin];
                int i12 = 0;
                while (i12 < iMin) {
                    int i13 = this.f18807g.read(bArr, i12, iMin - i12);
                    if (i13 == -1) {
                        throw InvalidProtocolBufferException.m();
                    }
                    this.f18813m += i13;
                    i12 += i13;
                }
                i11 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void R() {
            int i11 = this.f18809i + this.f18810j;
            this.f18809i = i11;
            int i12 = this.f18813m + i11;
            int i13 = this.f18814n;
            if (i12 <= i13) {
                this.f18810j = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f18810j = i14;
            this.f18809i = i11 - i14;
        }

        private void S(int i11) throws IOException {
            if (a0(i11)) {
                return;
            }
            if (i11 <= (this.f18795c - this.f18813m) - this.f18811k) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.l();
        }

        private static long T(InputStream inputStream, long j11) throws IOException {
            try {
                return inputStream.skip(j11);
            } catch (InvalidProtocolBufferException e11) {
                e11.j();
                throw e11;
            }
        }

        private void W(int i11) throws IOException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i12 = this.f18813m;
            int i13 = this.f18811k;
            int i14 = i12 + i13 + i11;
            int i15 = this.f18814n;
            if (i14 > i15) {
                V((i15 - i12) - i13);
                throw InvalidProtocolBufferException.m();
            }
            this.f18813m = i12 + i13;
            int i16 = this.f18809i - i13;
            this.f18809i = 0;
            this.f18811k = 0;
            while (i16 < i11) {
                try {
                    long j11 = i11 - i16;
                    long jT = T(this.f18807g, j11);
                    if (jT < 0 || jT > j11) {
                        throw new IllegalStateException(this.f18807g.getClass() + "#skip returned invalid result: " + jT + "\nThe InputStream implementation is buggy.");
                    }
                    if (jT == 0) {
                        break;
                    } else {
                        i16 += (int) jT;
                    }
                } finally {
                    this.f18813m += i16;
                    R();
                }
            }
            if (i16 >= i11) {
                return;
            }
            int i17 = this.f18809i;
            int i18 = i17 - this.f18811k;
            this.f18811k = i17;
            S(1);
            while (true) {
                int i19 = i11 - i18;
                int i21 = this.f18809i;
                if (i19 <= i21) {
                    this.f18811k = i19;
                    return;
                } else {
                    i18 += i21;
                    this.f18811k = i21;
                    S(1);
                }
            }
        }

        private void X() throws IOException {
            if (this.f18809i - this.f18811k >= 10) {
                Y();
            } else {
                Z();
            }
        }

        private void Y() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f18808h;
                int i12 = this.f18811k;
                this.f18811k = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void Z() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (I() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private boolean a0(int i11) throws IOException {
            int i12 = this.f18811k;
            int i13 = i12 + i11;
            int i14 = this.f18809i;
            if (i13 <= i14) {
                throw new IllegalStateException("refillBuffer() called when " + i11 + " bytes were already available in buffer");
            }
            int i15 = this.f18795c;
            int i16 = this.f18813m;
            if (i11 > (i15 - i16) - i12 || i16 + i12 + i11 > this.f18814n) {
                return false;
            }
            if (i12 > 0) {
                if (i14 > i12) {
                    byte[] bArr = this.f18808h;
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f18813m += i12;
                this.f18809i -= i12;
                this.f18811k = 0;
            }
            InputStream inputStream = this.f18807g;
            byte[] bArr2 = this.f18808h;
            int i17 = this.f18809i;
            int iG = G(inputStream, bArr2, i17, Math.min(bArr2.length - i17, (this.f18795c - this.f18813m) - i17));
            if (iG == 0 || iG < -1 || iG > this.f18808h.length) {
                throw new IllegalStateException(this.f18807g.getClass() + "#read(byte[]) returned invalid result: " + iG + "\nThe InputStream implementation is buggy.");
            }
            if (iG <= 0) {
                return false;
            }
            this.f18809i += iG;
            R();
            if (this.f18809i >= i11) {
                return true;
            }
            return a0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public String A() throws IOException {
            byte[] bArrJ;
            int iO = O();
            int i11 = this.f18811k;
            int i12 = this.f18809i;
            if (iO <= i12 - i11 && iO > 0) {
                bArrJ = this.f18808h;
                this.f18811k = i11 + iO;
            } else {
                if (iO == 0) {
                    return "";
                }
                i11 = 0;
                if (iO <= i12) {
                    S(iO);
                    bArrJ = this.f18808h;
                    this.f18811k = iO;
                } else {
                    bArrJ = J(iO, false);
                }
            }
            return p1.e(bArrJ, i11, iO);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int B() throws IOException {
            if (e()) {
                this.f18812l = 0;
                return 0;
            }
            int iO = O();
            this.f18812l = iO;
            if (q1.a(iO) != 0) {
                return this.f18812l;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int C() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long D() throws IOException {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public boolean E(int i11) throws IOException {
            int iB = q1.b(i11);
            if (iB == 0) {
                X();
                return true;
            }
            if (iB == 1) {
                V(8);
                return true;
            }
            if (iB == 2) {
                V(O());
                return true;
            }
            if (iB == 3) {
                U();
                a(q1.c(q1.a(i11), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            V(4);
            return true;
        }

        public byte I() throws IOException {
            if (this.f18811k == this.f18809i) {
                S(1);
            }
            byte[] bArr = this.f18808h;
            int i11 = this.f18811k;
            this.f18811k = i11 + 1;
            return bArr[i11];
        }

        public int M() throws IOException {
            int i11 = this.f18811k;
            if (this.f18809i - i11 < 4) {
                S(4);
                i11 = this.f18811k;
            }
            byte[] bArr = this.f18808h;
            this.f18811k = i11 + 4;
            return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
        }

        public long N() throws IOException {
            int i11 = this.f18811k;
            if (this.f18809i - i11 < 8) {
                S(8);
                i11 = this.f18811k;
            }
            byte[] bArr = this.f18808h;
            this.f18811k = i11 + 8;
            return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
        }

        public int O() throws IOException {
            int i11;
            int i12 = this.f18811k;
            int i13 = this.f18809i;
            if (i13 != i12) {
                byte[] bArr = this.f18808h;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f18811k = i14;
                    return b11;
                }
                if (i13 - i14 >= 9) {
                    int i15 = i12 + 2;
                    int i16 = (bArr[i14] << 7) ^ b11;
                    if (i16 < 0) {
                        i11 = i16 ^ (-128);
                    } else {
                        int i17 = i12 + 3;
                        int i18 = (bArr[i15] << 14) ^ i16;
                        if (i18 >= 0) {
                            i11 = i18 ^ 16256;
                        } else {
                            int i19 = i12 + 4;
                            int i21 = i18 ^ (bArr[i17] << 21);
                            if (i21 < 0) {
                                i11 = (-2080896) ^ i21;
                            } else {
                                i17 = i12 + 5;
                                byte b12 = bArr[i19];
                                int i22 = (i21 ^ (b12 << 28)) ^ 266354560;
                                if (b12 < 0) {
                                    i19 = i12 + 6;
                                    if (bArr[i17] < 0) {
                                        i17 = i12 + 7;
                                        if (bArr[i19] < 0) {
                                            i19 = i12 + 8;
                                            if (bArr[i17] < 0) {
                                                i17 = i12 + 9;
                                                if (bArr[i19] < 0) {
                                                    int i23 = i12 + 10;
                                                    if (bArr[i17] >= 0) {
                                                        i15 = i23;
                                                        i11 = i22;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i22;
                                }
                                i11 = i22;
                            }
                            i15 = i19;
                        }
                        i15 = i17;
                    }
                    this.f18811k = i15;
                    return i11;
                }
            }
            return (int) Q();
        }

        public long P() throws IOException {
            long j11;
            long j12;
            long j13;
            int i11 = this.f18811k;
            int i12 = this.f18809i;
            if (i12 != i11) {
                byte[] bArr = this.f18808h;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f18811k = i13;
                    return b11;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b11;
                    if (i15 < 0) {
                        j11 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            j11 = i17 ^ 16256;
                            i14 = i16;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                long j14 = (-2080896) ^ i19;
                                i14 = i18;
                                j11 = j14;
                            } else {
                                long j15 = i19;
                                i14 = i11 + 5;
                                long j16 = j15 ^ (((long) bArr[i18]) << 28);
                                if (j16 >= 0) {
                                    j13 = 266354560;
                                } else {
                                    int i21 = i11 + 6;
                                    long j17 = j16 ^ (((long) bArr[i14]) << 35);
                                    if (j17 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        i14 = i11 + 7;
                                        j16 = j17 ^ (((long) bArr[i21]) << 42);
                                        if (j16 >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            i21 = i11 + 8;
                                            j17 = j16 ^ (((long) bArr[i14]) << 49);
                                            if (j17 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                i14 = i11 + 9;
                                                long j18 = (j17 ^ (((long) bArr[i21]) << 56)) ^ 71499008037633920L;
                                                if (j18 < 0) {
                                                    int i22 = i11 + 10;
                                                    if (bArr[i14] >= 0) {
                                                        i14 = i22;
                                                    }
                                                }
                                                j11 = j18;
                                            }
                                        }
                                    }
                                    j11 = j17 ^ j12;
                                    i14 = i21;
                                }
                                j11 = j16 ^ j13;
                            }
                        }
                    }
                    this.f18811k = i14;
                    return j11;
                }
            }
            return Q();
        }

        long Q() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bI = I();
                j11 |= ((long) (bI & 127)) << i11;
                if ((bI & 128) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void U() throws IOException {
            int iB;
            do {
                iB = B();
                if (iB == 0) {
                    return;
                }
            } while (E(iB));
        }

        public void V(int i11) throws IOException {
            int i12 = this.f18809i;
            int i13 = this.f18811k;
            if (i11 > i12 - i13 || i11 < 0) {
                W(i11);
            } else {
                this.f18811k = i13 + i11;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f18812l != i11) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int d() {
            return this.f18813m + this.f18811k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public boolean e() throws IOException {
            return this.f18811k == this.f18809i && !a0(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public void k(int i11) {
            this.f18814n = i11;
            R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int l(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i12 = i11 + this.f18813m + this.f18811k;
            int i13 = this.f18814n;
            if (i12 > i13) {
                throw InvalidProtocolBufferException.m();
            }
            this.f18814n = i12;
            R();
            return i13;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public boolean m() throws IOException {
            return P() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public h n() throws IOException {
            int iO = O();
            int i11 = this.f18809i;
            int i12 = this.f18811k;
            if (iO > i11 - i12 || iO <= 0) {
                return iO == 0 ? h.f18756b : H(iO);
            }
            h hVarG = h.g(this.f18808h, i12, iO);
            this.f18811k += iO;
            return hVarG;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public double o() throws IOException {
            return Double.longBitsToDouble(N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int p() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int q() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long r() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public float s() throws IOException {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int t() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long u() throws IOException {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int v() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long w() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public int x() throws IOException {
            return i.b(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public long y() throws IOException {
            return i.c(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i
        public String z() throws IOException {
            int iO = O();
            if (iO > 0) {
                int i11 = this.f18809i;
                int i12 = this.f18811k;
                if (iO <= i11 - i12) {
                    String str = new String(this.f18808h, i12, iO, z.f18938b);
                    this.f18811k += iO;
                    return str;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO > this.f18809i) {
                return new String(J(iO, false), z.f18938b);
            }
            S(iO);
            String str2 = new String(this.f18808h, this.f18811k, iO, z.f18938b);
            this.f18811k += iO;
            return str2;
        }

        private c(InputStream inputStream, int i11) {
            super();
            this.f18814n = Integer.MAX_VALUE;
            z.b(inputStream, "input");
            this.f18807g = inputStream;
            this.f18808h = new byte[i11];
            this.f18809i = 0;
            this.f18811k = 0;
            this.f18813m = 0;
        }
    }

    public static int b(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    public static long c(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    public static i f(InputStream inputStream) {
        return g(inputStream, 4096);
    }

    public static i g(InputStream inputStream, int i11) {
        if (i11 > 0) {
            return inputStream == null ? h(z.f18940d) : new c(inputStream, i11);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static i h(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public static i i(byte[] bArr, int i11, int i12) {
        return j(bArr, i11, i12, false);
    }

    static i j(byte[] bArr, int i11, int i12, boolean z11) {
        b bVar = new b(bArr, i11, i12, z11);
        try {
            bVar.l(i12);
            return bVar;
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public abstract String A() throws IOException;

    public abstract int B() throws IOException;

    public abstract int C() throws IOException;

    public abstract long D() throws IOException;

    public abstract boolean E(int i11) throws IOException;

    public abstract void a(int i11) throws InvalidProtocolBufferException;

    public abstract int d();

    public abstract boolean e() throws IOException;

    public abstract void k(int i11);

    public abstract int l(int i11) throws InvalidProtocolBufferException;

    public abstract boolean m() throws IOException;

    public abstract h n() throws IOException;

    public abstract double o() throws IOException;

    public abstract int p() throws IOException;

    public abstract int q() throws IOException;

    public abstract long r() throws IOException;

    public abstract float s() throws IOException;

    public abstract int t() throws IOException;

    public abstract long u() throws IOException;

    public abstract int v() throws IOException;

    public abstract long w() throws IOException;

    public abstract int x() throws IOException;

    public abstract long y() throws IOException;

    public abstract String z() throws IOException;

    private i() {
        this.f18794b = f18792f;
        this.f18795c = Integer.MAX_VALUE;
        this.f18797e = false;
    }
}
