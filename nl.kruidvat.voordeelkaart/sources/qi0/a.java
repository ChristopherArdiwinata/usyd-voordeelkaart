package qi0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends hg0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f63291c;

    public a(int i11, byte[] bArr) {
        super(true);
        if (bArr.length != c.a(i11)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f63290b = i11;
        this.f63291c = ti0.a.f(bArr);
    }

    public byte[] b() {
        return ti0.a.f(this.f63291c);
    }

    public int c() {
        return this.f63290b;
    }
}
