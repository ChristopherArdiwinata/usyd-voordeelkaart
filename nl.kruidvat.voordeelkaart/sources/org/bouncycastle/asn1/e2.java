package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class e2 extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58543d;

    public e2() {
        this.f58543d = -1;
    }

    private int C() throws IOException {
        if (this.f58543d < 0) {
            int length = this.f58519a.length;
            int iN = 0;
            for (int i11 = 0; i11 < length; i11++) {
                iN += this.f58519a[i11].d().r().n(true);
            }
            this.f58543d = iN;
        }
        return this.f58543d;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.s(z11, 49);
        b2 b2VarE = wVar.e();
        int length = this.f58519a.length;
        int i11 = 0;
        if (this.f58543d >= 0 || length > 16) {
            wVar.k(C());
            while (i11 < length) {
                b2VarE.v(this.f58519a[i11].d(), true);
                i11++;
            }
            return;
        }
        ASN1Primitive[] aSN1PrimitiveArr = new ASN1Primitive[length];
        int iN = 0;
        for (int i12 = 0; i12 < length; i12++) {
            ASN1Primitive aSN1PrimitiveR = this.f58519a[i12].d().r();
            aSN1PrimitiveArr[i12] = aSN1PrimitiveR;
            iN += aSN1PrimitiveR.n(true);
        }
        this.f58543d = iN;
        wVar.k(iN);
        while (i11 < length) {
            b2VarE.v(aSN1PrimitiveArr[i11], true);
            i11++;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        return w.g(z11, C());
    }

    public e2(g gVar) {
        super(gVar, false);
        this.f58543d = -1;
    }

    e2(boolean z11, f[] fVarArr) {
        super(z11, fVarArr);
        this.f58543d = -1;
    }

    e2(f[] fVarArr, f[] fVarArr2) {
        super(fVarArr, fVarArr2);
        this.f58543d = -1;
    }

    @Override // org.bouncycastle.asn1.a0, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
