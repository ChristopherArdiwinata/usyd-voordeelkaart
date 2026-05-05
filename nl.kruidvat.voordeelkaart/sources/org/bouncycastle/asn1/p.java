package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p extends ASN1Primitive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k0 f58610a = new a(p.class, 5);

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return p.t(l1Var.x());
        }
    }

    p() {
    }

    static p t(byte[] bArr) {
        if (bArr.length == 0) {
            return j1.f58577b;
        }
        throw new IllegalStateException("malformed NULL encoding encountered");
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        return aSN1Primitive instanceof p;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return -1;
    }

    public String toString() {
        return "NULL";
    }
}
