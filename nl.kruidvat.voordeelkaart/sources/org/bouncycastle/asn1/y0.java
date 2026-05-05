package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
class y0 implements f, j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f58642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f58643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b0 f58644c;

    y0(int i11, int i12, b0 b0Var) {
        this.f58642a = i11;
        this.f58643b = i12;
        this.f58644c = b0Var;
    }

    public ASN1Primitive c() throws IOException {
        return this.f58644c.c(this.f58642a, this.f58643b);
    }

    @Override // org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        try {
            return c();
        } catch (IOException e11) {
            throw new ASN1ParsingException(e11.getMessage());
        }
    }
}
