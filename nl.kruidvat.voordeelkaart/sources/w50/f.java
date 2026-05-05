package w50;

/* JADX INFO: loaded from: classes5.dex */
class f implements z30.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p40.a f83009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.a f83010b;

    public f(p40.a aVar, p40.a aVar2) {
        this.f83009a = aVar;
        this.f83010b = aVar2;
    }

    @Override // z30.p
    public Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(g.i(this.f83009a, this.f83010b, (p40.m) obj, (p40.m) obj2));
    }
}
