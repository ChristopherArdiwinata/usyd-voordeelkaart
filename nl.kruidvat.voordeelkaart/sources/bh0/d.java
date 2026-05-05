package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class d extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f10432a;

    public d(z zVar) {
        this.f10432a = ti0.a.f(u.v(zVar.y(0)).x());
    }

    public static d i(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new l1(this.f10432a));
        return new p1(gVar);
    }

    public byte[] h() {
        return this.f10432a;
    }

    public d(byte[] bArr) {
        this.f10432a = bArr;
    }
}
