package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class x0 extends f0 {
    x0(int i11, int i12, int i13, f fVar) {
        super(i11, i12, i13, fVar);
    }

    @Override // org.bouncycastle.asn1.f0
    z H(ASN1Primitive aSN1Primitive) {
        return new t0(aSN1Primitive);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        ASN1Primitive aSN1PrimitiveD = this.f58547d.d();
        boolean zG = G();
        if (z11) {
            int i11 = this.f58545b;
            if (zG || aSN1PrimitiveD.j()) {
                i11 |= 32;
            }
            wVar.t(true, i11, this.f58546c);
        }
        if (!zG) {
            aSN1PrimitiveD.i(wVar, false);
            return;
        }
        wVar.i(128);
        aSN1PrimitiveD.i(wVar, true);
        wVar.i(0);
        wVar.i(0);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return G() || this.f58547d.d().j();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        ASN1Primitive aSN1PrimitiveD = this.f58547d.d();
        boolean zG = G();
        int iN = aSN1PrimitiveD.n(zG);
        if (zG) {
            iN += 3;
        }
        return iN + (z11 ? w.h(this.f58546c) : 0);
    }

    public x0(int i11, f fVar) {
        super(true, i11, fVar);
    }

    public x0(boolean z11, int i11, f fVar) {
        super(z11, i11, fVar);
    }
}
