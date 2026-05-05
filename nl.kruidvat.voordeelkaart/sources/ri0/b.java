package ri0;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f65912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f65913b;

    public b(byte[] bArr) {
        this.f65912a = 0;
        if (bArr.length != 4) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        int iD = f.d(bArr);
        this.f65913b = iD;
        if (!j.c(iD)) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        this.f65912a = j.a(this.f65913b);
    }

    private static String i(int i11) {
        if (i11 == 0) {
            return com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
        }
        String str = ((byte) (i11 & 1)) == 1 ? "1" : "";
        int i12 = i11 >>> 1;
        int i13 = 1;
        while (i12 != 0) {
            if (((byte) (i12 & 1)) == 1) {
                str = str + "+x^" + i13;
            }
            i12 >>>= 1;
            i13++;
        }
        return str;
    }

    public int a(int i11, int i12) {
        return i11 ^ i12;
    }

    public String b(int i11) {
        StringBuilder sb2;
        String str;
        String string = "";
        for (int i12 = 0; i12 < this.f65912a; i12++) {
            if ((((byte) i11) & 1) == 0) {
                sb2 = new StringBuilder();
                str = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
            } else {
                sb2 = new StringBuilder();
                str = "1";
            }
            sb2.append(str);
            sb2.append(string);
            string = sb2.toString();
            i11 >>>= 1;
        }
        return string;
    }

    public int c(int i11, int i12) {
        if (i12 == 0) {
            return 1;
        }
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return 1;
        }
        if (i12 < 0) {
            i11 = f(i11);
            i12 = -i12;
        }
        int iH = 1;
        while (i12 != 0) {
            if ((i12 & 1) == 1) {
                iH = h(iH, i11);
            }
            i11 = h(i11, i11);
            i12 >>>= 1;
        }
        return iH;
    }

    public int d() {
        return this.f65912a;
    }

    public byte[] e() {
        return f.c(this.f65913b);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            if (this.f65912a == bVar.f65912a && this.f65913b == bVar.f65913b) {
                return true;
            }
        }
        return false;
    }

    public int f(int i11) {
        return c(i11, (1 << this.f65912a) - 2);
    }

    public boolean g(int i11) {
        int i12 = this.f65912a;
        return i12 == 31 ? i11 >= 0 : i11 >= 0 && i11 < (1 << i12);
    }

    public int h(int i11, int i12) {
        return j.d(i11, i12, this.f65913b);
    }

    public int hashCode() {
        return this.f65913b;
    }

    public String toString() {
        return "Finite Field GF(2^" + this.f65912a + ") = GF(2)[X]/<" + i(this.f65913b) + "> ";
    }
}
