package ih0;

/* JADX INFO: loaded from: classes6.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f38466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f38467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f38469d;

    f(e eVar, byte[] bArr, int i11, byte[] bArr2) {
        this.f38466a = eVar;
        this.f38467b = bArr;
        this.f38468c = i11;
        this.f38469d = bArr2;
    }

    q a() {
        q qVar = new q(this.f38467b, this.f38469d, b.c(this.f38466a));
        qVar.e(this.f38468c);
        return qVar;
    }

    public byte[] b() {
        return this.f38467b;
    }

    public e c() {
        return this.f38466a;
    }

    public int d() {
        return this.f38468c;
    }

    i e(n nVar, byte[][] bArr) {
        byte[] bArr2 = new byte[this.f38466a.d()];
        q qVarA = a();
        qVarA.d(-3);
        qVarA.a(bArr2, false);
        cg0.j jVarC = b.c(this.f38466a);
        p.a(b(), jVarC);
        p.c(d(), jVarC);
        p.b((short) -32383, jVarC);
        p.a(bArr2, jVarC);
        return new i(this, nVar, jVarC, bArr2, bArr);
    }
}
