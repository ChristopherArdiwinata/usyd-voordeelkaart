package of0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class c extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f58034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f58035b;

    private c(z zVar) {
        this.f58034a = b.i(zVar.y(0));
        this.f58035b = d.j(f0.B(zVar.y(1)), false);
    }

    public static c h(Object obj) {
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
        g gVar = new g(2);
        gVar.a(this.f58034a);
        d dVar = this.f58035b;
        if (dVar != null) {
            gVar.a(new s1(false, 0, dVar));
        }
        return new p1(gVar);
    }

    public b i() {
        return this.f58034a;
    }

    public d j() {
        return this.f58035b;
    }
}
