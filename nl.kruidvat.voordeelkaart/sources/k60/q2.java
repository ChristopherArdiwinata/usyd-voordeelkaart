package k60;

import java.util.List;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q2 extends t0 {
    public q2() {
        super(null);
    }

    @Override // k60.t0
    public List<d2> K0() {
        return Q0().K0();
    }

    @Override // k60.t0
    public t1 L0() {
        return Q0().L0();
    }

    @Override // k60.t0
    public x1 M0() {
        return Q0().M0();
    }

    @Override // k60.t0
    public boolean N0() {
        return Q0().N0();
    }

    @Override // k60.t0
    public final o2 P0() {
        t0 t0VarQ0 = Q0();
        while (t0VarQ0 instanceof q2) {
            t0VarQ0 = ((q2) t0VarQ0).Q0();
        }
        kotlin.jvm.internal.s.g(t0VarQ0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (o2) t0VarQ0;
    }

    protected abstract t0 Q0();

    public abstract boolean R0();

    @Override // k60.t0
    public d60.k m() {
        return Q0().m();
    }

    public String toString() {
        return R0() ? Q0().toString() : "<Not computed yet>";
    }
}
