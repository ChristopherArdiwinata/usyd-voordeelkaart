package fg0;

import cg0.h;
import hg0.g;
import hg0.i;
import hg0.j;
import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;

/* JADX INFO: loaded from: classes6.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f30440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30441b;

    d() {
    }

    private cg0.e e(boolean z11, boolean z12) {
        boolean z13 = false;
        boolean z14 = z11 && z12;
        boolean z15 = !z11 && z12;
        if (!z11 && !z12) {
            z13 = true;
        }
        return z14 ? cg0.e.SIGNING : z15 ? cg0.e.ENCRYPTION : z13 ? cg0.e.VERIFYING : cg0.e.DECRYPTION;
    }

    public BigInteger a(byte[] bArr, int i11, int i12) {
        if (i12 > c() + 1) {
            throw new DataLengthException("input too large for RSA cipher.");
        }
        if (i12 == c() + 1 && !this.f30441b) {
            throw new DataLengthException("input too large for RSA cipher.");
        }
        if (i11 != 0 || i12 != bArr.length) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            bArr = bArr2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(this.f30440a.d()) < 0) {
            return bigInteger;
        }
        throw new DataLengthException("input too large for RSA cipher.");
    }

    public byte[] b(BigInteger bigInteger) {
        byte[] bArr;
        byte[] byteArray = bigInteger.toByteArray();
        if (!this.f30441b) {
            if (byteArray[0] == 0) {
                int length = byteArray.length - 1;
                bArr = new byte[length];
                System.arraycopy(byteArray, 1, bArr, 0, length);
            } else {
                int length2 = byteArray.length;
                bArr = new byte[length2];
                System.arraycopy(byteArray, 0, bArr, 0, length2);
            }
            ti0.a.o(byteArray, (byte) 0);
            return bArr;
        }
        if (byteArray[0] == 0 && byteArray.length > d()) {
            int length3 = byteArray.length - 1;
            byte[] bArr2 = new byte[length3];
            System.arraycopy(byteArray, 1, bArr2, 0, length3);
            return bArr2;
        }
        if (byteArray.length >= d()) {
            return byteArray;
        }
        int iD = d();
        byte[] bArr3 = new byte[iD];
        System.arraycopy(byteArray, 0, bArr3, iD - byteArray.length, byteArray.length);
        return bArr3;
    }

    public int c() {
        int iBitLength = (this.f30440a.d().bitLength() + 7) / 8;
        return this.f30441b ? iBitLength - 1 : iBitLength;
    }

    public int d() {
        int iBitLength = (this.f30440a.d().bitLength() + 7) / 8;
        return this.f30441b ? iBitLength : iBitLength - 1;
    }

    public void f(boolean z11, cg0.c cVar) {
        if (cVar instanceof g) {
            cVar = ((g) cVar).a();
        }
        this.f30441b = z11;
        i iVar = (i) cVar;
        this.f30440a = iVar;
        h.a(new dg0.b("RSA", dg0.a.a(iVar.d()), this.f30440a, e(this.f30440a.a(), z11)));
    }

    public BigInteger g(BigInteger bigInteger) {
        j jVar;
        BigInteger bigIntegerJ;
        i iVar = this.f30440a;
        if (!(iVar instanceof j) || (bigIntegerJ = (jVar = (j) iVar).j()) == null) {
            return bigInteger.modPow(this.f30440a.b(), this.f30440a.d());
        }
        BigInteger bigIntegerI = jVar.i();
        BigInteger bigIntegerK = jVar.k();
        BigInteger bigIntegerG = jVar.g();
        BigInteger bigIntegerH = jVar.h();
        BigInteger bigIntegerL = jVar.l();
        BigInteger bigIntegerModPow = bigInteger.remainder(bigIntegerI).modPow(bigIntegerG, bigIntegerI);
        BigInteger bigIntegerModPow2 = bigInteger.remainder(bigIntegerK).modPow(bigIntegerH, bigIntegerK);
        BigInteger bigIntegerAdd = bigIntegerModPow.subtract(bigIntegerModPow2).multiply(bigIntegerL).mod(bigIntegerI).multiply(bigIntegerK).add(bigIntegerModPow2);
        if (bigIntegerAdd.modPow(bigIntegerJ, jVar.d()).equals(bigInteger)) {
            return bigIntegerAdd;
        }
        throw new IllegalStateException("RSA engine faulty decryption/signing detected");
    }
}
