package l60;

import java.util.List;
import k60.d2;
import k60.e1;
import k60.o2;
import k60.t1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.l1;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends e1 implements o60.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o60.b f46348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f46349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o2 f46350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t1 f46351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f46352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f46353g;

    public i(o60.b captureStatus, n constructor, o2 o2Var, t1 attributes, boolean z11, boolean z12) {
        kotlin.jvm.internal.s.i(captureStatus, "captureStatus");
        kotlin.jvm.internal.s.i(constructor, "constructor");
        kotlin.jvm.internal.s.i(attributes, "attributes");
        this.f46348b = captureStatus;
        this.f46349c = constructor;
        this.f46350d = o2Var;
        this.f46351e = attributes;
        this.f46352f = z11;
        this.f46353g = z12;
    }

    @Override // k60.t0
    public List<d2> K0() {
        return kotlin.collections.u.n();
    }

    @Override // k60.t0
    public t1 L0() {
        return this.f46351e;
    }

    @Override // k60.t0
    public boolean N0() {
        return this.f46352f;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0 */
    public e1 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return new i(this.f46348b, M0(), this.f46350d, newAttributes, N0(), this.f46353g);
    }

    public final o60.b V0() {
        return this.f46348b;
    }

    @Override // k60.t0
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public n M0() {
        return this.f46349c;
    }

    public final o2 X0() {
        return this.f46350d;
    }

    public final boolean Y0() {
        return this.f46353g;
    }

    @Override // k60.e1
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public i Q0(boolean z11) {
        return new i(this.f46348b, M0(), this.f46350d, L0(), z11, false, 32, null);
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public i W0(g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        o60.b bVar = this.f46348b;
        n nVarG = M0().g(kotlinTypeRefiner);
        o2 o2Var = this.f46350d;
        return new i(bVar, nVarG, o2Var != null ? kotlinTypeRefiner.a(o2Var).P0() : null, L0(), N0(), false, 32, null);
    }

    @Override // k60.t0
    public d60.k m() {
        return m60.l.a(m60.h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public /* synthetic */ i(o60.b bVar, n nVar, o2 o2Var, t1 t1Var, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, nVar, o2Var, (i11 & 8) != 0 ? t1.f43260b.k() : t1Var, (i11 & 16) != 0 ? false : z11, (i11 & 32) != 0 ? false : z12);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(o60.b captureStatus, o2 o2Var, d2 projection, l1 typeParameter) {
        this(captureStatus, new n(projection, null, null, typeParameter, 6, null), o2Var, null, false, false, 56, null);
        kotlin.jvm.internal.s.i(captureStatus, "captureStatus");
        kotlin.jvm.internal.s.i(projection, "projection");
        kotlin.jvm.internal.s.i(typeParameter, "typeParameter");
    }
}
