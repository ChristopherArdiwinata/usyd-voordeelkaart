package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes6.dex */
public class r extends org.bouncycastle.asn1.r implements org.bouncycastle.asn1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.f f52685a;

    public r(e eVar) {
        this.f52685a = eVar;
    }

    public static r i(Object obj) {
        if (obj == null || (obj instanceof r)) {
            return (r) obj;
        }
        if (obj instanceof e) {
            return new r((e) obj);
        }
        if (obj instanceof u) {
            return new r((u) obj);
        }
        if (obj instanceof ASN1Primitive) {
            return new r((ASN1Primitive) obj);
        }
        throw new IllegalArgumentException("Illegal object in RecipientIdentifier: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return this.f52685a.d();
    }

    public org.bouncycastle.asn1.f h() {
        org.bouncycastle.asn1.f fVar = this.f52685a;
        return fVar instanceof f0 ? u.w((f0) fVar, false) : e.h(fVar);
    }

    public boolean j() {
        return this.f52685a instanceof f0;
    }

    public r(u uVar) {
        this.f52685a = new s1(false, 0, uVar);
    }

    public r(ASN1Primitive aSN1Primitive) {
        this.f52685a = aSN1Primitive;
    }
}
