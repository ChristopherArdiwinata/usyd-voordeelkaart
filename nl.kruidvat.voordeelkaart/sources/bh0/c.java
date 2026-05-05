package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class c extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f10428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f10429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f10430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f10431e;

    public c(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, d dVar) {
        this.f10427a = i11;
        this.f10428b = bArr;
        this.f10429c = bArr2;
        this.f10430d = bArr3;
        this.f10431e = dVar;
    }

    public static c j(Object obj) {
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
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new org.bouncycastle.asn1.o(this.f10427a));
        gVar.a(new l1(this.f10428b));
        gVar.a(new l1(this.f10429c));
        gVar.a(new l1(this.f10430d));
        d dVar = this.f10431e;
        if (dVar != null) {
            gVar.a(new d(dVar.h()));
        }
        return new p1(gVar);
    }

    public byte[] h() {
        return ti0.a.f(this.f10430d);
    }

    public byte[] i() {
        return ti0.a.f(this.f10429c);
    }

    public d l() {
        return this.f10431e;
    }

    public byte[] m() {
        return ti0.a.f(this.f10428b);
    }

    private c(z zVar) {
        int iC = org.bouncycastle.asn1.o.v(zVar.y(0)).C();
        this.f10427a = iC;
        if (iC != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f10428b = ti0.a.f(u.v(zVar.y(1)).x());
        this.f10429c = ti0.a.f(u.v(zVar.y(2)).x());
        this.f10430d = ti0.a.f(u.v(zVar.y(3)).x());
        if (zVar.size() == 5) {
            this.f10431e = d.i(zVar.y(4));
        }
    }
}
