package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class q extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f52683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f52684b;

    private q(z zVar) {
        this.f52683a = h.h(zVar.y(0));
        this.f52684b = (u) zVar.y(1);
    }

    public static q j(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.a(this.f52683a);
        gVar.a(this.f52684b);
        return new p1(gVar);
    }

    public u h() {
        return this.f52684b;
    }

    public h i() {
        return this.f52683a;
    }
}
