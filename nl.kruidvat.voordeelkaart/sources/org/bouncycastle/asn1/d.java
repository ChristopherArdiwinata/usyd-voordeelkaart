package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class d extends ASN1Primitive {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f58533b = new a(d.class, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f58534c = new d((byte) 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f58535d = new d((byte) -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f58536a;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return d.t(l1Var.x());
        }
    }

    private d(byte b11) {
        this.f58536a = b11;
    }

    static d t(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
        byte b11 = bArr[0];
        return b11 != -1 ? b11 != 0 ? new d(b11) : f58534c : f58535d;
    }

    public static d v(Object obj) {
        if (obj == null || (obj instanceof d)) {
            return (d) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (d) f58533b.b((byte[]) obj);
        } catch (IOException e11) {
            throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e11.getMessage());
        }
    }

    public static d w(boolean z11) {
        return z11 ? f58535d : f58534c;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        return (aSN1Primitive instanceof d) && x() == ((d) aSN1Primitive).x();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return x() ? 1 : 0;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.m(z11, 1, this.f58536a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, 1);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive q() {
        return x() ? f58535d : f58534c;
    }

    public String toString() {
        return x() ? "TRUE" : "FALSE";
    }

    public boolean x() {
        return this.f58536a != 0;
    }
}
