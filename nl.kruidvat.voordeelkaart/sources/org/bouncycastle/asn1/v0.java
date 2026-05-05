package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class v0 extends a0 {
    public v0() {
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.r(z11, 49, this.f58519a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        int iN = z11 ? 4 : 3;
        int length = this.f58519a.length;
        for (int i11 = 0; i11 < length; i11++) {
            iN += this.f58519a[i11].d().n(true);
        }
        return iN;
    }

    public v0(g gVar) {
        super(gVar, false);
    }

    v0(boolean z11, f[] fVarArr) {
        super(z11, fVarArr);
    }
}
