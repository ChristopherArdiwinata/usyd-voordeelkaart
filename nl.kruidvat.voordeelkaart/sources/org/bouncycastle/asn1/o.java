package org.bouncycastle.asn1;

import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class o extends ASN1Primitive {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final k0 f58603c = new a(o.class, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f58604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58605b;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return o.t(l1Var.x());
        }
    }

    public o(long j11) {
        this.f58604a = BigInteger.valueOf(j11).toByteArray();
        this.f58605b = 0;
    }

    static int B(byte[] bArr, int i11, int i12) {
        int length = bArr.length;
        int iMax = Math.max(i11, length - 4);
        int i13 = i12 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return i13;
            }
            i13 = (i13 << 8) | (bArr[iMax] & 255);
        }
    }

    static boolean D(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || ti0.h.c("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    static long F(byte[] bArr, int i11, int i12) {
        int length = bArr.length;
        int iMax = Math.max(i11, length - 8);
        long j11 = i12 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return j11;
            }
            j11 = (j11 << 8) | ((long) (bArr[iMax] & 255));
        }
    }

    static int H(byte[] bArr) {
        int length = bArr.length - 1;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (bArr[i11] != (bArr[i12] >> 7)) {
                break;
            }
            i11 = i12;
        }
        return i11;
    }

    static o t(byte[] bArr) {
        return new o(bArr, false);
    }

    public static o v(Object obj) {
        if (obj == null || (obj instanceof o)) {
            return (o) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (o) f58603c.b((byte[]) obj);
        } catch (Exception e11) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e11.toString());
        }
    }

    public static o w(f0 f0Var, boolean z11) {
        return (o) f58603c.e(f0Var, z11);
    }

    public boolean A(BigInteger bigInteger) {
        return bigInteger != null && B(this.f58604a, this.f58605b, -1) == bigInteger.intValue() && x().equals(bigInteger);
    }

    public int C() {
        byte[] bArr = this.f58604a;
        int length = bArr.length;
        int i11 = this.f58605b;
        if (length - i11 <= 4) {
            return B(bArr, i11, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public long G() {
        byte[] bArr = this.f58604a;
        int length = bArr.length;
        int i11 = this.f58605b;
        if (length - i11 <= 8) {
            return F(bArr, i11, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of long range");
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof o) {
            return ti0.a.c(this.f58604a, ((o) aSN1Primitive).f58604a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return ti0.a.r(this.f58604a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 2, this.f58604a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58604a.length);
    }

    public String toString() {
        return x().toString();
    }

    public BigInteger x() {
        return new BigInteger(this.f58604a);
    }

    public boolean y(int i11) {
        byte[] bArr = this.f58604a;
        int length = bArr.length;
        int i12 = this.f58605b;
        return length - i12 <= 4 && B(bArr, i12, -1) == i11;
    }

    public o(BigInteger bigInteger) {
        this.f58604a = bigInteger.toByteArray();
        this.f58605b = 0;
    }

    o(byte[] bArr, boolean z11) {
        if (D(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f58604a = z11 ? ti0.a.f(bArr) : bArr;
        this.f58605b = H(bArr);
    }
}
