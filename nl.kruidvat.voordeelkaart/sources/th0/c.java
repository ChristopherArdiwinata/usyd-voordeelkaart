package th0;

/* JADX INFO: loaded from: classes6.dex */
public class c extends hg0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f73811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f73812c;

    public c(a aVar, byte[] bArr) {
        super(false);
        this.f73811b = ti0.a.f(bArr);
        this.f73812c = aVar;
    }

    public a b() {
        return this.f73812c;
    }

    public byte[] getEncoded() {
        return ti0.a.f(this.f73811b);
    }
}
