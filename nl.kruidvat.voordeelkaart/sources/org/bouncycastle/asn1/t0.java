package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class t0 extends z {
    public t0() {
    }

    @Override // org.bouncycastle.asn1.z
    b B() {
        return new o0(t());
    }

    @Override // org.bouncycastle.asn1.z
    i C() {
        return ((z) r()).C();
    }

    @Override // org.bouncycastle.asn1.z
    u D() {
        return new r0(v());
    }

    @Override // org.bouncycastle.asn1.z
    a0 F() {
        return new v0(false, G());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.r(z11, 48, this.f58648a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        int iN = z11 ? 4 : 3;
        int length = this.f58648a.length;
        for (int i11 = 0; i11 < length; i11++) {
            iN += this.f58648a[i11].d().n(true);
        }
        return iN;
    }

    public t0(f fVar) {
        super(fVar);
    }

    public t0(g gVar) {
        super(gVar);
    }
}
