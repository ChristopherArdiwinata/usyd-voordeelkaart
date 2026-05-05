package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j extends ASN1Primitive implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58572b = new a(j.class, 27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f58573a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return j.t(l1Var.x());
        }
    }

    j(byte[] bArr, boolean z11) {
        this.f58573a = z11 ? ti0.a.f(bArr) : bArr;
    }

    static j t(byte[] bArr) {
        return new f1(bArr, false);
    }

    @Override // org.bouncycastle.asn1.c0
    public final String getString() {
        return ti0.j.b(this.f58573a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof j) {
            return ti0.a.c(this.f58573a, ((j) aSN1Primitive).f58573a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public final int hashCode() {
        return ti0.a.r(this.f58573a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 27, this.f58573a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final int n(boolean z11) {
        return w.g(z11, this.f58573a.length);
    }

    public String toString() {
        return getString();
    }
}
