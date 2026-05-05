package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g2;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.asn1.x0;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class b extends org.bouncycastle.asn1.r implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.t f52639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.bouncycastle.asn1.f f52640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f52641c;

    private b(z zVar) {
        ASN1Primitive object;
        if (zVar.size() < 1 || zVar.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + zVar.size());
        }
        this.f52639a = (org.bouncycastle.asn1.t) zVar.y(0);
        if (zVar.size() > 1) {
            f0 f0Var = (f0) zVar.y(1);
            if (!f0Var.G() || f0Var.D() != 0) {
                throw new IllegalArgumentException("Bad tag for 'content'");
            }
            object = f0Var.getObject();
        } else {
            object = null;
        }
        this.f52640b = object;
        this.f52641c = !(zVar instanceof t0);
    }

    public static b i(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.a(this.f52639a);
        org.bouncycastle.asn1.f fVar = this.f52640b;
        if (fVar != null) {
            gVar.a(this.f52641c ? new g2(0, fVar) : new x0(0, fVar));
        }
        return this.f52641c ? new c2(gVar) : new t0(gVar);
    }

    public org.bouncycastle.asn1.f h() {
        return this.f52640b;
    }
}
