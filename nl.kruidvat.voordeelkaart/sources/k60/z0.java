package k60;

/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j60.n f43306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z30.a<t0> f43307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.i<t0> f43308d;

    /* JADX WARN: Multi-variable type inference failed */
    public z0(j60.n storageManager, z30.a<? extends t0> computation) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(computation, "computation");
        this.f43306b = storageManager;
        this.f43307c = computation;
        this.f43308d = storageManager.f(computation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 U0(l60.g gVar, z0 z0Var) {
        return gVar.a(z0Var.f43307c.invoke());
    }

    @Override // k60.q2
    protected t0 Q0() {
        return this.f43308d.invoke();
    }

    @Override // k60.q2
    public boolean R0() {
        return this.f43308d.k();
    }

    @Override // k60.t0
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public z0 W0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new z0(this.f43306b, new y0(kotlinTypeRefiner, this));
    }
}
