package ti0;

import eg0.l;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static char[] f73836b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f73837a;

    public d(byte[] bArr) {
        this(bArr, 160);
    }

    public static byte[] a(byte[] bArr, int i11) {
        if (i11 % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        l lVar = new l(256);
        lVar.update(bArr, 0, bArr.length);
        int i12 = i11 / 8;
        byte[] bArr2 = new byte[i12];
        lVar.e(bArr2, 0, i12);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return a.c(((d) obj).f73837a, this.f73837a);
        }
        return false;
    }

    public int hashCode() {
        return a.r(this.f73837a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 != this.f73837a.length; i11++) {
            if (i11 > 0) {
                stringBuffer.append(":");
            }
            stringBuffer.append(f73836b[(this.f73837a[i11] >>> 4) & 15]);
            stringBuffer.append(f73836b[this.f73837a[i11] & 15]);
        }
        return stringBuffer.toString();
    }

    public d(byte[] bArr, int i11) {
        this.f73837a = a(bArr, i11);
    }
}
