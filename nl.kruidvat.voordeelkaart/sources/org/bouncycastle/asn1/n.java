package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class n extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f58596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f58597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[][] f58598c;

    public n(InputStream inputStream, int i11) {
        this(inputStream, i11, false);
    }

    static int A(InputStream inputStream, int i11, boolean z11) throws IOException {
        int i12 = inputStream.read();
        if ((i12 >>> 7) == 0) {
            return i12;
        }
        if (128 == i12) {
            return -1;
        }
        if (i12 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (255 == i12) {
            throw new IOException("invalid long form definite-length 0xFF");
        }
        int i13 = i12 & 127;
        int i14 = 0;
        int i15 = 0;
        do {
            int i16 = inputStream.read();
            if (i16 < 0) {
                throw new EOFException("EOF found reading length");
            }
            if ((i14 >>> 23) != 0) {
                throw new IOException("long form definite-length more than 31 bits");
            }
            i14 = (i14 << 8) + i16;
            i15++;
        } while (i15 < i13);
        if (i14 < i11 || z11) {
            return i14;
        }
        throw new IOException("corrupted stream - out of bounds length found: " + i14 + " >= " + i11);
    }

    static int I(InputStream inputStream, int i11) throws IOException {
        int i12 = i11 & 31;
        if (i12 != 31) {
            return i12;
        }
        int i13 = inputStream.read();
        if (i13 < 31) {
            if (i13 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
        int i14 = i13 & 127;
        if (i14 == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        while ((i13 & 128) != 0) {
            if ((i14 >>> 24) != 0) {
                throw new IOException("Tag number more than 31 bits");
            }
            int i15 = i14 << 7;
            int i16 = inputStream.read();
            if (i16 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            i14 = i15 | (i16 & 127);
            i13 = i16;
        }
        return i14;
    }

    static ASN1Primitive k(int i11, i2 i2Var, byte[][] bArr) throws IOException {
        try {
            switch (i11) {
                case 1:
                    return d.t(u(i2Var, bArr));
                case 2:
                    return o.t(i2Var.s());
                case 3:
                    return b.t(i2Var.s());
                case 4:
                    return u.t(i2Var.s());
                case 5:
                    return p.t(i2Var.s());
                case 6:
                    t.v(i2Var.g());
                    return t.x(u(i2Var, bArr), true);
                case 7:
                    return s.t(i2Var.s());
                case 8:
                case 9:
                case 11:
                case 15:
                case 16:
                case 17:
                case 29:
                default:
                    throw new IOException("unknown tag " + i11 + " encountered");
                case 10:
                    return h.t(u(i2Var, bArr), true);
                case 12:
                    return i0.t(i2Var.s());
                case 13:
                    y.t(i2Var.g());
                    return y.w(u(i2Var, bArr), true);
                case 14:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                    throw new IOException("unsupported tag " + i11 + " encountered");
                case 18:
                    return q.t(i2Var.s());
                case 19:
                    return x.t(i2Var.s());
                case 20:
                    return d0.t(i2Var.s());
                case 21:
                    return m0.t(i2Var.s());
                case 22:
                    return m.t(i2Var.s());
                case 23:
                    return h0.t(i2Var.s());
                case 24:
                    return k.x(i2Var.s());
                case 25:
                    return l.t(i2Var.s());
                case 26:
                    return n0.t(i2Var.s());
                case 27:
                    return j.t(i2Var.s());
                case 28:
                    return j0.t(i2Var.s());
                case 30:
                    return a.v(s(i2Var));
            }
        } catch (IllegalArgumentException e11) {
            throw new ASN1Exception(e11.getMessage(), e11);
        } catch (IllegalStateException e12) {
            throw new ASN1Exception(e12.getMessage(), e12);
        }
    }

    private static char[] s(i2 i2Var) throws IOException {
        int iG = i2Var.g();
        if ((iG & 1) != 0) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        int i11 = iG / 2;
        char[] cArr = new char[i11];
        byte[] bArr = new byte[8];
        int i12 = 0;
        int i13 = 0;
        while (iG >= 8) {
            if (vi0.a.d(i2Var, bArr, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i13] = (char) ((bArr[0] << 8) | (bArr[1] & 255));
            cArr[i13 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & 255));
            cArr[i13 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & 255));
            cArr[i13 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & 255));
            i13 += 4;
            iG -= 8;
        }
        if (iG > 0) {
            if (vi0.a.d(i2Var, bArr, 0, iG) != iG) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i14 = i12 + 1;
                int i15 = bArr[i12] << 8;
                i12 += 2;
                cArr[i13] = (char) ((bArr[i14] & 255) | i15);
                i13++;
            } while (i12 < iG);
        }
        if (i2Var.g() == 0 && i11 == i13) {
            return cArr;
        }
        throw new IllegalStateException();
    }

    private static byte[] u(i2 i2Var, byte[][] bArr) throws IOException {
        int iG = i2Var.g();
        if (iG >= bArr.length) {
            return i2Var.s();
        }
        byte[] bArr2 = bArr[iG];
        if (bArr2 == null) {
            bArr2 = new byte[iG];
            bArr[iG] = bArr2;
        }
        i2Var.k(bArr2);
        return bArr2;
    }

    public ASN1Primitive E() throws IOException {
        int i11 = read();
        if (i11 <= 0) {
            if (i11 != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int I = I(this, i11);
        int iZ = z();
        if (iZ >= 0) {
            try {
                return g(i11, I, iZ);
            } catch (IllegalArgumentException e11) {
                throw new ASN1Exception("corrupted stream detected", e11);
            }
        }
        if ((i11 & 32) == 0) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        b0 b0Var = new b0(new k2(this, this.f58596a), this.f58596a, this.f58598c);
        int i12 = i11 & 192;
        if (i12 != 0) {
            return b0Var.c(i12, I);
        }
        if (I == 3) {
            return p0.e(b0Var);
        }
        if (I == 4) {
            return s0.e(b0Var);
        }
        if (I == 8) {
            return e1.e(b0Var);
        }
        if (I == 16) {
            return u0.e(b0Var);
        }
        if (I == 17) {
            return w0.e(b0Var);
        }
        throw new IOException("unknown BER object encountered");
    }

    ASN1Primitive S(int i11, int i12, boolean z11, i2 i2Var) throws IOException {
        return !z11 ? f0.x(i11, i12, i2Var.s()) : f0.v(i11, i12, b0(i2Var));
    }

    g a0() throws IOException {
        ASN1Primitive aSN1PrimitiveE = E();
        if (aSN1PrimitiveE == null) {
            return new g(0);
        }
        g gVar = new g();
        do {
            gVar.a(aSN1PrimitiveE);
            aSN1PrimitiveE = E();
        } while (aSN1PrimitiveE != null);
        return gVar;
    }

    g b0(i2 i2Var) throws IOException {
        int iG = i2Var.g();
        return iG < 1 ? new g(0) : new n(i2Var, iG, this.f58597b, this.f58598c).a0();
    }

    b e(g gVar) throws IOException {
        int iF = gVar.f();
        b[] bVarArr = new b[iF];
        for (int i11 = 0; i11 != iF; i11++) {
            f fVarD = gVar.d(i11);
            if (!(fVarD instanceof b)) {
                throw new ASN1Exception("unknown object encountered in constructed BIT STRING: " + fVarD.getClass());
            }
            bVarArr[i11] = (b) fVarD;
        }
        return new o0(bVarArr);
    }

    u f(g gVar) throws IOException {
        int iF = gVar.f();
        u[] uVarArr = new u[iF];
        for (int i11 = 0; i11 != iF; i11++) {
            f fVarD = gVar.d(i11);
            if (!(fVarD instanceof u)) {
                throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + fVarD.getClass());
            }
            uVarArr[i11] = (u) fVarD;
        }
        return new r0(uVarArr);
    }

    protected ASN1Primitive g(int i11, int i12, int i13) throws IOException {
        i2 i2Var = new i2(this, i13, this.f58596a);
        if ((i11 & 224) == 0) {
            return k(i12, i2Var, this.f58598c);
        }
        int i14 = i11 & 192;
        if (i14 != 0) {
            return S(i14, i12, (i11 & 32) != 0, i2Var);
        }
        if (i12 == 3) {
            return e(b0(i2Var));
        }
        if (i12 == 4) {
            return f(b0(i2Var));
        }
        if (i12 == 8) {
            return a2.a(b0(i2Var)).C();
        }
        if (i12 == 16) {
            return i2Var.g() < 1 ? a2.f58524a : this.f58597b ? new m2(i2Var.s()) : a2.a(b0(i2Var));
        }
        if (i12 == 17) {
            return a2.b(b0(i2Var));
        }
        throw new IOException("unknown tag " + i12 + " encountered");
    }

    protected int z() throws IOException {
        return A(this, this.f58596a, false);
    }

    public n(InputStream inputStream, int i11, boolean z11) {
        this(inputStream, i11, z11, new byte[11][]);
    }

    private n(InputStream inputStream, int i11, boolean z11, byte[][] bArr) {
        super(inputStream);
        this.f58596a = i11;
        this.f58597b = z11;
        this.f58598c = bArr;
    }

    public n(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public n(byte[] bArr, boolean z11) {
        this(new ByteArrayInputStream(bArr), bArr.length, z11);
    }
}
