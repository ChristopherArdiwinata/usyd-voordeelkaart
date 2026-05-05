package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class w0 implements f, j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f58635a;

    w0(b0 b0Var) {
        this.f58635a = b0Var;
    }

    static v0 e(b0 b0Var) throws IOException {
        return new v0(b0Var.h());
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() throws IOException {
        return e(this.f58635a);
    }

    @Override // org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        try {
            return c();
        } catch (IOException e11) {
            throw new ASN1ParsingException(e11.getMessage(), e11);
        }
    }
}
