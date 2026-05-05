package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
class h2 extends y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f58560d;

    h2(int i11, int i12, boolean z11, b0 b0Var) {
        super(i11, i12, b0Var);
        this.f58560d = z11;
    }

    @Override // org.bouncycastle.asn1.y0, org.bouncycastle.asn1.j2
    public ASN1Primitive c() throws IOException {
        return this.f58644c.b(this.f58642a, this.f58643b, this.f58560d);
    }
}
