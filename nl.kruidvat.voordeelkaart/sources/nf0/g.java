package nf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class g extends org.bouncycastle.asn1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.o f52655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f52656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private wf0.a f52657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f52658d;

    public g(z zVar) {
        this.f52655a = (org.bouncycastle.asn1.o) zVar.y(0);
        this.f52656b = f.h(zVar.y(1));
        this.f52657c = wf0.a.i(zVar.y(2));
        this.f52658d = (u) zVar.y(3);
    }

    public static g i(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(z.w(obj));
        }
        return null;
    }

    public static g j(f0 f0Var, boolean z11) {
        return i(z.x(f0Var, z11));
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(4);
        gVar.a(this.f52655a);
        gVar.a(this.f52656b);
        gVar.a(this.f52657c);
        gVar.a(this.f52658d);
        return new p1(gVar);
    }

    public u h() {
        return this.f52658d;
    }

    public f l() {
        return this.f52656b;
    }

    public wf0.a m() {
        return this.f52657c;
    }
}
