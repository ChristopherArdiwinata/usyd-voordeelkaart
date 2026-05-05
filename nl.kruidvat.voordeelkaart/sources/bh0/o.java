package bh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class o extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f10505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f10506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f10507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f10508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f10509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f10510h;

    public o(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f10503a = 0;
        this.f10504b = i11;
        this.f10505c = ti0.a.f(bArr);
        this.f10506d = ti0.a.f(bArr2);
        this.f10507e = ti0.a.f(bArr3);
        this.f10508f = ti0.a.f(bArr4);
        this.f10510h = ti0.a.f(bArr5);
        this.f10509g = -1;
    }

    public static o j(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(this.f10509g >= 0 ? new org.bouncycastle.asn1.o(1L) : new org.bouncycastle.asn1.o(0L));
        org.bouncycastle.asn1.g gVar2 = new org.bouncycastle.asn1.g();
        gVar2.a(new org.bouncycastle.asn1.o(this.f10504b));
        gVar2.a(new l1(this.f10505c));
        gVar2.a(new l1(this.f10506d));
        gVar2.a(new l1(this.f10507e));
        gVar2.a(new l1(this.f10508f));
        if (this.f10509g >= 0) {
            gVar2.a(new s1(false, 0, new org.bouncycastle.asn1.o(this.f10509g)));
        }
        gVar.a(new p1(gVar2));
        gVar.a(new s1(true, 0, new l1(this.f10510h)));
        return new p1(gVar);
    }

    public byte[] h() {
        return ti0.a.f(this.f10510h);
    }

    public int i() {
        return this.f10504b;
    }

    public int l() {
        return this.f10509g;
    }

    public byte[] m() {
        return ti0.a.f(this.f10507e);
    }

    public byte[] n() {
        return ti0.a.f(this.f10508f);
    }

    public byte[] o() {
        return ti0.a.f(this.f10506d);
    }

    public byte[] p() {
        return ti0.a.f(this.f10505c);
    }

    public int q() {
        return this.f10503a;
    }

    public o(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i12) {
        this.f10503a = 1;
        this.f10504b = i11;
        this.f10505c = ti0.a.f(bArr);
        this.f10506d = ti0.a.f(bArr2);
        this.f10507e = ti0.a.f(bArr3);
        this.f10508f = ti0.a.f(bArr4);
        this.f10510h = ti0.a.f(bArr5);
        this.f10509g = i12;
    }

    private o(z zVar) {
        int iC;
        org.bouncycastle.asn1.o oVarV = org.bouncycastle.asn1.o.v(zVar.y(0));
        if (!oVarV.y(0) && !oVarV.y(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f10503a = oVarV.C();
        if (zVar.size() != 2 && zVar.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        z zVarW = z.w(zVar.y(1));
        this.f10504b = org.bouncycastle.asn1.o.v(zVarW.y(0)).C();
        this.f10505c = ti0.a.f(u.v(zVarW.y(1)).x());
        this.f10506d = ti0.a.f(u.v(zVarW.y(2)).x());
        this.f10507e = ti0.a.f(u.v(zVarW.y(3)).x());
        this.f10508f = ti0.a.f(u.v(zVarW.y(4)).x());
        if (zVarW.size() == 6) {
            f0 f0VarB = f0.B(zVarW.y(5));
            if (f0VarB.D() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            iC = org.bouncycastle.asn1.o.w(f0VarB, false).C();
        } else {
            if (zVarW.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            iC = -1;
        }
        this.f10509g = iC;
        if (zVar.size() == 3) {
            this.f10510h = ti0.a.f(u.w(f0.B(zVar.y(2)), true).x());
        } else {
            this.f10510h = null;
        }
    }
}
