package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class e extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private uf0.c f52650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.o f52651b;

    public e(z zVar) {
        this.f52650a = uf0.c.h(zVar.y(0));
        this.f52651b = (org.bouncycastle.asn1.o) zVar.y(1);
    }

    public static e h(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.a(this.f52650a);
        gVar.a(this.f52651b);
        return new p1(gVar);
    }

    public uf0.c i() {
        return this.f52650a;
    }

    public org.bouncycastle.asn1.o j() {
        return this.f52651b;
    }

    public e(wf0.b bVar) {
        this.f52650a = bVar.i();
        this.f52651b = bVar.j();
    }
}
