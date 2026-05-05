package wf0;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.c1;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class f extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f84152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.b f84153b;

    public f(z zVar) {
        if (zVar.size() == 2) {
            Enumeration enumerationA = zVar.A();
            this.f84152a = a.i(enumerationA.nextElement());
            this.f84153b = org.bouncycastle.asn1.b.w(enumerationA.nextElement());
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + zVar.size());
        }
    }

    public static f i(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(z.w(obj));
        }
        return null;
    }

    public static f j(f0 f0Var, boolean z11) {
        return i(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        return new p1(this.f84152a, this.f84153b);
    }

    public a h() {
        return this.f84152a;
    }

    public org.bouncycastle.asn1.b l() {
        return this.f84153b;
    }

    public ASN1Primitive m() throws IOException {
        return ASN1Primitive.p(this.f84153b.y());
    }

    public f(a aVar, org.bouncycastle.asn1.f fVar) throws IOException {
        this.f84153b = new c1(fVar);
        this.f84152a = aVar;
    }

    public f(a aVar, byte[] bArr) {
        this.f84153b = new c1(bArr);
        this.f84152a = aVar;
    }
}
