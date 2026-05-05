package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class t extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f52687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.k f52688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f52689c;

    private t(z zVar) {
        this.f52687a = u.v(zVar.y(0));
        int size = zVar.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    throw new IllegalArgumentException("Invalid RecipientKeyIdentifier");
                }
                this.f52688b = org.bouncycastle.asn1.k.y(zVar.y(1));
                this.f52689c = n.h(zVar.y(2));
                return;
            }
            if (zVar.y(1) instanceof org.bouncycastle.asn1.k) {
                this.f52688b = org.bouncycastle.asn1.k.y(zVar.y(1));
            } else {
                this.f52689c = n.h(zVar.y(2));
            }
        }
    }

    public static t h(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(z.w(obj));
        }
        return null;
    }

    public static t i(f0 f0Var, boolean z11) {
        return h(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(3);
        gVar.a(this.f52687a);
        org.bouncycastle.asn1.k kVar = this.f52688b;
        if (kVar != null) {
            gVar.a(kVar);
        }
        n nVar = this.f52689c;
        if (nVar != null) {
            gVar.a(nVar);
        }
        return new p1(gVar);
    }

    public u j() {
        return this.f52687a;
    }
}
