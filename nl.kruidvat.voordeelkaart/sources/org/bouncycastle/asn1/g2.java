package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class g2 extends f0 {
    g2(int i11, int i12, int i13, f fVar) {
        super(i11, i12, i13, fVar);
    }

    @Override // org.bouncycastle.asn1.f0
    z H(ASN1Primitive aSN1Primitive) {
        return new c2(aSN1Primitive);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        ASN1Primitive aSN1PrimitiveR = this.f58547d.d().r();
        boolean zG = G();
        if (z11) {
            int i11 = this.f58545b;
            if (zG || aSN1PrimitiveR.j()) {
                i11 |= 32;
            }
            wVar.t(true, i11, this.f58546c);
        }
        if (zG) {
            wVar.k(aSN1PrimitiveR.n(true));
        }
        aSN1PrimitiveR.i(wVar.e(), zG);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return G() || this.f58547d.d().r().j();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        ASN1Primitive aSN1PrimitiveR = this.f58547d.d().r();
        boolean zG = G();
        int iN = aSN1PrimitiveR.n(zG);
        if (zG) {
            iN += w.f(iN);
        }
        return iN + (z11 ? w.h(this.f58546c) : 0);
    }

    public g2(int i11, f fVar) {
        super(true, i11, fVar);
    }

    public g2(boolean z11, int i11, f fVar) {
        super(z11, i11, fVar);
    }

    @Override // org.bouncycastle.asn1.f0, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
