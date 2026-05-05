package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class i extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.o f52661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f52662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f52663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private wf0.a f52664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z f52665e;

    private i(z zVar) {
        this.f52661a = (org.bouncycastle.asn1.o) zVar.y(0);
        this.f52662b = k.i((f0) zVar.y(1), true);
        int i11 = 2;
        if (zVar.y(2) instanceof f0) {
            this.f52663c = u.w((f0) zVar.y(2), true);
            i11 = 3;
        }
        this.f52664d = wf0.a.i(zVar.y(i11));
        this.f52665e = (z) zVar.y(i11 + 1);
    }

    public static i h(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(z.w(obj));
        }
        return null;
    }

    public static i i(f0 f0Var, boolean z11) {
        return h(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(5);
        gVar.a(this.f52661a);
        gVar.a(new s1(true, 0, this.f52662b));
        u uVar = this.f52663c;
        if (uVar != null) {
            gVar.a(new s1(true, 1, uVar));
        }
        gVar.a(this.f52664d);
        gVar.a(this.f52665e);
        return new p1(gVar);
    }

    public wf0.a j() {
        return this.f52664d;
    }

    public k l() {
        return this.f52662b;
    }

    public z m() {
        return this.f52665e;
    }

    public u n() {
        return this.f52663c;
    }
}
