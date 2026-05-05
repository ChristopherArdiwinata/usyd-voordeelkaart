package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class k extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.o f10486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wf0.a f10488c;

    public k(int i11, wf0.a aVar) {
        this.f10486a = new org.bouncycastle.asn1.o(0L);
        this.f10487b = i11;
        this.f10488c = aVar;
    }

    public static k i(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(this.f10486a);
        gVar.a(new org.bouncycastle.asn1.o(this.f10487b));
        gVar.a(this.f10488c);
        return new p1(gVar);
    }

    public int h() {
        return this.f10487b;
    }

    public wf0.a j() {
        return this.f10488c;
    }

    private k(z zVar) {
        this.f10486a = org.bouncycastle.asn1.o.v(zVar.y(0));
        this.f10487b = org.bouncycastle.asn1.o.v(zVar.y(1)).C();
        this.f10488c = wf0.a.i(zVar.y(2));
    }
}
