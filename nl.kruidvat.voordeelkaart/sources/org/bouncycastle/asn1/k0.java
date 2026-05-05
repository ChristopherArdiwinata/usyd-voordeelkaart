package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
abstract class k0 extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final e0 f58581b;

    k0(Class cls, int i11) {
        super(cls);
        this.f58581b = e0.a(0, i11);
    }

    final ASN1Primitive a(ASN1Primitive aSN1Primitive) {
        if (this.f58553a.isInstance(aSN1Primitive)) {
            return aSN1Primitive;
        }
        throw new IllegalStateException("unexpected object: " + aSN1Primitive.getClass().getName());
    }

    final ASN1Primitive b(byte[] bArr) throws IOException {
        return a(ASN1Primitive.p(bArr));
    }

    ASN1Primitive c(z zVar) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    ASN1Primitive d(l1 l1Var) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    final ASN1Primitive e(f0 f0Var, boolean z11) {
        return a(l0.a(f0Var).y(z11, this));
    }
}
