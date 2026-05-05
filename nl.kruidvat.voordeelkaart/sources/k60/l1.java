package k60;

/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p40.l1 f43216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l30.m f43217b;

    public l1(p40.l1 typeParameter) {
        kotlin.jvm.internal.s.i(typeParameter, "typeParameter");
        this.f43216a = typeParameter;
        this.f43217b = l30.n.a(l30.q.PUBLICATION, new k1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 c(l1 l1Var) {
        return m1.b(l1Var.f43216a);
    }

    private final t0 e() {
        return (t0) this.f43217b.getValue();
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
        return e();
    }
}
