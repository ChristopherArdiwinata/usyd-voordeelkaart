package qi0;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends hg0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f63293c;

    public b(int i11, byte[] bArr) {
        super(false);
        if (bArr.length != c.b(i11)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f63292b = i11;
        this.f63293c = ti0.a.f(bArr);
    }

    public byte[] b() {
        return ti0.a.f(this.f63293c);
    }

    public int c() {
        return this.f63292b;
    }
}
