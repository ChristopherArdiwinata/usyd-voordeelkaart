package kh0;

/* JADX INFO: loaded from: classes6.dex */
public class e extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final byte[] f44721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[] f44722d;

    public e(c cVar, byte[] bArr) {
        super(false, cVar);
        this.f44721c = ti0.a.m(bArr, 0, 32);
        byte[] bArrM = ti0.a.m(bArr, 32, bArr.length);
        this.f44722d = bArrM;
        if (bArrM.length == 0) {
            throw new IllegalArgumentException("encoding too short");
        }
    }

    static byte[] c(byte[] bArr, byte[] bArr2) {
        return ti0.a.h(bArr, bArr2);
    }

    public byte[] d() {
        return ti0.a.f(this.f44722d);
    }

    public byte[] getEncoded() {
        return c(this.f44721c, this.f44722d);
    }

    public e(c cVar, byte[] bArr, byte[] bArr2) {
        super(false, cVar);
        if (bArr == null) {
            throw new NullPointerException("rho cannot be null");
        }
        if (bArr2 == null) {
            throw new NullPointerException("t1 cannot be null");
        }
        this.f44721c = ti0.a.f(bArr);
        this.f44722d = ti0.a.f(bArr2);
    }
}
