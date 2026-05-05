package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n0 extends ASN1Primitive implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58599b = new a(n0.class, 26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f58600a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return n0.t(l1Var.x());
        }
    }

    n0(byte[] bArr, boolean z11) {
        this.f58600a = z11 ? ti0.a.f(bArr) : bArr;
    }

    static n0 t(byte[] bArr) {
        return new w1(bArr, false);
    }

    @Override // org.bouncycastle.asn1.c0
    public final String getString() {
        return ti0.j.b(this.f58600a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof n0) {
            return ti0.a.c(this.f58600a, ((n0) aSN1Primitive).f58600a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public final int hashCode() {
        return ti0.a.r(this.f58600a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 26, this.f58600a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final int n(boolean z11) {
        return w.g(z11, this.f58600a.length);
    }

    public String toString() {
        return getString();
    }
}
