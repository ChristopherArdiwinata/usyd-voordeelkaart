package u10;

/* JADX INFO: compiled from: CodespaceRange.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f74990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f74991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f74992c;

    public d(byte[] bArr, byte[] bArr2) {
        this.f74992c = 0;
        if (bArr.length != bArr2.length && bArr.length == 1 && bArr[0] == 0) {
            bArr = new byte[bArr2.length];
        } else if (bArr.length != bArr2.length) {
            throw new IllegalArgumentException("The start and the end values must not have different lengths.");
        }
        this.f74990a = new int[bArr.length];
        this.f74991b = new int[bArr2.length];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            this.f74990a[i11] = bArr[i11] & 255;
            this.f74991b[i11] = bArr2[i11] & 255;
        }
        this.f74992c = bArr2.length;
    }

    public int a() {
        return this.f74992c;
    }

    public boolean b(byte[] bArr, int i11) {
        if (this.f74992c != i11) {
            return false;
        }
        for (int i12 = 0; i12 < this.f74992c; i12++) {
            int i13 = bArr[i12] & 255;
            if (i13 < this.f74990a[i12] || i13 > this.f74991b[i12]) {
                return false;
            }
        }
        return true;
    }

    public d() {
        this.f74992c = 0;
    }
}
