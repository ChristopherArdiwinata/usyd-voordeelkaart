package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class d extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.o f52645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f52646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a0 f52647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f52648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a0 f52649e;

    private d(z zVar) {
        this.f52645a = (org.bouncycastle.asn1.o) zVar.y(0);
        org.bouncycastle.asn1.f fVarY = zVar.y(1);
        int i11 = 2;
        if (fVarY instanceof f0) {
            this.f52646b = l.i((f0) fVarY, false);
            fVarY = zVar.y(2);
            i11 = 3;
        }
        this.f52647c = a0.v(fVarY);
        int i12 = i11 + 1;
        this.f52648d = c.l(zVar.y(i11));
        if (zVar.size() > i12) {
            this.f52649e = a0.w((f0) zVar.y(i12), false);
        }
    }

    public static d i(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(5);
        gVar.a(this.f52645a);
        l lVar = this.f52646b;
        if (lVar != null) {
            gVar.a(new s1(false, 0, lVar));
        }
        gVar.a(this.f52647c);
        gVar.a(this.f52648d);
        a0 a0Var = this.f52649e;
        if (a0Var != null) {
            gVar.a(new s1(false, 1, a0Var));
        }
        return new t0(gVar);
    }

    public c h() {
        return this.f52648d;
    }

    public l j() {
        return this.f52646b;
    }

    public a0 l() {
        return this.f52647c;
    }

    public a0 m() {
        return this.f52649e;
    }
}
