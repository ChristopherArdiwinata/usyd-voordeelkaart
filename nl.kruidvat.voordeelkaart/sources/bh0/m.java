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
public class m extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f10496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f10497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f10498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f10499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f10500h;

    public m(long j11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f10493a = 0;
        this.f10494b = j11;
        this.f10496d = ti0.a.f(bArr);
        this.f10497e = ti0.a.f(bArr2);
        this.f10498f = ti0.a.f(bArr3);
        this.f10499g = ti0.a.f(bArr4);
        this.f10500h = ti0.a.f(bArr5);
        this.f10495c = -1L;
    }

    public static m j(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        gVar.a(this.f10495c >= 0 ? new org.bouncycastle.asn1.o(1L) : new org.bouncycastle.asn1.o(0L));
        org.bouncycastle.asn1.g gVar2 = new org.bouncycastle.asn1.g();
        gVar2.a(new org.bouncycastle.asn1.o(this.f10494b));
        gVar2.a(new l1(this.f10496d));
        gVar2.a(new l1(this.f10497e));
        gVar2.a(new l1(this.f10498f));
        gVar2.a(new l1(this.f10499g));
        if (this.f10495c >= 0) {
            gVar2.a(new s1(false, 0, new org.bouncycastle.asn1.o(this.f10495c)));
        }
        gVar.a(new p1(gVar2));
        gVar.a(new s1(true, 0, new l1(this.f10500h)));
        return new p1(gVar);
    }

    public byte[] h() {
        return ti0.a.f(this.f10500h);
    }

    public long i() {
        return this.f10494b;
    }

    public long l() {
        return this.f10495c;
    }

    public byte[] m() {
        return ti0.a.f(this.f10498f);
    }

    public byte[] n() {
        return ti0.a.f(this.f10499g);
    }

    public byte[] o() {
        return ti0.a.f(this.f10497e);
    }

    public byte[] p() {
        return ti0.a.f(this.f10496d);
    }

    public int q() {
        return this.f10493a;
    }

    public m(long j11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, long j12) {
        this.f10493a = 1;
        this.f10494b = j11;
        this.f10496d = ti0.a.f(bArr);
        this.f10497e = ti0.a.f(bArr2);
        this.f10498f = ti0.a.f(bArr3);
        this.f10499g = ti0.a.f(bArr4);
        this.f10500h = ti0.a.f(bArr5);
        this.f10495c = j12;
    }

    private m(z zVar) {
        long jG;
        org.bouncycastle.asn1.o oVarV = org.bouncycastle.asn1.o.v(zVar.y(0));
        if (!oVarV.y(0) && !oVarV.y(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f10493a = oVarV.C();
        if (zVar.size() != 2 && zVar.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        z zVarW = z.w(zVar.y(1));
        this.f10494b = org.bouncycastle.asn1.o.v(zVarW.y(0)).G();
        this.f10496d = ti0.a.f(u.v(zVarW.y(1)).x());
        this.f10497e = ti0.a.f(u.v(zVarW.y(2)).x());
        this.f10498f = ti0.a.f(u.v(zVarW.y(3)).x());
        this.f10499g = ti0.a.f(u.v(zVarW.y(4)).x());
        if (zVarW.size() == 6) {
            f0 f0VarB = f0.B(zVarW.y(5));
            if (f0VarB.D() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            jG = org.bouncycastle.asn1.o.w(f0VarB, false).G();
        } else {
            if (zVarW.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            jG = -1;
        }
        this.f10495c = jG;
        if (zVar.size() == 3) {
            this.f10500h = ti0.a.f(u.w(f0.B(zVar.y(2)), true).x());
        } else {
            this.f10500h = null;
        }
    }
}
