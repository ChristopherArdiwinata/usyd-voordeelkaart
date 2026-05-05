package ri0;

/* JADX INFO: loaded from: classes6.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f65923a;

    public h(byte[] bArr) {
        if (bArr.length <= 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        int iE = f.e(bArr, 0);
        int iA = e.a(iE - 1);
        if (bArr.length != (iE * iA) + 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        this.f65923a = new int[iE];
        for (int i11 = 0; i11 < iE; i11++) {
            this.f65923a[i11] = f.f(bArr, (i11 * iA) + 4, iA);
        }
        if (!b(this.f65923a)) {
            throw new IllegalArgumentException("invalid encoding");
        }
    }

    private boolean b(int[] iArr) {
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i11 : iArr) {
            if (i11 < 0 || i11 >= length || zArr[i11]) {
                return false;
            }
            zArr[i11] = true;
        }
        return true;
    }

    public byte[] a() {
        int length = this.f65923a.length;
        int iA = e.a(length - 1);
        byte[] bArr = new byte[(length * iA) + 4];
        f.a(length, bArr, 0);
        for (int i11 = 0; i11 < length; i11++) {
            f.b(this.f65923a[i11], bArr, (i11 * iA) + 4, iA);
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return d.b(this.f65923a, ((h) obj).f65923a);
        }
        return false;
    }

    public int hashCode() {
        return ti0.a.u(this.f65923a);
    }

    public String toString() {
        String str = "[" + this.f65923a[0];
        for (int i11 = 1; i11 < this.f65923a.length; i11++) {
            str = str + ", " + this.f65923a[i11];
        }
        return str + "]";
    }
}
