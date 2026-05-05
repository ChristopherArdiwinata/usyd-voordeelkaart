package l50;

import k60.l2;
import k60.n2;
import k60.o2;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends k60.b0 implements k60.b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k60.e1 f46236b;

    public k(k60.e1 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        this.f46236b = delegate;
    }

    private final k60.e1 Y0(k60.e1 e1Var) {
        k60.e1 e1VarQ0 = e1Var.Q0(false);
        return !p60.d.y(e1Var) ? e1VarQ0 : new k(e1VarQ0);
    }

    @Override // k60.x
    public boolean D0() {
        return true;
    }

    @Override // k60.b0, k60.t0
    public boolean N0() {
        return false;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: T0 */
    public k60.e1 Q0(boolean z11) {
        return z11 ? V0().Q0(true) : this;
    }

    @Override // k60.b0
    protected k60.e1 V0() {
        return this.f46236b;
    }

    @Override // k60.e1
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public k S0(k60.t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return new k(V0().S0(newAttributes));
    }

    @Override // k60.b0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public k X0(k60.e1 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        return new k(delegate);
    }

    @Override // k60.x
    public k60.t0 z0(k60.t0 replacement) {
        kotlin.jvm.internal.s.i(replacement, "replacement");
        o2 o2VarP0 = replacement.P0();
        if (!p60.d.y(o2VarP0) && !l2.l(o2VarP0)) {
            return o2VarP0;
        }
        if (o2VarP0 instanceof k60.e1) {
            return Y0((k60.e1) o2VarP0);
        }
        if (!(o2VarP0 instanceof k60.k0)) {
            throw new NoWhenBranchMatchedException();
        }
        k60.k0 k0Var = (k60.k0) o2VarP0;
        return n2.d(k60.w0.e(Y0(k0Var.U0()), Y0(k0Var.V0())), n2.a(o2VarP0));
    }
}
