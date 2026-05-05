package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.p1;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CodedOutputStream extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f18701c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f18702d = o1.E();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    k f18703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18704b;

    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th2);
        }

        OutOfSpaceException(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    private static class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f18705e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f18706f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f18707g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f18708h;

        b(byte[] bArr, int i11, int i12) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i13 = i11 + i12;
            if ((i11 | i12 | (bArr.length - i13)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            this.f18705e = bArr;
            this.f18706f = i11;
            this.f18708h = i11;
            this.f18707g = i13;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void A0(int i11, p0 p0Var) throws IOException {
            L0(1, 3);
            M0(2, i11);
            S0(3, p0Var);
            L0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void B0(int i11, h hVar) throws IOException {
            L0(1, 3);
            M0(2, i11);
            i0(3, hVar);
            L0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void K0(int i11, String str) throws IOException {
            L0(i11, 2);
            U0(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void L0(int i11, int i12) throws IOException {
            N0(q1.c(i11, i12));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void M0(int i11, int i12) throws IOException {
            L0(i11, 0);
            N0(i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void N0(int i11) throws IOException {
            while ((i11 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f18705e;
                    int i12 = this.f18708h;
                    this.f18708h = i12 + 1;
                    bArr[i12] = (byte) ((i11 & 127) | 128);
                    i11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18708h), Integer.valueOf(this.f18707g), 1), e11);
                }
            }
            byte[] bArr2 = this.f18705e;
            int i13 = this.f18708h;
            this.f18708h = i13 + 1;
            bArr2[i13] = (byte) i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void O0(int i11, long j11) throws IOException {
            L0(i11, 0);
            P0(j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void P0(long j11) throws IOException {
            if (CodedOutputStream.f18702d && e0() >= 10) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f18705e;
                    int i11 = this.f18708h;
                    this.f18708h = i11 + 1;
                    o1.K(bArr, i11, (byte) ((((int) j11) & 127) | 128));
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f18705e;
                int i12 = this.f18708h;
                this.f18708h = i12 + 1;
                o1.K(bArr2, i12, (byte) j11);
                return;
            }
            while ((j11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f18705e;
                    int i13 = this.f18708h;
                    this.f18708h = i13 + 1;
                    bArr3[i13] = (byte) ((((int) j11) & 127) | 128);
                    j11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18708h), Integer.valueOf(this.f18707g), 1), e11);
                }
            }
            byte[] bArr4 = this.f18705e;
            int i14 = this.f18708h;
            this.f18708h = i14 + 1;
            bArr4[i14] = (byte) j11;
        }

        public final void Q0(byte[] bArr, int i11, int i12) throws IOException {
            try {
                System.arraycopy(bArr, i11, this.f18705e, this.f18708h, i12);
                this.f18708h += i12;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18708h), Integer.valueOf(this.f18707g), Integer.valueOf(i12)), e11);
            }
        }

        public final void R0(h hVar) throws IOException {
            N0(hVar.size());
            hVar.F(this);
        }

        public final void S0(int i11, p0 p0Var) throws IOException {
            L0(i11, 2);
            T0(p0Var);
        }

        public final void T0(p0 p0Var) throws IOException {
            N0(p0Var.getSerializedSize());
            p0Var.a(this);
        }

        public final void U0(String str) throws IOException {
            int i11 = this.f18708h;
            try {
                int iV = CodedOutputStream.V(str.length() * 3);
                int iV2 = CodedOutputStream.V(str.length());
                if (iV2 != iV) {
                    N0(p1.g(str));
                    this.f18708h = p1.f(str, this.f18705e, this.f18708h, e0());
                    return;
                }
                int i12 = i11 + iV2;
                this.f18708h = i12;
                int iF = p1.f(str, this.f18705e, i12, e0());
                this.f18708h = i11;
                N0((iF - i11) - iV2);
                this.f18708h = iF;
            } catch (p1.d e11) {
                this.f18708h = i11;
                a0(str, e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.g
        public final void a(byte[] bArr, int i11, int i12) throws IOException {
            Q0(bArr, i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int e0() {
            return this.f18707g - this.f18708h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void f0(byte b11) throws IOException {
            try {
                byte[] bArr = this.f18705e;
                int i11 = this.f18708h;
                this.f18708h = i11 + 1;
                bArr[i11] = b11;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18708h), Integer.valueOf(this.f18707g), 1), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void g0(int i11, boolean z11) throws IOException {
            L0(i11, 0);
            f0(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void i0(int i11, h hVar) throws IOException {
            L0(i11, 2);
            R0(hVar);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void n0(int i11, int i12) throws IOException {
            L0(i11, 5);
            o0(i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void o0(int i11) throws IOException {
            try {
                byte[] bArr = this.f18705e;
                int i12 = this.f18708h;
                int i13 = i12 + 1;
                this.f18708h = i13;
                bArr[i12] = (byte) (i11 & 255);
                int i14 = i12 + 2;
                this.f18708h = i14;
                bArr[i13] = (byte) ((i11 >> 8) & 255);
                int i15 = i12 + 3;
                this.f18708h = i15;
                bArr[i14] = (byte) ((i11 >> 16) & 255);
                this.f18708h = i12 + 4;
                bArr[i15] = (byte) ((i11 >> 24) & 255);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18708h), Integer.valueOf(this.f18707g), 1), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void p0(int i11, long j11) throws IOException {
            L0(i11, 1);
            q0(j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void q0(long j11) throws IOException {
            try {
                byte[] bArr = this.f18705e;
                int i11 = this.f18708h;
                int i12 = i11 + 1;
                this.f18708h = i12;
                bArr[i11] = (byte) (((int) j11) & 255);
                int i13 = i11 + 2;
                this.f18708h = i13;
                bArr[i12] = (byte) (((int) (j11 >> 8)) & 255);
                int i14 = i11 + 3;
                this.f18708h = i14;
                bArr[i13] = (byte) (((int) (j11 >> 16)) & 255);
                int i15 = i11 + 4;
                this.f18708h = i15;
                bArr[i14] = (byte) (((int) (j11 >> 24)) & 255);
                int i16 = i11 + 5;
                this.f18708h = i16;
                bArr[i15] = (byte) (((int) (j11 >> 32)) & 255);
                int i17 = i11 + 6;
                this.f18708h = i17;
                bArr[i16] = (byte) (((int) (j11 >> 40)) & 255);
                int i18 = i11 + 7;
                this.f18708h = i18;
                bArr[i17] = (byte) (((int) (j11 >> 48)) & 255);
                this.f18708h = i11 + 8;
                bArr[i18] = (byte) (((int) (j11 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18708h), Integer.valueOf(this.f18707g), 1), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void v0(int i11, int i12) throws IOException {
            L0(i11, 0);
            w0(i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void w0(int i11) throws IOException {
            if (i11 >= 0) {
                N0(i11);
            } else {
                P0(i11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        final void z0(int i11, p0 p0Var, e1 e1Var) throws IOException {
            L0(i11, 2);
            N0(((com.google.crypto.tink.shaded.protobuf.a) p0Var).c(e1Var));
            e1Var.c(p0Var, this.f18703a);
        }
    }

    public static int A(int i11, c0 c0Var) {
        return T(i11) + B(c0Var);
    }

    public static int B(c0 c0Var) {
        return C(c0Var.b());
    }

    static int C(int i11) {
        return V(i11) + i11;
    }

    public static int D(int i11, p0 p0Var) {
        return (T(1) * 2) + U(2, i11) + E(3, p0Var);
    }

    public static int E(int i11, p0 p0Var) {
        return T(i11) + G(p0Var);
    }

    static int F(int i11, p0 p0Var, e1 e1Var) {
        return T(i11) + H(p0Var, e1Var);
    }

    public static int G(p0 p0Var) {
        return C(p0Var.getSerializedSize());
    }

    static int H(p0 p0Var, e1 e1Var) {
        return C(((com.google.crypto.tink.shaded.protobuf.a) p0Var).c(e1Var));
    }

    public static int I(int i11, h hVar) {
        return (T(1) * 2) + U(2, i11) + g(3, hVar);
    }

    public static int J(int i11, int i12) {
        return T(i11) + K(i12);
    }

    public static int K(int i11) {
        return 4;
    }

    public static int L(int i11, long j11) {
        return T(i11) + M(j11);
    }

    public static int M(long j11) {
        return 8;
    }

    public static int N(int i11, int i12) {
        return T(i11) + O(i12);
    }

    public static int O(int i11) {
        return V(Y(i11));
    }

    public static int P(int i11, long j11) {
        return T(i11) + Q(j11);
    }

    public static int Q(long j11) {
        return X(Z(j11));
    }

    public static int R(int i11, String str) {
        return T(i11) + S(str);
    }

    public static int S(String str) {
        int length;
        try {
            length = p1.g(str);
        } catch (p1.d unused) {
            length = str.getBytes(z.f18938b).length;
        }
        return C(length);
    }

    public static int T(int i11) {
        return V(q1.c(i11, 0));
    }

    public static int U(int i11, int i12) {
        return T(i11) + V(i12);
    }

    public static int V(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int W(int i11, long j11) {
        return T(i11) + X(j11);
    }

    public static int X(long j11) {
        int i11;
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (j11 < 0) {
            return 10;
        }
        if (((-34359738368L) & j11) != 0) {
            j11 >>>= 28;
            i11 = 6;
        } else {
            i11 = 2;
        }
        if (((-2097152) & j11) != 0) {
            i11 += 2;
            j11 >>>= 14;
        }
        return (j11 & (-16384)) != 0 ? i11 + 1 : i11;
    }

    public static int Y(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    public static long Z(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    public static CodedOutputStream c0(byte[] bArr) {
        return d0(bArr, 0, bArr.length);
    }

    public static int d(int i11, boolean z11) {
        return T(i11) + e(z11);
    }

    public static CodedOutputStream d0(byte[] bArr, int i11, int i12) {
        return new b(bArr, i11, i12);
    }

    public static int e(boolean z11) {
        return 1;
    }

    public static int f(byte[] bArr) {
        return C(bArr.length);
    }

    public static int g(int i11, h hVar) {
        return T(i11) + h(hVar);
    }

    public static int h(h hVar) {
        return C(hVar.size());
    }

    public static int i(int i11, double d11) {
        return T(i11) + j(d11);
    }

    public static int j(double d11) {
        return 8;
    }

    public static int k(int i11, int i12) {
        return T(i11) + l(i12);
    }

    public static int l(int i11) {
        return w(i11);
    }

    public static int m(int i11, int i12) {
        return T(i11) + n(i12);
    }

    public static int n(int i11) {
        return 4;
    }

    public static int o(int i11, long j11) {
        return T(i11) + p(j11);
    }

    public static int p(long j11) {
        return 8;
    }

    public static int q(int i11, float f11) {
        return T(i11) + r(f11);
    }

    public static int r(float f11) {
        return 4;
    }

    @Deprecated
    static int s(int i11, p0 p0Var, e1 e1Var) {
        return (T(i11) * 2) + u(p0Var, e1Var);
    }

    @Deprecated
    public static int t(p0 p0Var) {
        return p0Var.getSerializedSize();
    }

    @Deprecated
    static int u(p0 p0Var, e1 e1Var) {
        return ((com.google.crypto.tink.shaded.protobuf.a) p0Var).c(e1Var);
    }

    public static int v(int i11, int i12) {
        return T(i11) + w(i12);
    }

    public static int w(int i11) {
        if (i11 >= 0) {
            return V(i11);
        }
        return 10;
    }

    public static int x(int i11, long j11) {
        return T(i11) + y(j11);
    }

    public static int y(long j11) {
        return X(j11);
    }

    public static int z(int i11, c0 c0Var) {
        return (T(1) * 2) + U(2, i11) + A(3, c0Var);
    }

    public abstract void A0(int i11, p0 p0Var) throws IOException;

    public abstract void B0(int i11, h hVar) throws IOException;

    public final void C0(int i11, int i12) throws IOException {
        n0(i11, i12);
    }

    public final void D0(int i11) throws IOException {
        o0(i11);
    }

    public final void E0(int i11, long j11) throws IOException {
        p0(i11, j11);
    }

    public final void F0(long j11) throws IOException {
        q0(j11);
    }

    public final void G0(int i11, int i12) throws IOException {
        M0(i11, Y(i12));
    }

    public final void H0(int i11) throws IOException {
        N0(Y(i11));
    }

    public final void I0(int i11, long j11) throws IOException {
        O0(i11, Z(j11));
    }

    public final void J0(long j11) throws IOException {
        P0(Z(j11));
    }

    public abstract void K0(int i11, String str) throws IOException;

    public abstract void L0(int i11, int i12) throws IOException;

    public abstract void M0(int i11, int i12) throws IOException;

    public abstract void N0(int i11) throws IOException;

    public abstract void O0(int i11, long j11) throws IOException;

    public abstract void P0(long j11) throws IOException;

    @Override // com.google.crypto.tink.shaded.protobuf.g
    public abstract void a(byte[] bArr, int i11, int i12) throws IOException;

    final void a0(String str, p1.d dVar) throws IOException {
        f18701c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(z.f18938b);
        try {
            N0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e11) {
            throw new OutOfSpaceException(e11);
        }
    }

    boolean b0() {
        return this.f18704b;
    }

    public final void c() {
        if (e0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract int e0();

    public abstract void f0(byte b11) throws IOException;

    public abstract void g0(int i11, boolean z11) throws IOException;

    public final void h0(boolean z11) throws IOException {
        f0(z11 ? (byte) 1 : (byte) 0);
    }

    public abstract void i0(int i11, h hVar) throws IOException;

    public final void j0(int i11, double d11) throws IOException {
        p0(i11, Double.doubleToRawLongBits(d11));
    }

    public final void k0(double d11) throws IOException {
        q0(Double.doubleToRawLongBits(d11));
    }

    public final void l0(int i11, int i12) throws IOException {
        v0(i11, i12);
    }

    public final void m0(int i11) throws IOException {
        w0(i11);
    }

    public abstract void n0(int i11, int i12) throws IOException;

    public abstract void o0(int i11) throws IOException;

    public abstract void p0(int i11, long j11) throws IOException;

    public abstract void q0(long j11) throws IOException;

    public final void r0(int i11, float f11) throws IOException {
        n0(i11, Float.floatToRawIntBits(f11));
    }

    public final void s0(float f11) throws IOException {
        o0(Float.floatToRawIntBits(f11));
    }

    @Deprecated
    final void t0(int i11, p0 p0Var, e1 e1Var) throws IOException {
        L0(i11, 3);
        u0(p0Var, e1Var);
        L0(i11, 4);
    }

    @Deprecated
    final void u0(p0 p0Var, e1 e1Var) throws IOException {
        e1Var.c(p0Var, this.f18703a);
    }

    public abstract void v0(int i11, int i12) throws IOException;

    public abstract void w0(int i11) throws IOException;

    public final void x0(int i11, long j11) throws IOException {
        O0(i11, j11);
    }

    public final void y0(long j11) throws IOException {
        P0(j11);
    }

    abstract void z0(int i11, p0 p0Var, e1 e1Var) throws IOException;

    private CodedOutputStream() {
    }
}
