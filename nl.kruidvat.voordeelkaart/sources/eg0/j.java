package eg0;

/* JADX INFO: loaded from: classes6.dex */
public class j extends c {
    public j() {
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
        ti0.g.h(this.f26496l, bArr, i11 + 48);
        ti0.g.h(this.f26497m, bArr, i11 + 56);
        reset();
        return 64;
    }

    @Override // cg0.j
    public String c() {
        return "SHA-512";
    }

    @Override // cg0.j
    public int d() {
        return 64;
    }

    protected cg0.d q() {
        return m.a(this, 256, this.f26485a);
    }

    @Override // eg0.c, cg0.j
    public void reset() {
        super.reset();
        this.f26490f = 7640891576956012808L;
        this.f26491g = -4942790177534073029L;
        this.f26492h = 4354685564936845355L;
        this.f26493i = -6534734903238641935L;
        this.f26494j = 5840696475078001361L;
        this.f26495k = -7276294671716946913L;
        this.f26496l = 2270897969802886507L;
        this.f26497m = 6620516959819538809L;
    }

    public j(cg0.e eVar) {
        super(eVar);
        cg0.h.a(q());
        reset();
    }
}
