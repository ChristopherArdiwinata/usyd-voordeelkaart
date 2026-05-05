package wf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t f84119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.f f84120b;

    public a(t tVar) {
        this.f84119a = tVar;
    }

    public static a i(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(z.w(obj));
        }
        return null;
    }

    public static a j(f0 f0Var, boolean z11) {
        return i(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.a(this.f84119a);
        org.bouncycastle.asn1.f fVar = this.f84120b;
        if (fVar != null) {
            gVar.a(fVar);
        }
        return new p1(gVar);
    }

    public t h() {
        return this.f84119a;
    }

    public org.bouncycastle.asn1.f l() {
        return this.f84120b;
    }

    public a(t tVar, org.bouncycastle.asn1.f fVar) {
        this.f84119a = tVar;
        this.f84120b = fVar;
    }

    private a(z zVar) {
        if (zVar.size() >= 1 && zVar.size() <= 2) {
            this.f84119a = t.A(zVar.y(0));
            this.f84120b = zVar.size() == 2 ? zVar.y(1) : null;
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + zVar.size());
        }
    }
}
