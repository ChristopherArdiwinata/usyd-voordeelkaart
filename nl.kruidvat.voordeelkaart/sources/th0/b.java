package th0;

/* JADX INFO: loaded from: classes6.dex */
public class b extends hg0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f73809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f73810c;

    public b(a aVar, byte[] bArr) {
        super(true);
        this.f73809b = ti0.a.f(bArr);
        this.f73810c = aVar;
    }

    public a b() {
        return this.f73810c;
    }

    public byte[] getEncoded() {
        return ti0.a.f(this.f73809b);
    }
}
