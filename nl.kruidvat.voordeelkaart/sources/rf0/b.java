package rf0;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.c1;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class b extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o f65810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private wf0.a f65811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f65812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a0 f65813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private org.bouncycastle.asn1.b f65814e;

    private b(z zVar) {
        Enumeration enumerationA = zVar.A();
        o oVarV = o.v(enumerationA.nextElement());
        this.f65810a = oVarV;
        int iN = n(oVarV);
        this.f65811b = wf0.a.i(enumerationA.nextElement());
        this.f65812c = u.v(enumerationA.nextElement());
        int i11 = -1;
        while (enumerationA.hasMoreElements()) {
            f0 f0Var = (f0) enumerationA.nextElement();
            int iD = f0Var.D();
            if (iD <= i11) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (iD == 0) {
                this.f65813d = a0.w(f0Var, false);
            } else {
                if (iD != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                }
                if (iN < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                this.f65814e = org.bouncycastle.asn1.b.x(f0Var, false);
            }
            i11 = iD;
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

    private static int n(o oVar) {
        int iC = oVar.C();
        if (iC < 0 || iC > 1) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        return iC;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        g gVar = new g(5);
        gVar.a(this.f65810a);
        gVar.a(this.f65811b);
        gVar.a(this.f65812c);
        a0 a0Var = this.f65813d;
        if (a0Var != null) {
            gVar.a(new s1(false, 0, a0Var));
        }
        org.bouncycastle.asn1.b bVar = this.f65814e;
        if (bVar != null) {
            gVar.a(new s1(false, 1, bVar));
        }
        return new p1(gVar);
    }

    public a0 h() {
        return this.f65813d;
    }

    public u j() {
        return new l1(this.f65812c.x());
    }

    public wf0.a l() {
        return this.f65811b;
    }

    public org.bouncycastle.asn1.b m() {
        return this.f65814e;
    }

    public f o() throws IOException {
        return ASN1Primitive.p(this.f65812c.x());
    }

    public b(wf0.a aVar, f fVar) throws IOException {
        this(aVar, fVar, (a0) null, (byte[]) null);
    }

    public b(wf0.a aVar, f fVar, a0 a0Var) throws IOException {
        this(aVar, fVar, a0Var, (byte[]) null);
    }

    public b(wf0.a aVar, f fVar, a0 a0Var, byte[] bArr) throws IOException {
        this(aVar, fVar.d().g("DER"), a0Var, bArr);
    }

    public b(wf0.a aVar, byte[] bArr, a0 a0Var) throws IOException {
        this(aVar, bArr, a0Var, (byte[]) null);
    }

    public b(wf0.a aVar, byte[] bArr, a0 a0Var, byte[] bArr2) {
        this.f65810a = new o(bArr2 != null ? ti0.b.f73828b : ti0.b.f73827a);
        this.f65811b = aVar;
        this.f65812c = new l1(bArr);
        this.f65813d = a0Var;
        this.f65814e = bArr2 == null ? null : new c1(bArr2);
    }
}
