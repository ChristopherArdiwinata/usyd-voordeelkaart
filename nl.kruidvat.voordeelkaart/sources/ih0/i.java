package ih0;

/* JADX INFO: loaded from: classes6.dex */
public class i implements cg0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f38473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f38474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f38475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[][] f38476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f38477e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile cg0.j f38478f;

    i(f fVar, n nVar, cg0.j jVar, byte[] bArr, byte[][] bArr2) {
        this.f38474b = fVar;
        this.f38475c = nVar;
        this.f38478f = jVar;
        this.f38473a = bArr;
        this.f38476d = bArr2;
    }

    @Override // cg0.j
    public int a(byte[] bArr, int i11) {
        return this.f38478f.a(bArr, i11);
    }

    @Override // cg0.j
    public void b(byte b11) {
        this.f38478f.b(b11);
    }

    @Override // cg0.j
    public String c() {
        return this.f38478f.c();
    }

    @Override // cg0.j
    public int d() {
        return this.f38478f.d();
    }

    byte[] f() {
        return this.f38473a;
    }

    byte[][] g() {
        return this.f38476d;
    }

    f h() {
        return this.f38474b;
    }

    byte[] i() {
        byte[] bArr = new byte[34];
        this.f38478f.a(bArr, 0);
        this.f38478f = null;
        return bArr;
    }

    n j() {
        return this.f38475c;
    }

    @Override // cg0.j
    public void reset() {
        this.f38478f.reset();
    }

    @Override // cg0.j
    public void update(byte[] bArr, int i11, int i12) {
        this.f38478f.update(bArr, i11, i12);
    }
}
