package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class p1 extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58613c;

    public p1() {
        this.f58613c = -1;
    }

    public static p1 H(z zVar) {
        return (p1) zVar.q();
    }

    private int I() throws IOException {
        if (this.f58613c < 0) {
            int length = this.f58648a.length;
            int iN = 0;
            for (int i11 = 0; i11 < length; i11++) {
                iN += this.f58648a[i11].d().q().n(true);
            }
            this.f58613c = iN;
        }
        return this.f58613c;
    }

    @Override // org.bouncycastle.asn1.z
    b B() {
        return new c1(o0.A(t()), false);
    }

    @Override // org.bouncycastle.asn1.z
    i C() {
        return new d1(this);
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
        n1 n1VarD = wVar.d();
        int length = this.f58648a.length;
        int i11 = 0;
        if (this.f58613c >= 0 || length > 16) {
            wVar.k(I());
            while (i11 < length) {
                this.f58648a[i11].d().q().i(n1VarD, true);
                i11++;
            }
            return;
        }
        ASN1Primitive[] aSN1PrimitiveArr = new ASN1Primitive[length];
        int iN = 0;
        for (int i12 = 0; i12 < length; i12++) {
            ASN1Primitive aSN1PrimitiveQ = this.f58648a[i12].d().q();
            aSN1PrimitiveArr[i12] = aSN1PrimitiveQ;
            iN += aSN1PrimitiveQ.n(true);
        }
        this.f58613c = iN;
        wVar.k(iN);
        while (i11 < length) {
            aSN1PrimitiveArr[i11].i(n1VarD, true);
            i11++;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        return w.g(z11, I());
    }

    public p1(f fVar) {
        super(fVar);
        this.f58613c = -1;
    }

    public p1(f fVar, f fVar2) {
        super(fVar, fVar2);
        this.f58613c = -1;
    }

    public p1(g gVar) {
        super(gVar);
        this.f58613c = -1;
    }

    public p1(f[] fVarArr) {
        super(fVarArr);
        this.f58613c = -1;
    }

    p1(f[] fVarArr, boolean z11) {
        super(fVarArr, z11);
        this.f58613c = -1;
    }

    @Override // org.bouncycastle.asn1.z, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return this;
    }

    @Override // org.bouncycastle.asn1.z, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        return this;
    }
}
