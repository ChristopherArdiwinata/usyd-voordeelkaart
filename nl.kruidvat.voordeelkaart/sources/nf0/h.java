package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class h extends org.bouncycastle.asn1.r implements org.bouncycastle.asn1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f52659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t f52660b;

    public h(e eVar) {
        this.f52659a = eVar;
        this.f52660b = null;
    }

    public static h h(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (obj instanceof z) {
            return new h(e.h(obj));
        }
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (f0Var.D() == 0) {
                return new h(t.i(f0Var, false));
            }
        }
        throw new IllegalArgumentException("Invalid KeyAgreeRecipientIdentifier: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        e eVar = this.f52659a;
        return eVar != null ? eVar.d() : new s1(false, 0, this.f52660b);
    }

    public e i() {
        return this.f52659a;
    }

    public t j() {
        return this.f52660b;
    }

    public h(t tVar) {
        this.f52659a = null;
        this.f52660b = tVar;
    }
}
