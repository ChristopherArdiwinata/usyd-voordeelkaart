package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes6.dex */
public class z1 extends i {
    public z1(t tVar, o oVar, ASN1Primitive aSN1Primitive, int i11, ASN1Primitive aSN1Primitive2) {
        super(tVar, oVar, aSN1Primitive, i11, aSN1Primitive2);
    }

    @Override // org.bouncycastle.asn1.i
    z t() {
        g gVar = new g(4);
        t tVar = this.f58562a;
        if (tVar != null) {
            gVar.a(tVar);
        }
        o oVar = this.f58563b;
        if (oVar != null) {
            gVar.a(oVar);
        }
        ASN1Primitive aSN1Primitive = this.f58564c;
        if (aSN1Primitive != null) {
            gVar.a(aSN1Primitive.r());
        }
        int i11 = this.f58565d;
        gVar.a(new g2(i11 == 0, i11, this.f58566e));
        return new c2(gVar);
    }

    public z1(c2 c2Var) {
        super(c2Var);
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
