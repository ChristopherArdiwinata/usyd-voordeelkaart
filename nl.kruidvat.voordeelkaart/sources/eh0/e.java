package eh0;

/* JADX INFO: loaded from: classes6.dex */
public class e extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final byte[] f26597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[] f26598d;

    public e(c cVar, byte[] bArr) {
        super(false, cVar);
        this.f26597c = ti0.a.m(bArr, 0, 32);
        this.f26598d = ti0.a.m(bArr, 32, bArr.length);
    }

    static byte[] c(byte[] bArr, byte[] bArr2) {
        return ti0.a.h(bArr, bArr2);
    }

    public byte[] d() {
        return ti0.a.f(this.f26598d);
    }

    public byte[] getEncoded() {
        return c(this.f26597c, this.f26598d);
    }

    public e(c cVar, byte[] bArr, byte[] bArr2) {
        super(false, cVar);
        this.f26597c = ti0.a.f(bArr);
        this.f26598d = ti0.a.f(bArr2);
    }
}
