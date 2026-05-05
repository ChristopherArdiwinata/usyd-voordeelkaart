package l50;

/* JADX INFO: loaded from: classes5.dex */
class c implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r1 f46189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i[] f46190b;

    public c(r1 r1Var, i[] iVarArr) {
        this.f46189a = r1Var;
        this.f46190b = iVarArr;
    }

    @Override // z30.l
    public Object invoke(Object obj) {
        return e.h(this.f46189a, this.f46190b, ((Number) obj).intValue());
    }
}
