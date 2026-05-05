package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class p extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f10511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f10512b;

    private p(z zVar) {
        if (!org.bouncycastle.asn1.o.v(zVar.y(0)).y(0)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f10511a = ti0.a.f(u.v(zVar.y(1)).x());
        this.f10512b = ti0.a.f(u.v(zVar.y(2)).x());
    }

    public static p h(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new org.bouncycastle.asn1.o(0L));
        gVar.a(new l1(this.f10511a));
        gVar.a(new l1(this.f10512b));
        return new p1(gVar);
    }

    public byte[] i() {
        return ti0.a.f(this.f10511a);
    }

    public byte[] j() {
        return ti0.a.f(this.f10512b);
    }

    public p(byte[] bArr, byte[] bArr2) {
        this.f10511a = ti0.a.f(bArr);
        this.f10512b = ti0.a.f(bArr2);
    }
}
