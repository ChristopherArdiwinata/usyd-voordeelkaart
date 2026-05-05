package k60;

/* JADX INFO: loaded from: classes5.dex */
class g implements z30.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w1 f43184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o60.s f43185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o60.j f43186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o60.j f43187d;

    public g(w1 w1Var, o60.s sVar, o60.j jVar, o60.j jVar2) {
        this.f43184a = w1Var;
        this.f43185b = sVar;
        this.f43186c = jVar;
        this.f43187d = jVar2;
    }

    @Override // z30.a
    public Object invoke() {
        return Boolean.valueOf(h.z(this.f43184a, this.f43185b, this.f43186c, this.f43187d));
    }
}
