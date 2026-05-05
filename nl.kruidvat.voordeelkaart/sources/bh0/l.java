package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class l extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.o f10489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wf0.a f10492d;

    public l(int i11, int i12, wf0.a aVar) {
        this.f10489a = new org.bouncycastle.asn1.o(0L);
        this.f10490b = i11;
        this.f10491c = i12;
        this.f10492d = aVar;
    }

    public static l i(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(this.f10489a);
        gVar.a(new org.bouncycastle.asn1.o(this.f10490b));
        gVar.a(new org.bouncycastle.asn1.o(this.f10491c));
        gVar.a(this.f10492d);
        return new p1(gVar);
    }

    public int h() {
        return this.f10490b;
    }

    public int j() {
        return this.f10491c;
    }

    public wf0.a l() {
        return this.f10492d;
    }

    private l(z zVar) {
        this.f10489a = org.bouncycastle.asn1.o.v(zVar.y(0));
        this.f10490b = org.bouncycastle.asn1.o.v(zVar.y(1)).C();
        this.f10491c = org.bouncycastle.asn1.o.v(zVar.y(2)).C();
        this.f10492d = wf0.a.i(zVar.y(3));
    }
}
