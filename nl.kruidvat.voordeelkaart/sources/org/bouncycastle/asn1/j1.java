package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class j1 extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j1 f58577b = new j1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f58578c = new byte[0];

    private j1() {
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 5, f58578c);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, 0);
    }
}
