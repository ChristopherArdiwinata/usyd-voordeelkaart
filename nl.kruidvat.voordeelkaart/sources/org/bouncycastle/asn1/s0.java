package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class s0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f58623a;

    s0(b0 b0Var) {
        this.f58623a = b0Var;
    }

    static r0 e(b0 b0Var) throws IOException {
        return new r0(vi0.a.c(new a1(b0Var)));
    }

    @Override // org.bouncycastle.asn1.v
    public InputStream a() {
        return new a1(this.f58623a);
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() throws IOException {
        return e(this.f58623a);
    }

    @Override // org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        try {
            return c();
        } catch (IOException e11) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e11.getMessage(), e11);
        }
    }
}
