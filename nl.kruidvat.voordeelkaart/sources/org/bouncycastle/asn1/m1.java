package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class m1 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i2 f58594a;

    m1(i2 i2Var) {
        this.f58594a = i2Var;
    }

    @Override // org.bouncycastle.asn1.v
    public InputStream a() {
        return this.f58594a;
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() throws IOException {
        return new l1(this.f58594a.s());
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
