package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
class n1 extends b2 {
    n1(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.bouncycastle.asn1.b2, org.bouncycastle.asn1.w
    void l(f[] fVarArr) throws IOException {
        for (f fVar : fVarArr) {
            fVar.d().q().i(this, true);
        }
    }

    @Override // org.bouncycastle.asn1.b2, org.bouncycastle.asn1.w
    void v(ASN1Primitive aSN1Primitive, boolean z11) throws IOException {
        aSN1Primitive.q().i(this, z11);
    }

    @Override // org.bouncycastle.asn1.b2, org.bouncycastle.asn1.w
    void w(ASN1Primitive[] aSN1PrimitiveArr) throws IOException {
        for (ASN1Primitive aSN1Primitive : aSN1PrimitiveArr) {
            aSN1Primitive.q().i(this, true);
        }
    }

    @Override // org.bouncycastle.asn1.w
    n1 d() {
        return this;
    }
}
