package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class c2 extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58532c;

    public c2() {
        this.f58532c = -1;
    }

    private int H() throws IOException {
        if (this.f58532c < 0) {
            int length = this.f58648a.length;
            int iN = 0;
            for (int i11 = 0; i11 < length; i11++) {
                iN += this.f58648a[i11].d().r().n(true);
            }
            this.f58532c = iN;
        }
        return this.f58532c;
    }

    @Override // org.bouncycastle.asn1.z
    b B() {
        return new x1(o0.A(t()), false);
    }

    @Override // org.bouncycastle.asn1.z
    i C() {
        return new z1(this);
    }

    @Override // org.bouncycastle.asn1.z
    u D() {
        return new l1(r0.y(v()));
    }

    @Override // org.bouncycastle.asn1.z
    a0 F() {
        return new e2(false, G());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.s(z11, 48);
        b2 b2VarE = wVar.e();
        int length = this.f58648a.length;
        int i11 = 0;
        if (this.f58532c >= 0 || length > 16) {
            wVar.k(H());
            while (i11 < length) {
                b2VarE.v(this.f58648a[i11].d(), true);
                i11++;
            }
            return;
        }
        ASN1Primitive[] aSN1PrimitiveArr = new ASN1Primitive[length];
        int iN = 0;
        for (int i12 = 0; i12 < length; i12++) {
            ASN1Primitive aSN1PrimitiveR = this.f58648a[i12].d().r();
            aSN1PrimitiveArr[i12] = aSN1PrimitiveR;
            iN += aSN1PrimitiveR.n(true);
        }
        this.f58532c = iN;
        wVar.k(iN);
        while (i11 < length) {
            b2VarE.v(aSN1PrimitiveArr[i11], true);
            i11++;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        return w.g(z11, H());
    }

    public c2(f fVar) {
        super(fVar);
        this.f58532c = -1;
    }

    public c2(g gVar) {
        super(gVar);
        this.f58532c = -1;
    }

    c2(f[] fVarArr, boolean z11) {
        super(fVarArr, z11);
        this.f58532c = -1;
    }

    @Override // org.bouncycastle.asn1.z, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
