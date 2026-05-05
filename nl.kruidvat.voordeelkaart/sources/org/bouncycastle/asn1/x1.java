package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class x1 extends b {
    x1(byte[] bArr, boolean z11) {
        super(bArr, z11);
    }

    static void A(w wVar, boolean z11, byte b11, byte[] bArr, int i11, int i12) throws IOException {
        wVar.n(z11, 3, b11, bArr, i11, i12);
    }

    static void B(w wVar, boolean z11, byte[] bArr, int i11, int i12) throws IOException {
        wVar.p(z11, 3, bArr, i11, i12);
    }

    static int C(boolean z11, int i11) {
        return w.g(z11, i11);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 3, this.f58528a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58528a.length);
    }

    @Override // org.bouncycastle.asn1.b, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
