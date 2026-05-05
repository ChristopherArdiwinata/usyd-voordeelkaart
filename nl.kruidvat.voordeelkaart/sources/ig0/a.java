package ig0;

import cg0.c;
import cg0.h;
import cg0.j;
import cg0.p;
import hg0.g;
import hg0.i;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f38406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f38407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f38408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private cg0.a f38409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SecureRandom f38410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f38413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f38416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f38417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f38418m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f38419n;

    public a(cg0.a aVar, j jVar, j jVar2, int i11, byte b11) {
        this(aVar, jVar, jVar, jVar2, i11, b11);
    }

    private void a(int i11, byte[] bArr) {
        bArr[0] = (byte) (i11 >>> 24);
        bArr[1] = (byte) (i11 >>> 16);
        bArr[2] = (byte) (i11 >>> 8);
        bArr[3] = (byte) i11;
    }

    private void b(byte[] bArr) {
        for (int i11 = 0; i11 != bArr.length; i11++) {
            bArr[i11] = 0;
        }
    }

    private byte[] e(byte[] bArr, int i11, int i12, int i13) {
        j jVar = this.f38408c;
        if (!(jVar instanceof p)) {
            return f(bArr, i11, i12, i13);
        }
        byte[] bArr2 = new byte[i13];
        jVar.update(bArr, i11, i12);
        ((p) this.f38408c).e(bArr2, 0, i13);
        return bArr2;
    }

    private byte[] f(byte[] bArr, int i11, int i12, int i13) {
        int i14;
        byte[] bArr2 = new byte[i13];
        byte[] bArr3 = new byte[this.f38412g];
        byte[] bArr4 = new byte[4];
        this.f38408c.reset();
        int i15 = 0;
        while (true) {
            i14 = this.f38412g;
            if (i15 >= i13 / i14) {
                break;
            }
            a(i15, bArr4);
            this.f38408c.update(bArr, i11, i12);
            this.f38408c.update(bArr4, 0, 4);
            this.f38408c.a(bArr3, 0);
            int i16 = this.f38412g;
            System.arraycopy(bArr3, 0, bArr2, i15 * i16, i16);
            i15++;
        }
        if (i14 * i15 < i13) {
            a(i15, bArr4);
            this.f38408c.update(bArr, i11, i12);
            this.f38408c.update(bArr4, 0, 4);
            this.f38408c.a(bArr3, 0);
            int i17 = this.f38412g;
            System.arraycopy(bArr3, 0, bArr2, i15 * i17, i13 - (i15 * i17));
        }
        return bArr2;
    }

    public byte[] c() throws DataLengthException, CryptoException {
        int iD = this.f38406a.d();
        int i11 = this.f38411f;
        if (iD != i11) {
            throw new IllegalStateException();
        }
        j jVar = this.f38406a;
        byte[] bArr = this.f38417l;
        jVar.a(bArr, (bArr.length - i11) - this.f38414i);
        if (this.f38414i != 0) {
            if (!this.f38413h) {
                this.f38410e.nextBytes(this.f38416k);
            }
            byte[] bArr2 = this.f38416k;
            byte[] bArr3 = this.f38417l;
            int length = bArr3.length;
            int i12 = this.f38414i;
            System.arraycopy(bArr2, 0, bArr3, length - i12, i12);
        }
        int i13 = this.f38411f;
        byte[] bArr4 = new byte[i13];
        j jVar2 = this.f38407b;
        byte[] bArr5 = this.f38417l;
        jVar2.update(bArr5, 0, bArr5.length);
        this.f38407b.a(bArr4, 0);
        byte[] bArr6 = this.f38418m;
        int length2 = bArr6.length;
        int i14 = this.f38414i;
        int i15 = this.f38411f;
        bArr6[(((length2 - i14) - 1) - i15) - 1] = 1;
        System.arraycopy(this.f38416k, 0, bArr6, ((bArr6.length - i14) - i15) - 1, i14);
        byte[] bArrE = e(bArr4, 0, i13, (this.f38418m.length - this.f38411f) - 1);
        for (int i16 = 0; i16 != bArrE.length; i16++) {
            byte[] bArr7 = this.f38418m;
            bArr7[i16] = (byte) (bArr7[i16] ^ bArrE[i16]);
        }
        byte[] bArr8 = this.f38418m;
        int length3 = bArr8.length;
        int i17 = this.f38411f;
        System.arraycopy(bArr4, 0, bArr8, (length3 - i17) - 1, i17);
        byte[] bArr9 = this.f38418m;
        bArr9[0] = (byte) ((255 >>> ((bArr9.length * 8) - this.f38415j)) & bArr9[0]);
        bArr9[bArr9.length - 1] = this.f38419n;
        byte[] bArrA = this.f38409d.a(bArr9, 0, bArr9.length);
        b(this.f38418m);
        return bArrA;
    }

    public void d(boolean z11, c cVar) {
        c cVarA;
        i iVarA;
        if (cVar instanceof g) {
            g gVar = (g) cVar;
            cVarA = gVar.a();
            this.f38410e = gVar.b();
        } else {
            if (z11) {
                this.f38410e = h.d();
            }
            cVarA = cVar;
        }
        if (cVarA instanceof hg0.h) {
            iVarA = ((hg0.h) cVarA).a();
            this.f38409d.b(z11, cVar);
        } else {
            iVarA = (i) cVarA;
            this.f38409d.b(z11, cVarA);
        }
        int iBitLength = iVarA.d().bitLength();
        int i11 = iBitLength - 1;
        this.f38415j = i11;
        if (i11 < (this.f38411f * 8) + (this.f38414i * 8) + 9) {
            throw new IllegalArgumentException("key too small for specified hash and salt lengths");
        }
        this.f38418m = new byte[(iBitLength + 6) / 8];
        g();
    }

    public void g() {
        this.f38406a.reset();
    }

    public void h(byte b11) {
        this.f38406a.b(b11);
    }

    public void i(byte[] bArr, int i11, int i12) {
        this.f38406a.update(bArr, i11, i12);
    }

    public boolean j(byte[] bArr) {
        byte[] bArr2;
        int length;
        byte b11;
        int iD = this.f38406a.d();
        int i11 = this.f38411f;
        if (iD != i11) {
            throw new IllegalStateException();
        }
        j jVar = this.f38406a;
        byte[] bArr3 = this.f38417l;
        jVar.a(bArr3, (bArr3.length - i11) - this.f38414i);
        try {
            byte[] bArrA = this.f38409d.a(bArr, 0, bArr.length);
            byte[] bArr4 = this.f38418m;
            ti0.a.p(bArr4, 0, bArr4.length - bArrA.length, (byte) 0);
            byte[] bArr5 = this.f38418m;
            System.arraycopy(bArrA, 0, bArr5, bArr5.length - bArrA.length, bArrA.length);
            bArr2 = this.f38418m;
            length = 255 >>> ((bArr2.length * 8) - this.f38415j);
            b11 = bArr2[0];
        } catch (Exception unused) {
        }
        if ((b11 & 255) != (b11 & length) || bArr2[bArr2.length - 1] != this.f38419n) {
            b(bArr2);
            return false;
        }
        int length2 = bArr2.length;
        int i12 = this.f38411f;
        byte[] bArrE = e(bArr2, (length2 - i12) - 1, i12, (bArr2.length - i12) - 1);
        for (int i13 = 0; i13 != bArrE.length; i13++) {
            byte[] bArr6 = this.f38418m;
            bArr6[i13] = (byte) (bArr6[i13] ^ bArrE[i13]);
        }
        byte[] bArr7 = this.f38418m;
        bArr7[0] = (byte) (length & bArr7[0]);
        int i14 = 0;
        while (true) {
            byte[] bArr8 = this.f38418m;
            int length3 = bArr8.length;
            int i15 = this.f38411f;
            int i16 = this.f38414i;
            if (i14 != ((length3 - i15) - i16) - 2) {
                if (bArr8[i14] != 0) {
                    b(bArr8);
                    return false;
                }
                i14++;
            } else {
                if (bArr8[((bArr8.length - i15) - i16) - 2] != 1) {
                    b(bArr8);
                    return false;
                }
                if (this.f38413h) {
                    byte[] bArr9 = this.f38416k;
                    byte[] bArr10 = this.f38417l;
                    System.arraycopy(bArr9, 0, bArr10, bArr10.length - i16, i16);
                } else {
                    int length4 = ((bArr8.length - i16) - i15) - 1;
                    byte[] bArr11 = this.f38417l;
                    System.arraycopy(bArr8, length4, bArr11, bArr11.length - i16, i16);
                }
                j jVar2 = this.f38407b;
                byte[] bArr12 = this.f38417l;
                jVar2.update(bArr12, 0, bArr12.length);
                j jVar3 = this.f38407b;
                byte[] bArr13 = this.f38417l;
                jVar3.a(bArr13, bArr13.length - this.f38411f);
                int length5 = this.f38418m.length;
                int i17 = this.f38411f;
                int i18 = (length5 - i17) - 1;
                int length6 = this.f38417l.length - i17;
                while (true) {
                    byte[] bArr14 = this.f38417l;
                    if (length6 == bArr14.length) {
                        b(bArr14);
                        b(this.f38418m);
                        return true;
                    }
                    if ((this.f38418m[i18] ^ bArr14[length6]) != 0) {
                        b(bArr14);
                        b(this.f38418m);
                        return false;
                    }
                    i18++;
                    length6++;
                }
            }
        }
    }

    private a(cg0.a aVar, j jVar, j jVar2, j jVar3, int i11, byte b11) {
        this.f38409d = aVar;
        this.f38406a = jVar;
        this.f38407b = jVar2;
        this.f38408c = jVar3;
        this.f38411f = jVar2.d();
        this.f38412g = jVar3.d();
        this.f38413h = false;
        this.f38414i = i11;
        this.f38416k = new byte[i11];
        this.f38417l = new byte[i11 + 8 + this.f38411f];
        this.f38419n = b11;
    }
}
