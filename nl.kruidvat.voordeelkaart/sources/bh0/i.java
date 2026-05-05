package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class i extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f10481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f10482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f10483d;

    public i(z zVar) {
        int iC = org.bouncycastle.asn1.o.v(zVar.y(0)).C();
        this.f10480a = iC;
        if (iC != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f10481b = ti0.a.f(u.v(zVar.y(1)).x());
        this.f10482c = ti0.a.f(u.v(zVar.y(2)).x());
        if (zVar.size() == 4) {
            this.f10483d = j.h(zVar.y(3));
        }
    }

    public static i h(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new org.bouncycastle.asn1.o(this.f10480a));
        gVar.a(new l1(this.f10481b));
        gVar.a(new l1(this.f10482c));
        j jVar = this.f10483d;
        if (jVar != null) {
            gVar.a(new j(jVar.j(), this.f10483d.i()));
        }
        return new p1(gVar);
    }

    public j i() {
        return this.f10483d;
    }

    public byte[] j() {
        return ti0.a.f(this.f10482c);
    }

    public byte[] l() {
        return ti0.a.f(this.f10481b);
    }
}
