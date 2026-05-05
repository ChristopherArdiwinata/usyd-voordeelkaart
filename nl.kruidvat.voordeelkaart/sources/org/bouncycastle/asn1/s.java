package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends ASN1Primitive {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58621b = new a(s.class, 7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f58622a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive c(z zVar) {
            return new s((l) l.f58586b.c(zVar));
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return new s((l) l.f58586b.d(l1Var));
        }
    }

    public s(l lVar) {
        if (lVar == null) {
            throw new NullPointerException("'baseGraphicString' cannot be null");
        }
        this.f58622a = lVar;
    }

    static s t(byte[] bArr) {
        return new s(l.t(bArr));
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof s) {
            return this.f58622a.h(((s) aSN1Primitive).f58622a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return ~this.f58622a.hashCode();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.s(z11, 7);
        this.f58622a.i(wVar, false);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return this.f58622a.n(z11);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        l lVar = (l) this.f58622a.q();
        return lVar == this.f58622a ? this : new s(lVar);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        l lVar = (l) this.f58622a.r();
        return lVar == this.f58622a ? this : new s(lVar);
    }
}
