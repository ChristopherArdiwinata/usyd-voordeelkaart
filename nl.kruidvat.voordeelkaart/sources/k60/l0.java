package k60;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends k0 implements x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f43213e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f43214f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f43215d;

    /* JADX INFO: compiled from: flexibleTypes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(e1 lowerBound, e1 upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.s.i(lowerBound, "lowerBound");
        kotlin.jvm.internal.s.i(upperBound, "upperBound");
    }

    private final void Y0() {
        if (!f43214f || this.f43215d) {
            return;
        }
        this.f43215d = true;
        n0.b(U0());
        n0.b(V0());
        kotlin.jvm.internal.s.e(U0(), V0());
        l60.e.f46344a.c(U0(), V0());
    }

    @Override // k60.x
    public boolean D0() {
        return (U0().M0().h() instanceof p40.l1) && kotlin.jvm.internal.s.e(U0().M0(), V0().M0());
    }

    @Override // k60.o2
    public o2 Q0(boolean z11) {
        return w0.e(U0().Q0(z11), V0().Q0(z11));
    }

    @Override // k60.o2
    public o2 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return w0.e(U0().S0(newAttributes), V0().S0(newAttributes));
    }

    @Override // k60.k0
    public e1 T0() {
        Y0();
        return U0();
    }

    @Override // k60.k0
    public String W0(v50.n renderer, v50.y options) {
        kotlin.jvm.internal.s.i(renderer, "renderer");
        kotlin.jvm.internal.s.i(options, "options");
        if (!options.i()) {
            return renderer.P(renderer.S(U0()), renderer.S(V0()), p60.d.n(this));
        }
        return '(' + renderer.S(U0()) + ".." + renderer.S(V0()) + ')';
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public k0 W0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        t0 t0VarA = kotlinTypeRefiner.a(U0());
        kotlin.jvm.internal.s.g(t0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        t0 t0VarA2 = kotlinTypeRefiner.a(V0());
        kotlin.jvm.internal.s.g(t0VarA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new l0((e1) t0VarA, (e1) t0VarA2);
    }

    @Override // k60.k0
    public String toString() {
        return '(' + U0() + ".." + V0() + ')';
    }

    @Override // k60.x
    public t0 z0(t0 replacement) {
        o2 o2VarE;
        kotlin.jvm.internal.s.i(replacement, "replacement");
        o2 o2VarP0 = replacement.P0();
        if (o2VarP0 instanceof k0) {
            o2VarE = o2VarP0;
        } else {
            if (!(o2VarP0 instanceof e1)) {
                throw new NoWhenBranchMatchedException();
            }
            e1 e1Var = (e1) o2VarP0;
            o2VarE = w0.e(e1Var, e1Var.Q0(true));
        }
        return n2.b(o2VarE, o2VarP0);
    }
}
