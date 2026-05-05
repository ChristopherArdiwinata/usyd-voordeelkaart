package eh0;

/* JADX INFO: loaded from: classes6.dex */
public class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final byte[] f26590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[] f26591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final byte[] f26592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final byte[] f26593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final byte[] f26594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final byte[] f26595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f26596i;

    public d(c cVar, byte[] bArr, e eVar) {
        super(true, cVar);
        a aVarA = cVar.a(null);
        this.f26590c = ti0.a.m(bArr, 0, 32);
        this.f26591d = ti0.a.m(bArr, 32, 64);
        this.f26592e = ti0.a.m(bArr, 64, 128);
        int iB = (aVarA.b() * aVarA.c()) + 128;
        this.f26593f = ti0.a.m(bArr, 128, iB);
        int iA = (aVarA.a() * aVarA.c()) + iB;
        this.f26594g = ti0.a.m(bArr, iB, iA);
        this.f26595h = ti0.a.m(bArr, iA, (aVarA.a() * 416) + iA);
        if (eVar != null) {
            this.f26596i = eVar.d();
        } else {
            this.f26596i = null;
        }
    }

    public e c() {
        return new e(b(), this.f26590c, this.f26596i);
    }

    public byte[] getEncoded() {
        return ti0.a.j(new byte[][]{this.f26590c, this.f26591d, this.f26592e, this.f26593f, this.f26594g, this.f26595h});
    }

    public d(c cVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        super(true, cVar);
        this.f26590c = ti0.a.f(bArr);
        this.f26591d = ti0.a.f(bArr2);
        this.f26592e = ti0.a.f(bArr3);
        this.f26593f = ti0.a.f(bArr4);
        this.f26594g = ti0.a.f(bArr5);
        this.f26595h = ti0.a.f(bArr6);
        this.f26596i = ti0.a.f(bArr7);
    }
}
