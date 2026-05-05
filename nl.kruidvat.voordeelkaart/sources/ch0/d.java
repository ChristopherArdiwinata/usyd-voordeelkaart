package ch0;

/* JADX INFO: loaded from: classes6.dex */
public class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f13044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f13045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f13046e;

    public d(c cVar, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(true, cVar);
        this.f13044c = ti0.a.f(bArr);
        this.f13045d = ti0.a.f(bArr2);
        this.f13046e = ti0.a.f(bArr3);
    }

    public byte[] getEncoded() {
        return ti0.a.i(this.f13044c, this.f13045d, this.f13046e);
    }
}
