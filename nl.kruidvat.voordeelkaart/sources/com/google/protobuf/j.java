package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f20349f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f20350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    k f20353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20354e;

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class b extends j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f20355g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f20356h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f20357i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f20358j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f20359k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f20360l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f20361m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f20362n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f20363o;

        private void S() {
            int i11 = this.f20357i + this.f20358j;
            this.f20357i = i11;
            int i12 = i11 - this.f20360l;
            int i13 = this.f20363o;
            if (i12 <= i13) {
                this.f20358j = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f20358j = i14;
            this.f20357i = i11 - i14;
        }

        private void U() throws IOException {
            if (this.f20357i - this.f20359k >= 10) {
                V();
            } else {
                W();
            }
        }

        private void V() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f20355g;
                int i12 = this.f20359k;
                this.f20359k = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void W() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (L() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.protobuf.j
        public int A() throws IOException {
            return j.c(P());
        }

        @Override // com.google.protobuf.j
        public long B() throws IOException {
            return j.d(Q());
        }

        @Override // com.google.protobuf.j
        public String C() throws IOException {
            int iP = P();
            if (iP > 0) {
                int i11 = this.f20357i;
                int i12 = this.f20359k;
                if (iP <= i11 - i12) {
                    String str = new String(this.f20355g, i12, iP, b0.f20288b);
                    this.f20359k += iP;
                    return str;
                }
            }
            if (iP == 0) {
                return "";
            }
            if (iP < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.protobuf.j
        public String D() throws IOException {
            int iP = P();
            if (iP > 0) {
                int i11 = this.f20357i;
                int i12 = this.f20359k;
                if (iP <= i11 - i12) {
                    String strH = y1.h(this.f20355g, i12, iP);
                    this.f20359k += iP;
                    return strH;
                }
            }
            if (iP == 0) {
                return "";
            }
            if (iP <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.protobuf.j
        public int E() throws IOException {
            if (f()) {
                this.f20361m = 0;
                return 0;
            }
            int iP = P();
            this.f20361m = iP;
            if (z1.a(iP) != 0) {
                return this.f20361m;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.protobuf.j
        public int F() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.j
        public long G() throws IOException {
            return Q();
        }

        @Override // com.google.protobuf.j
        public boolean J(int i11) throws IOException {
            int iB = z1.b(i11);
            if (iB == 0) {
                U();
                return true;
            }
            if (iB == 1) {
                T(8);
                return true;
            }
            if (iB == 2) {
                T(P());
                return true;
            }
            if (iB == 3) {
                K();
                a(z1.c(z1.a(i11), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            T(4);
            return true;
        }

        public byte L() throws IOException {
            int i11 = this.f20359k;
            if (i11 == this.f20357i) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f20355g;
            this.f20359k = i11 + 1;
            return bArr[i11];
        }

        public byte[] M(int i11) throws IOException {
            if (i11 > 0) {
                int i12 = this.f20357i;
                int i13 = this.f20359k;
                if (i11 <= i12 - i13) {
                    int i14 = i11 + i13;
                    this.f20359k = i14;
                    return Arrays.copyOfRange(this.f20355g, i13, i14);
                }
            }
            if (i11 > 0) {
                throw InvalidProtocolBufferException.m();
            }
            if (i11 == 0) {
                return b0.f20290d;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int N() throws IOException {
            int i11 = this.f20359k;
            if (this.f20357i - i11 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f20355g;
            this.f20359k = i11 + 4;
            return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
        }

        public long O() throws IOException {
            int i11 = this.f20359k;
            if (this.f20357i - i11 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f20355g;
            this.f20359k = i11 + 8;
            return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
        }

        public int P() throws IOException {
            int i11;
            int i12 = this.f20359k;
            int i13 = this.f20357i;
            if (i13 != i12) {
                byte[] bArr = this.f20355g;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f20359k = i14;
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
                    this.f20359k = i15;
                    return i11;
                }
            }
            return (int) R();
        }

        public long Q() throws IOException {
            long j11;
            long j12;
            long j13;
            int i11 = this.f20359k;
            int i12 = this.f20357i;
            if (i12 != i11) {
                byte[] bArr = this.f20355g;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f20359k = i13;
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
                    this.f20359k = i14;
                    return j11;
                }
            }
            return R();
        }

        long R() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bL = L();
                j11 |= ((long) (bL & 127)) << i11;
                if ((bL & 128) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void T(int i11) throws IOException {
            if (i11 >= 0) {
                int i12 = this.f20357i;
                int i13 = this.f20359k;
                if (i11 <= i12 - i13) {
                    this.f20359k = i13 + i11;
                    return;
                }
            }
            if (i11 >= 0) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.protobuf.j
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f20361m != i11) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.protobuf.j
        public int e() {
            return this.f20359k - this.f20360l;
        }

        @Override // com.google.protobuf.j
        public boolean f() throws IOException {
            return this.f20359k == this.f20357i;
        }

        @Override // com.google.protobuf.j
        public void n(int i11) {
            this.f20363o = i11;
            S();
        }

        @Override // com.google.protobuf.j
        public int o(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iE = i11 + e();
            if (iE < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i12 = this.f20363o;
            if (iE > i12) {
                throw InvalidProtocolBufferException.m();
            }
            this.f20363o = iE;
            S();
            return i12;
        }

        @Override // com.google.protobuf.j
        public boolean p() throws IOException {
            return Q() != 0;
        }

        @Override // com.google.protobuf.j
        public i q() throws IOException {
            int iP = P();
            if (iP > 0) {
                int i11 = this.f20357i;
                int i12 = this.f20359k;
                if (iP <= i11 - i12) {
                    i iVarO = (this.f20356h && this.f20362n) ? i.O(this.f20355g, i12, iP) : i.l(this.f20355g, i12, iP);
                    this.f20359k += iP;
                    return iVarO;
                }
            }
            return iP == 0 ? i.f20331b : i.N(M(iP));
        }

        @Override // com.google.protobuf.j
        public double r() throws IOException {
            return Double.longBitsToDouble(O());
        }

        @Override // com.google.protobuf.j
        public int s() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.j
        public int t() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.j
        public long u() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.j
        public float v() throws IOException {
            return Float.intBitsToFloat(N());
        }

        @Override // com.google.protobuf.j
        public int w() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.j
        public long x() throws IOException {
            return Q();
        }

        @Override // com.google.protobuf.j
        public int y() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.j
        public long z() throws IOException {
            return O();
        }

        private b(byte[] bArr, int i11, int i12, boolean z11) {
            super();
            this.f20363o = Integer.MAX_VALUE;
            this.f20355g = bArr;
            this.f20357i = i12 + i11;
            this.f20359k = i11;
            this.f20360l = i11;
            this.f20356h = z11;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class c extends j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Iterable<ByteBuffer> f20364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Iterator<ByteBuffer> f20365h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ByteBuffer f20366i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f20367j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f20368k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f20369l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f20370m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f20371n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f20372o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f20373p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f20374q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f20375r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f20376s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f20377t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f20378u;

        private long L() {
            return this.f20378u - this.f20375r;
        }

        private void M() throws InvalidProtocolBufferException {
            if (!this.f20365h.hasNext()) {
                throw InvalidProtocolBufferException.m();
            }
            Z();
        }

        private void O(byte[] bArr, int i11, int i12) throws IOException {
            if (i12 < 0 || i12 > V()) {
                if (i12 > 0) {
                    throw InvalidProtocolBufferException.m();
                }
                if (i12 != 0) {
                    throw InvalidProtocolBufferException.g();
                }
                return;
            }
            int i13 = i12;
            while (i13 > 0) {
                if (L() == 0) {
                    M();
                }
                int iMin = Math.min(i13, (int) L());
                long j11 = iMin;
                x1.p(this.f20375r, bArr, (i12 - i13) + i11, j11);
                i13 -= iMin;
                this.f20375r += j11;
            }
        }

        private void U() {
            int i11 = this.f20369l + this.f20370m;
            this.f20369l = i11;
            int i12 = i11 - this.f20374q;
            int i13 = this.f20371n;
            if (i12 <= i13) {
                this.f20370m = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f20370m = i14;
            this.f20369l = i11 - i14;
        }

        private int V() {
            return (int) ((((long) (this.f20369l - this.f20373p)) - this.f20375r) + this.f20376s);
        }

        private void X() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (N() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private ByteBuffer Y(int i11, int i12) throws IOException {
            int iPosition = this.f20366i.position();
            int iLimit = this.f20366i.limit();
            ByteBuffer byteBuffer = this.f20366i;
            try {
                try {
                    byteBuffer.position(i11);
                    byteBuffer.limit(i12);
                    return this.f20366i.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.m();
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        private void Z() {
            ByteBuffer next = this.f20365h.next();
            this.f20366i = next;
            this.f20373p += (int) (this.f20375r - this.f20376s);
            long jPosition = next.position();
            this.f20375r = jPosition;
            this.f20376s = jPosition;
            this.f20378u = this.f20366i.limit();
            long jK = x1.k(this.f20366i);
            this.f20377t = jK;
            this.f20375r += jK;
            this.f20376s += jK;
            this.f20378u += jK;
        }

        @Override // com.google.protobuf.j
        public int A() throws IOException {
            return j.c(R());
        }

        @Override // com.google.protobuf.j
        public long B() throws IOException {
            return j.d(S());
        }

        @Override // com.google.protobuf.j
        public String C() throws IOException {
            int iR = R();
            if (iR > 0) {
                long j11 = iR;
                long j12 = this.f20378u;
                long j13 = this.f20375r;
                if (j11 <= j12 - j13) {
                    byte[] bArr = new byte[iR];
                    x1.p(j13, bArr, 0L, j11);
                    String str = new String(bArr, b0.f20288b);
                    this.f20375r += j11;
                    return str;
                }
            }
            if (iR > 0 && iR <= V()) {
                byte[] bArr2 = new byte[iR];
                O(bArr2, 0, iR);
                return new String(bArr2, b0.f20288b);
            }
            if (iR == 0) {
                return "";
            }
            if (iR < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.protobuf.j
        public String D() throws IOException {
            int iR = R();
            if (iR > 0) {
                long j11 = iR;
                long j12 = this.f20378u;
                long j13 = this.f20375r;
                if (j11 <= j12 - j13) {
                    String strG = y1.g(this.f20366i, (int) (j13 - this.f20376s), iR);
                    this.f20375r += j11;
                    return strG;
                }
            }
            if (iR >= 0 && iR <= V()) {
                byte[] bArr = new byte[iR];
                O(bArr, 0, iR);
                return y1.h(bArr, 0, iR);
            }
            if (iR == 0) {
                return "";
            }
            if (iR <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.protobuf.j
        public int E() throws IOException {
            if (f()) {
                this.f20372o = 0;
                return 0;
            }
            int iR = R();
            this.f20372o = iR;
            if (z1.a(iR) != 0) {
                return this.f20372o;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.protobuf.j
        public int F() throws IOException {
            return R();
        }

        @Override // com.google.protobuf.j
        public long G() throws IOException {
            return S();
        }

        @Override // com.google.protobuf.j
        public boolean J(int i11) throws IOException {
            int iB = z1.b(i11);
            if (iB == 0) {
                X();
                return true;
            }
            if (iB == 1) {
                W(8);
                return true;
            }
            if (iB == 2) {
                W(R());
                return true;
            }
            if (iB == 3) {
                K();
                a(z1.c(z1.a(i11), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            W(4);
            return true;
        }

        public byte N() throws IOException {
            if (L() == 0) {
                M();
            }
            long j11 = this.f20375r;
            this.f20375r = 1 + j11;
            return x1.w(j11);
        }

        public int P() throws IOException {
            if (L() < 4) {
                return (N() & 255) | ((N() & 255) << 8) | ((N() & 255) << 16) | ((N() & 255) << 24);
            }
            long j11 = this.f20375r;
            this.f20375r = 4 + j11;
            return ((x1.w(j11 + 3) & 255) << 24) | (x1.w(j11) & 255) | ((x1.w(1 + j11) & 255) << 8) | ((x1.w(2 + j11) & 255) << 16);
        }

        public long Q() throws IOException {
            char c11;
            long jN;
            byte bN;
            if (L() >= 8) {
                long j11 = this.f20375r;
                this.f20375r = 8 + j11;
                c11 = '8';
                jN = (((long) x1.w(j11)) & 255) | ((((long) x1.w(1 + j11)) & 255) << 8) | ((((long) x1.w(2 + j11)) & 255) << 16) | ((((long) x1.w(3 + j11)) & 255) << 24) | ((((long) x1.w(4 + j11)) & 255) << 32) | ((((long) x1.w(5 + j11)) & 255) << 40) | ((((long) x1.w(6 + j11)) & 255) << 48);
                bN = x1.w(j11 + 7);
            } else {
                c11 = '8';
                jN = (((long) N()) & 255) | ((((long) N()) & 255) << 8) | ((((long) N()) & 255) << 16) | ((((long) N()) & 255) << 24) | ((((long) N()) & 255) << 32) | ((((long) N()) & 255) << 40) | ((((long) N()) & 255) << 48);
                bN = N();
            }
            return jN | ((((long) bN) & 255) << c11);
        }

        public int R() throws IOException {
            int i11;
            long j11 = this.f20375r;
            if (this.f20378u != j11) {
                long j12 = j11 + 1;
                byte bW = x1.w(j11);
                if (bW >= 0) {
                    this.f20375r++;
                    return bW;
                }
                if (this.f20378u - this.f20375r >= 10) {
                    long j13 = 2 + j11;
                    int iW = (x1.w(j12) << 7) ^ bW;
                    if (iW < 0) {
                        i11 = iW ^ (-128);
                    } else {
                        long j14 = 3 + j11;
                        int iW2 = (x1.w(j13) << 14) ^ iW;
                        if (iW2 >= 0) {
                            i11 = iW2 ^ 16256;
                        } else {
                            long j15 = 4 + j11;
                            int iW3 = iW2 ^ (x1.w(j14) << 21);
                            if (iW3 < 0) {
                                i11 = (-2080896) ^ iW3;
                            } else {
                                j14 = 5 + j11;
                                byte bW2 = x1.w(j15);
                                int i12 = (iW3 ^ (bW2 << 28)) ^ 266354560;
                                if (bW2 < 0) {
                                    j15 = 6 + j11;
                                    if (x1.w(j14) < 0) {
                                        j14 = 7 + j11;
                                        if (x1.w(j15) < 0) {
                                            j15 = 8 + j11;
                                            if (x1.w(j14) < 0) {
                                                j14 = 9 + j11;
                                                if (x1.w(j15) < 0) {
                                                    long j16 = j11 + 10;
                                                    if (x1.w(j14) >= 0) {
                                                        i11 = i12;
                                                        j13 = j16;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i12;
                                }
                                i11 = i12;
                            }
                            j13 = j15;
                        }
                        j13 = j14;
                    }
                    this.f20375r = j13;
                    return i11;
                }
            }
            return (int) T();
        }

        public long S() throws IOException {
            long j11;
            long j12;
            long j13;
            long j14 = this.f20375r;
            if (this.f20378u != j14) {
                long j15 = j14 + 1;
                byte bW = x1.w(j14);
                if (bW >= 0) {
                    this.f20375r++;
                    return bW;
                }
                if (this.f20378u - this.f20375r >= 10) {
                    long j16 = 2 + j14;
                    int iW = (x1.w(j15) << 7) ^ bW;
                    if (iW < 0) {
                        j11 = iW ^ (-128);
                    } else {
                        long j17 = 3 + j14;
                        int iW2 = (x1.w(j16) << 14) ^ iW;
                        if (iW2 >= 0) {
                            j11 = iW2 ^ 16256;
                            j16 = j17;
                        } else {
                            long j18 = 4 + j14;
                            int iW3 = iW2 ^ (x1.w(j17) << 21);
                            if (iW3 < 0) {
                                j11 = (-2080896) ^ iW3;
                                j16 = j18;
                            } else {
                                long j19 = 5 + j14;
                                long jW = (((long) x1.w(j18)) << 28) ^ ((long) iW3);
                                if (jW >= 0) {
                                    j13 = 266354560;
                                } else {
                                    long j21 = 6 + j14;
                                    long jW2 = jW ^ (((long) x1.w(j19)) << 35);
                                    if (jW2 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        j19 = 7 + j14;
                                        jW = jW2 ^ (((long) x1.w(j21)) << 42);
                                        if (jW >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            j21 = 8 + j14;
                                            jW2 = jW ^ (((long) x1.w(j19)) << 49);
                                            if (jW2 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                j19 = 9 + j14;
                                                long jW3 = (jW2 ^ (((long) x1.w(j21)) << 56)) ^ 71499008037633920L;
                                                if (jW3 < 0) {
                                                    long j22 = j14 + 10;
                                                    if (x1.w(j19) >= 0) {
                                                        j16 = j22;
                                                        j11 = jW3;
                                                    }
                                                } else {
                                                    j11 = jW3;
                                                    j16 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j11 = j12 ^ jW2;
                                    j16 = j21;
                                }
                                j11 = j13 ^ jW;
                                j16 = j19;
                            }
                        }
                    }
                    this.f20375r = j16;
                    return j11;
                }
            }
            return T();
        }

        long T() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bN = N();
                j11 |= ((long) (bN & 127)) << i11;
                if ((bN & 128) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void W(int i11) throws IOException {
            if (i11 < 0 || i11 > (((long) (this.f20369l - this.f20373p)) - this.f20375r) + this.f20376s) {
                if (i11 >= 0) {
                    throw InvalidProtocolBufferException.m();
                }
                throw InvalidProtocolBufferException.g();
            }
            while (i11 > 0) {
                if (L() == 0) {
                    M();
                }
                int iMin = Math.min(i11, (int) L());
                i11 -= iMin;
                this.f20375r += (long) iMin;
            }
        }

        @Override // com.google.protobuf.j
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f20372o != i11) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.protobuf.j
        public int e() {
            return (int) ((((long) (this.f20373p - this.f20374q)) + this.f20375r) - this.f20376s);
        }

        @Override // com.google.protobuf.j
        public boolean f() throws IOException {
            return (((long) this.f20373p) + this.f20375r) - this.f20376s == ((long) this.f20369l);
        }

        @Override // com.google.protobuf.j
        public void n(int i11) {
            this.f20371n = i11;
            U();
        }

        @Override // com.google.protobuf.j
        public int o(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iE = i11 + e();
            int i12 = this.f20371n;
            if (iE > i12) {
                throw InvalidProtocolBufferException.m();
            }
            this.f20371n = iE;
            U();
            return i12;
        }

        @Override // com.google.protobuf.j
        public boolean p() throws IOException {
            return S() != 0;
        }

        @Override // com.google.protobuf.j
        public i q() throws IOException {
            int iR = R();
            if (iR > 0) {
                long j11 = iR;
                long j12 = this.f20378u;
                long j13 = this.f20375r;
                if (j11 <= j12 - j13) {
                    if (this.f20367j && this.f20368k) {
                        int i11 = (int) (j13 - this.f20377t);
                        i iVarM = i.M(Y(i11, iR + i11));
                        this.f20375r += j11;
                        return iVarM;
                    }
                    byte[] bArr = new byte[iR];
                    x1.p(j13, bArr, 0L, j11);
                    this.f20375r += j11;
                    return i.N(bArr);
                }
            }
            if (iR <= 0 || iR > V()) {
                if (iR == 0) {
                    return i.f20331b;
                }
                if (iR < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.m();
            }
            if (!this.f20367j || !this.f20368k) {
                byte[] bArr2 = new byte[iR];
                O(bArr2, 0, iR);
                return i.N(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iR > 0) {
                if (L() == 0) {
                    M();
                }
                int iMin = Math.min(iR, (int) L());
                int i12 = (int) (this.f20375r - this.f20377t);
                arrayList.add(i.M(Y(i12, i12 + iMin)));
                iR -= iMin;
                this.f20375r += (long) iMin;
            }
            return i.i(arrayList);
        }

        @Override // com.google.protobuf.j
        public double r() throws IOException {
            return Double.longBitsToDouble(Q());
        }

        @Override // com.google.protobuf.j
        public int s() throws IOException {
            return R();
        }

        @Override // com.google.protobuf.j
        public int t() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.j
        public long u() throws IOException {
            return Q();
        }

        @Override // com.google.protobuf.j
        public float v() throws IOException {
            return Float.intBitsToFloat(P());
        }

        @Override // com.google.protobuf.j
        public int w() throws IOException {
            return R();
        }

        @Override // com.google.protobuf.j
        public long x() throws IOException {
            return S();
        }

        @Override // com.google.protobuf.j
        public int y() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.j
        public long z() throws IOException {
            return Q();
        }

        private c(Iterable<ByteBuffer> iterable, int i11, boolean z11) {
            super();
            this.f20371n = Integer.MAX_VALUE;
            this.f20369l = i11;
            this.f20364g = iterable;
            this.f20365h = iterable.iterator();
            this.f20367j = z11;
            this.f20373p = 0;
            this.f20374q = 0;
            if (i11 != 0) {
                Z();
                return;
            }
            this.f20366i = b0.f20291e;
            this.f20375r = 0L;
            this.f20376s = 0L;
            this.f20378u = 0L;
            this.f20377t = 0L;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class d extends j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f20379g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f20380h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f20381i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f20382j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f20383k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f20384l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f20385m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f20386n;

        private static int L(InputStream inputStream) throws IOException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e11) {
                e11.j();
                throw e11;
            }
        }

        private static int M(InputStream inputStream, byte[] bArr, int i11, int i12) throws IOException {
            try {
                return inputStream.read(bArr, i11, i12);
            } catch (InvalidProtocolBufferException e11) {
                e11.j();
                throw e11;
            }
        }

        private i N(int i11) throws IOException {
            byte[] bArrQ = Q(i11);
            if (bArrQ != null) {
                return i.j(bArrQ);
            }
            int i12 = this.f20383k;
            int i13 = this.f20381i;
            int length = i13 - i12;
            this.f20385m += i13;
            this.f20383k = 0;
            this.f20381i = 0;
            List<byte[]> listR = R(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f20380h, i12, bArr, 0, length);
            for (byte[] bArr2 : listR) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return i.N(bArr);
        }

        private byte[] P(int i11, boolean z11) throws IOException {
            byte[] bArrQ = Q(i11);
            if (bArrQ != null) {
                return z11 ? (byte[]) bArrQ.clone() : bArrQ;
            }
            int i12 = this.f20383k;
            int i13 = this.f20381i;
            int length = i13 - i12;
            this.f20385m += i13;
            this.f20383k = 0;
            this.f20381i = 0;
            List<byte[]> listR = R(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f20380h, i12, bArr, 0, length);
            for (byte[] bArr2 : listR) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] Q(int i11) throws IOException {
            if (i11 == 0) {
                return b0.f20290d;
            }
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i12 = this.f20385m;
            int i13 = this.f20383k;
            int i14 = i12 + i13 + i11;
            if (i14 - this.f20352c > 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i15 = this.f20386n;
            if (i14 > i15) {
                a0((i15 - i12) - i13);
                throw InvalidProtocolBufferException.m();
            }
            int i16 = this.f20381i - i13;
            int i17 = i11 - i16;
            if (i17 >= 4096 && i17 > L(this.f20379g)) {
                return null;
            }
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f20380h, this.f20383k, bArr, 0, i16);
            this.f20385m += this.f20381i;
            this.f20383k = 0;
            this.f20381i = 0;
            while (i16 < i11) {
                int iM = M(this.f20379g, bArr, i16, i11 - i16);
                if (iM == -1) {
                    throw InvalidProtocolBufferException.m();
                }
                this.f20385m += iM;
                i16 += iM;
            }
            return bArr;
        }

        private List<byte[]> R(int i11) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i11 > 0) {
                int iMin = Math.min(i11, 4096);
                byte[] bArr = new byte[iMin];
                int i12 = 0;
                while (i12 < iMin) {
                    int i13 = this.f20379g.read(bArr, i12, iMin - i12);
                    if (i13 == -1) {
                        throw InvalidProtocolBufferException.m();
                    }
                    this.f20385m += i13;
                    i12 += i13;
                }
                i11 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void X() {
            int i11 = this.f20381i + this.f20382j;
            this.f20381i = i11;
            int i12 = this.f20385m + i11;
            int i13 = this.f20386n;
            if (i12 <= i13) {
                this.f20382j = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f20382j = i14;
            this.f20381i = i11 - i14;
        }

        private void Y(int i11) throws IOException {
            if (f0(i11)) {
                return;
            }
            if (i11 <= (this.f20352c - this.f20385m) - this.f20383k) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.l();
        }

        private static long Z(InputStream inputStream, long j11) throws IOException {
            try {
                return inputStream.skip(j11);
            } catch (InvalidProtocolBufferException e11) {
                e11.j();
                throw e11;
            }
        }

        private void b0(int i11) throws IOException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i12 = this.f20385m;
            int i13 = this.f20383k;
            int i14 = i12 + i13 + i11;
            int i15 = this.f20386n;
            if (i14 > i15) {
                a0((i15 - i12) - i13);
                throw InvalidProtocolBufferException.m();
            }
            this.f20385m = i12 + i13;
            int i16 = this.f20381i - i13;
            this.f20381i = 0;
            this.f20383k = 0;
            while (i16 < i11) {
                try {
                    long j11 = i11 - i16;
                    long jZ = Z(this.f20379g, j11);
                    if (jZ < 0 || jZ > j11) {
                        throw new IllegalStateException(this.f20379g.getClass() + "#skip returned invalid result: " + jZ + "\nThe InputStream implementation is buggy.");
                    }
                    if (jZ == 0) {
                        break;
                    } else {
                        i16 += (int) jZ;
                    }
                } finally {
                    this.f20385m += i16;
                    X();
                }
            }
            if (i16 >= i11) {
                return;
            }
            int i17 = this.f20381i;
            int i18 = i17 - this.f20383k;
            this.f20383k = i17;
            Y(1);
            while (true) {
                int i19 = i11 - i18;
                int i21 = this.f20381i;
                if (i19 <= i21) {
                    this.f20383k = i19;
                    return;
                } else {
                    i18 += i21;
                    this.f20383k = i21;
                    Y(1);
                }
            }
        }

        private void c0() throws IOException {
            if (this.f20381i - this.f20383k >= 10) {
                d0();
            } else {
                e0();
            }
        }

        private void d0() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f20380h;
                int i12 = this.f20383k;
                this.f20383k = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void e0() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (O() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private boolean f0(int i11) throws IOException {
            int i12 = this.f20383k;
            int i13 = i12 + i11;
            int i14 = this.f20381i;
            if (i13 <= i14) {
                throw new IllegalStateException("refillBuffer() called when " + i11 + " bytes were already available in buffer");
            }
            int i15 = this.f20352c;
            int i16 = this.f20385m;
            if (i11 > (i15 - i16) - i12 || i16 + i12 + i11 > this.f20386n) {
                return false;
            }
            if (i12 > 0) {
                if (i14 > i12) {
                    byte[] bArr = this.f20380h;
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f20385m += i12;
                this.f20381i -= i12;
                this.f20383k = 0;
            }
            InputStream inputStream = this.f20379g;
            byte[] bArr2 = this.f20380h;
            int i17 = this.f20381i;
            int iM = M(inputStream, bArr2, i17, Math.min(bArr2.length - i17, (this.f20352c - this.f20385m) - i17));
            if (iM == 0 || iM < -1 || iM > this.f20380h.length) {
                throw new IllegalStateException(this.f20379g.getClass() + "#read(byte[]) returned invalid result: " + iM + "\nThe InputStream implementation is buggy.");
            }
            if (iM <= 0) {
                return false;
            }
            this.f20381i += iM;
            X();
            if (this.f20381i >= i11) {
                return true;
            }
            return f0(i11);
        }

        @Override // com.google.protobuf.j
        public int A() throws IOException {
            return j.c(U());
        }

        @Override // com.google.protobuf.j
        public long B() throws IOException {
            return j.d(V());
        }

        @Override // com.google.protobuf.j
        public String C() throws IOException {
            int iU = U();
            if (iU > 0) {
                int i11 = this.f20381i;
                int i12 = this.f20383k;
                if (iU <= i11 - i12) {
                    String str = new String(this.f20380h, i12, iU, b0.f20288b);
                    this.f20383k += iU;
                    return str;
                }
            }
            if (iU == 0) {
                return "";
            }
            if (iU < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (iU > this.f20381i) {
                return new String(P(iU, false), b0.f20288b);
            }
            Y(iU);
            String str2 = new String(this.f20380h, this.f20383k, iU, b0.f20288b);
            this.f20383k += iU;
            return str2;
        }

        @Override // com.google.protobuf.j
        public String D() throws IOException {
            byte[] bArrP;
            int iU = U();
            int i11 = this.f20383k;
            int i12 = this.f20381i;
            if (iU <= i12 - i11 && iU > 0) {
                bArrP = this.f20380h;
                this.f20383k = i11 + iU;
            } else {
                if (iU == 0) {
                    return "";
                }
                if (iU < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                i11 = 0;
                if (iU <= i12) {
                    Y(iU);
                    bArrP = this.f20380h;
                    this.f20383k = iU;
                } else {
                    bArrP = P(iU, false);
                }
            }
            return y1.h(bArrP, i11, iU);
        }

        @Override // com.google.protobuf.j
        public int E() throws IOException {
            if (f()) {
                this.f20384l = 0;
                return 0;
            }
            int iU = U();
            this.f20384l = iU;
            if (z1.a(iU) != 0) {
                return this.f20384l;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.protobuf.j
        public int F() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.j
        public long G() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.j
        public boolean J(int i11) throws IOException {
            int iB = z1.b(i11);
            if (iB == 0) {
                c0();
                return true;
            }
            if (iB == 1) {
                a0(8);
                return true;
            }
            if (iB == 2) {
                a0(U());
                return true;
            }
            if (iB == 3) {
                K();
                a(z1.c(z1.a(i11), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a0(4);
            return true;
        }

        public byte O() throws IOException {
            if (this.f20383k == this.f20381i) {
                Y(1);
            }
            byte[] bArr = this.f20380h;
            int i11 = this.f20383k;
            this.f20383k = i11 + 1;
            return bArr[i11];
        }

        public int S() throws IOException {
            int i11 = this.f20383k;
            if (this.f20381i - i11 < 4) {
                Y(4);
                i11 = this.f20383k;
            }
            byte[] bArr = this.f20380h;
            this.f20383k = i11 + 4;
            return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
        }

        public long T() throws IOException {
            int i11 = this.f20383k;
            if (this.f20381i - i11 < 8) {
                Y(8);
                i11 = this.f20383k;
            }
            byte[] bArr = this.f20380h;
            this.f20383k = i11 + 8;
            return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
        }

        public int U() throws IOException {
            int i11;
            int i12 = this.f20383k;
            int i13 = this.f20381i;
            if (i13 != i12) {
                byte[] bArr = this.f20380h;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f20383k = i14;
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
                    this.f20383k = i15;
                    return i11;
                }
            }
            return (int) W();
        }

        public long V() throws IOException {
            long j11;
            long j12;
            long j13;
            int i11 = this.f20383k;
            int i12 = this.f20381i;
            if (i12 != i11) {
                byte[] bArr = this.f20380h;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f20383k = i13;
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
                    this.f20383k = i14;
                    return j11;
                }
            }
            return W();
        }

        long W() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bO = O();
                j11 |= ((long) (bO & 127)) << i11;
                if ((bO & 128) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.protobuf.j
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f20384l != i11) {
                throw InvalidProtocolBufferException.b();
            }
        }

        public void a0(int i11) throws IOException {
            int i12 = this.f20381i;
            int i13 = this.f20383k;
            if (i11 > i12 - i13 || i11 < 0) {
                b0(i11);
            } else {
                this.f20383k = i13 + i11;
            }
        }

        @Override // com.google.protobuf.j
        public int e() {
            return this.f20385m + this.f20383k;
        }

        @Override // com.google.protobuf.j
        public boolean f() throws IOException {
            return this.f20383k == this.f20381i && !f0(1);
        }

        @Override // com.google.protobuf.j
        public void n(int i11) {
            this.f20386n = i11;
            X();
        }

        @Override // com.google.protobuf.j
        public int o(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i12 = i11 + this.f20385m + this.f20383k;
            int i13 = this.f20386n;
            if (i12 > i13) {
                throw InvalidProtocolBufferException.m();
            }
            this.f20386n = i12;
            X();
            return i13;
        }

        @Override // com.google.protobuf.j
        public boolean p() throws IOException {
            return V() != 0;
        }

        @Override // com.google.protobuf.j
        public i q() throws IOException {
            int iU = U();
            int i11 = this.f20381i;
            int i12 = this.f20383k;
            if (iU <= i11 - i12 && iU > 0) {
                i iVarL = i.l(this.f20380h, i12, iU);
                this.f20383k += iU;
                return iVarL;
            }
            if (iU == 0) {
                return i.f20331b;
            }
            if (iU >= 0) {
                return N(iU);
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.protobuf.j
        public double r() throws IOException {
            return Double.longBitsToDouble(T());
        }

        @Override // com.google.protobuf.j
        public int s() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.j
        public int t() throws IOException {
            return S();
        }

        @Override // com.google.protobuf.j
        public long u() throws IOException {
            return T();
        }

        @Override // com.google.protobuf.j
        public float v() throws IOException {
            return Float.intBitsToFloat(S());
        }

        @Override // com.google.protobuf.j
        public int w() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.j
        public long x() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.j
        public int y() throws IOException {
            return S();
        }

        @Override // com.google.protobuf.j
        public long z() throws IOException {
            return T();
        }

        private d(InputStream inputStream, int i11) {
            super();
            this.f20386n = Integer.MAX_VALUE;
            b0.b(inputStream, "input");
            this.f20379g = inputStream;
            this.f20380h = new byte[i11];
            this.f20381i = 0;
            this.f20383k = 0;
            this.f20385m = 0;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class e extends j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ByteBuffer f20387g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f20388h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f20389i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f20390j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f20391k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f20392l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f20393m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f20394n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f20395o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f20396p;

        private int L(long j11) {
            return (int) (j11 - this.f20389i);
        }

        static boolean M() {
            return x1.J();
        }

        private void T() {
            long j11 = this.f20390j + ((long) this.f20393m);
            this.f20390j = j11;
            int i11 = (int) (j11 - this.f20392l);
            int i12 = this.f20396p;
            if (i11 <= i12) {
                this.f20393m = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f20393m = i13;
            this.f20390j = j11 - ((long) i13);
        }

        private int U() {
            return (int) (this.f20390j - this.f20391k);
        }

        private void W() throws IOException {
            if (U() >= 10) {
                X();
            } else {
                Y();
            }
        }

        private void X() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                long j11 = this.f20391k;
                this.f20391k = 1 + j11;
                if (x1.w(j11) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void Y() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (N() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private ByteBuffer Z(long j11, long j12) throws IOException {
            int iPosition = this.f20387g.position();
            int iLimit = this.f20387g.limit();
            ByteBuffer byteBuffer = this.f20387g;
            try {
                try {
                    byteBuffer.position(L(j11));
                    byteBuffer.limit(L(j12));
                    return this.f20387g.slice();
                } catch (IllegalArgumentException e11) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionM = InvalidProtocolBufferException.m();
                    invalidProtocolBufferExceptionM.initCause(e11);
                    throw invalidProtocolBufferExceptionM;
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        @Override // com.google.protobuf.j
        public int A() throws IOException {
            return j.c(Q());
        }

        @Override // com.google.protobuf.j
        public long B() throws IOException {
            return j.d(R());
        }

        @Override // com.google.protobuf.j
        public String C() throws IOException {
            int iQ = Q();
            if (iQ <= 0 || iQ > U()) {
                if (iQ == 0) {
                    return "";
                }
                if (iQ < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = new byte[iQ];
            long j11 = iQ;
            x1.p(this.f20391k, bArr, 0L, j11);
            String str = new String(bArr, b0.f20288b);
            this.f20391k += j11;
            return str;
        }

        @Override // com.google.protobuf.j
        public String D() throws IOException {
            int iQ = Q();
            if (iQ > 0 && iQ <= U()) {
                String strG = y1.g(this.f20387g, L(this.f20391k), iQ);
                this.f20391k += (long) iQ;
                return strG;
            }
            if (iQ == 0) {
                return "";
            }
            if (iQ <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.protobuf.j
        public int E() throws IOException {
            if (f()) {
                this.f20394n = 0;
                return 0;
            }
            int iQ = Q();
            this.f20394n = iQ;
            if (z1.a(iQ) != 0) {
                return this.f20394n;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.protobuf.j
        public int F() throws IOException {
            return Q();
        }

        @Override // com.google.protobuf.j
        public long G() throws IOException {
            return R();
        }

        @Override // com.google.protobuf.j
        public boolean J(int i11) throws IOException {
            int iB = z1.b(i11);
            if (iB == 0) {
                W();
                return true;
            }
            if (iB == 1) {
                V(8);
                return true;
            }
            if (iB == 2) {
                V(Q());
                return true;
            }
            if (iB == 3) {
                K();
                a(z1.c(z1.a(i11), 4));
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

        public byte N() throws IOException {
            long j11 = this.f20391k;
            if (j11 == this.f20390j) {
                throw InvalidProtocolBufferException.m();
            }
            this.f20391k = 1 + j11;
            return x1.w(j11);
        }

        public int O() throws IOException {
            long j11 = this.f20391k;
            if (this.f20390j - j11 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            this.f20391k = 4 + j11;
            return ((x1.w(j11 + 3) & 255) << 24) | (x1.w(j11) & 255) | ((x1.w(1 + j11) & 255) << 8) | ((x1.w(2 + j11) & 255) << 16);
        }

        public long P() throws IOException {
            long j11 = this.f20391k;
            if (this.f20390j - j11 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            this.f20391k = 8 + j11;
            return ((((long) x1.w(j11 + 7)) & 255) << 56) | (((long) x1.w(j11)) & 255) | ((((long) x1.w(1 + j11)) & 255) << 8) | ((((long) x1.w(2 + j11)) & 255) << 16) | ((((long) x1.w(3 + j11)) & 255) << 24) | ((((long) x1.w(4 + j11)) & 255) << 32) | ((((long) x1.w(5 + j11)) & 255) << 40) | ((((long) x1.w(6 + j11)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.protobuf.x1.w(r3) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int Q() throws java.io.IOException {
            /*
                r9 = this;
                long r0 = r9.f20391k
                long r2 = r9.f20390j
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = com.google.protobuf.x1.w(r0)
                if (r4 < 0) goto L16
                r9.f20391k = r2
                return r4
            L16:
                long r5 = r9.f20390j
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = com.google.protobuf.x1.w(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.x1.w(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.x1.w(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.x1.w(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.x1.w(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.x1.w(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.x1.w(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.google.protobuf.x1.w(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.google.protobuf.x1.w(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.S()
                int r0 = (int) r0
                return r0
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r9.f20391k = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.j.e.Q():int");
        }

        public long R() throws IOException {
            long j11;
            long j12;
            long j13;
            int i11;
            long j14 = this.f20391k;
            if (this.f20390j != j14) {
                long j15 = 1 + j14;
                byte bW = x1.w(j14);
                if (bW >= 0) {
                    this.f20391k = j15;
                    return bW;
                }
                if (this.f20390j - j15 >= 9) {
                    long j16 = 2 + j14;
                    int iW = (x1.w(j15) << 7) ^ bW;
                    if (iW >= 0) {
                        long j17 = 3 + j14;
                        int iW2 = iW ^ (x1.w(j16) << 14);
                        if (iW2 >= 0) {
                            j11 = iW2 ^ 16256;
                            j16 = j17;
                        } else {
                            j16 = 4 + j14;
                            int iW3 = iW2 ^ (x1.w(j17) << 21);
                            if (iW3 < 0) {
                                i11 = (-2080896) ^ iW3;
                            } else {
                                long j18 = 5 + j14;
                                long jW = ((long) iW3) ^ (((long) x1.w(j16)) << 28);
                                if (jW >= 0) {
                                    j13 = 266354560;
                                } else {
                                    long j19 = 6 + j14;
                                    long jW2 = jW ^ (((long) x1.w(j18)) << 35);
                                    if (jW2 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        j18 = 7 + j14;
                                        jW = jW2 ^ (((long) x1.w(j19)) << 42);
                                        if (jW >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j14;
                                            jW2 = jW ^ (((long) x1.w(j18)) << 49);
                                            if (jW2 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                long j21 = j14 + 9;
                                                long jW3 = (jW2 ^ (((long) x1.w(j19)) << 56)) ^ 71499008037633920L;
                                                if (jW3 < 0) {
                                                    long j22 = j14 + 10;
                                                    if (x1.w(j21) >= 0) {
                                                        j16 = j22;
                                                        j11 = jW3;
                                                    }
                                                } else {
                                                    j11 = jW3;
                                                    j16 = j21;
                                                }
                                            }
                                        }
                                    }
                                    j11 = j12 ^ jW2;
                                    j16 = j19;
                                }
                                j11 = j13 ^ jW;
                                j16 = j18;
                            }
                        }
                        this.f20391k = j16;
                        return j11;
                    }
                    i11 = iW ^ (-128);
                    j11 = i11;
                    this.f20391k = j16;
                    return j11;
                }
            }
            return S();
        }

        long S() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bN = N();
                j11 |= ((long) (bN & 127)) << i11;
                if ((bN & 128) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void V(int i11) throws IOException {
            if (i11 >= 0 && i11 <= U()) {
                this.f20391k += (long) i11;
            } else {
                if (i11 >= 0) {
                    throw InvalidProtocolBufferException.m();
                }
                throw InvalidProtocolBufferException.g();
            }
        }

        @Override // com.google.protobuf.j
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f20394n != i11) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.protobuf.j
        public int e() {
            return (int) (this.f20391k - this.f20392l);
        }

        @Override // com.google.protobuf.j
        public boolean f() throws IOException {
            return this.f20391k == this.f20390j;
        }

        @Override // com.google.protobuf.j
        public void n(int i11) {
            this.f20396p = i11;
            T();
        }

        @Override // com.google.protobuf.j
        public int o(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iE = i11 + e();
            int i12 = this.f20396p;
            if (iE > i12) {
                throw InvalidProtocolBufferException.m();
            }
            this.f20396p = iE;
            T();
            return i12;
        }

        @Override // com.google.protobuf.j
        public boolean p() throws IOException {
            return R() != 0;
        }

        @Override // com.google.protobuf.j
        public i q() throws IOException {
            int iQ = Q();
            if (iQ <= 0 || iQ > U()) {
                if (iQ == 0) {
                    return i.f20331b;
                }
                if (iQ < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.m();
            }
            if (this.f20388h && this.f20395o) {
                long j11 = this.f20391k;
                long j12 = iQ;
                ByteBuffer byteBufferZ = Z(j11, j11 + j12);
                this.f20391k += j12;
                return i.M(byteBufferZ);
            }
            byte[] bArr = new byte[iQ];
            long j13 = iQ;
            x1.p(this.f20391k, bArr, 0L, j13);
            this.f20391k += j13;
            return i.N(bArr);
        }

        @Override // com.google.protobuf.j
        public double r() throws IOException {
            return Double.longBitsToDouble(P());
        }

        @Override // com.google.protobuf.j
        public int s() throws IOException {
            return Q();
        }

        @Override // com.google.protobuf.j
        public int t() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.j
        public long u() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.j
        public float v() throws IOException {
            return Float.intBitsToFloat(O());
        }

        @Override // com.google.protobuf.j
        public int w() throws IOException {
            return Q();
        }

        @Override // com.google.protobuf.j
        public long x() throws IOException {
            return R();
        }

        @Override // com.google.protobuf.j
        public int y() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.j
        public long z() throws IOException {
            return P();
        }

        private e(ByteBuffer byteBuffer, boolean z11) {
            super();
            this.f20396p = Integer.MAX_VALUE;
            this.f20387g = byteBuffer;
            long jK = x1.k(byteBuffer);
            this.f20389i = jK;
            this.f20390j = ((long) byteBuffer.limit()) + jK;
            long jPosition = jK + ((long) byteBuffer.position());
            this.f20391k = jPosition;
            this.f20392l = jPosition;
            this.f20388h = z11;
        }
    }

    public static int c(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    public static long d(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    public static j g(InputStream inputStream) {
        return h(inputStream, 4096);
    }

    public static j h(InputStream inputStream, int i11) {
        if (i11 > 0) {
            return inputStream == null ? k(b0.f20290d) : new d(inputStream, i11);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    static j i(Iterable<ByteBuffer> iterable, boolean z11) {
        int i11 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : iterable) {
            iRemaining += byteBuffer.remaining();
            i11 = byteBuffer.hasArray() ? i11 | 1 : byteBuffer.isDirect() ? i11 | 2 : i11 | 4;
        }
        return i11 == 2 ? new c(iterable, iRemaining, z11) : g(new d0(iterable));
    }

    static j j(ByteBuffer byteBuffer, boolean z11) {
        if (byteBuffer.hasArray()) {
            return m(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z11);
        }
        if (byteBuffer.isDirect() && e.M()) {
            return new e(byteBuffer, z11);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return m(bArr, 0, iRemaining, true);
    }

    public static j k(byte[] bArr) {
        return l(bArr, 0, bArr.length);
    }

    public static j l(byte[] bArr, int i11, int i12) {
        return m(bArr, i11, i12, false);
    }

    static j m(byte[] bArr, int i11, int i12, boolean z11) {
        b bVar = new b(bArr, i11, i12, z11);
        try {
            bVar.o(i12);
            return bVar;
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public abstract int A() throws IOException;

    public abstract long B() throws IOException;

    public abstract String C() throws IOException;

    public abstract String D() throws IOException;

    public abstract int E() throws IOException;

    public abstract int F() throws IOException;

    public abstract long G() throws IOException;

    public final int H(int i11) {
        if (i11 >= 0) {
            int i12 = this.f20351b;
            this.f20351b = i11;
            return i12;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i11);
    }

    public final int I(int i11) {
        if (i11 >= 0) {
            int i12 = this.f20352c;
            this.f20352c = i11;
            return i12;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i11);
    }

    public abstract boolean J(int i11) throws IOException;

    public void K() throws IOException {
        int iE;
        do {
            iE = E();
            if (iE == 0) {
                return;
            }
            b();
            this.f20350a++;
            this.f20350a--;
        } while (J(iE));
    }

    public abstract void a(int i11) throws InvalidProtocolBufferException;

    public void b() throws InvalidProtocolBufferException {
        if (this.f20350a >= this.f20351b) {
            throw InvalidProtocolBufferException.i();
        }
    }

    public abstract int e();

    public abstract boolean f() throws IOException;

    public abstract void n(int i11);

    public abstract int o(int i11) throws InvalidProtocolBufferException;

    public abstract boolean p() throws IOException;

    public abstract i q() throws IOException;

    public abstract double r() throws IOException;

    public abstract int s() throws IOException;

    public abstract int t() throws IOException;

    public abstract long u() throws IOException;

    public abstract float v() throws IOException;

    public abstract int w() throws IOException;

    public abstract long x() throws IOException;

    public abstract int y() throws IOException;

    public abstract long z() throws IOException;

    private j() {
        this.f20351b = f20349f;
        this.f20352c = Integer.MAX_VALUE;
        this.f20354e = false;
    }
}
