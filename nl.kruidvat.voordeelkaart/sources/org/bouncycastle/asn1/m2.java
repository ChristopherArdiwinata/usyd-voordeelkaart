package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
class m2 extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f58595c;

    m2(byte[] bArr) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("'encoded' cannot be null");
        }
        this.f58595c = bArr;
    }

    private synchronized void H() {
        if (this.f58595c != null) {
            n nVar = new n(this.f58595c, true);
            try {
                g gVarA0 = nVar.a0();
                nVar.close();
                this.f58648a = gVarA0.g();
                this.f58595c = null;
            } catch (IOException e11) {
                throw new ASN1ParsingException("malformed ASN.1: " + e11, e11);
            }
        }
    }

    private synchronized byte[] I() {
        return this.f58595c;
    }

    @Override // org.bouncycastle.asn1.z
    public Enumeration A() {
        byte[] bArrI = I();
        return bArrI != null ? new l2(bArrI) : super.A();
    }

    @Override // org.bouncycastle.asn1.z
    b B() {
        return ((z) r()).B();
    }

    @Override // org.bouncycastle.asn1.z
    i C() {
        return ((z) r()).C();
    }

    @Override // org.bouncycastle.asn1.z
    u D() {
        return ((z) r()).D();
    }

    @Override // org.bouncycastle.asn1.z
    a0 F() {
        return ((z) r()).F();
    }

    @Override // org.bouncycastle.asn1.z, org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        H();
        return super.hashCode();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        byte[] bArrI = I();
        if (bArrI != null) {
            wVar.o(z11, 48, bArrI);
        } else {
            super.r().i(wVar, z11);
        }
    }

    @Override // org.bouncycastle.asn1.z, java.lang.Iterable
    public Iterator<f> iterator() {
        H();
        return super.iterator();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) throws IOException {
        byte[] bArrI = I();
        return bArrI != null ? w.g(z11, bArrI.length) : super.r().n(z11);
    }

    @Override // org.bouncycastle.asn1.z, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        H();
        return super.q();
    }

    @Override // org.bouncycastle.asn1.z, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive r() {
        H();
        return super.r();
    }

    @Override // org.bouncycastle.asn1.z
    public int size() {
        H();
        return super.size();
    }

    @Override // org.bouncycastle.asn1.z
    public f y(int i11) {
        H();
        return super.y(i11);
    }
}
