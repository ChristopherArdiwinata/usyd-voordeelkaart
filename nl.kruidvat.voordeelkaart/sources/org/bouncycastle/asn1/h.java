package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class h extends ASN1Primitive {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final k0 f58554c = new a(h.class, 10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h[] f58555d = new h[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f58556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58557b;

    static class a extends k0 {
        a(Class cls, int i11) {
            super(cls, i11);
        }

        @Override // org.bouncycastle.asn1.k0
        ASN1Primitive d(l1 l1Var) {
            return h.t(l1Var.x(), false);
        }
    }

    h(byte[] bArr, boolean z11) {
        if (o.D(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        if ((bArr[0] & 128) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f58556a = z11 ? ti0.a.f(bArr) : bArr;
        this.f58557b = o.H(bArr);
    }

    static h t(byte[] bArr, boolean z11) {
        if (bArr.length > 1) {
            return new h(bArr, z11);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i11 = bArr[0] & 255;
        h[] hVarArr = f58555d;
        if (i11 >= hVarArr.length) {
            return new h(bArr, z11);
        }
        h hVar = hVarArr[i11];
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(bArr, z11);
        hVarArr[i11] = hVar2;
        return hVar2;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean h(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof h) {
            return ti0.a.c(this.f58556a, ((h) aSN1Primitive).f58556a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.r
    public int hashCode() {
        return ti0.a.r(this.f58556a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void i(w wVar, boolean z11) throws IOException {
        wVar.o(z11, 10, this.f58556a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean j() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int n(boolean z11) {
        return w.g(z11, this.f58556a.length);
    }
}
