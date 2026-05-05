package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f58529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[][] f58531c;

    b0(InputStream inputStream, int i11, byte[][] bArr) {
        this.f58529a = inputStream;
        this.f58530b = i11;
        this.f58531c = bArr;
    }

    private void i(boolean z11) {
        InputStream inputStream = this.f58529a;
        if (inputStream instanceof k2) {
            ((k2) inputStream).k(z11);
        }
    }

    f a(int i11) throws IOException {
        i(false);
        int I = n.I(this.f58529a, i11);
        int iA = n.A(this.f58529a, this.f58530b, I == 3 || I == 4 || I == 16 || I == 17 || I == 8);
        if (iA < 0) {
            if ((i11 & 32) == 0) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            b0 b0Var = new b0(new k2(this.f58529a, this.f58530b), this.f58530b, this.f58531c);
            int i12 = i11 & 192;
            return i12 != 0 ? new y0(i12, I, b0Var) : b0Var.e(I);
        }
        i2 i2Var = new i2(this.f58529a, iA, this.f58530b);
        if ((i11 & 224) == 0) {
            return f(I, i2Var);
        }
        b0 b0Var2 = new b0(i2Var, i2Var.e(), this.f58531c);
        int i13 = i11 & 192;
        if (i13 != 0) {
            return new h2(i13, I, (i11 & 32) != 0, b0Var2);
        }
        return b0Var2.d(I);
    }

    ASN1Primitive b(int i11, int i12, boolean z11) throws IOException {
        return !z11 ? f0.x(i11, i12, ((i2) this.f58529a).s()) : f0.v(i11, i12, h());
    }

    ASN1Primitive c(int i11, int i12) throws IOException {
        return f0.w(i11, i12, h());
    }

    f d(int i11) throws IOException {
        if (i11 == 3) {
            return new p0(this);
        }
        if (i11 == 4) {
            return new s0(this);
        }
        if (i11 == 8) {
            return new e1(this);
        }
        if (i11 == 16) {
            return new d2(this);
        }
        if (i11 == 17) {
            return new f2(this);
        }
        throw new ASN1Exception("unknown DL object encountered: 0x" + Integer.toHexString(i11));
    }

    f e(int i11) throws IOException {
        if (i11 == 3) {
            return new p0(this);
        }
        if (i11 == 4) {
            return new s0(this);
        }
        if (i11 == 8) {
            return new e1(this);
        }
        if (i11 == 16) {
            return new u0(this);
        }
        if (i11 == 17) {
            return new w0(this);
        }
        throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(i11));
    }

    f f(int i11, i2 i2Var) throws IOException {
        if (i11 == 3) {
            return new y1(i2Var);
        }
        if (i11 == 4) {
            return new m1(i2Var);
        }
        if (i11 == 8) {
            throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
        }
        if (i11 == 16) {
            throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
        }
        if (i11 == 17) {
            throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
        }
        try {
            return n.k(i11, i2Var, this.f58531c);
        } catch (IllegalArgumentException e11) {
            throw new ASN1Exception("corrupted stream detected", e11);
        }
    }

    public f g() throws IOException {
        int i11 = this.f58529a.read();
        if (i11 < 0) {
            return null;
        }
        return a(i11);
    }

    g h() throws IOException {
        int i11 = this.f58529a.read();
        if (i11 < 0) {
            return new g(0);
        }
        g gVar = new g();
        do {
            f fVarA = a(i11);
            gVar.a(fVarA instanceof j2 ? ((j2) fVarA).c() : fVarA.d());
            i11 = this.f58529a.read();
        } while (i11 >= 0);
        return gVar;
    }
}
