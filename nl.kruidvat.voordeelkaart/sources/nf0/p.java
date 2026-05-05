package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class p extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.o f52679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private wf0.a f52680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private wf0.a f52681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f52682d;

    private p(z zVar) {
        org.bouncycastle.asn1.f fVarY;
        this.f52679a = (org.bouncycastle.asn1.o) zVar.y(0);
        if (zVar.y(1) instanceof f0) {
            this.f52680b = wf0.a.j((f0) zVar.y(1), false);
            this.f52681c = wf0.a.i(zVar.y(2));
            fVarY = zVar.y(3);
        } else {
            this.f52681c = wf0.a.i(zVar.y(1));
            fVarY = zVar.y(2);
        }
        this.f52682d = (u) fVarY;
    }

    public static p i(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(z.w(obj));
        }
        return null;
    }

    public static p j(f0 f0Var, boolean z11) {
        return i(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(4);
        gVar.a(this.f52679a);
        wf0.a aVar = this.f52680b;
        if (aVar != null) {
            gVar.a(new s1(false, 0, aVar));
        }
        gVar.a(this.f52681c);
        gVar.a(this.f52682d);
        return new p1(gVar);
    }

    public u h() {
        return this.f52682d;
    }

    public wf0.a l() {
        return this.f52680b;
    }

    public wf0.a m() {
        return this.f52681c;
    }
}
