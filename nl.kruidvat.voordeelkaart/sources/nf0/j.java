package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class j extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.o f52666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f52667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private wf0.a f52668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f52669d;

    private j(z zVar) {
        this.f52666a = (org.bouncycastle.asn1.o) zVar.y(0);
        this.f52667b = r.i(zVar.y(1));
        this.f52668c = wf0.a.i(zVar.y(2));
        this.f52669d = (u) zVar.y(3);
    }

    public static j i(Object obj) {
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
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(4);
        gVar.a(this.f52666a);
        gVar.a(this.f52667b);
        gVar.a(this.f52668c);
        gVar.a(this.f52669d);
        return new p1(gVar);
    }

    public u h() {
        return this.f52669d;
    }

    public wf0.a j() {
        return this.f52668c;
    }

    public r l() {
        return this.f52667b;
    }
}
