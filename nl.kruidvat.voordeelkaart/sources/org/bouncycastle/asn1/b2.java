package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
class b2 extends w {
    b2(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.bouncycastle.asn1.w
    void l(f[] fVarArr) throws IOException {
        for (f fVar : fVarArr) {
            fVar.d().r().i(this, true);
        }
    }

    @Override // org.bouncycastle.asn1.w
    void v(ASN1Primitive aSN1Primitive, boolean z11) throws IOException {
        aSN1Primitive.r().i(this, z11);
    }

    @Override // org.bouncycastle.asn1.w
    void w(ASN1Primitive[] aSN1PrimitiveArr) throws IOException {
        for (ASN1Primitive aSN1Primitive : aSN1PrimitiveArr) {
            aSN1Primitive.r().i(this, true);
        }
    }

    @Override // org.bouncycastle.asn1.w
    b2 e() {
        return this;
    }
}
