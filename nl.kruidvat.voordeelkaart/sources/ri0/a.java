package ri0;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes6.dex */
public class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[][] f65910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f65911d;

    public a(int i11, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length != ((i11 + 31) >> 5)) {
            throw new ArithmeticException("Int array does not match given number of columns.");
        }
        this.f65922b = i11;
        this.f65921a = iArr.length;
        this.f65911d = iArr2.length;
        int i12 = i11 & 31;
        int i13 = i12 == 0 ? -1 : (1 << i12) - 1;
        for (int i14 = 0; i14 < this.f65921a; i14++) {
            int[] iArr3 = iArr[i14];
            int i15 = this.f65911d - 1;
            iArr3[i15] = iArr3[i15] & i13;
        }
        this.f65910c = iArr;
    }

    public byte[] c() {
        int i11 = (this.f65922b + 7) >>> 3;
        int i12 = this.f65921a;
        int i13 = 8;
        byte[] bArr = new byte[(i11 * i12) + 8];
        f.a(i12, bArr, 0);
        f.a(this.f65922b, bArr, 4);
        int i14 = this.f65922b;
        int i15 = i14 >>> 5;
        int i16 = i14 & 31;
        for (int i17 = 0; i17 < this.f65921a; i17++) {
            int i18 = 0;
            while (i18 < i15) {
                f.a(this.f65910c[i17][i18], bArr, i13);
                i18++;
                i13 += 4;
            }
            int i19 = 0;
            while (i19 < i16) {
                bArr[i13] = (byte) ((this.f65910c[i17][i15] >>> i19) & 255);
                i19 += 8;
                i13++;
            }
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f65921a != aVar.f65921a || this.f65922b != aVar.f65922b || this.f65911d != aVar.f65911d) {
            return false;
        }
        for (int i11 = 0; i11 < this.f65921a; i11++) {
            if (!d.b(this.f65910c[i11], aVar.f65910c[i11])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iU = (((this.f65921a * 31) + this.f65922b) * 31) + this.f65911d;
        for (int i11 = 0; i11 < this.f65921a; i11++) {
            iU = (iU * 31) + ti0.a.u(this.f65910c[i11]);
        }
        return iU;
    }

    public String toString() {
        int i11 = this.f65922b & 31;
        int i12 = this.f65911d;
        if (i11 != 0) {
            i12--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i13 = 0; i13 < this.f65921a; i13++) {
            stringBuffer.append(i13 + ": ");
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = this.f65910c[i13][i14];
                for (int i16 = 0; i16 < 32; i16++) {
                    if (((i15 >>> i16) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i17 = this.f65910c[i13][this.f65911d - 1];
            for (int i18 = 0; i18 < i11; i18++) {
                if (((i17 >>> i18) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public a(a aVar) {
        this.f65922b = aVar.a();
        this.f65921a = aVar.b();
        this.f65911d = aVar.f65911d;
        this.f65910c = new int[aVar.f65910c.length][];
        int i11 = 0;
        while (true) {
            int[][] iArr = this.f65910c;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = d.a(aVar.f65910c[i11]);
            i11++;
        }
    }

    public a(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.f65921a = f.e(bArr, 0);
        int iE = f.e(bArr, 4);
        this.f65922b = iE;
        int i11 = this.f65921a;
        int i12 = ((iE + 7) >>> 3) * i11;
        if (i11 > 0) {
            int i13 = 8;
            if (i12 == bArr.length - 8) {
                int i14 = (iE + 31) >>> 5;
                this.f65911d = i14;
                this.f65910c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11, i14);
                int i15 = this.f65922b;
                int i16 = i15 >> 5;
                int i17 = i15 & 31;
                for (int i18 = 0; i18 < this.f65921a; i18++) {
                    int i19 = 0;
                    while (i19 < i16) {
                        this.f65910c[i18][i19] = f.e(bArr, i13);
                        i19++;
                        i13 += 4;
                    }
                    int i21 = 0;
                    while (i21 < i17) {
                        int[] iArr = this.f65910c[i18];
                        iArr[i16] = ((bArr[i13] & 255) << i21) ^ iArr[i16];
                        i21 += 8;
                        i13++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }
}
