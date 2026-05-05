package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class o extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.t f52677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.f f52678b;

    private o(z zVar) {
        this.f52677a = org.bouncycastle.asn1.t.A(zVar.y(0));
        this.f52678b = zVar.y(1);
    }

    public static o h(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(z.w(obj));
        }
        return null;
    }

    public static o i(f0 f0Var, boolean z11) {
        return h(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.a(this.f52677a);
        gVar.a(this.f52678b);
        return new p1(gVar);
    }
}
