package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class k extends org.bouncycastle.asn1.r implements org.bouncycastle.asn1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.f f52670a;

    public k(e eVar) {
        this.f52670a = eVar;
    }

    public static k h(Object obj) {
        if (obj == null || (obj instanceof k)) {
            return (k) obj;
        }
        if ((obj instanceof e) || (obj instanceof z)) {
            return new k(e.h(obj));
        }
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (f0Var.D() == 0) {
                return new k(wf0.e.i(f0Var, false));
            }
            if (f0Var.D() == 1) {
                return new k(m.i(f0Var, false));
            }
        }
        throw new IllegalArgumentException("Invalid OriginatorIdentifierOrKey: " + obj.getClass().getName());
    }

    public static k i(f0 f0Var, boolean z11) {
        if (z11) {
            return h(f0Var.getObject());
        }
        throw new IllegalArgumentException("Can't implicitly tag OriginatorIdentifierOrKey");
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return this.f52670a.d();
    }

    public e j() {
        org.bouncycastle.asn1.f fVar = this.f52670a;
        if (fVar instanceof e) {
            return (e) fVar;
        }
        return null;
    }

    public m l() {
        org.bouncycastle.asn1.f fVar = this.f52670a;
        if ((fVar instanceof f0) && ((f0) fVar).D() == 1) {
            return m.i((f0) this.f52670a, false);
        }
        return null;
    }

    public wf0.e m() {
        org.bouncycastle.asn1.f fVar = this.f52670a;
        if ((fVar instanceof f0) && ((f0) fVar).D() == 0) {
            return wf0.e.i((f0) this.f52670a, false);
        }
        return null;
    }

    public k(m mVar) {
        this.f52670a = new s1(false, 1, mVar);
    }

    public k(wf0.e eVar) {
        this.f52670a = new s1(false, 0, eVar);
    }
}
