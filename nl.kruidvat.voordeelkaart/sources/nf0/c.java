package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x0;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class c extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.t f52642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private wf0.a f52643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f52644c;

    private c(z zVar) {
        if (zVar.size() < 2) {
            throw new IllegalArgumentException("Truncated Sequence Found");
        }
        this.f52642a = (org.bouncycastle.asn1.t) zVar.y(0);
        this.f52643b = wf0.a.i(zVar.y(1));
        if (zVar.size() > 2) {
            this.f52644c = u.w((f0) zVar.y(2), false);
        }
    }

    public static c l(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(3);
        gVar.a(this.f52642a);
        gVar.a(this.f52643b);
        u uVar = this.f52644c;
        if (uVar != null) {
            gVar.a(new x0(false, 0, uVar));
        }
        return new t0(gVar);
    }

    public wf0.a h() {
        return this.f52643b;
    }

    public org.bouncycastle.asn1.t i() {
        return this.f52642a;
    }

    public u j() {
        return this.f52644c;
    }
}
