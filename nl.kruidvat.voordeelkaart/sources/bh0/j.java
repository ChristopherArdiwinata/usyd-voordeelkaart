package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class j extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f10484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f10485b;

    public j(z zVar) {
        this.f10484a = ti0.a.f(u.v(zVar.y(0)).x());
        this.f10485b = ti0.a.f(u.v(zVar.y(1)).x());
    }

    public static j h(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new l1(this.f10484a));
        gVar.a(new l1(this.f10485b));
        return new p1(gVar);
    }

    public byte[] i() {
        return ti0.a.f(this.f10485b);
    }

    public byte[] j() {
        return ti0.a.f(this.f10484a);
    }

    public j(byte[] bArr, byte[] bArr2) {
        this.f10484a = bArr;
        this.f10485b = bArr2;
    }
}
