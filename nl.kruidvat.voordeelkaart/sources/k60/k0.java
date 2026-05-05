package k60;

import java.util.List;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k0 extends o2 implements o60.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f43209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e1 f43210c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(e1 lowerBound, e1 upperBound) {
        super(null);
        kotlin.jvm.internal.s.i(lowerBound, "lowerBound");
        kotlin.jvm.internal.s.i(upperBound, "upperBound");
        this.f43209b = lowerBound;
        this.f43210c = upperBound;
    }

    @Override // k60.t0
    public List<d2> K0() {
        return T0().K0();
    }

    @Override // k60.t0
    public t1 L0() {
        return T0().L0();
    }

    @Override // k60.t0
    public x1 M0() {
        return T0().M0();
    }

    @Override // k60.t0
    public boolean N0() {
        return T0().N0();
    }

    public abstract e1 T0();

    public final e1 U0() {
        return this.f43209b;
    }

    public final e1 V0() {
        return this.f43210c;
    }

    public abstract String W0(v50.n nVar, v50.y yVar);

    @Override // k60.t0
    public d60.k m() {
        return T0().m();
    }

    public String toString() {
        return v50.n.f80202k.S(this);
    }
}
