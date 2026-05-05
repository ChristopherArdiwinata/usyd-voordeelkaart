package uf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t f76146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f76147b;

    private a(z zVar) {
        this.f76146a = (t) zVar.y(0);
        this.f76147b = zVar.y(1);
    }

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(z.w(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return new p1(this.f76146a, this.f76147b);
    }

    public t i() {
        return this.f76146a;
    }

    public f j() {
        return this.f76147b;
    }
}
