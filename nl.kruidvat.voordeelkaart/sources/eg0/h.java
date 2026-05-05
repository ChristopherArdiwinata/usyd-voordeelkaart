package eg0;

/* JADX INFO: loaded from: classes6.dex */
public class h extends c {
    public h() {
        this(cg0.e.ANY);
    }

    @Override // cg0.j
    public int a(byte[] bArr, int i11) {
        m();
        ti0.g.h(this.f26490f, bArr, i11);
        ti0.g.h(this.f26491g, bArr, i11 + 8);
        ti0.g.h(this.f26492h, bArr, i11 + 16);
        ti0.g.h(this.f26493i, bArr, i11 + 24);
        ti0.g.h(this.f26494j, bArr, i11 + 32);
        ti0.g.h(this.f26495k, bArr, i11 + 40);
        reset();
        return 48;
    }

    @Override // cg0.j
    public String c() {
        return "SHA-384";
    }

    @Override // cg0.j
    public int d() {
        return 48;
    }

    protected cg0.d q() {
        return m.a(this, 256, this.f26485a);
    }

    @Override // eg0.c, cg0.j
    public void reset() {
        super.reset();
        this.f26490f = -3766243637369397544L;
        this.f26491g = 7105036623409894663L;
        this.f26492h = -7973340178411365097L;
        this.f26493i = 1526699215303891257L;
        this.f26494j = 7436329637833083697L;
        this.f26495k = -8163818279084223215L;
        this.f26496l = -2662702644619276377L;
        this.f26497m = 5167115440072839076L;
    }

    public h(cg0.e eVar) {
        super(eVar);
        cg0.h.a(q());
        reset();
    }
}
