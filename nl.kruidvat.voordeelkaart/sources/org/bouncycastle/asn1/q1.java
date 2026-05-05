package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class q1 extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58618d;

    public q1() {
        this.f58618d = -1;
    }

    private static boolean C(boolean z11) {
        if (z11) {
            return z11;
        }
        throw new IllegalStateException("DERSet elements should always be in sorted order");
    }

    private int D() throws IOException {
        if (this.f58618d < 0) {
            int length = this.f58519a.length;
            int iN = 0;
            for (int i11 = 0; i11 < length; i11++) {
                iN += this.f58519a[i11].d().q().n(true);
            }
            this.f58618d = iN;
        }
        return this.f58618d;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.s(z11, 49);
        n1 n1VarD = wVar.d();
        int length = this.f58519a.length;
        int i11 = 0;
        if (this.f58618d >= 0 || length > 16) {
            wVar.k(D());
            while (i11 < length) {
                this.f58519a[i11].d().q().i(n1VarD, true);
                i11++;
            }
            return;
        }
        ASN1Primitive[] aSN1PrimitiveArr = new ASN1Primitive[length];
        int iN = 0;
        for (int i12 = 0; i12 < length; i12++) {
            ASN1Primitive aSN1PrimitiveQ = this.f58519a[i12].d().q();
            aSN1PrimitiveArr[i12] = aSN1PrimitiveQ;
            iN += aSN1PrimitiveQ.n(true);
        }
        this.f58618d = iN;
        wVar.k(iN);
        while (i11 < length) {
            aSN1PrimitiveArr[i11].i(n1VarD, true);
            i11++;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        return w.g(z11, D());
    }

    @Override // org.bouncycastle.asn1.a0, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return this.f58520b != null ? this : super.q();
    }

    q1(boolean z11, f[] fVarArr) {
        super(C(z11), fVarArr);
        this.f58618d = -1;
    }

    @Override // org.bouncycastle.asn1.a0, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
