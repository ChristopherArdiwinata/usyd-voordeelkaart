package w50;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import k60.e1;
import k60.t0;
import k60.w1;
import k60.x1;
import kotlin.jvm.internal.o0;
import l60.b;
import l60.e;
import o60.y;

/* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements l60.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<x1, x1> f83034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f83035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l60.g f83036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l60.f f83037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z30.p<t0, t0, Boolean> f83038e;

    /* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
    public static final class a extends w1 {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p f83039l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, boolean z12, boolean z13, p pVar, l60.f fVar, l60.g gVar) {
            super(z11, z12, z13, true, pVar, fVar, gVar);
            this.f83039l = pVar;
        }

        @Override // k60.w1
        public boolean f(o60.i subType, o60.i superType) {
            kotlin.jvm.internal.s.i(subType, "subType");
            kotlin.jvm.internal.s.i(superType, "superType");
            if (!(subType instanceof t0)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (superType instanceof t0) {
                return ((Boolean) this.f83039l.f83038e.invoke(subType, superType)).booleanValue();
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(Map<x1, ? extends x1> map, e.a equalityAxioms, l60.g kotlinTypeRefiner, l60.f kotlinTypePreparator, z30.p<? super t0, ? super t0, Boolean> pVar) {
        kotlin.jvm.internal.s.i(equalityAxioms, "equalityAxioms");
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.s.i(kotlinTypePreparator, "kotlinTypePreparator");
        this.f83034a = map;
        this.f83035b = equalityAxioms;
        this.f83036c = kotlinTypeRefiner;
        this.f83037d = kotlinTypePreparator;
        this.f83038e = pVar;
    }

    private final boolean U0(x1 x1Var, x1 x1Var2) {
        if (this.f83035b.a(x1Var, x1Var2)) {
            return true;
        }
        Map<x1, x1> map = this.f83034a;
        if (map == null) {
            return false;
        }
        x1 x1Var3 = map.get(x1Var);
        x1 x1Var4 = this.f83034a.get(x1Var2);
        return (x1Var3 != null && kotlin.jvm.internal.s.e(x1Var3, x1Var2)) || (x1Var4 != null && kotlin.jvm.internal.s.e(x1Var4, x1Var));
    }

    @Override // o60.s
    public /* bridge */ o60.i A(o60.d dVar) {
        return b.a.i0(this, dVar);
    }

    @Override // o60.s
    public /* bridge */ o60.m A0(o60.j jVar, int i11) {
        return Z0(jVar, i11);
    }

    @Override // o60.s
    public /* bridge */ o60.q B(o60.x xVar) {
        return b.a.y(this, xVar);
    }

    @Override // o60.s
    public /* bridge */ o60.m C(o60.l lVar, int i11) {
        return Y0(lVar, i11);
    }

    @Override // k60.j2
    public /* bridge */ o60.i C0(o60.q qVar) {
        return b.a.v(this, qVar);
    }

    @Override // o60.s
    public /* bridge */ o60.q D(o60.p pVar, int i11) {
        return b.a.r(this, pVar, i11);
    }

    @Override // k60.j2
    public /* bridge */ m40.m D0(o60.p pVar) {
        return b.a.t(this, pVar);
    }

    @Override // o60.v
    public /* bridge */ boolean E() {
        return b.a.R(this);
    }

    @Override // o60.s
    public /* bridge */ w1.c E0(o60.j jVar) {
        return b.a.r0(this, jVar);
    }

    @Override // o60.s
    public /* bridge */ o60.f F(o60.g gVar) {
        return b.a.g(this, gVar);
    }

    @Override // o60.s
    public /* bridge */ boolean F0(o60.i iVar) {
        return b.a.S(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ y G(o60.m mVar) {
        return b.a.C(this, mVar);
    }

    @Override // k60.j2
    public /* bridge */ o60.k G0(o60.i iVar) {
        return b.a.c(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.m H(o60.i iVar, int i11) {
        return b.a.n(this, iVar, i11);
    }

    @Override // o60.s
    public /* bridge */ boolean H0(o60.i iVar) {
        return h1(iVar);
    }

    @Override // o60.s
    public boolean I(o60.p c12, o60.p c22) {
        kotlin.jvm.internal.s.i(c12, "c1");
        kotlin.jvm.internal.s.i(c22, "c2");
        if (!(c12 instanceof x1)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c22 instanceof x1) {
            return b.a.a(this, c12, c22) || U0((x1) c12, (x1) c22);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // o60.s
    public /* bridge */ o60.m I0(o60.c cVar) {
        return b.a.p0(this, cVar);
    }

    @Override // o60.s
    public /* bridge */ boolean J(o60.i iVar) {
        return g1(iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.i J0(o60.i iVar, boolean z11) {
        return b.a.x0(this, iVar, z11);
    }

    @Override // o60.s
    public /* bridge */ boolean K(o60.i iVar) {
        return b.a.Z(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ List<o60.i> K0(o60.q qVar) {
        return b.a.B(this, qVar);
    }

    @Override // o60.s
    public /* bridge */ Collection<o60.i> L(o60.j jVar) {
        return b.a.o0(this, jVar);
    }

    @Override // o60.s
    public /* bridge */ o60.g L0(o60.i iVar) {
        return b.a.h(this, iVar);
    }

    @Override // k60.j2
    public /* bridge */ o60.r M(Map<o60.p, ? extends o60.i> map) {
        return b.a.v0(this, map);
    }

    @Override // o60.o
    public w1 M0(boolean z11, boolean z12, boolean z13) {
        if (this.f83038e != null) {
            return new a(z11, z12, z13, this, this.f83037d, this.f83036c);
        }
        return l60.a.a(z11, z12, this, this.f83037d, this.f83036c);
    }

    @Override // o60.s
    public /* bridge */ boolean N(o60.i iVar) {
        return a1(iVar);
    }

    @Override // o60.s
    public /* bridge */ boolean N0(o60.j jVar) {
        return i1(jVar);
    }

    @Override // o60.s
    public /* bridge */ boolean O(o60.p pVar) {
        return b.a.K(this, pVar);
    }

    @Override // k60.j2
    public /* bridge */ boolean O0(o60.p pVar) {
        return b.a.O(this, pVar);
    }

    @Override // o60.s
    public /* bridge */ boolean P(o60.i iVar) {
        return b.a.V(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.p P0(o60.q qVar) {
        return b.a.x(this, qVar);
    }

    @Override // k60.j2
    public /* bridge */ boolean Q(o60.p pVar) {
        return b.a.g0(this, pVar);
    }

    @Override // o60.s
    public /* bridge */ o60.p Q0(o60.i iVar) {
        return p1(iVar);
    }

    @Override // o60.s
    public /* bridge */ boolean R(o60.i iVar) {
        return b.a.T(this, iVar);
    }

    @Override // k60.j2
    public /* bridge */ o60.i R0(o60.i iVar) {
        return b.a.A(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.i S(o60.i iVar, boolean z11) {
        return b.a.j0(this, iVar, z11);
    }

    @Override // o60.s
    public /* bridge */ boolean S0(o60.q qVar, o60.p pVar) {
        return b.a.F(this, qVar, pVar);
    }

    @Override // o60.s
    public /* bridge */ o60.q T(o60.p pVar) {
        return b.a.z(this, pVar);
    }

    @Override // o60.s
    public /* bridge */ int U(o60.i iVar) {
        return b.a.b(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ boolean V(o60.d dVar) {
        return b.a.Y(this, dVar);
    }

    @Override // o60.s
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public /* bridge */ e1 B0(o60.j jVar, o60.b bVar) {
        return b.a.k(this, jVar, bVar);
    }

    @Override // o60.s
    public /* bridge */ boolean W(o60.i iVar) {
        return b.a.f0(this, iVar);
    }

    public o60.d W0(o60.j jVar) {
        kotlin.jvm.internal.s.i(jVar, "<this>");
        return d(z(jVar));
    }

    @Override // o60.s
    public /* bridge */ o60.j X(o60.i iVar) {
        return q1(iVar);
    }

    public List<o60.k> X0(o60.j jVar, o60.p constructor) {
        kotlin.jvm.internal.s.i(jVar, "<this>");
        kotlin.jvm.internal.s.i(constructor, "constructor");
        return null;
    }

    @Override // o60.s
    public /* bridge */ int Y(o60.l lVar) {
        return o1(lVar);
    }

    public o60.m Y0(o60.l lVar, int i11) {
        kotlin.jvm.internal.s.i(lVar, "<this>");
        if (lVar instanceof o60.k) {
            return H((o60.i) lVar, i11);
        }
        if (lVar instanceof o60.a) {
            o60.m mVar = ((o60.a) lVar).get(i11);
            kotlin.jvm.internal.s.h(mVar, "get(...)");
            return mVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + o0.c(lVar.getClass())).toString());
    }

    @Override // o60.s
    public /* bridge */ boolean Z(o60.p pVar) {
        return b.a.U(this, pVar);
    }

    public o60.m Z0(o60.j jVar, int i11) {
        kotlin.jvm.internal.s.i(jVar, "<this>");
        if (i11 < 0 || i11 >= U(jVar)) {
            return null;
        }
        return H(jVar, i11);
    }

    @Override // o60.s
    public /* bridge */ o60.i a0(o60.i iVar) {
        return l1(iVar);
    }

    public boolean a1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return F0(x0(iVar)) != F0(X(iVar));
    }

    @Override // l60.b, o60.s
    public /* bridge */ boolean b(o60.j jVar) {
        return b.a.a0(this, jVar);
    }

    @Override // o60.s
    public /* bridge */ y b0(o60.q qVar) {
        return b.a.D(this, qVar);
    }

    public boolean b1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        o60.j jVarA = a(iVar);
        return (jVarA != null ? y0(jVarA) : null) != null;
    }

    @Override // l60.b, o60.s
    public /* bridge */ o60.p c(o60.j jVar) {
        return b.a.u0(this, jVar);
    }

    @Override // l60.b
    public /* bridge */ o60.i c0(o60.j jVar, o60.j jVar2) {
        return b.a.m(this, jVar, jVar2);
    }

    public boolean c1(o60.j jVar) {
        kotlin.jvm.internal.s.i(jVar, "<this>");
        return O(c(jVar));
    }

    @Override // l60.b, o60.s
    public /* bridge */ o60.d d(o60.k kVar) {
        return b.a.e(this, kVar);
    }

    @Override // k60.j2
    public /* bridge */ o60.k d0() {
        return b.a.l0(this);
    }

    public boolean d1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        o60.j jVarA = a(iVar);
        return (jVarA != null ? o0(jVarA) : null) != null;
    }

    @Override // l60.b, o60.s
    public /* bridge */ boolean e(o60.m mVar) {
        return b.a.c0(this, mVar);
    }

    @Override // o60.s
    public /* bridge */ boolean e0(o60.p pVar) {
        return b.a.M(this, pVar);
    }

    public boolean e1(o60.j jVar) {
        kotlin.jvm.internal.s.i(jVar, "<this>");
        return o0(jVar) != null;
    }

    @Override // l60.b
    public /* bridge */ m40.j f() {
        return b.a.p(this);
    }

    @Override // o60.s
    public /* bridge */ o60.k f0(o60.e eVar) {
        return b.a.m0(this, eVar);
    }

    public boolean f1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        o60.g gVarL0 = L0(iVar);
        return (gVarL0 != null ? F(gVarL0) : null) != null;
    }

    @Override // o60.s
    public /* bridge */ boolean g0(o60.p pVar) {
        return b.a.I(this, pVar);
    }

    public boolean g1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return L0(iVar) != null;
    }

    @Override // o60.s
    public /* bridge */ boolean h0(o60.i iVar) {
        return d1(iVar);
    }

    public boolean h1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return !kotlin.jvm.internal.s.e(c(x0(iVar)), c(X(iVar)));
    }

    @Override // o60.s
    public /* bridge */ List<o60.k> i0(o60.j jVar, o60.p pVar) {
        return X0(jVar, pVar);
    }

    public boolean i1(o60.j jVar) {
        kotlin.jvm.internal.s.i(jVar, "<this>");
        return j(c(jVar));
    }

    @Override // o60.s
    public /* bridge */ boolean j(o60.p pVar) {
        return b.a.P(this, pVar);
    }

    @Override // k60.j2
    public /* bridge */ t50.d j0(o60.p pVar) {
        return b.a.q(this, pVar);
    }

    public boolean j1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return Z(Q0(iVar)) && !P(iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.m k(o60.i iVar) {
        return b.a.j(this, iVar);
    }

    @Override // k60.j2
    public /* bridge */ o60.i k0(o60.i iVar) {
        return m1(iVar);
    }

    public o60.j k1(o60.i iVar) {
        o60.j jVarI;
        kotlin.jvm.internal.s.i(iVar, "<this>");
        o60.g gVarL0 = L0(iVar);
        if (gVarL0 != null && (jVarI = i(gVarL0)) != null) {
            return jVarI;
        }
        o60.j jVarA = a(iVar);
        kotlin.jvm.internal.s.f(jVarA);
        return jVarA;
    }

    @Override // o60.w
    public /* bridge */ boolean l(o60.j jVar, o60.j jVar2) {
        return b.a.G(this, jVar, jVar2);
    }

    @Override // o60.s
    public /* bridge */ Collection<o60.i> l0(o60.p pVar) {
        return b.a.s0(this, pVar);
    }

    public o60.i l1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return S(iVar, false);
    }

    @Override // k60.j2
    public /* bridge */ boolean m(o60.i iVar) {
        return b.a.J(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ boolean m0(o60.j jVar) {
        return b.a.d0(this, jVar);
    }

    public o60.i m1(o60.i iVar) {
        o60.j jVarH;
        kotlin.jvm.internal.s.i(iVar, "<this>");
        o60.j jVarA = a(iVar);
        return (jVarA == null || (jVarH = h(jVarA, true)) == null) ? iVar : jVarH;
    }

    @Override // o60.s
    public /* bridge */ boolean n(o60.i iVar) {
        return b.a.N(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ boolean n0(o60.i iVar) {
        return j1(iVar);
    }

    public o60.k n1(o60.j jVar) {
        o60.k kVarF0;
        kotlin.jvm.internal.s.i(jVar, "<this>");
        o60.e eVarO0 = o0(jVar);
        return (eVarO0 == null || (kVarF0 = f0(eVarO0)) == null) ? (o60.k) jVar : kVarF0;
    }

    @Override // o60.s
    public /* bridge */ List<o60.m> o(o60.i iVar) {
        return b.a.o(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.e o0(o60.j jVar) {
        return b.a.f(this, jVar);
    }

    public int o1(o60.l lVar) {
        kotlin.jvm.internal.s.i(lVar, "<this>");
        if (lVar instanceof o60.j) {
            return U((o60.i) lVar);
        }
        if (lVar instanceof o60.a) {
            return ((o60.a) lVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + o0.c(lVar.getClass())).toString());
    }

    @Override // o60.s
    public /* bridge */ o60.i p(o60.m mVar) {
        return b.a.w(this, mVar);
    }

    @Override // o60.s
    public /* bridge */ o60.i p0(o60.r rVar, o60.i iVar) {
        return b.a.q0(this, rVar, iVar);
    }

    public o60.p p1(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        o60.j jVarA = a(iVar);
        if (jVarA == null) {
            jVarA = x0(iVar);
        }
        return c(jVarA);
    }

    @Override // o60.s
    public /* bridge */ boolean q(o60.k kVar) {
        return b.a.X(this, kVar);
    }

    @Override // k60.j2
    public /* bridge */ boolean q0(o60.i iVar, t50.c cVar) {
        return b.a.E(this, iVar, cVar);
    }

    public o60.j q1(o60.i iVar) {
        o60.j jVarG;
        kotlin.jvm.internal.s.i(iVar, "<this>");
        o60.g gVarL0 = L0(iVar);
        if (gVarL0 != null && (jVarG = g(gVarL0)) != null) {
            return jVarG;
        }
        o60.j jVarA = a(iVar);
        kotlin.jvm.internal.s.f(jVarA);
        return jVarA;
    }

    @Override // o60.s
    public /* bridge */ boolean r(o60.j jVar) {
        return c1(jVar);
    }

    @Override // o60.s
    public /* bridge */ boolean r0(o60.i iVar) {
        return b1(iVar);
    }

    @Override // o60.s
    public /* bridge */ boolean s(o60.p pVar) {
        return b.a.Q(this, pVar);
    }

    @Override // o60.s
    public /* bridge */ int s0(o60.p pVar) {
        return b.a.n0(this, pVar);
    }

    @Override // k60.j2
    public /* bridge */ m40.m t(o60.p pVar) {
        return b.a.u(this, pVar);
    }

    @Override // o60.s
    public /* bridge */ boolean t0(o60.j jVar) {
        return b.a.e0(this, jVar);
    }

    @Override // o60.s
    public /* bridge */ boolean u(o60.d dVar) {
        return b.a.W(this, dVar);
    }

    @Override // o60.s
    public /* bridge */ o60.c u0(o60.d dVar) {
        return b.a.t0(this, dVar);
    }

    @Override // o60.s
    public /* bridge */ o60.b v(o60.d dVar) {
        return b.a.l(this, dVar);
    }

    @Override // o60.s
    public /* bridge */ List<o60.q> v0(o60.p pVar) {
        return b.a.s(this, pVar);
    }

    @Override // o60.s
    public /* bridge */ boolean w(o60.j jVar) {
        return e1(jVar);
    }

    @Override // o60.s
    public /* bridge */ boolean w0(o60.p pVar) {
        return b.a.L(this, pVar);
    }

    @Override // o60.s
    public /* bridge */ o60.i x(Collection<? extends o60.i> collection) {
        return b.a.H(this, collection);
    }

    @Override // o60.s
    public /* bridge */ o60.j x0(o60.i iVar) {
        return k1(iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.l y(o60.j jVar) {
        return b.a.d(this, jVar);
    }

    @Override // o60.s
    public /* bridge */ o60.d y0(o60.j jVar) {
        return W0(jVar);
    }

    @Override // o60.s
    public /* bridge */ o60.k z(o60.j jVar) {
        return n1(jVar);
    }

    @Override // o60.s
    public /* bridge */ boolean z0(o60.i iVar) {
        return f1(iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.k a(o60.i iVar) {
        return b.a.i(this, iVar);
    }

    @Override // o60.s
    public /* bridge */ o60.k g(o60.g gVar) {
        return b.a.w0(this, gVar);
    }

    @Override // o60.s
    public /* bridge */ o60.k h(o60.j jVar, boolean z11) {
        return b.a.y0(this, jVar, z11);
    }

    @Override // o60.s
    public /* bridge */ o60.k i(o60.g gVar) {
        return b.a.h0(this, gVar);
    }
}
