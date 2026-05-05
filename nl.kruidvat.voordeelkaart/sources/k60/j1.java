package k60;

/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0 f43207a;

    public j1(m40.j kotlinBuiltIns) {
        kotlin.jvm.internal.s.i(kotlinBuiltIns, "kotlinBuiltIns");
        e1 e1VarJ = kotlinBuiltIns.J();
        kotlin.jvm.internal.s.h(e1VarJ, "getNullableAnyType(...)");
        this.f43207a = e1VarJ;
    }

    @Override // k60.d2
    public boolean a() {
        return true;
    }

    @Override // k60.d2
    public p2 b() {
        return p2.OUT_VARIANCE;
    }

    @Override // k60.d2
    public d2 g(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // k60.d2
    public t0 getType() {
        return this.f43207a;
    }
}
