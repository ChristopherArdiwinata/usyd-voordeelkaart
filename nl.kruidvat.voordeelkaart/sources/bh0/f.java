package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class f extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ri0.a f10441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wf0.a f10442d;

    public f(int i11, int i12, ri0.a aVar, wf0.a aVar2) {
        this.f10439a = i11;
        this.f10440b = i12;
        this.f10441c = new ri0.a(aVar.c());
        this.f10442d = aVar2;
    }

    public static f j(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new org.bouncycastle.asn1.o(this.f10439a));
        gVar.a(new org.bouncycastle.asn1.o(this.f10440b));
        gVar.a(new l1(this.f10441c.c()));
        gVar.a(this.f10442d);
        return new p1(gVar);
    }

    public wf0.a h() {
        return this.f10442d;
    }

    public ri0.a i() {
        return this.f10441c;
    }

    public int l() {
        return this.f10439a;
    }

    public int m() {
        return this.f10440b;
    }

    private f(z zVar) {
        this.f10439a = ((org.bouncycastle.asn1.o) zVar.y(0)).C();
        this.f10440b = ((org.bouncycastle.asn1.o) zVar.y(1)).C();
        this.f10441c = new ri0.a(((u) zVar.y(2)).x());
        this.f10442d = wf0.a.i(zVar.y(3));
    }
}
