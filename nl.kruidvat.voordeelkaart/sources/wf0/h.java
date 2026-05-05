package wf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.r;

/* JADX INFO: loaded from: classes6.dex */
public class h extends r implements org.bouncycastle.asn1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ASN1Primitive f84165a;

    public h(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof h0) && !(aSN1Primitive instanceof k)) {
            throw new IllegalArgumentException("unknown object passed to Time");
        }
        this.f84165a = aSN1Primitive;
    }

    public static h h(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (obj instanceof h0) {
            return new h((h0) obj);
        }
        if (obj instanceof k) {
            return new h((k) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return this.f84165a;
    }

    public String i() {
        ASN1Primitive aSN1Primitive = this.f84165a;
        return aSN1Primitive instanceof h0 ? ((h0) aSN1Primitive).v() : ((k) aSN1Primitive).A();
    }

    public String toString() {
        return i();
    }
}
