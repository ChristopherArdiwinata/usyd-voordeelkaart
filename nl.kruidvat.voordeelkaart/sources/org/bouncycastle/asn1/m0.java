package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m0 extends ASN1Primitive implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58592b = new a(m0.class, 21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f58593a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return m0.t(l1Var.x());
        }
    }

    m0(byte[] bArr, boolean z11) {
        this.f58593a = z11 ? ti0.a.f(bArr) : bArr;
    }

    static m0 t(byte[] bArr) {
        return new v1(bArr, false);
    }

    @Override // org.bouncycastle.asn1.c0
    public final String getString() {
        return ti0.j.b(this.f58593a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof m0) {
            return ti0.a.c(this.f58593a, ((m0) aSN1Primitive).f58593a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public final int hashCode() {
        return ti0.a.r(this.f58593a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 21, this.f58593a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final int n(boolean z11) {
        return w.g(z11, this.f58593a.length);
    }
}
