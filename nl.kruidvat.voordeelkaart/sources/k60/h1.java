package k60;

/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends b0 implements m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f43196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0 f43197c;

    public h1(e1 delegate, t0 enhancement) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        kotlin.jvm.internal.s.i(enhancement, "enhancement");
        this.f43196b = delegate;
        this.f43197c = enhancement;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: T0 */
    public e1 Q0(boolean z11) {
        o2 o2VarD = n2.d(F0().Q0(z11), e0().P0().Q0(z11));
        kotlin.jvm.internal.s.g(o2VarD, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (e1) o2VarD;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0 */
    public e1 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        o2 o2VarD = n2.d(F0().S0(newAttributes), e0());
        kotlin.jvm.internal.s.g(o2VarD, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (e1) o2VarD;
    }

    @Override // k60.b0
    protected e1 V0() {
        return this.f43196b;
    }

    @Override // k60.m2
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public e1 F0() {
        return V0();
    }

    @Override // k60.b0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public h1 W0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        t0 t0VarA = kotlinTypeRefiner.a(V0());
        kotlin.jvm.internal.s.g(t0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new h1((e1) t0VarA, kotlinTypeRefiner.a(e0()));
    }

    @Override // k60.b0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public h1 X0(e1 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        return new h1(delegate, e0());
    }

    @Override // k60.m2
    public t0 e0() {
        return this.f43197c;
    }

    @Override // k60.e1
    public String toString() {
        return "[@EnhancedForWarnings(" + e0() + ")] " + F0();
    }
}
