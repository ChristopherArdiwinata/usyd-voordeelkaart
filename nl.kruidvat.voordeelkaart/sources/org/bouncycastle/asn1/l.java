package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l extends ASN1Primitive implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58586b = new a(l.class, 25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f58587a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return l.t(l1Var.x());
        }
    }

    l(byte[] bArr, boolean z11) {
        if (bArr == null) {
            throw new NullPointerException("'contents' cannot be null");
        }
        this.f58587a = z11 ? ti0.a.f(bArr) : bArr;
    }

    static l t(byte[] bArr) {
        return new h1(bArr, false);
    }

    @Override // org.bouncycastle.asn1.c0
    public final String getString() {
        return ti0.j.b(this.f58587a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof l) {
            return ti0.a.c(this.f58587a, ((l) aSN1Primitive).f58587a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public final int hashCode() {
        return ti0.a.r(this.f58587a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 25, this.f58587a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    final int n(boolean z11) {
        return w.g(z11, this.f58587a.length);
    }
}
