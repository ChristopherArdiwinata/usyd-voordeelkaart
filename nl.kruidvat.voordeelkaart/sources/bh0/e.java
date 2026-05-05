package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class e extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f10435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f10436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f10437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private wf0.a f10438f;

    public e(int i11, int i12, ri0.b bVar, ri0.i iVar, ri0.h hVar, wf0.a aVar) {
        this.f10433a = i11;
        this.f10434b = i12;
        this.f10435c = bVar.e();
        this.f10436d = iVar.h();
        this.f10437e = hVar.a();
        this.f10438f = aVar;
    }

    public static e l(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new org.bouncycastle.asn1.o(this.f10433a));
        gVar.a(new org.bouncycastle.asn1.o(this.f10434b));
        gVar.a(new l1(this.f10435c));
        gVar.a(new l1(this.f10436d));
        gVar.a(new l1(this.f10437e));
        gVar.a(this.f10438f);
        return new p1(gVar);
    }

    public wf0.a h() {
        return this.f10438f;
    }

    public ri0.b i() {
        return new ri0.b(this.f10435c);
    }

    public ri0.i j() {
        return new ri0.i(i(), this.f10436d);
    }

    public int m() {
        return this.f10434b;
    }

    public int n() {
        return this.f10433a;
    }

    public ri0.h o() {
        return new ri0.h(this.f10437e);
    }

    private e(z zVar) {
        this.f10433a = ((org.bouncycastle.asn1.o) zVar.y(0)).C();
        this.f10434b = ((org.bouncycastle.asn1.o) zVar.y(1)).C();
        this.f10435c = ((u) zVar.y(2)).x();
        this.f10436d = ((u) zVar.y(3)).x();
        this.f10437e = ((u) zVar.y(4)).x();
        this.f10438f = wf0.a.i(zVar.y(5));
    }
}
