package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class e1 implements f, j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f58542a;

    public e1(b0 b0Var) {
        this.f58542a = b0Var;
    }

    static z1 e(b0 b0Var) throws IOException {
        try {
            return new z1(new c2(b0Var.h()));
        } catch (IllegalArgumentException e11) {
            throw new ASN1Exception(e11.getMessage(), e11);
        }
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() throws IOException {
        return e(this.f58542a);
    }

    @Override // org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        try {
            return c();
        } catch (IOException e11) {
            throw new ASN1ParsingException("unable to get DER object", e11);
        } catch (IllegalArgumentException e12) {
            throw new ASN1ParsingException("unable to get DER object", e12);
        }
    }
}
