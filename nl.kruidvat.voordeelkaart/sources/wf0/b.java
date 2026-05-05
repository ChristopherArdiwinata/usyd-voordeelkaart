package wf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class b extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    z f84121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    g f84122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f84123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    org.bouncycastle.asn1.b f84124d;

    private b(z zVar) {
        this.f84121a = zVar;
        if (zVar.size() != 3) {
            throw new IllegalArgumentException("sequence wrong size for a certificate");
        }
        this.f84122b = g.i(zVar.y(0));
        this.f84123c = a.i(zVar.y(1));
        this.f84124d = org.bouncycastle.asn1.b.w(zVar.y(2));
    }

    public static b h(Object obj) {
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
        return this.f84121a;
    }

    public uf0.c i() {
        return this.f84122b.j();
    }

    public o j() {
        return this.f84122b.l();
    }

    public f l() {
        return this.f84122b.m();
    }

    public g m() {
        return this.f84122b;
    }
}
