package lh0;

/* JADX INFO: loaded from: classes6.dex */
public class g extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final byte[] f48440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[] f48441d;

    public g(e eVar, byte[] bArr) {
        super(false, eVar);
        this.f48440c = ti0.a.m(bArr, 0, bArr.length - 32);
        this.f48441d = ti0.a.m(bArr, bArr.length - 32, bArr.length);
    }

    static byte[] c(byte[] bArr, byte[] bArr2) {
        return ti0.a.h(bArr, bArr2);
    }

    public byte[] getEncoded() {
        return c(this.f48440c, this.f48441d);
    }

    public g(e eVar, byte[] bArr, byte[] bArr2) {
        super(false, eVar);
        this.f48440c = ti0.a.f(bArr);
        this.f48441d = ti0.a.f(bArr2);
    }
}
