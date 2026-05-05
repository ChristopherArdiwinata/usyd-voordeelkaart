package of0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class b extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f58031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f58032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f58033c;

    private b(z zVar) {
        if (zVar.size() == 2) {
            this.f58031a = ti0.a.f(u.v(zVar.y(0)).x());
            this.f58033c = ti0.a.f(u.v(zVar.y(1)).x());
            this.f58032b = null;
        } else if (zVar.size() == 3) {
            this.f58031a = ti0.a.f(u.v(zVar.y(0)).x());
            this.f58032b = ti0.a.f(u.w(f0.B(zVar.y(1)), false).x());
            this.f58033c = ti0.a.f(u.v(zVar.y(2)).x());
        } else {
            throw new IllegalArgumentException("unknown sequence length: " + zVar.size());
        }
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
        g gVar = new g(3);
        gVar.a(new l1(this.f58031a));
        if (this.f58032b != null) {
            gVar.a(new s1(false, 0, new l1(this.f58031a)));
        }
        gVar.a(new l1(this.f58033c));
        return new p1(gVar);
    }

    public byte[] h() {
        return ti0.a.f(this.f58031a);
    }

    public byte[] j() {
        return ti0.a.f(this.f58033c);
    }
}
