package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.o f10478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wf0.a f10479b;

    private h(z zVar) {
        this.f10478a = org.bouncycastle.asn1.o.v(zVar.y(0));
        this.f10479b = wf0.a.i(zVar.y(1));
    }

    public static final h h(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(this.f10478a);
        gVar.a(this.f10479b);
        return new p1(gVar);
    }

    public wf0.a i() {
        return this.f10479b;
    }

    public h(wf0.a aVar) {
        this.f10478a = new org.bouncycastle.asn1.o(0L);
        this.f10479b = aVar;
    }
}
