package xh0;

/* JADX INFO: loaded from: classes6.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cg0.j f87484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87485b;

    protected h(org.bouncycastle.asn1.t tVar, int i11) {
        if (tVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f87484a = f.a(tVar);
        this.f87485b = i11;
    }

    private byte[] d(int i11, byte[] bArr, byte[] bArr2) {
        byte[] bArrQ = a0.q(i11, this.f87485b);
        this.f87484a.update(bArrQ, 0, bArrQ.length);
        this.f87484a.update(bArr, 0, bArr.length);
        this.f87484a.update(bArr2, 0, bArr2.length);
        int i12 = this.f87485b;
        byte[] bArr3 = new byte[i12];
        cg0.j jVar = this.f87484a;
        if (jVar instanceof cg0.p) {
            ((cg0.p) jVar).e(bArr3, 0, i12);
            return bArr3;
        }
        jVar.a(bArr3, 0);
        return bArr3;
    }

    protected byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i11 = this.f87485b;
        if (length != i11) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i11) {
            return d(0, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    protected byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i11 = this.f87485b;
        if (length != i11) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i11 * 2) {
            return d(1, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    protected byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f87485b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return d(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }
}
