package lh0;

/* JADX INFO: loaded from: classes6.dex */
public class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final byte[] f48433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[] f48434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final byte[] f48435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final byte[] f48436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final byte[] f48437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final byte[] f48438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f48439i;

    public f(e eVar, byte[] bArr) {
        this(eVar, bArr, null);
    }

    public int c() {
        return this.f48439i;
    }

    public byte[] d() {
        return g.c(this.f48436f, this.f48437g);
    }

    public g e() {
        return new g(b(), this.f48436f, this.f48437g);
    }

    public byte[] f() {
        return ti0.a.f(this.f48438h);
    }

    public byte[] getEncoded() {
        return ti0.a.j(new byte[][]{this.f48433c, this.f48436f, this.f48437g, this.f48434d, this.f48435e});
    }

    public f(e eVar, byte[] bArr, g gVar) {
        super(true, eVar);
        b bVarA = eVar.a();
        if (bArr.length == 64) {
            byte[][] bArrA = bVarA.a(ti0.a.m(bArr, 0, 32), ti0.a.m(bArr, 32, bArr.length));
            this.f48433c = bArrA[2];
            this.f48434d = bArrA[3];
            this.f48435e = bArrA[4];
            this.f48436f = bArrA[0];
            this.f48437g = bArrA[1];
            this.f48438h = bArrA[5];
        } else {
            this.f48433c = ti0.a.m(bArr, 0, bVarA.f());
            int iF = bVarA.f();
            this.f48436f = ti0.a.m(bArr, iF, (bVarA.e() + iF) - 32);
            int iE = iF + (bVarA.e() - 32);
            int i11 = iE + 32;
            this.f48437g = ti0.a.m(bArr, iE, i11);
            int i12 = iE + 64;
            this.f48434d = ti0.a.m(bArr, i11, i12);
            this.f48435e = ti0.a.m(bArr, i12, iE + 96);
            this.f48438h = null;
        }
        if (gVar != null && (!ti0.a.k(this.f48436f, gVar.f48440c) || !ti0.a.k(this.f48437g, gVar.f48441d))) {
            throw new IllegalArgumentException("passed in public key does not match private values");
        }
        this.f48439i = this.f48438h != null ? 0 : 2;
    }
}
