package x50;

import d60.k;
import java.util.List;
import k60.d2;
import k60.e1;
import k60.t1;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l60.g;
import m60.h;
import m60.l;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends e1 implements o60.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d2 f86023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f86024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f86025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t1 f86026e;

    public a(d2 typeProjection, b constructor, boolean z11, t1 attributes) {
        s.i(typeProjection, "typeProjection");
        s.i(constructor, "constructor");
        s.i(attributes, "attributes");
        this.f86023b = typeProjection;
        this.f86024c = constructor;
        this.f86025d = z11;
        this.f86026e = attributes;
    }

    @Override // k60.t0
    public List<d2> K0() {
        return u.n();
    }

    @Override // k60.t0
    public t1 L0() {
        return this.f86026e;
    }

    @Override // k60.t0
    public boolean N0() {
        return this.f86025d;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0 */
    public e1 S0(t1 newAttributes) {
        s.i(newAttributes, "newAttributes");
        return new a(this.f86023b, M0(), N0(), newAttributes);
    }

    @Override // k60.t0
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public b M0() {
        return this.f86024c;
    }

    @Override // k60.e1
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public a Q0(boolean z11) {
        return z11 == N0() ? this : new a(this.f86023b, M0(), z11, L0());
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public a W0(g kotlinTypeRefiner) {
        s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        d2 d2VarG = this.f86023b.g(kotlinTypeRefiner);
        s.h(d2VarG, "refine(...)");
        return new a(d2VarG, M0(), N0(), L0());
    }

    @Override // k60.t0
    public k m() {
        return l.a(h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // k60.e1
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Captured(");
        sb2.append(this.f86023b);
        sb2.append(')');
        sb2.append(N0() ? "?" : "");
        return sb2.toString();
    }

    public /* synthetic */ a(d2 d2Var, b bVar, boolean z11, t1 t1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2Var, (i11 & 2) != 0 ? new c(d2Var) : bVar, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? t1.f43260b.k() : t1Var);
    }
}
