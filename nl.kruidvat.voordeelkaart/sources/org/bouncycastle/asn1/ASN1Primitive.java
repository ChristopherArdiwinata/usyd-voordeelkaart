package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ASN1Primitive extends r {
    ASN1Primitive() {
    }

    public static ASN1Primitive p(byte[] bArr) throws IOException {
        n nVar = new n(bArr);
        try {
            ASN1Primitive aSN1PrimitiveE = nVar.E();
            if (nVar.available() == 0) {
                return aSN1PrimitiveE;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && h(((f) obj).d());
    }

    abstract boolean h(ASN1Primitive aSN1Primitive);

    @Override // org.bouncycastle.asn1.r
    public abstract int hashCode();

    abstract void i(w wVar, boolean z11) throws IOException;

    abstract boolean j();

    public void l(OutputStream outputStream) throws IOException {
        w wVarA = w.a(outputStream);
        wVarA.v(this, true);
        wVarA.c();
    }

    public void m(OutputStream outputStream, String str) throws IOException {
        w wVarB = w.b(outputStream, str);
        wVarB.v(this, true);
        wVarB.c();
    }

    abstract int n(boolean z11) throws IOException;

    public final boolean o(ASN1Primitive aSN1Primitive) {
        return this == aSN1Primitive || h(aSN1Primitive);
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public final ASN1Primitive d() {
        return this;
    }

    ASN1Primitive q() {
        return this;
    }

    ASN1Primitive r() {
        return this;
    }
}
