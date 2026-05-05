package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class p0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f58611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z0 f58612b;

    p0(b0 b0Var) {
        this.f58611a = b0Var;
    }

    static o0 e(b0 b0Var) throws IOException {
        z0 z0Var = new z0(b0Var, false);
        return new o0(vi0.a.c(z0Var), z0Var.f());
    }

    @Override // org.bouncycastle.asn1.c
    public int b() {
        return this.f58612b.f();
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() throws IOException {
        return e(this.f58611a);
    }

    @Override // org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        try {
            return c();
        } catch (IOException e11) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e11.getMessage(), e11);
        }
    }

    @Override // org.bouncycastle.asn1.c
    public InputStream f() throws IOException {
        z0 z0Var = new z0(this.f58611a, false);
        this.f58612b = z0Var;
        return z0Var;
    }
}
