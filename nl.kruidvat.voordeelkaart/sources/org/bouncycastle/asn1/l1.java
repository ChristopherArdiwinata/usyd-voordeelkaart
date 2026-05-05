package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class l1 extends u {
    public l1(byte[] bArr) {
        super(bArr);
    }

    static int A(boolean z11, int i11) {
        return w.g(z11, i11);
    }

    static void y(w wVar, boolean z11, byte[] bArr, int i11, int i12) throws IOException {
        wVar.p(z11, 4, bArr, i11, i12);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 4, this.f58632a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58632a.length);
    }

    @Override // org.bouncycastle.asn1.u, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return this;
    }

    @Override // org.bouncycastle.asn1.u, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
