package k60;

/* JADX INFO: compiled from: dynamicTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends k0 implements o60.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t1 f43176d;

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(m40.j builtIns, t1 attributes) {
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        kotlin.jvm.internal.s.i(attributes, "attributes");
        e1 e1VarI = builtIns.I();
        kotlin.jvm.internal.s.h(e1VarI, "getNothingType(...)");
        e1 e1VarJ = builtIns.J();
        kotlin.jvm.internal.s.h(e1VarJ, "getNullableAnyType(...)");
        super(e1VarI, e1VarJ);
        this.f43176d = attributes;
    }

    @Override // k60.k0, k60.t0
    public t1 L0() {
        return this.f43176d;
    }

    @Override // k60.k0, k60.t0
    public boolean N0() {
        return false;
    }

    @Override // k60.k0
    public e1 T0() {
        return V0();
    }

    @Override // k60.k0
    public String W0(v50.n renderer, v50.y options) {
        kotlin.jvm.internal.s.i(renderer, "renderer");
        kotlin.jvm.internal.s.i(options, "options");
        return "dynamic";
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public f0 W0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public f0 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return new f0(p60.d.n(T0()), newAttributes);
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public f0 Q0(boolean z11) {
        return this;
    }
}
