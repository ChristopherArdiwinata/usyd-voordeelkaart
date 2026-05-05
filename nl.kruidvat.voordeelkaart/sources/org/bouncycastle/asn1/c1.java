package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class c1 extends b {
    public c1(f fVar) throws IOException {
        super(fVar.d().g("DER"), 0);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        byte[] bArr = this.f58528a;
        int i11 = bArr[0] & 255;
        int length = bArr.length - 1;
        byte b11 = bArr[length];
        byte b12 = (byte) ((255 << i11) & b11);
        if (b11 == b12) {
            wVar.o(z11, 3, bArr);
        } else {
            wVar.q(z11, 3, bArr, 0, length, b12);
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58528a.length);
    }

    public c1(byte[] bArr) {
        this(bArr, 0);
    }

    public c1(byte[] bArr, int i11) {
        super(bArr, i11);
    }

    c1(byte[] bArr, boolean z11) {
        super(bArr, z11);
    }

    @Override // org.bouncycastle.asn1.b, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return this;
    }

    @Override // org.bouncycastle.asn1.b, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
