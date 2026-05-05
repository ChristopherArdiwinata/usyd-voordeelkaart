package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class l extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a0 f52671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a0 f52672b;

    private l(z zVar) {
        int size = zVar.size();
        if (size != 0) {
            if (size != 1) {
                if (size != 2) {
                    throw new IllegalArgumentException("OriginatorInfo too big");
                }
                this.f52671a = a0.w((f0) zVar.y(0), false);
                this.f52672b = a0.w((f0) zVar.y(1), false);
                return;
            }
            f0 f0Var = (f0) zVar.y(0);
            int iD = f0Var.D();
            if (iD == 0) {
                this.f52671a = a0.w(f0Var, false);
            } else {
                if (iD == 1) {
                    this.f52672b = a0.w(f0Var, false);
                    return;
                }
                throw new IllegalArgumentException("Bad tag in OriginatorInfo: " + f0Var.D());
            }
        }
    }

    public static l h(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(z.w(obj));
        }
        return null;
    }

    public static l i(f0 f0Var, boolean z11) {
        return h(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        a0 a0Var = this.f52671a;
        if (a0Var != null) {
            gVar.a(new s1(false, 0, a0Var));
        }
        a0 a0Var2 = this.f52672b;
        if (a0Var2 != null) {
            gVar.a(new s1(false, 1, a0Var2));
        }
        return new p1(gVar);
    }
}
