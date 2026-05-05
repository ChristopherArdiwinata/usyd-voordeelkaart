package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;

/* JADX INFO: loaded from: classes6.dex */
public class n extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f10501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f10502b;

    public n(byte[] bArr, byte[] bArr2) {
        this.f10501a = ti0.a.f(bArr);
        this.f10502b = ti0.a.f(bArr2);
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new org.bouncycastle.asn1.o(0L));
        gVar.a(new l1(this.f10501a));
        gVar.a(new l1(this.f10502b));
        return new p1(gVar);
    }
}
