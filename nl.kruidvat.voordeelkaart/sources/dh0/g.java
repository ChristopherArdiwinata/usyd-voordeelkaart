package dh0;

/* JADX INFO: loaded from: classes6.dex */
public class g extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f24304c;

    public g(f fVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, fVar);
        byte[] bArr6 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length + bArr5.length];
        this.f24304c = bArr6;
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr6, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr6, length2, bArr3.length);
        int length3 = length2 + bArr3.length;
        System.arraycopy(bArr4, 0, bArr6, length3, bArr4.length);
        System.arraycopy(bArr5, 0, bArr6, length3 + bArr4.length, bArr5.length);
    }

    public byte[] c() {
        return ti0.a.m(this.f24304c, (b().c() * 2) + 40, this.f24304c.length - 32);
    }

    public byte[] d() {
        return ti0.a.m(this.f24304c, 32, 40);
    }

    public byte[] e() {
        return ti0.a.m(this.f24304c, 0, 32);
    }

    public byte[] f() {
        return ti0.a.m(this.f24304c, 40, (b().c() * 2) + 40);
    }

    public byte[] g() {
        byte[] bArr = this.f24304c;
        return ti0.a.m(bArr, bArr.length - 32, bArr.length);
    }

    public byte[] getEncoded() {
        return ti0.a.f(this.f24304c);
    }

    public byte[] h() {
        d dVarA = b().a();
        byte[] bArr = new byte[dVarA.d()];
        dVarA.c(this.f24304c);
        return bArr;
    }
}
