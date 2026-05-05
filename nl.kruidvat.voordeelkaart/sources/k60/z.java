package k60;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends b0 implements x, o60.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f43303d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f43304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f43305c;

    /* JADX INFO: compiled from: SpecialTypes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean a(o2 o2Var) {
            return (o2Var.M0() instanceof l60.r) || (o2Var.M0().h() instanceof p40.l1) || (o2Var instanceof l60.i) || (o2Var instanceof n1);
        }

        public static /* synthetic */ z c(a aVar, o2 o2Var, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            if ((i11 & 4) != 0) {
                z12 = false;
            }
            return aVar.b(o2Var, z11, z12);
        }

        private final boolean d(o2 o2Var, boolean z11) {
            if (!a(o2Var)) {
                return false;
            }
            if (o2Var instanceof n1) {
                return l2.l(o2Var);
            }
            p40.h hVarH = o2Var.M0().h();
            s40.t0 t0Var = hVarH instanceof s40.t0 ? (s40.t0) hVarH : null;
            if (t0Var == null || t0Var.S0()) {
                return (z11 && (o2Var.M0().h() instanceof p40.l1)) ? l2.l(o2Var) : !l60.s.f46370a.a(o2Var);
            }
            return true;
        }

        public final z b(o2 type, boolean z11, boolean z12) {
            kotlin.jvm.internal.s.i(type, "type");
            if (type instanceof z) {
                return (z) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z12 && !d(type, z11)) {
                return null;
            }
            if (type instanceof k0) {
                k0 k0Var = (k0) type;
                kotlin.jvm.internal.s.e(k0Var.U0().M0(), k0Var.V0().M0());
            }
            return new z(n0.c(type).Q0(false), z11, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ z(e1 e1Var, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(e1Var, z11);
    }

    @Override // k60.x
    public boolean D0() {
        return (V0().M0() instanceof l60.r) || (V0().M0().h() instanceof p40.l1);
    }

    @Override // k60.b0, k60.t0
    public boolean N0() {
        return false;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: T0 */
    public e1 Q0(boolean z11) {
        return z11 ? V0().Q0(z11) : this;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0 */
    public e1 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return new z(V0().S0(newAttributes), this.f43305c);
    }

    @Override // k60.b0
    protected e1 V0() {
        return this.f43304b;
    }

    public final e1 Y0() {
        return this.f43304b;
    }

    @Override // k60.b0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public z X0(e1 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        return new z(delegate, this.f43305c);
    }

    @Override // k60.e1
    public String toString() {
        return V0() + " & Any";
    }

    @Override // k60.x
    public t0 z0(t0 replacement) {
        kotlin.jvm.internal.s.i(replacement, "replacement");
        return i1.e(replacement.P0(), this.f43305c);
    }

    private z(e1 e1Var, boolean z11) {
        this.f43304b = e1Var;
        this.f43305c = z11;
    }
}
