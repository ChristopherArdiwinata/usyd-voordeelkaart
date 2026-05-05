package k60;

import java.util.List;

/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b0 extends e1 {
    @Override // k60.t0
    public List<d2> K0() {
        return V0().K0();
    }

    @Override // k60.t0
    public t1 L0() {
        return V0().L0();
    }

    @Override // k60.t0
    public x1 M0() {
        return V0().M0();
    }

    @Override // k60.t0
    public boolean N0() {
        return V0().N0();
    }

    protected abstract e1 V0();

    @Override // k60.o2
    public e1 W0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        t0 t0VarA = kotlinTypeRefiner.a(V0());
        kotlin.jvm.internal.s.g(t0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return X0((e1) t0VarA);
    }

    public abstract b0 X0(e1 e1Var);

    @Override // k60.t0
    public d60.k m() {
        return V0().m();
    }
}
