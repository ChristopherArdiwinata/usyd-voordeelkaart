package my;

/* JADX INFO: compiled from: BarcodeRow.java */
/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f50119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f50120b = 0;

    b(int i11) {
        this.f50119a = new byte[i11];
    }

    private void c(int i11, boolean z11) {
        this.f50119a[i11] = z11 ? (byte) 1 : (byte) 0;
    }

    void a(boolean z11, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = this.f50120b;
            this.f50120b = i13 + 1;
            c(i13, z11);
        }
    }

    byte[] b(int i11) {
        int length = this.f50119a.length * i11;
        byte[] bArr = new byte[length];
        for (int i12 = 0; i12 < length; i12++) {
            bArr[i12] = this.f50119a[i12 / i11];
        }
        return bArr;
    }
}
