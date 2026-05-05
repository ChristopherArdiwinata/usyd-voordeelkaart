package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j0 extends ASN1Primitive implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58574b = new a(j0.class, 28);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f58575c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f58576a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return j0.t(l1Var.x());
        }
    }

    j0(byte[] bArr, boolean z11) {
        this.f58576a = z11 ? ti0.a.f(bArr) : bArr;
    }

    static j0 t(byte[] bArr) {
        return new u1(bArr, false);
    }

    private static void v(StringBuffer stringBuffer, int i11) {
        char[] cArr = f58575c;
        stringBuffer.append(cArr[(i11 >>> 4) & 15]);
        stringBuffer.append(cArr[i11 & 15]);
    }

    private static void w(StringBuffer stringBuffer, int i11) {
        int i12;
        if (i11 < 128) {
            v(stringBuffer, i11);
            return;
        }
        byte[] bArr = new byte[5];
        int i13 = 5;
        while (true) {
            i12 = i13 - 1;
            bArr[i12] = (byte) i11;
            i11 >>>= 8;
            if (i11 == 0) {
                break;
            } else {
                i13 = i12;
            }
        }
        int i14 = i13 - 2;
        bArr[i14] = (byte) ((5 - i12) | 128);
        while (true) {
            int i15 = i14 + 1;
            v(stringBuffer, bArr[i14]);
            if (i15 >= 5) {
                return;
            } else {
                i14 = i15;
            }
        }
    }

    @Override // org.bouncycastle.asn1.c0
    public final String getString() {
        int length = this.f58576a.length;
        StringBuffer stringBuffer = new StringBuffer(((w.f(length) + length) * 2) + 3);
        stringBuffer.append("#1C");
        w(stringBuffer, length);
        for (int i11 = 0; i11 < length; i11++) {
            v(stringBuffer, this.f58576a[i11]);
        }
        return stringBuffer.toString();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof j0) {
            return ti0.a.c(this.f58576a, ((j0) aSN1Primitive).f58576a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public final int hashCode() {
        return ti0.a.r(this.f58576a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 28, this.f58576a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final int n(boolean z11) {
        return w.g(z11, this.f58576a.length);
    }

    public String toString() {
        return getString();
    }
}
