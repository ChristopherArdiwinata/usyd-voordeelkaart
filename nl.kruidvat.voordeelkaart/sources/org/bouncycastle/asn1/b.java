package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends ASN1Primitive implements c0, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58526b = new a(b.class, 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f58527c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f58528a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive c(z zVar) {
            return zVar.B();
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return b.t(l1Var.x());
        }
    }

    b(byte[] bArr, int i11) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i11 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i11 > 7 || i11 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f58528a = ti0.a.x(bArr, (byte) i11);
    }

    static b t(byte[] bArr) {
        int length = bArr.length;
        if (length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int i11 = bArr[0] & 255;
        if (i11 > 0) {
            if (i11 > 7 || length < 2) {
                throw new IllegalArgumentException("invalid pad bits detected");
            }
            byte b11 = bArr[length - 1];
            if (b11 != ((byte) ((255 << i11) & b11))) {
                return new x1(bArr, false);
            }
        }
        return new c1(bArr, false);
    }

    public static b w(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof f) {
            ASN1Primitive aSN1PrimitiveD = ((f) obj).d();
            if (aSN1PrimitiveD instanceof b) {
                return (b) aSN1PrimitiveD;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (b) f58526b.b((byte[]) obj);
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct BIT STRING from byte[]: " + e11.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static b x(f0 f0Var, boolean z11) {
        return (b) f58526b.e(f0Var, z11);
    }

    @Override // org.bouncycastle.asn1.c
    public int b() {
        return this.f58528a[0] & 255;
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() {
        return d();
    }

    @Override // org.bouncycastle.asn1.c
    public InputStream f() throws IOException {
        byte[] bArr = this.f58528a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    @Override // org.bouncycastle.asn1.c0
    public String getString() {
        try {
            byte[] encoded = getEncoded();
            StringBuffer stringBuffer = new StringBuffer((encoded.length * 2) + 1);
            stringBuffer.append('#');
            for (int i11 = 0; i11 != encoded.length; i11++) {
                byte b11 = encoded[i11];
                char[] cArr = f58527c;
                stringBuffer.append(cArr[(b11 >>> 4) & 15]);
                stringBuffer.append(cArr[b11 & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e11) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + e11.getMessage(), e11);
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof b)) {
            return false;
        }
        byte[] bArr = this.f58528a;
        byte[] bArr2 = ((b) aSN1Primitive).f58528a;
        int length = bArr.length;
        if (bArr2.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i11 = length - 1;
        for (int i12 = 0; i12 < i11; i12++) {
            if (bArr[i12] != bArr2[i12]) {
                return false;
            }
        }
        int i13 = 255 << (bArr[0] & 255);
        return ((byte) (bArr[i11] & i13)) == ((byte) (bArr2[i11] & i13));
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        byte[] bArr = this.f58528a;
        if (bArr.length < 2) {
            return 1;
        }
        int i11 = bArr[0] & 255;
        int length = bArr.length - 1;
        return (ti0.a.s(bArr, 0, length) * 257) ^ ((byte) ((255 << i11) & bArr[length]));
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return new c1(this.f58528a, false);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return new x1(this.f58528a, false);
    }

    public String toString() {
        return getString();
    }

    public byte[] v() {
        byte[] bArr = this.f58528a;
        if (bArr.length == 1) {
            return u.f58631c;
        }
        int i11 = bArr[0] & 255;
        byte[] bArrM = ti0.a.m(bArr, 1, bArr.length);
        int length = bArrM.length - 1;
        bArrM[length] = (byte) (((byte) (255 << i11)) & bArrM[length]);
        return bArrM;
    }

    public byte[] y() {
        byte[] bArr = this.f58528a;
        if (bArr[0] == 0) {
            return ti0.a.m(bArr, 1, bArr.length);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    b(byte[] bArr, boolean z11) {
        if (z11) {
            if (bArr == null) {
                throw new NullPointerException("'contents' cannot be null");
            }
            if (bArr.length < 1) {
                throw new IllegalArgumentException("'contents' cannot be empty");
            }
            int i11 = bArr[0] & 255;
            if (i11 > 0) {
                if (bArr.length < 2) {
                    throw new IllegalArgumentException("zero length data with non-zero pad bits");
                }
                if (i11 > 7) {
                    throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                }
            }
        }
        this.f58528a = bArr;
    }
}
