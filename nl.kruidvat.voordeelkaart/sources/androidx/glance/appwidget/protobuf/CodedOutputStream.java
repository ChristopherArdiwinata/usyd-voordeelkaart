package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.o1;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CodedOutputStream extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f7327c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f7328d = n1.B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    j f7329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7330b;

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
        final byte[] f7331e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f7332f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f7333g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f7334h;

        b(int i11) {
            super();
            if (i11 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i11, 20)];
            this.f7331e = bArr;
            this.f7332f = bArr.length;
        }

        final void T0(byte b11) {
            byte[] bArr = this.f7331e;
            int i11 = this.f7333g;
            this.f7333g = i11 + 1;
            bArr[i11] = b11;
            this.f7334h++;
        }

        final void U0(int i11) {
            byte[] bArr = this.f7331e;
            int i12 = this.f7333g;
            int i13 = i12 + 1;
            this.f7333g = i13;
            bArr[i12] = (byte) (i11 & 255);
            int i14 = i12 + 2;
            this.f7333g = i14;
            bArr[i13] = (byte) ((i11 >> 8) & 255);
            int i15 = i12 + 3;
            this.f7333g = i15;
            bArr[i14] = (byte) ((i11 >> 16) & 255);
            this.f7333g = i12 + 4;
            bArr[i15] = (byte) ((i11 >> 24) & 255);
            this.f7334h += 4;
        }

        final void V0(long j11) {
            byte[] bArr = this.f7331e;
            int i11 = this.f7333g;
            int i12 = i11 + 1;
            this.f7333g = i12;
            bArr[i11] = (byte) (j11 & 255);
            int i13 = i11 + 2;
            this.f7333g = i13;
            bArr[i12] = (byte) ((j11 >> 8) & 255);
            int i14 = i11 + 3;
            this.f7333g = i14;
            bArr[i13] = (byte) ((j11 >> 16) & 255);
            int i15 = i11 + 4;
            this.f7333g = i15;
            bArr[i14] = (byte) (255 & (j11 >> 24));
            int i16 = i11 + 5;
            this.f7333g = i16;
            bArr[i15] = (byte) (((int) (j11 >> 32)) & 255);
            int i17 = i11 + 6;
            this.f7333g = i17;
            bArr[i16] = (byte) (((int) (j11 >> 40)) & 255);
            int i18 = i11 + 7;
            this.f7333g = i18;
            bArr[i17] = (byte) (((int) (j11 >> 48)) & 255);
            this.f7333g = i11 + 8;
            bArr[i18] = (byte) (((int) (j11 >> 56)) & 255);
            this.f7334h += 8;
        }

        final void W0(int i11) {
            if (i11 >= 0) {
                Y0(i11);
            } else {
                Z0(i11);
            }
        }

        final void X0(int i11, int i12) {
            Y0(p1.c(i11, i12));
        }

        final void Y0(int i11) {
            if (!CodedOutputStream.f7328d) {
                while ((i11 & (-128)) != 0) {
                    byte[] bArr = this.f7331e;
                    int i12 = this.f7333g;
                    this.f7333g = i12 + 1;
                    bArr[i12] = (byte) ((i11 | 128) & 255);
                    this.f7334h++;
                    i11 >>>= 7;
                }
                byte[] bArr2 = this.f7331e;
                int i13 = this.f7333g;
                this.f7333g = i13 + 1;
                bArr2[i13] = (byte) i11;
                this.f7334h++;
                return;
            }
            long j11 = this.f7333g;
            while ((i11 & (-128)) != 0) {
                byte[] bArr3 = this.f7331e;
                int i14 = this.f7333g;
                this.f7333g = i14 + 1;
                n1.H(bArr3, i14, (byte) ((i11 | 128) & 255));
                i11 >>>= 7;
            }
            byte[] bArr4 = this.f7331e;
            int i15 = this.f7333g;
            this.f7333g = i15 + 1;
            n1.H(bArr4, i15, (byte) i11);
            this.f7334h += (int) (((long) this.f7333g) - j11);
        }

        final void Z0(long j11) {
            if (!CodedOutputStream.f7328d) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f7331e;
                    int i11 = this.f7333g;
                    this.f7333g = i11 + 1;
                    bArr[i11] = (byte) ((((int) j11) | 128) & 255);
                    this.f7334h++;
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f7331e;
                int i12 = this.f7333g;
                this.f7333g = i12 + 1;
                bArr2[i12] = (byte) j11;
                this.f7334h++;
                return;
            }
            long j12 = this.f7333g;
            while ((j11 & (-128)) != 0) {
                byte[] bArr3 = this.f7331e;
                int i13 = this.f7333g;
                this.f7333g = i13 + 1;
                n1.H(bArr3, i13, (byte) ((((int) j11) | 128) & 255));
                j11 >>>= 7;
            }
            byte[] bArr4 = this.f7331e;
            int i14 = this.f7333g;
            this.f7333g = i14 + 1;
            n1.H(bArr4, i14, (byte) j11);
            this.f7334h += (int) (((long) this.f7333g) - j12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final int h0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final OutputStream f7339i;

        d(OutputStream outputStream, int i11) {
            super(i11);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f7339i = outputStream;
        }

        private void a1() throws IOException {
            this.f7339i.write(this.f7331e, 0, this.f7333g);
            this.f7333g = 0;
        }

        private void b1(int i11) throws IOException {
            if (this.f7332f - this.f7333g < i11) {
                a1();
            }
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        void C0(int i11, p0 p0Var, e1 e1Var) throws IOException {
            O0(i11, 2);
            g1(p0Var, e1Var);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void D0(int i11, p0 p0Var) throws IOException {
            O0(1, 3);
            P0(2, i11);
            e1(3, p0Var);
            O0(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void E0(int i11, g gVar) throws IOException {
            O0(1, 3);
            P0(2, i11);
            l0(3, gVar);
            O0(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void N0(int i11, String str) throws IOException {
            O0(i11, 2);
            h1(str);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void O0(int i11, int i12) throws IOException {
            Q0(p1.c(i11, i12));
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void P0(int i11, int i12) throws IOException {
            b1(20);
            X0(i11, 0);
            Y0(i12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void Q0(int i11) throws IOException {
            b1(5);
            Y0(i11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void R0(int i11, long j11) throws IOException {
            b1(20);
            X0(i11, 0);
            Z0(j11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void S0(long j11) throws IOException {
            b1(10);
            Z0(j11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream, androidx.glance.appwidget.protobuf.f
        public void a(byte[] bArr, int i11, int i12) throws IOException {
            c1(bArr, i11, i12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void b0() throws IOException {
            if (this.f7333g > 0) {
                a1();
            }
        }

        public void c1(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = this.f7332f;
            int i14 = this.f7333g;
            if (i13 - i14 >= i12) {
                System.arraycopy(bArr, i11, this.f7331e, i14, i12);
                this.f7333g += i12;
                this.f7334h += i12;
                return;
            }
            int i15 = i13 - i14;
            System.arraycopy(bArr, i11, this.f7331e, i14, i15);
            int i16 = i11 + i15;
            int i17 = i12 - i15;
            this.f7333g = this.f7332f;
            this.f7334h += i15;
            a1();
            if (i17 <= this.f7332f) {
                System.arraycopy(bArr, i16, this.f7331e, 0, i17);
                this.f7333g = i17;
            } else {
                this.f7339i.write(bArr, i16, i17);
            }
            this.f7334h += i17;
        }

        public void d1(g gVar) throws IOException {
            Q0(gVar.size());
            gVar.x(this);
        }

        public void e1(int i11, p0 p0Var) throws IOException {
            O0(i11, 2);
            f1(p0Var);
        }

        public void f1(p0 p0Var) throws IOException {
            Q0(p0Var.getSerializedSize());
            p0Var.a(this);
        }

        void g1(p0 p0Var, e1 e1Var) throws IOException {
            Q0(((androidx.glance.appwidget.protobuf.a) p0Var).d(e1Var));
            e1Var.a(p0Var, this.f7329a);
        }

        public void h1(String str) throws IOException {
            int iC;
            try {
                int length = str.length() * 3;
                int iW = CodedOutputStream.W(length);
                int i11 = iW + length;
                int i12 = this.f7332f;
                if (i11 > i12) {
                    byte[] bArr = new byte[length];
                    int iB = o1.b(str, bArr, 0, length);
                    Q0(iB);
                    a(bArr, 0, iB);
                    return;
                }
                if (i11 > i12 - this.f7333g) {
                    a1();
                }
                int iW2 = CodedOutputStream.W(str.length());
                int i13 = this.f7333g;
                try {
                    if (iW2 == iW) {
                        int i14 = i13 + iW2;
                        this.f7333g = i14;
                        int iB2 = o1.b(str, this.f7331e, i14, this.f7332f - i14);
                        this.f7333g = i13;
                        iC = (iB2 - i13) - iW2;
                        Y0(iC);
                        this.f7333g = iB2;
                    } else {
                        iC = o1.c(str);
                        Y0(iC);
                        this.f7333g = o1.b(str, this.f7331e, this.f7333g, iC);
                    }
                    this.f7334h += iC;
                } catch (o1.d e11) {
                    this.f7334h -= this.f7333g - i13;
                    this.f7333g = i13;
                    throw e11;
                } catch (ArrayIndexOutOfBoundsException e12) {
                    throw new OutOfSpaceException(e12);
                }
            } catch (o1.d e13) {
                c0(str, e13);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void i0(byte b11) throws IOException {
            if (this.f7333g == this.f7332f) {
                a1();
            }
            T0(b11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void j0(int i11, boolean z11) throws IOException {
            b1(11);
            X0(i11, 0);
            T0(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void l0(int i11, g gVar) throws IOException {
            O0(i11, 2);
            d1(gVar);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void q0(int i11, int i12) throws IOException {
            b1(14);
            X0(i11, 5);
            U0(i12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void r0(int i11) throws IOException {
            b1(4);
            U0(i11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void s0(int i11, long j11) throws IOException {
            b1(18);
            X0(i11, 1);
            V0(j11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void t0(long j11) throws IOException {
            b1(8);
            V0(j11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void y0(int i11, int i12) throws IOException {
            b1(20);
            X0(i11, 0);
            W0(i12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void z0(int i11) throws IOException {
            if (i11 >= 0) {
                Q0(i11);
            } else {
                S0(i11);
            }
        }
    }

    public static int A(int i11, b0 b0Var) {
        return U(i11) + B(b0Var);
    }

    public static int B(b0 b0Var) {
        return C(b0Var.b());
    }

    static int C(int i11) {
        return W(i11) + i11;
    }

    public static int D(int i11, p0 p0Var) {
        return (U(1) * 2) + V(2, i11) + E(3, p0Var);
    }

    public static int E(int i11, p0 p0Var) {
        return U(i11) + G(p0Var);
    }

    static int F(int i11, p0 p0Var, e1 e1Var) {
        return U(i11) + H(p0Var, e1Var);
    }

    public static int G(p0 p0Var) {
        return C(p0Var.getSerializedSize());
    }

    static int H(p0 p0Var, e1 e1Var) {
        return C(((androidx.glance.appwidget.protobuf.a) p0Var).d(e1Var));
    }

    static int I(int i11) {
        if (i11 > 4096) {
            return 4096;
        }
        return i11;
    }

    public static int J(int i11, g gVar) {
        return (U(1) * 2) + V(2, i11) + g(3, gVar);
    }

    public static int K(int i11, int i12) {
        return U(i11) + L(i12);
    }

    public static int L(int i11) {
        return 4;
    }

    public static int M(int i11, long j11) {
        return U(i11) + N(j11);
    }

    public static int N(long j11) {
        return 8;
    }

    public static int O(int i11, int i12) {
        return U(i11) + P(i12);
    }

    public static int P(int i11) {
        return W(Z(i11));
    }

    public static int Q(int i11, long j11) {
        return U(i11) + R(j11);
    }

    public static int R(long j11) {
        return Y(a0(j11));
    }

    public static int S(int i11, String str) {
        return U(i11) + T(str);
    }

    public static int T(String str) {
        int length;
        try {
            length = o1.c(str);
        } catch (o1.d unused) {
            length = str.getBytes(y.f7542b).length;
        }
        return C(length);
    }

    public static int U(int i11) {
        return W(p1.c(i11, 0));
    }

    public static int V(int i11, int i12) {
        return U(i11) + W(i12);
    }

    public static int W(int i11) {
        return (352 - (Integer.numberOfLeadingZeros(i11) * 9)) >>> 6;
    }

    public static int X(int i11, long j11) {
        return U(i11) + Y(j11);
    }

    public static int Y(long j11) {
        return (640 - (Long.numberOfLeadingZeros(j11) * 9)) >>> 6;
    }

    public static int Z(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    public static long a0(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    public static int d(int i11, boolean z11) {
        return U(i11) + e(z11);
    }

    public static int e(boolean z11) {
        return 1;
    }

    public static CodedOutputStream e0(OutputStream outputStream, int i11) {
        return new d(outputStream, i11);
    }

    public static int f(byte[] bArr) {
        return C(bArr.length);
    }

    public static CodedOutputStream f0(byte[] bArr) {
        return g0(bArr, 0, bArr.length);
    }

    public static int g(int i11, g gVar) {
        return U(i11) + h(gVar);
    }

    public static CodedOutputStream g0(byte[] bArr, int i11, int i12) {
        return new c(bArr, i11, i12);
    }

    public static int h(g gVar) {
        return C(gVar.size());
    }

    public static int i(int i11, double d11) {
        return U(i11) + j(d11);
    }

    public static int j(double d11) {
        return 8;
    }

    public static int k(int i11, int i12) {
        return U(i11) + l(i12);
    }

    public static int l(int i11) {
        return w(i11);
    }

    public static int m(int i11, int i12) {
        return U(i11) + n(i12);
    }

    public static int n(int i11) {
        return 4;
    }

    public static int o(int i11, long j11) {
        return U(i11) + p(j11);
    }

    public static int p(long j11) {
        return 8;
    }

    public static int q(int i11, float f11) {
        return U(i11) + r(f11);
    }

    public static int r(float f11) {
        return 4;
    }

    @Deprecated
    static int s(int i11, p0 p0Var, e1 e1Var) {
        return (U(i11) * 2) + u(p0Var, e1Var);
    }

    @Deprecated
    public static int t(p0 p0Var) {
        return p0Var.getSerializedSize();
    }

    @Deprecated
    static int u(p0 p0Var, e1 e1Var) {
        return ((androidx.glance.appwidget.protobuf.a) p0Var).d(e1Var);
    }

    public static int v(int i11, int i12) {
        return U(i11) + w(i12);
    }

    public static int w(int i11) {
        return Y(i11);
    }

    public static int x(int i11, long j11) {
        return U(i11) + y(j11);
    }

    public static int y(long j11) {
        return Y(j11);
    }

    public static int z(int i11, b0 b0Var) {
        return (U(1) * 2) + V(2, i11) + A(3, b0Var);
    }

    public final void A0(int i11, long j11) throws IOException {
        R0(i11, j11);
    }

    public final void B0(long j11) throws IOException {
        S0(j11);
    }

    abstract void C0(int i11, p0 p0Var, e1 e1Var) throws IOException;

    public abstract void D0(int i11, p0 p0Var) throws IOException;

    public abstract void E0(int i11, g gVar) throws IOException;

    public final void F0(int i11, int i12) throws IOException {
        q0(i11, i12);
    }

    public final void G0(int i11) throws IOException {
        r0(i11);
    }

    public final void H0(int i11, long j11) throws IOException {
        s0(i11, j11);
    }

    public final void I0(long j11) throws IOException {
        t0(j11);
    }

    public final void J0(int i11, int i12) throws IOException {
        P0(i11, Z(i12));
    }

    public final void K0(int i11) throws IOException {
        Q0(Z(i11));
    }

    public final void L0(int i11, long j11) throws IOException {
        R0(i11, a0(j11));
    }

    public final void M0(long j11) throws IOException {
        S0(a0(j11));
    }

    public abstract void N0(int i11, String str) throws IOException;

    public abstract void O0(int i11, int i12) throws IOException;

    public abstract void P0(int i11, int i12) throws IOException;

    public abstract void Q0(int i11) throws IOException;

    public abstract void R0(int i11, long j11) throws IOException;

    public abstract void S0(long j11) throws IOException;

    @Override // androidx.glance.appwidget.protobuf.f
    public abstract void a(byte[] bArr, int i11, int i12) throws IOException;

    public abstract void b0() throws IOException;

    public final void c() {
        if (h0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void c0(String str, o1.d dVar) throws IOException {
        f7327c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(y.f7542b);
        try {
            Q0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e11) {
            throw new OutOfSpaceException(e11);
        }
    }

    boolean d0() {
        return this.f7330b;
    }

    public abstract int h0();

    public abstract void i0(byte b11) throws IOException;

    public abstract void j0(int i11, boolean z11) throws IOException;

    public final void k0(boolean z11) throws IOException {
        i0(z11 ? (byte) 1 : (byte) 0);
    }

    public abstract void l0(int i11, g gVar) throws IOException;

    public final void m0(int i11, double d11) throws IOException {
        s0(i11, Double.doubleToRawLongBits(d11));
    }

    public final void n0(double d11) throws IOException {
        t0(Double.doubleToRawLongBits(d11));
    }

    public final void o0(int i11, int i12) throws IOException {
        y0(i11, i12);
    }

    public final void p0(int i11) throws IOException {
        z0(i11);
    }

    public abstract void q0(int i11, int i12) throws IOException;

    public abstract void r0(int i11) throws IOException;

    public abstract void s0(int i11, long j11) throws IOException;

    public abstract void t0(long j11) throws IOException;

    public final void u0(int i11, float f11) throws IOException {
        q0(i11, Float.floatToRawIntBits(f11));
    }

    public final void v0(float f11) throws IOException {
        r0(Float.floatToRawIntBits(f11));
    }

    @Deprecated
    final void w0(int i11, p0 p0Var, e1 e1Var) throws IOException {
        O0(i11, 3);
        x0(p0Var, e1Var);
        O0(i11, 4);
    }

    @Deprecated
    final void x0(p0 p0Var, e1 e1Var) throws IOException {
        e1Var.a(p0Var, this.f7329a);
    }

    public abstract void y0(int i11, int i12) throws IOException;

    public abstract void z0(int i11) throws IOException;

    private CodedOutputStream() {
    }

    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f7335e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f7336f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7337g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f7338h;

        c(byte[] bArr, int i11, int i12) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i13 = i11 + i12;
            if ((i11 | i12 | (bArr.length - i13)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            this.f7335e = bArr;
            this.f7336f = i11;
            this.f7338h = i11;
            this.f7337g = i13;
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        final void C0(int i11, p0 p0Var, e1 e1Var) throws IOException {
            O0(i11, 2);
            Q0(((androidx.glance.appwidget.protobuf.a) p0Var).d(e1Var));
            e1Var.a(p0Var, this.f7329a);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void D0(int i11, p0 p0Var) throws IOException {
            O0(1, 3);
            P0(2, i11);
            V0(3, p0Var);
            O0(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void E0(int i11, g gVar) throws IOException {
            O0(1, 3);
            P0(2, i11);
            l0(3, gVar);
            O0(1, 4);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void N0(int i11, String str) throws IOException {
            O0(i11, 2);
            X0(str);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void O0(int i11, int i12) throws IOException {
            Q0(p1.c(i11, i12));
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void P0(int i11, int i12) throws IOException {
            O0(i11, 0);
            Q0(i12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void Q0(int i11) throws IOException {
            while ((i11 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f7335e;
                    int i12 = this.f7338h;
                    this.f7338h = i12 + 1;
                    bArr[i12] = (byte) ((i11 | 128) & 255);
                    i11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7338h), Integer.valueOf(this.f7337g), 1), e11);
                }
            }
            byte[] bArr2 = this.f7335e;
            int i13 = this.f7338h;
            this.f7338h = i13 + 1;
            bArr2[i13] = (byte) i11;
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void R0(int i11, long j11) throws IOException {
            O0(i11, 0);
            S0(j11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void S0(long j11) throws IOException {
            if (CodedOutputStream.f7328d && h0() >= 10) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f7335e;
                    int i11 = this.f7338h;
                    this.f7338h = i11 + 1;
                    n1.H(bArr, i11, (byte) ((((int) j11) | 128) & 255));
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f7335e;
                int i12 = this.f7338h;
                this.f7338h = i12 + 1;
                n1.H(bArr2, i12, (byte) j11);
                return;
            }
            while ((j11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f7335e;
                    int i13 = this.f7338h;
                    this.f7338h = i13 + 1;
                    bArr3[i13] = (byte) ((((int) j11) | 128) & 255);
                    j11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7338h), Integer.valueOf(this.f7337g), 1), e11);
                }
            }
            byte[] bArr4 = this.f7335e;
            int i14 = this.f7338h;
            this.f7338h = i14 + 1;
            bArr4[i14] = (byte) j11;
        }

        public final void T0(byte[] bArr, int i11, int i12) throws IOException {
            try {
                System.arraycopy(bArr, i11, this.f7335e, this.f7338h, i12);
                this.f7338h += i12;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7338h), Integer.valueOf(this.f7337g), Integer.valueOf(i12)), e11);
            }
        }

        public final void U0(g gVar) throws IOException {
            Q0(gVar.size());
            gVar.x(this);
        }

        public final void V0(int i11, p0 p0Var) throws IOException {
            O0(i11, 2);
            W0(p0Var);
        }

        public final void W0(p0 p0Var) throws IOException {
            Q0(p0Var.getSerializedSize());
            p0Var.a(this);
        }

        public final void X0(String str) throws IOException {
            int i11 = this.f7338h;
            try {
                int iW = CodedOutputStream.W(str.length() * 3);
                int iW2 = CodedOutputStream.W(str.length());
                if (iW2 != iW) {
                    Q0(o1.c(str));
                    this.f7338h = o1.b(str, this.f7335e, this.f7338h, h0());
                    return;
                }
                int i12 = i11 + iW2;
                this.f7338h = i12;
                int iB = o1.b(str, this.f7335e, i12, h0());
                this.f7338h = i11;
                Q0((iB - i11) - iW2);
                this.f7338h = iB;
            } catch (o1.d e11) {
                this.f7338h = i11;
                c0(str, e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream, androidx.glance.appwidget.protobuf.f
        public final void a(byte[] bArr, int i11, int i12) throws IOException {
            T0(bArr, i11, i12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final int h0() {
            return this.f7337g - this.f7338h;
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void i0(byte b11) throws IOException {
            try {
                byte[] bArr = this.f7335e;
                int i11 = this.f7338h;
                this.f7338h = i11 + 1;
                bArr[i11] = b11;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7338h), Integer.valueOf(this.f7337g), 1), e11);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void j0(int i11, boolean z11) throws IOException {
            O0(i11, 0);
            i0(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void l0(int i11, g gVar) throws IOException {
            O0(i11, 2);
            U0(gVar);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void q0(int i11, int i12) throws IOException {
            O0(i11, 5);
            r0(i12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void r0(int i11) throws IOException {
            try {
                byte[] bArr = this.f7335e;
                int i12 = this.f7338h;
                int i13 = i12 + 1;
                this.f7338h = i13;
                bArr[i12] = (byte) (i11 & 255);
                int i14 = i12 + 2;
                this.f7338h = i14;
                bArr[i13] = (byte) ((i11 >> 8) & 255);
                int i15 = i12 + 3;
                this.f7338h = i15;
                bArr[i14] = (byte) ((i11 >> 16) & 255);
                this.f7338h = i12 + 4;
                bArr[i15] = (byte) ((i11 >> 24) & 255);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7338h), Integer.valueOf(this.f7337g), 1), e11);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void s0(int i11, long j11) throws IOException {
            O0(i11, 1);
            t0(j11);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void t0(long j11) throws IOException {
            try {
                byte[] bArr = this.f7335e;
                int i11 = this.f7338h;
                int i12 = i11 + 1;
                this.f7338h = i12;
                bArr[i11] = (byte) (((int) j11) & 255);
                int i13 = i11 + 2;
                this.f7338h = i13;
                bArr[i12] = (byte) (((int) (j11 >> 8)) & 255);
                int i14 = i11 + 3;
                this.f7338h = i14;
                bArr[i13] = (byte) (((int) (j11 >> 16)) & 255);
                int i15 = i11 + 4;
                this.f7338h = i15;
                bArr[i14] = (byte) (((int) (j11 >> 24)) & 255);
                int i16 = i11 + 5;
                this.f7338h = i16;
                bArr[i15] = (byte) (((int) (j11 >> 32)) & 255);
                int i17 = i11 + 6;
                this.f7338h = i17;
                bArr[i16] = (byte) (((int) (j11 >> 40)) & 255);
                int i18 = i11 + 7;
                this.f7338h = i18;
                bArr[i17] = (byte) (((int) (j11 >> 48)) & 255);
                this.f7338h = i11 + 8;
                bArr[i18] = (byte) (((int) (j11 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7338h), Integer.valueOf(this.f7337g), 1), e11);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void y0(int i11, int i12) throws IOException {
            O0(i11, 0);
            z0(i12);
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public final void z0(int i11) throws IOException {
            if (i11 >= 0) {
                Q0(i11);
            } else {
                S0(i11);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.CodedOutputStream
        public void b0() {
        }
    }
}
