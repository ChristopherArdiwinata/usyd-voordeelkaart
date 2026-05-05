package of0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public class d extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f58036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f58037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f58038c;

    private d(z zVar) {
        if (zVar.size() == 2) {
            this.f58036a = t.A(zVar.y(0));
            this.f58038c = u.v(zVar.y(1)).x();
            this.f58037b = null;
        } else if (zVar.size() == 3) {
            this.f58036a = t.A(zVar.y(0));
            this.f58037b = f.j(f0.B(zVar.y(1)), false);
            this.f58038c = u.v(zVar.y(2)).x();
        } else {
            throw new IllegalArgumentException("unknown sequence length: " + zVar.size());
        }
    }

    public static d j(f0 f0Var, boolean z11) {
        return new d(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        g gVar = new g(3);
        gVar.a(this.f58036a);
        f fVar = this.f58037b;
        if (fVar != null) {
            gVar.a(new s1(false, 0, fVar));
        }
        gVar.a(new l1(this.f58038c));
        return new p1(gVar);
    }

    public t h() {
        return this.f58036a;
    }

    public f i() {
        return this.f58037b;
    }

    public byte[] l() {
        return ti0.a.f(this.f58038c);
    }
}
