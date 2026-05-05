package dh0;

/* JADX INFO: loaded from: classes6.dex */
public class h extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f24305c;

    public h(f fVar, byte[] bArr) {
        super(false, fVar);
        this.f24305c = ti0.a.f(bArr);
    }

    public byte[] c() {
        return ti0.a.f(this.f24305c);
    }

    public byte[] getEncoded() {
        return c();
    }
}
