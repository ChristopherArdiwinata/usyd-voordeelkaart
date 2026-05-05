package k60;

/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends k0 implements m2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k0 f43224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t0 f43225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(k0 origin, t0 enhancement) {
        super(origin.U0(), origin.V0());
        kotlin.jvm.internal.s.i(origin, "origin");
        kotlin.jvm.internal.s.i(enhancement, "enhancement");
        this.f43224d = origin;
        this.f43225e = enhancement;
    }

    @Override // k60.o2
    public o2 Q0(boolean z11) {
        return n2.d(F0().Q0(z11), e0().P0().Q0(z11));
    }

    @Override // k60.o2
    public o2 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return n2.d(F0().S0(newAttributes), e0());
    }

    @Override // k60.k0
    public e1 T0() {
        return F0().T0();
    }

    @Override // k60.k0
    public String W0(v50.n renderer, v50.y options) {
        kotlin.jvm.internal.s.i(renderer, "renderer");
        kotlin.jvm.internal.s.i(options, "options");
        return options.d() ? renderer.S(e0()) : F0().W0(renderer, options);
    }

    @Override // k60.m2
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public k0 F0() {
        return this.f43224d;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public m0 W0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        t0 t0VarA = kotlinTypeRefiner.a(F0());
        kotlin.jvm.internal.s.g(t0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new m0((k0) t0VarA, kotlinTypeRefiner.a(e0()));
    }

    @Override // k60.m2
    public t0 e0() {
        return this.f43225e;
    }

    @Override // k60.k0
    public String toString() {
        return "[@EnhancedForWarnings(" + e0() + ")] " + F0();
    }
}
