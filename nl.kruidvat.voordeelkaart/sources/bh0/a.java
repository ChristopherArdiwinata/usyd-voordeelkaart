package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f10420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f10421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f10422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f10423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f10424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f10425g;

    public a(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, b bVar) {
        this.f10419a = i11;
        if (i11 != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f10420b = ti0.a.f(bArr);
        this.f10421c = ti0.a.f(bArr2);
        this.f10422d = ti0.a.f(bArr3);
        this.f10423e = ti0.a.f(bArr4);
        this.f10424f = ti0.a.f(bArr5);
        this.f10425g = bVar;
    }

    public static a m(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(new org.bouncycastle.asn1.o(this.f10419a));
        gVar.a(new l1(this.f10420b));
        gVar.a(new l1(this.f10421c));
        gVar.a(new l1(this.f10422d));
        gVar.a(new l1(this.f10423e));
        gVar.a(new l1(this.f10424f));
        b bVar = this.f10425g;
        if (bVar != null) {
            gVar.a(new b(bVar.i()));
        }
        return new p1(gVar);
    }

    public byte[] h() {
        return ti0.a.f(this.f10423e);
    }

    public byte[] i() {
        return ti0.a.f(this.f10421c);
    }

    public byte[] j() {
        return ti0.a.f(this.f10420b);
    }

    public byte[] l() {
        return ti0.a.f(this.f10422d);
    }

    public byte[] n() {
        return ti0.a.f(this.f10424f);
    }

    private a(z zVar) {
        int iC = org.bouncycastle.asn1.o.v(zVar.y(0)).C();
        this.f10419a = iC;
        if (iC != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f10420b = ti0.a.f(u.v(zVar.y(1)).x());
        this.f10421c = ti0.a.f(u.v(zVar.y(2)).x());
        this.f10422d = ti0.a.f(u.v(zVar.y(3)).x());
        this.f10423e = ti0.a.f(u.v(zVar.y(4)).x());
        this.f10424f = ti0.a.f(u.v(zVar.y(5)).x());
        if (zVar.size() == 7) {
            this.f10425g = b.h(zVar.y(6));
        }
    }
}
