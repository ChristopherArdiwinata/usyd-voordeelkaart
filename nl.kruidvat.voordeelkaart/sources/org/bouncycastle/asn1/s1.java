package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class s1 extends f0 {
    s1(int i11, int i12, int i13, f fVar) {
        super(i11, i12, i13, fVar);
    }

    @Override // org.bouncycastle.asn1.f0
    z H(ASN1Primitive aSN1Primitive) {
        return new p1(aSN1Primitive);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        ASN1Primitive aSN1PrimitiveQ = this.f58547d.d().q();
        boolean zG = G();
        if (z11) {
            int i11 = this.f58545b;
            if (zG || aSN1PrimitiveQ.j()) {
                i11 |= 32;
            }
            wVar.t(true, i11, this.f58546c);
        }
        if (zG) {
            wVar.k(aSN1PrimitiveQ.n(true));
        }
        aSN1PrimitiveQ.i(wVar.d(), zG);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return G() || this.f58547d.d().q().j();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        ASN1Primitive aSN1PrimitiveQ = this.f58547d.d().q();
        boolean zG = G();
        int iN = aSN1PrimitiveQ.n(zG);
        if (zG) {
            iN += w.f(iN);
        }
        return iN + (z11 ? w.h(this.f58546c) : 0);
    }

    public s1(boolean z11, int i11, f fVar) {
        super(z11, i11, fVar);
    }

    @Override // org.bouncycastle.asn1.f0, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return this;
    }

    @Override // org.bouncycastle.asn1.f0, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
