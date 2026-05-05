package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class y1 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i2 f58645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58646b = 0;

    y1(i2 i2Var) {
        this.f58645a = i2Var;
    }

    private InputStream e(boolean z11) throws IOException {
        int iG = this.f58645a.g();
        if (iG < 1) {
            throw new IllegalStateException("content octets cannot be empty");
        }
        int i11 = this.f58645a.read();
        this.f58646b = i11;
        if (i11 > 0) {
            if (iG < 2) {
                throw new IllegalStateException("zero length data with non-zero pad bits");
            }
            if (i11 > 7) {
                throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
            }
            if (z11) {
                throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f58646b);
            }
        }
        return this.f58645a;
    }

    @Override // org.bouncycastle.asn1.c
    public int b() {
        return this.f58646b;
    }

    @Override // org.bouncycastle.asn1.j2
    public ASN1Primitive c() throws IOException {
        return b.t(this.f58645a.s());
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
        return e(false);
    }
}
