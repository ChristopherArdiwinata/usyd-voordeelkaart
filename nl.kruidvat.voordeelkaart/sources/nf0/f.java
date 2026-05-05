package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class f extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f52652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.k f52653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f52654c;

    private f(z zVar) {
        this.f52652a = (u) zVar.y(0);
        int size = zVar.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    throw new IllegalArgumentException("Invalid KEKIdentifier");
                }
                this.f52653b = (org.bouncycastle.asn1.k) zVar.y(1);
                this.f52654c = n.h(zVar.y(2));
                return;
            }
            boolean z11 = zVar.y(1) instanceof org.bouncycastle.asn1.k;
            org.bouncycastle.asn1.f fVarY = zVar.y(1);
            if (z11) {
                this.f52653b = (org.bouncycastle.asn1.k) fVarY;
            } else {
                this.f52654c = n.h(fVarY);
            }
        }
    }

    public static f h(Object obj) {
        if (obj == null || (obj instanceof f)) {
            return (f) obj;
        }
        if (obj instanceof z) {
            return new f((z) obj);
        }
        throw new IllegalArgumentException("Invalid KEKIdentifier: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(3);
        gVar.a(this.f52652a);
        org.bouncycastle.asn1.k kVar = this.f52653b;
        if (kVar != null) {
            gVar.a(kVar);
        }
        n nVar = this.f52654c;
        if (nVar != null) {
            gVar.a(nVar);
        }
        return new p1(gVar);
    }

    public u i() {
        return this.f52652a;
    }
}
