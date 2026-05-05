package com.google.protobuf;

import com.google.protobuf.y1;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CodedOutputStream extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f20267c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f20268d = x1.I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    l f20269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20270b;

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

    private static abstract class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final byte[] f20271e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f20272f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f20273g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f20274h;

        b(int i11) {
            super();
            if (i11 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i11, 20)];
            this.f20271e = bArr;
            this.f20272f = bArr.length;
        }

        final void b1(byte b11) {
            byte[] bArr = this.f20271e;
            int i11 = this.f20273g;
            this.f20273g = i11 + 1;
            bArr[i11] = b11;
            this.f20274h++;
        }

        final void c1(int i11) {
            byte[] bArr = this.f20271e;
            int i12 = this.f20273g;
            int i13 = i12 + 1;
            this.f20273g = i13;
            bArr[i12] = (byte) (i11 & 255);
            int i14 = i12 + 2;
            this.f20273g = i14;
            bArr[i13] = (byte) ((i11 >> 8) & 255);
            int i15 = i12 + 3;
            this.f20273g = i15;
            bArr[i14] = (byte) ((i11 >> 16) & 255);
            this.f20273g = i12 + 4;
            bArr[i15] = (byte) ((i11 >> 24) & 255);
            this.f20274h += 4;
        }

        final void d1(long j11) {
            byte[] bArr = this.f20271e;
            int i11 = this.f20273g;
            int i12 = i11 + 1;
            this.f20273g = i12;
            bArr[i11] = (byte) (j11 & 255);
            int i13 = i11 + 2;
            this.f20273g = i13;
            bArr[i12] = (byte) ((j11 >> 8) & 255);
            int i14 = i11 + 3;
            this.f20273g = i14;
            bArr[i13] = (byte) ((j11 >> 16) & 255);
            int i15 = i11 + 4;
            this.f20273g = i15;
            bArr[i14] = (byte) (255 & (j11 >> 24));
            int i16 = i11 + 5;
            this.f20273g = i16;
            bArr[i15] = (byte) (((int) (j11 >> 32)) & 255);
            int i17 = i11 + 6;
            this.f20273g = i17;
            bArr[i16] = (byte) (((int) (j11 >> 40)) & 255);
            int i18 = i11 + 7;
            this.f20273g = i18;
            bArr[i17] = (byte) (((int) (j11 >> 48)) & 255);
            this.f20273g = i11 + 8;
            bArr[i18] = (byte) (((int) (j11 >> 56)) & 255);
            this.f20274h += 8;
        }

        final void e1(int i11) {
            if (i11 >= 0) {
                g1(i11);
            } else {
                h1(i11);
            }
        }

        final void f1(int i11, int i12) {
            g1(z1.c(i11, i12));
        }

        final void g1(int i11) {
            if (!CodedOutputStream.f20268d) {
                while ((i11 & (-128)) != 0) {
                    byte[] bArr = this.f20271e;
                    int i12 = this.f20273g;
                    this.f20273g = i12 + 1;
                    bArr[i12] = (byte) ((i11 & 127) | 128);
                    this.f20274h++;
                    i11 >>>= 7;
                }
                byte[] bArr2 = this.f20271e;
                int i13 = this.f20273g;
                this.f20273g = i13 + 1;
                bArr2[i13] = (byte) i11;
                this.f20274h++;
                return;
            }
            long j11 = this.f20273g;
            while ((i11 & (-128)) != 0) {
                byte[] bArr3 = this.f20271e;
                int i14 = this.f20273g;
                this.f20273g = i14 + 1;
                x1.O(bArr3, i14, (byte) ((i11 & 127) | 128));
                i11 >>>= 7;
            }
            byte[] bArr4 = this.f20271e;
            int i15 = this.f20273g;
            this.f20273g = i15 + 1;
            x1.O(bArr4, i15, (byte) i11);
            this.f20274h += (int) (((long) this.f20273g) - j11);
        }

        final void h1(long j11) {
            if (!CodedOutputStream.f20268d) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f20271e;
                    int i11 = this.f20273g;
                    this.f20273g = i11 + 1;
                    bArr[i11] = (byte) ((((int) j11) & 127) | 128);
                    this.f20274h++;
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f20271e;
                int i12 = this.f20273g;
                this.f20273g = i12 + 1;
                bArr2[i12] = (byte) j11;
                this.f20274h++;
                return;
            }
            long j12 = this.f20273g;
            while ((j11 & (-128)) != 0) {
                byte[] bArr3 = this.f20271e;
                int i13 = this.f20273g;
                this.f20273g = i13 + 1;
                x1.O(bArr3, i13, (byte) ((((int) j11) & 127) | 128));
                j11 >>>= 7;
            }
            byte[] bArr4 = this.f20271e;
            int i14 = this.f20273g;
            this.f20273g = i14 + 1;
            x1.O(bArr4, i14, (byte) j11);
            this.f20274h += (int) (((long) this.f20273g) - j12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int i0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final OutputStream f20279i;

        d(OutputStream outputStream, int i11) {
            super(i11);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f20279i = outputStream;
        }

        private void i1() throws IOException {
            this.f20279i.write(this.f20271e, 0, this.f20273g);
            this.f20273g = 0;
        }

        private void j1(int i11) throws IOException {
            if (this.f20272f - this.f20273g < i11) {
                i1();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void E0(int i11, int i12) throws IOException {
            j1(20);
            f1(i11, 0);
            e1(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void F0(int i11) throws IOException {
            if (i11 >= 0) {
                Y0(i11);
            } else {
                a1(i11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        void I0(int i11, u0 u0Var, m1 m1Var) throws IOException {
            W0(i11, 2);
            n1(u0Var, m1Var);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void J0(u0 u0Var) throws IOException {
            Y0(u0Var.getSerializedSize());
            u0Var.d(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void K0(int i11, u0 u0Var) throws IOException {
            W0(1, 3);
            X0(2, i11);
            m1(3, u0Var);
            W0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void L0(int i11, i iVar) throws IOException {
            W0(1, 3);
            X0(2, i11);
            o0(3, iVar);
            W0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void U0(int i11, String str) throws IOException {
            W0(i11, 2);
            V0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void V0(String str) throws IOException {
            int iJ;
            try {
                int length = str.length() * 3;
                int iX = CodedOutputStream.X(length);
                int i11 = iX + length;
                int i12 = this.f20272f;
                if (i11 > i12) {
                    byte[] bArr = new byte[length];
                    int i13 = y1.i(str, bArr, 0, length);
                    Y0(i13);
                    b(bArr, 0, i13);
                    return;
                }
                if (i11 > i12 - this.f20273g) {
                    i1();
                }
                int iX2 = CodedOutputStream.X(str.length());
                int i14 = this.f20273g;
                try {
                    if (iX2 == iX) {
                        int i15 = i14 + iX2;
                        this.f20273g = i15;
                        int i16 = y1.i(str, this.f20271e, i15, this.f20272f - i15);
                        this.f20273g = i14;
                        iJ = (i16 - i14) - iX2;
                        g1(iJ);
                        this.f20273g = i16;
                    } else {
                        iJ = y1.j(str);
                        g1(iJ);
                        this.f20273g = y1.i(str, this.f20271e, this.f20273g, iJ);
                    }
                    this.f20274h += iJ;
                } catch (y1.d e11) {
                    this.f20274h -= this.f20273g - i14;
                    this.f20273g = i14;
                    throw e11;
                } catch (ArrayIndexOutOfBoundsException e12) {
                    throw new OutOfSpaceException(e12);
                }
            } catch (y1.d e13) {
                d0(str, e13);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void W0(int i11, int i12) throws IOException {
            Y0(z1.c(i11, i12));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void X0(int i11, int i12) throws IOException {
            j1(20);
            f1(i11, 0);
            g1(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void Y0(int i11) throws IOException {
            j1(5);
            g1(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void Z0(int i11, long j11) throws IOException {
            j1(20);
            f1(i11, 0);
            h1(j11);
        }

        @Override // com.google.protobuf.h
        public void a(ByteBuffer byteBuffer) throws IOException {
            k1(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void a1(long j11) throws IOException {
            j1(10);
            h1(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.h
        public void b(byte[] bArr, int i11, int i12) throws IOException {
            l1(bArr, i11, i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void c0() throws IOException {
            if (this.f20273g > 0) {
                i1();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void j0(byte b11) throws IOException {
            if (this.f20273g == this.f20272f) {
                i1();
            }
            b1(b11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void k0(int i11, boolean z11) throws IOException {
            j1(11);
            f1(i11, 0);
            b1(z11 ? (byte) 1 : (byte) 0);
        }

        public void k1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i11 = this.f20272f;
            int i12 = this.f20273g;
            if (i11 - i12 >= iRemaining) {
                byteBuffer.get(this.f20271e, i12, iRemaining);
                this.f20273g += iRemaining;
                this.f20274h += iRemaining;
                return;
            }
            int i13 = i11 - i12;
            byteBuffer.get(this.f20271e, i12, i13);
            int i14 = iRemaining - i13;
            this.f20273g = this.f20272f;
            this.f20274h += i13;
            i1();
            while (true) {
                int i15 = this.f20272f;
                if (i14 <= i15) {
                    byteBuffer.get(this.f20271e, 0, i14);
                    this.f20273g = i14;
                    this.f20274h += i14;
                    return;
                } else {
                    byteBuffer.get(this.f20271e, 0, i15);
                    this.f20279i.write(this.f20271e, 0, this.f20272f);
                    int i16 = this.f20272f;
                    i14 -= i16;
                    this.f20274h += i16;
                }
            }
        }

        public void l1(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = this.f20272f;
            int i14 = this.f20273g;
            if (i13 - i14 >= i12) {
                System.arraycopy(bArr, i11, this.f20271e, i14, i12);
                this.f20273g += i12;
                this.f20274h += i12;
                return;
            }
            int i15 = i13 - i14;
            System.arraycopy(bArr, i11, this.f20271e, i14, i15);
            int i16 = i11 + i15;
            int i17 = i12 - i15;
            this.f20273g = this.f20272f;
            this.f20274h += i15;
            i1();
            if (i17 <= this.f20272f) {
                System.arraycopy(bArr, i16, this.f20271e, 0, i17);
                this.f20273g = i17;
            } else {
                this.f20279i.write(bArr, i16, i17);
            }
            this.f20274h += i17;
        }

        public void m1(int i11, u0 u0Var) throws IOException {
            W0(i11, 2);
            J0(u0Var);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void n0(byte[] bArr, int i11, int i12) throws IOException {
            Y0(i12);
            l1(bArr, i11, i12);
        }

        void n1(u0 u0Var, m1 m1Var) throws IOException {
            Y0(((com.google.protobuf.a) u0Var).h(m1Var));
            m1Var.a(u0Var, this.f20269a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void o0(int i11, i iVar) throws IOException {
            W0(i11, 2);
            p0(iVar);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void p0(i iVar) throws IOException {
            Y0(iVar.size());
            iVar.P(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void u0(int i11, int i12) throws IOException {
            j1(14);
            f1(i11, 5);
            c1(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void v0(int i11) throws IOException {
            j1(4);
            c1(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void w0(int i11, long j11) throws IOException {
            j1(18);
            f1(i11, 1);
            d1(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void x0(long j11) throws IOException {
            j1(8);
            d1(j11);
        }
    }

    public static int A(int i11, h0 h0Var) {
        return (V(1) * 2) + W(2, i11) + B(3, h0Var);
    }

    public static int B(int i11, h0 h0Var) {
        return V(i11) + C(h0Var);
    }

    public static int C(h0 h0Var) {
        return D(h0Var.b());
    }

    static int D(int i11) {
        return X(i11) + i11;
    }

    public static int E(int i11, u0 u0Var) {
        return (V(1) * 2) + W(2, i11) + F(3, u0Var);
    }

    public static int F(int i11, u0 u0Var) {
        return V(i11) + H(u0Var);
    }

    static int G(int i11, u0 u0Var, m1 m1Var) {
        return V(i11) + I(u0Var, m1Var);
    }

    public static int H(u0 u0Var) {
        return D(u0Var.getSerializedSize());
    }

    static int I(u0 u0Var, m1 m1Var) {
        return D(((com.google.protobuf.a) u0Var).h(m1Var));
    }

    static int J(int i11) {
        if (i11 > 4096) {
            return 4096;
        }
        return i11;
    }

    public static int K(int i11, i iVar) {
        return (V(1) * 2) + W(2, i11) + h(3, iVar);
    }

    public static int L(int i11, int i12) {
        return V(i11) + M(i12);
    }

    public static int M(int i11) {
        return 4;
    }

    public static int N(int i11, long j11) {
        return V(i11) + O(j11);
    }

    public static int O(long j11) {
        return 8;
    }

    public static int P(int i11, int i12) {
        return V(i11) + Q(i12);
    }

    public static int Q(int i11) {
        return X(a0(i11));
    }

    public static int R(int i11, long j11) {
        return V(i11) + S(j11);
    }

    public static int S(long j11) {
        return Z(b0(j11));
    }

    public static int T(int i11, String str) {
        return V(i11) + U(str);
    }

    public static int U(String str) {
        int length;
        try {
            length = y1.j(str);
        } catch (y1.d unused) {
            length = str.getBytes(b0.f20288b).length;
        }
        return D(length);
    }

    public static int V(int i11) {
        return X(z1.c(i11, 0));
    }

    public static int W(int i11, int i12) {
        return V(i11) + X(i12);
    }

    public static int X(int i11) {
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

    public static int Y(int i11, long j11) {
        return V(i11) + Z(j11);
    }

    public static int Z(long j11) {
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

    public static int a0(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    public static long b0(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    public static int e(int i11, boolean z11) {
        return V(i11) + f(z11);
    }

    public static int f(boolean z11) {
        return 1;
    }

    public static CodedOutputStream f0(OutputStream outputStream, int i11) {
        return new d(outputStream, i11);
    }

    public static int g(byte[] bArr) {
        return D(bArr.length);
    }

    public static CodedOutputStream g0(byte[] bArr) {
        return h0(bArr, 0, bArr.length);
    }

    public static int h(int i11, i iVar) {
        return V(i11) + i(iVar);
    }

    public static CodedOutputStream h0(byte[] bArr, int i11, int i12) {
        return new c(bArr, i11, i12);
    }

    public static int i(i iVar) {
        return D(iVar.size());
    }

    public static int j(int i11, double d11) {
        return V(i11) + k(d11);
    }

    public static int k(double d11) {
        return 8;
    }

    public static int l(int i11, int i12) {
        return V(i11) + m(i12);
    }

    public static int m(int i11) {
        return x(i11);
    }

    public static int n(int i11, int i12) {
        return V(i11) + o(i12);
    }

    public static int o(int i11) {
        return 4;
    }

    public static int p(int i11, long j11) {
        return V(i11) + q(j11);
    }

    public static int q(long j11) {
        return 8;
    }

    public static int r(int i11, float f11) {
        return V(i11) + s(f11);
    }

    public static int s(float f11) {
        return 4;
    }

    @Deprecated
    static int t(int i11, u0 u0Var, m1 m1Var) {
        return (V(i11) * 2) + v(u0Var, m1Var);
    }

    @Deprecated
    public static int u(u0 u0Var) {
        return u0Var.getSerializedSize();
    }

    @Deprecated
    static int v(u0 u0Var, m1 m1Var) {
        return ((com.google.protobuf.a) u0Var).h(m1Var);
    }

    public static int w(int i11, int i12) {
        return V(i11) + x(i12);
    }

    public static int x(int i11) {
        if (i11 >= 0) {
            return X(i11);
        }
        return 10;
    }

    public static int y(int i11, long j11) {
        return V(i11) + z(j11);
    }

    public static int z(long j11) {
        return Z(j11);
    }

    @Deprecated
    public final void A0(int i11, u0 u0Var) throws IOException {
        W0(i11, 3);
        C0(u0Var);
        W0(i11, 4);
    }

    @Deprecated
    final void B0(int i11, u0 u0Var, m1 m1Var) throws IOException {
        W0(i11, 3);
        D0(u0Var, m1Var);
        W0(i11, 4);
    }

    @Deprecated
    public final void C0(u0 u0Var) throws IOException {
        u0Var.d(this);
    }

    @Deprecated
    final void D0(u0 u0Var, m1 m1Var) throws IOException {
        m1Var.a(u0Var, this.f20269a);
    }

    public abstract void E0(int i11, int i12) throws IOException;

    public abstract void F0(int i11) throws IOException;

    public final void G0(int i11, long j11) throws IOException {
        Z0(i11, j11);
    }

    public final void H0(long j11) throws IOException {
        a1(j11);
    }

    abstract void I0(int i11, u0 u0Var, m1 m1Var) throws IOException;

    public abstract void J0(u0 u0Var) throws IOException;

    public abstract void K0(int i11, u0 u0Var) throws IOException;

    public abstract void L0(int i11, i iVar) throws IOException;

    public final void M0(int i11, int i12) throws IOException {
        u0(i11, i12);
    }

    public final void N0(int i11) throws IOException {
        v0(i11);
    }

    public final void O0(int i11, long j11) throws IOException {
        w0(i11, j11);
    }

    public final void P0(long j11) throws IOException {
        x0(j11);
    }

    public final void Q0(int i11, int i12) throws IOException {
        X0(i11, a0(i12));
    }

    public final void R0(int i11) throws IOException {
        Y0(a0(i11));
    }

    public final void S0(int i11, long j11) throws IOException {
        Z0(i11, b0(j11));
    }

    public final void T0(long j11) throws IOException {
        a1(b0(j11));
    }

    public abstract void U0(int i11, String str) throws IOException;

    public abstract void V0(String str) throws IOException;

    public abstract void W0(int i11, int i12) throws IOException;

    public abstract void X0(int i11, int i12) throws IOException;

    public abstract void Y0(int i11) throws IOException;

    public abstract void Z0(int i11, long j11) throws IOException;

    public abstract void a1(long j11) throws IOException;

    @Override // com.google.protobuf.h
    public abstract void b(byte[] bArr, int i11, int i12) throws IOException;

    public abstract void c0() throws IOException;

    public final void d() {
        if (i0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void d0(String str, y1.d dVar) throws IOException {
        f20267c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(b0.f20288b);
        try {
            Y0(bytes.length);
            b(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e11) {
            throw new OutOfSpaceException(e11);
        }
    }

    boolean e0() {
        return this.f20270b;
    }

    public abstract int i0();

    public abstract void j0(byte b11) throws IOException;

    public abstract void k0(int i11, boolean z11) throws IOException;

    public final void l0(boolean z11) throws IOException {
        j0(z11 ? (byte) 1 : (byte) 0);
    }

    public final void m0(byte[] bArr) throws IOException {
        n0(bArr, 0, bArr.length);
    }

    abstract void n0(byte[] bArr, int i11, int i12) throws IOException;

    public abstract void o0(int i11, i iVar) throws IOException;

    public abstract void p0(i iVar) throws IOException;

    public final void q0(int i11, double d11) throws IOException {
        w0(i11, Double.doubleToRawLongBits(d11));
    }

    public final void r0(double d11) throws IOException {
        x0(Double.doubleToRawLongBits(d11));
    }

    public final void s0(int i11, int i12) throws IOException {
        E0(i11, i12);
    }

    public final void t0(int i11) throws IOException {
        F0(i11);
    }

    public abstract void u0(int i11, int i12) throws IOException;

    public abstract void v0(int i11) throws IOException;

    public abstract void w0(int i11, long j11) throws IOException;

    public abstract void x0(long j11) throws IOException;

    public final void y0(int i11, float f11) throws IOException {
        u0(i11, Float.floatToRawIntBits(f11));
    }

    public final void z0(float f11) throws IOException {
        v0(Float.floatToRawIntBits(f11));
    }

    private CodedOutputStream() {
    }

    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f20275e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f20276f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f20277g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f20278h;

        c(byte[] bArr, int i11, int i12) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i13 = i11 + i12;
            if ((i11 | i12 | (bArr.length - i13)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            this.f20275e = bArr;
            this.f20276f = i11;
            this.f20278h = i11;
            this.f20277g = i13;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void E0(int i11, int i12) throws IOException {
            W0(i11, 0);
            F0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void F0(int i11) throws IOException {
            if (i11 >= 0) {
                Y0(i11);
            } else {
                a1(i11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        final void I0(int i11, u0 u0Var, m1 m1Var) throws IOException {
            W0(i11, 2);
            Y0(((com.google.protobuf.a) u0Var).h(m1Var));
            m1Var.a(u0Var, this.f20269a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void J0(u0 u0Var) throws IOException {
            Y0(u0Var.getSerializedSize());
            u0Var.d(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void K0(int i11, u0 u0Var) throws IOException {
            W0(1, 3);
            X0(2, i11);
            d1(3, u0Var);
            W0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void L0(int i11, i iVar) throws IOException {
            W0(1, 3);
            X0(2, i11);
            o0(3, iVar);
            W0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void U0(int i11, String str) throws IOException {
            W0(i11, 2);
            V0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void V0(String str) throws IOException {
            int i11 = this.f20278h;
            try {
                int iX = CodedOutputStream.X(str.length() * 3);
                int iX2 = CodedOutputStream.X(str.length());
                if (iX2 != iX) {
                    Y0(y1.j(str));
                    this.f20278h = y1.i(str, this.f20275e, this.f20278h, i0());
                    return;
                }
                int i12 = i11 + iX2;
                this.f20278h = i12;
                int i13 = y1.i(str, this.f20275e, i12, i0());
                this.f20278h = i11;
                Y0((i13 - i11) - iX2);
                this.f20278h = i13;
            } catch (y1.d e11) {
                this.f20278h = i11;
                d0(str, e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void W0(int i11, int i12) throws IOException {
            Y0(z1.c(i11, i12));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void X0(int i11, int i12) throws IOException {
            W0(i11, 0);
            Y0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Y0(int i11) throws IOException {
            while ((i11 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f20275e;
                    int i12 = this.f20278h;
                    this.f20278h = i12 + 1;
                    bArr[i12] = (byte) ((i11 & 127) | 128);
                    i11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20278h), Integer.valueOf(this.f20277g), 1), e11);
                }
            }
            byte[] bArr2 = this.f20275e;
            int i13 = this.f20278h;
            this.f20278h = i13 + 1;
            bArr2[i13] = (byte) i11;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Z0(int i11, long j11) throws IOException {
            W0(i11, 0);
            a1(j11);
        }

        @Override // com.google.protobuf.h
        public final void a(ByteBuffer byteBuffer) throws IOException {
            b1(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void a1(long j11) throws IOException {
            if (CodedOutputStream.f20268d && i0() >= 10) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f20275e;
                    int i11 = this.f20278h;
                    this.f20278h = i11 + 1;
                    x1.O(bArr, i11, (byte) ((((int) j11) & 127) | 128));
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f20275e;
                int i12 = this.f20278h;
                this.f20278h = i12 + 1;
                x1.O(bArr2, i12, (byte) j11);
                return;
            }
            while ((j11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f20275e;
                    int i13 = this.f20278h;
                    this.f20278h = i13 + 1;
                    bArr3[i13] = (byte) ((((int) j11) & 127) | 128);
                    j11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20278h), Integer.valueOf(this.f20277g), 1), e11);
                }
            }
            byte[] bArr4 = this.f20275e;
            int i14 = this.f20278h;
            this.f20278h = i14 + 1;
            bArr4[i14] = (byte) j11;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.h
        public final void b(byte[] bArr, int i11, int i12) throws IOException {
            c1(bArr, i11, i12);
        }

        public final void b1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f20275e, this.f20278h, iRemaining);
                this.f20278h += iRemaining;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20278h), Integer.valueOf(this.f20277g), Integer.valueOf(iRemaining)), e11);
            }
        }

        public final void c1(byte[] bArr, int i11, int i12) throws IOException {
            try {
                System.arraycopy(bArr, i11, this.f20275e, this.f20278h, i12);
                this.f20278h += i12;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20278h), Integer.valueOf(this.f20277g), Integer.valueOf(i12)), e11);
            }
        }

        public final void d1(int i11, u0 u0Var) throws IOException {
            W0(i11, 2);
            J0(u0Var);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int i0() {
            return this.f20277g - this.f20278h;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void j0(byte b11) throws IOException {
            try {
                byte[] bArr = this.f20275e;
                int i11 = this.f20278h;
                this.f20278h = i11 + 1;
                bArr[i11] = b11;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20278h), Integer.valueOf(this.f20277g), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void k0(int i11, boolean z11) throws IOException {
            W0(i11, 0);
            j0(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void n0(byte[] bArr, int i11, int i12) throws IOException {
            Y0(i12);
            c1(bArr, i11, i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void o0(int i11, i iVar) throws IOException {
            W0(i11, 2);
            p0(iVar);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void p0(i iVar) throws IOException {
            Y0(iVar.size());
            iVar.P(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void u0(int i11, int i12) throws IOException {
            W0(i11, 5);
            v0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void v0(int i11) throws IOException {
            try {
                byte[] bArr = this.f20275e;
                int i12 = this.f20278h;
                int i13 = i12 + 1;
                this.f20278h = i13;
                bArr[i12] = (byte) (i11 & 255);
                int i14 = i12 + 2;
                this.f20278h = i14;
                bArr[i13] = (byte) ((i11 >> 8) & 255);
                int i15 = i12 + 3;
                this.f20278h = i15;
                bArr[i14] = (byte) ((i11 >> 16) & 255);
                this.f20278h = i12 + 4;
                bArr[i15] = (byte) ((i11 >> 24) & 255);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20278h), Integer.valueOf(this.f20277g), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void w0(int i11, long j11) throws IOException {
            W0(i11, 1);
            x0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void x0(long j11) throws IOException {
            try {
                byte[] bArr = this.f20275e;
                int i11 = this.f20278h;
                int i12 = i11 + 1;
                this.f20278h = i12;
                bArr[i11] = (byte) (((int) j11) & 255);
                int i13 = i11 + 2;
                this.f20278h = i13;
                bArr[i12] = (byte) (((int) (j11 >> 8)) & 255);
                int i14 = i11 + 3;
                this.f20278h = i14;
                bArr[i13] = (byte) (((int) (j11 >> 16)) & 255);
                int i15 = i11 + 4;
                this.f20278h = i15;
                bArr[i14] = (byte) (((int) (j11 >> 24)) & 255);
                int i16 = i11 + 5;
                this.f20278h = i16;
                bArr[i15] = (byte) (((int) (j11 >> 32)) & 255);
                int i17 = i11 + 6;
                this.f20278h = i17;
                bArr[i16] = (byte) (((int) (j11 >> 40)) & 255);
                int i18 = i11 + 7;
                this.f20278h = i18;
                bArr[i17] = (byte) (((int) (j11 >> 48)) & 255);
                this.f20278h = i11 + 8;
                bArr[i18] = (byte) (((int) (j11 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20278h), Integer.valueOf(this.f20277g), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void c0() {
        }
    }
}
