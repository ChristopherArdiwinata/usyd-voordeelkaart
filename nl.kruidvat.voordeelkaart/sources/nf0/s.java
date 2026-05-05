package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class s extends org.bouncycastle.asn1.r implements org.bouncycastle.asn1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.f f52686a;

    public s(ASN1Primitive aSN1Primitive) {
        this.f52686a = aSN1Primitive;
    }

    public static s i(Object obj) {
        if (obj == null || (obj instanceof s)) {
            return (s) obj;
        }
        if (obj instanceof z) {
            return new s((z) obj);
        }
        if (obj instanceof f0) {
            return new s((f0) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    private g j(f0 f0Var) {
        return g.j(f0Var, f0Var.G());
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return this.f52686a.d();
    }

    public org.bouncycastle.asn1.f h() {
        org.bouncycastle.asn1.f fVar = this.f52686a;
        if (!(fVar instanceof f0)) {
            return j.i(fVar);
        }
        f0 f0Var = (f0) fVar;
        int iD = f0Var.D();
        if (iD == 1) {
            return i.i(f0Var, false);
        }
        if (iD == 2) {
            return j(f0Var);
        }
        if (iD == 3) {
            return p.j(f0Var, false);
        }
        if (iD == 4) {
            return o.i(f0Var, false);
        }
        throw new IllegalStateException("unknown tag");
    }
}
