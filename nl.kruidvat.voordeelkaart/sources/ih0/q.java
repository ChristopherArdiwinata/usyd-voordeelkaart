package ih0;

/* JADX INFO: loaded from: classes6.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f38525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f38526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cg0.j f38527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38529e;

    public q(byte[] bArr, byte[] bArr2, cg0.j jVar) {
        this.f38525a = bArr;
        this.f38526b = bArr2;
        this.f38527c = jVar;
    }

    public void a(byte[] bArr, boolean z11) {
        b(bArr, z11, 0);
    }

    public void b(byte[] bArr, boolean z11, int i11) {
        c(bArr, i11);
        if (z11) {
            this.f38529e++;
        }
    }

    public byte[] c(byte[] bArr, int i11) {
        if (bArr.length - i11 < this.f38527c.d()) {
            throw new IllegalArgumentException("target length is less than digest size.");
        }
        cg0.j jVar = this.f38527c;
        byte[] bArr2 = this.f38525a;
        jVar.update(bArr2, 0, bArr2.length);
        this.f38527c.b((byte) (this.f38528d >>> 24));
        this.f38527c.b((byte) (this.f38528d >>> 16));
        this.f38527c.b((byte) (this.f38528d >>> 8));
        this.f38527c.b((byte) this.f38528d);
        this.f38527c.b((byte) (this.f38529e >>> 8));
        this.f38527c.b((byte) this.f38529e);
        this.f38527c.b((byte) -1);
        cg0.j jVar2 = this.f38527c;
        byte[] bArr3 = this.f38526b;
        jVar2.update(bArr3, 0, bArr3.length);
        this.f38527c.a(bArr, i11);
        return bArr;
    }

    public void d(int i11) {
        this.f38529e = i11;
    }

    public void e(int i11) {
        this.f38528d = i11;
    }
}
