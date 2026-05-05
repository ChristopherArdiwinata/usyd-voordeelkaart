package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class d2 implements f, j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f58539a;

    d2(b0 b0Var) {
        this.f58539a = b0Var;
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() throws IOException {
        return a2.a(this.f58539a.h());
    }

    @Override // org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        try {
            return c();
        } catch (IOException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }
}
