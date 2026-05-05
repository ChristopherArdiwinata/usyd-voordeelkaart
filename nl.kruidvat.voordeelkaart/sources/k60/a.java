package k60;

/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f43149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e1 f43150c;

    public a(e1 delegate, e1 abbreviation) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        kotlin.jvm.internal.s.i(abbreviation, "abbreviation");
        this.f43149b = delegate;
        this.f43150c = abbreviation;
    }

    public final e1 C() {
        return V0();
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0 */
    public e1 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return new a(V0().S0(newAttributes), this.f43150c);
    }

    @Override // k60.b0
    protected e1 V0() {
        return this.f43149b;
    }

    public final e1 Y0() {
        return this.f43150c;
    }

    @Override // k60.e1
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public a Q0(boolean z11) {
        return new a(V0().Q0(z11), this.f43150c.Q0(z11));
    }

    @Override // k60.b0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a W0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        t0 t0VarA = kotlinTypeRefiner.a(V0());
        kotlin.jvm.internal.s.g(t0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        t0 t0VarA2 = kotlinTypeRefiner.a(this.f43150c);
        kotlin.jvm.internal.s.g(t0VarA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new a((e1) t0VarA, (e1) t0VarA2);
    }

    @Override // k60.b0
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public a X0(e1 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        return new a(delegate, this.f43150c);
    }
}
