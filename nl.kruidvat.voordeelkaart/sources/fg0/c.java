package fg0;

import cg0.h;
import hg0.g;
import hg0.i;
import hg0.j;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public class c implements cg0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f30436d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f30437a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f30438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SecureRandom f30439c;

    private BigInteger d(BigInteger bigInteger) {
        j jVar;
        BigInteger bigIntegerJ;
        i iVar = this.f30438b;
        if (!(iVar instanceof j) || (bigIntegerJ = (jVar = (j) iVar).j()) == null) {
            return this.f30437a.g(bigInteger);
        }
        BigInteger bigIntegerD = jVar.d();
        BigInteger bigInteger2 = f30436d;
        BigInteger bigIntegerC = ti0.b.c(bigInteger2, bigIntegerD.subtract(bigInteger2), this.f30439c);
        return ti0.b.d(bigIntegerD, bigIntegerC).multiply(this.f30437a.g(bigIntegerC.modPow(bigIntegerJ, bigIntegerD).multiply(bigInteger).mod(bigIntegerD))).mod(bigIntegerD);
    }

    @Override // cg0.a
    public byte[] a(byte[] bArr, int i11, int i12) {
        if (this.f30438b == null) {
            throw new IllegalStateException("RSA engine not initialised");
        }
        return this.f30437a.b(d(this.f30437a.a(bArr, i11, i12)));
    }

    @Override // cg0.a
    public void b(boolean z11, cg0.c cVar) {
        SecureRandom secureRandomB;
        if (cVar instanceof g) {
            g gVar = (g) cVar;
            secureRandomB = gVar.b();
            cVar = gVar.a();
        } else {
            secureRandomB = null;
        }
        this.f30437a.f(z11, cVar);
        i iVar = (i) cVar;
        this.f30438b = iVar;
        this.f30439c = c(iVar instanceof j, secureRandomB);
    }

    protected SecureRandom c(boolean z11, SecureRandom secureRandom) {
        if (z11) {
            return h.e(secureRandom);
        }
        return null;
    }
}
