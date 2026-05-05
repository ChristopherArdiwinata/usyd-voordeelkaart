package k60;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c0 extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f43155b;

    public c0(e1 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        this.f43155b = delegate;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: T0 */
    public e1 Q0(boolean z11) {
        return z11 == N0() ? this : V0().Q0(z11).S0(L0());
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0 */
    public e1 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return newAttributes != L0() ? new g1(this, newAttributes) : this;
    }

    @Override // k60.b0
    protected e1 V0() {
        return this.f43155b;
    }
}
