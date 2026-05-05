package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.c1;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class m extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private wf0.a f52673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c1 f52674b;

    private m(z zVar) {
        this.f52673a = wf0.a.i(zVar.y(0));
        this.f52674b = (c1) zVar.y(1);
    }

    public static m h(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(z.w(obj));
        }
        return null;
    }

    public static m i(f0 f0Var, boolean z11) {
        return h(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.a(this.f52673a);
        gVar.a(this.f52674b);
        return new p1(gVar);
    }

    public c1 j() {
        return this.f52674b;
    }
}
