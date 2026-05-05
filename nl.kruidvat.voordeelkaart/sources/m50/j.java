package m50;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import k60.d2;
import k60.e1;
import k60.l2;
import k60.p2;
import k60.s0;
import k60.t0;
import k60.w1;
import k60.x1;
import kotlin.jvm.internal.o0;
import l60.b;
import p40.k1;
import p40.l1;
import p40.n0;
import p40.z0;

/* JADX INFO: compiled from: descriptorBasedTypeSignatureMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: compiled from: descriptorBasedTypeSignatureMapping.kt */
    public static final class a implements l60.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g0<T> f49407a;

        /* JADX WARN: Multi-variable type inference failed */
        a(g0<? extends T> g0Var) {
            this.f49407a = g0Var;
        }

        @Override // o60.s
        public /* bridge */ o60.i A(o60.d dVar) {
            return b.a.i0(this, dVar);
        }

        @Override // o60.s
        public o60.m A0(o60.j jVar, int i11) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            if (i11 < 0 || i11 >= U(jVar)) {
                return null;
            }
            return H(jVar, i11);
        }

        @Override // o60.s
        public /* bridge */ o60.q B(o60.x xVar) {
            return b.a.y(this, xVar);
        }

        @Override // o60.s
        public o60.m C(o60.l lVar, int i11) {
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
        public /* bridge */ o60.y G(o60.m mVar) {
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
        public boolean H0(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            return !kotlin.jvm.internal.s.e(c(x0(iVar)), c(X(iVar)));
        }

        @Override // o60.s
        public /* bridge */ boolean I(o60.p pVar, o60.p pVar2) {
            return b.a.a(this, pVar, pVar2);
        }

        @Override // o60.s
        public /* bridge */ o60.m I0(o60.c cVar) {
            return b.a.p0(this, cVar);
        }

        @Override // o60.s
        public boolean J(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            return L0(iVar) != null;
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
        public /* bridge */ w1 M0(boolean z11, boolean z12, boolean z13) {
            return b.a.k0(this, z11, z12, z13);
        }

        @Override // o60.s
        public boolean N(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            return F0(x0(iVar)) != F0(X(iVar));
        }

        @Override // o60.s
        public boolean N0(o60.j jVar) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            return j(c(jVar));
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
        public o60.p Q0(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            o60.j jVarA = a(iVar);
            if (jVarA == null) {
                jVarA = x0(iVar);
            }
            return c(jVarA);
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
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public /* bridge */ e1 B0(o60.j jVar, o60.b bVar) {
            return b.a.k(this, jVar, bVar);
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
        public /* bridge */ boolean W(o60.i iVar) {
            return b.a.f0(this, iVar);
        }

        @Override // o60.s
        public o60.j X(o60.i iVar) {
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
        public int Y(o60.l lVar) {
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
        public /* bridge */ boolean Z(o60.p pVar) {
            return b.a.U(this, pVar);
        }

        @Override // o60.s
        public o60.i a0(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            return S(iVar, false);
        }

        @Override // l60.b, o60.s
        public /* bridge */ boolean b(o60.j jVar) {
            return b.a.a0(this, jVar);
        }

        @Override // o60.s
        public /* bridge */ o60.y b0(o60.q qVar) {
            return b.a.D(this, qVar);
        }

        @Override // l60.b, o60.s
        public /* bridge */ o60.p c(o60.j jVar) {
            return b.a.u0(this, jVar);
        }

        @Override // l60.b
        public /* bridge */ o60.i c0(o60.j jVar, o60.j jVar2) {
            return b.a.m(this, jVar, jVar2);
        }

        @Override // l60.b, o60.s
        public /* bridge */ o60.d d(o60.k kVar) {
            return b.a.e(this, kVar);
        }

        @Override // k60.j2
        public /* bridge */ o60.k d0() {
            return b.a.l0(this);
        }

        @Override // l60.b, o60.s
        public /* bridge */ boolean e(o60.m mVar) {
            return b.a.c0(this, mVar);
        }

        @Override // o60.s
        public /* bridge */ boolean e0(o60.p pVar) {
            return b.a.M(this, pVar);
        }

        @Override // l60.b
        public m40.j f() {
            m40.j jVarF = this.f49407a.f();
            return jVarF == null ? b.a.p(this) : jVarF;
        }

        @Override // o60.s
        public /* bridge */ o60.k f0(o60.e eVar) {
            return b.a.m0(this, eVar);
        }

        @Override // o60.s
        public /* bridge */ boolean g0(o60.p pVar) {
            return b.a.I(this, pVar);
        }

        @Override // o60.s
        public boolean h0(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            o60.j jVarA = a(iVar);
            return (jVarA != null ? o0(jVarA) : null) != null;
        }

        @Override // o60.s
        public List<o60.k> i0(o60.j jVar, o60.p constructor) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            kotlin.jvm.internal.s.i(constructor, "constructor");
            return null;
        }

        @Override // o60.s
        public /* bridge */ boolean j(o60.p pVar) {
            return b.a.P(this, pVar);
        }

        @Override // k60.j2
        public /* bridge */ t50.d j0(o60.p pVar) {
            return b.a.q(this, pVar);
        }

        @Override // o60.s
        public /* bridge */ o60.m k(o60.i iVar) {
            return b.a.j(this, iVar);
        }

        @Override // k60.j2
        public o60.i k0(o60.i iVar) {
            o60.j jVarH;
            kotlin.jvm.internal.s.i(iVar, "<this>");
            o60.j jVarA = a(iVar);
            return (jVarA == null || (jVarH = h(jVarA, true)) == null) ? iVar : jVarH;
        }

        @Override // o60.w
        public /* bridge */ boolean l(o60.j jVar, o60.j jVar2) {
            return b.a.G(this, jVar, jVar2);
        }

        @Override // o60.s
        public /* bridge */ Collection<o60.i> l0(o60.p pVar) {
            return b.a.s0(this, pVar);
        }

        @Override // k60.j2
        public /* bridge */ boolean m(o60.i iVar) {
            return b.a.J(this, iVar);
        }

        @Override // o60.s
        public /* bridge */ boolean m0(o60.j jVar) {
            return b.a.d0(this, jVar);
        }

        @Override // o60.s
        public /* bridge */ boolean n(o60.i iVar) {
            return b.a.N(this, iVar);
        }

        @Override // o60.s
        public boolean n0(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            return Z(Q0(iVar)) && !P(iVar);
        }

        @Override // o60.s
        public /* bridge */ List<o60.m> o(o60.i iVar) {
            return b.a.o(this, iVar);
        }

        @Override // o60.s
        public /* bridge */ o60.e o0(o60.j jVar) {
            return b.a.f(this, jVar);
        }

        @Override // o60.s
        public /* bridge */ o60.i p(o60.m mVar) {
            return b.a.w(this, mVar);
        }

        @Override // o60.s
        public /* bridge */ o60.i p0(o60.r rVar, o60.i iVar) {
            return b.a.q0(this, rVar, iVar);
        }

        @Override // o60.s
        public /* bridge */ boolean q(o60.k kVar) {
            return b.a.X(this, kVar);
        }

        @Override // k60.j2
        public /* bridge */ boolean q0(o60.i iVar, t50.c cVar) {
            return b.a.E(this, iVar, cVar);
        }

        @Override // o60.s
        public boolean r(o60.j jVar) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            return O(c(jVar));
        }

        @Override // o60.s
        public boolean r0(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            o60.j jVarA = a(iVar);
            return (jVarA != null ? y0(jVarA) : null) != null;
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
        public boolean w(o60.j jVar) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            return o0(jVar) != null;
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
        public o60.j x0(o60.i iVar) {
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

        @Override // o60.s
        public /* bridge */ o60.l y(o60.j jVar) {
            return b.a.d(this, jVar);
        }

        @Override // o60.s
        public o60.d y0(o60.j jVar) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            return d(z(jVar));
        }

        @Override // o60.s
        public o60.k z(o60.j jVar) {
            o60.k kVarF0;
            kotlin.jvm.internal.s.i(jVar, "<this>");
            o60.e eVarO0 = o0(jVar);
            return (eVarO0 == null || (kVarF0 = f0(eVarO0)) == null) ? (o60.k) jVar : kVarF0;
        }

        @Override // o60.s
        public boolean z0(o60.i iVar) {
            kotlin.jvm.internal.s.i(iVar, "<this>");
            o60.g gVarL0 = L0(iVar);
            return (gVarL0 != null ? F(gVarL0) : null) != null;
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

    public static final String a(p40.e klass, g0<?> typeMappingConfiguration) {
        kotlin.jvm.internal.s.i(klass, "klass");
        kotlin.jvm.internal.s.i(typeMappingConfiguration, "typeMappingConfiguration");
        String strA = typeMappingConfiguration.a(klass);
        if (strA != null) {
            return strA;
        }
        p40.m mVarB = klass.b();
        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
        String strD = t50.h.b(klass.getName()).d();
        kotlin.jvm.internal.s.h(strD, "getIdentifier(...)");
        if (mVarB instanceof n0) {
            t50.c cVarE = ((n0) mVarB).e();
            if (cVarE.c()) {
                return strD;
            }
            return x60.r.O(cVarE.a(), com.modiface.mfecommon.utils.h.f20778d, '/', false, 4, null) + '/' + strD;
        }
        p40.e eVar = mVarB instanceof p40.e ? (p40.e) mVarB : null;
        if (eVar == null) {
            throw new IllegalArgumentException("Unexpected container: " + mVarB + " for " + klass);
        }
        String strD2 = typeMappingConfiguration.d(eVar);
        if (strD2 == null) {
            strD2 = a(eVar, typeMappingConfiguration);
        }
        return strD2 + '$' + strD;
    }

    public static /* synthetic */ String b(p40.e eVar, g0 g0Var, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            g0Var = h0.f49381a;
        }
        return a(eVar, g0Var);
    }

    public static final boolean c(p40.a descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (descriptor instanceof p40.l) {
            return true;
        }
        t0 returnType = descriptor.getReturnType();
        kotlin.jvm.internal.s.f(returnType);
        if (!m40.j.D0(returnType)) {
            return false;
        }
        t0 returnType2 = descriptor.getReturnType();
        kotlin.jvm.internal.s.f(returnType2);
        return (l2.l(returnType2) || (descriptor instanceof z0)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v33, types: [T, java.lang.Object] */
    public static final <T> T d(t0 kotlinType, t<T> factory, i0 mode, g0<? extends T> typeMappingConfiguration, q<T> qVar, z30.q<? super t0, ? super T, ? super i0, l30.j0> writeGenericType) {
        T t11;
        t0 t0Var;
        Object objD;
        kotlin.jvm.internal.s.i(kotlinType, "kotlinType");
        kotlin.jvm.internal.s.i(factory, "factory");
        kotlin.jvm.internal.s.i(mode, "mode");
        kotlin.jvm.internal.s.i(typeMappingConfiguration, "typeMappingConfiguration");
        kotlin.jvm.internal.s.i(writeGenericType, "writeGenericType");
        t0 t0VarG = typeMappingConfiguration.g(kotlinType);
        if (t0VarG != null) {
            return (T) d(t0VarG, factory, mode, typeMappingConfiguration, qVar, writeGenericType);
        }
        if (m40.i.s(kotlinType)) {
            return (T) d(m40.q.a(kotlinType), factory, mode, typeMappingConfiguration, qVar, writeGenericType);
        }
        Object objB = j0.b(l60.u.f46372a, kotlinType, factory, mode);
        if (objB != null) {
            ?? r82 = (Object) j0.a(factory, objB, mode.d());
            writeGenericType.invoke(kotlinType, r82, mode);
            return r82;
        }
        x1 x1VarM0 = kotlinType.M0();
        if (x1VarM0 instanceof s0) {
            s0 s0Var = (s0) x1VarM0;
            t0 t0VarL = s0Var.l();
            if (t0VarL == null) {
                t0VarL = typeMappingConfiguration.e(s0Var.m());
            }
            return (T) d(p60.d.D(t0VarL), factory, mode, typeMappingConfiguration, qVar, writeGenericType);
        }
        p40.h hVarH = x1VarM0.h();
        if (hVarH == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (m60.l.m(hVarH)) {
            T t12 = (T) factory.e("error/NonExistentClass");
            typeMappingConfiguration.b(kotlinType, (p40.e) hVarH);
            return t12;
        }
        boolean z11 = hVarH instanceof p40.e;
        if (z11 && m40.j.d0(kotlinType)) {
            if (kotlinType.K0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            d2 d2Var = kotlinType.K0().get(0);
            t0 type = d2Var.getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            if (d2Var.b() == p2.IN_VARIANCE) {
                objD = factory.e("java/lang/Object");
            } else {
                p2 p2VarB = d2Var.b();
                kotlin.jvm.internal.s.h(p2VarB, "getProjectionKind(...)");
                objD = d(type, factory, mode.f(p2VarB, true), typeMappingConfiguration, qVar, writeGenericType);
            }
            return (T) factory.a('[' + factory.d(objD));
        }
        if (!z11) {
            if (hVarH instanceof l1) {
                t0 t0VarO = p60.d.o((l1) hVarH);
                if (kotlinType.N0()) {
                    t0VarO = p60.d.B(t0VarO);
                }
                return (T) d(t0VarO, factory, mode, typeMappingConfiguration, null, u60.i.l());
            }
            if ((hVarH instanceof k1) && mode.b()) {
                return (T) d(((k1) hVarH).C(), factory, mode, typeMappingConfiguration, qVar, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (w50.k.b(hVarH) && !mode.c() && (t0Var = (t0) k60.j0.c(new a(typeMappingConfiguration), kotlinType)) != null) {
            return (T) d(t0Var, factory, mode.g(), typeMappingConfiguration, qVar, writeGenericType);
        }
        if (mode.e() && m40.j.m0((p40.e) hVarH)) {
            t11 = (Object) factory.f();
        } else {
            p40.e eVar = (p40.e) hVarH;
            p40.e eVarA = eVar.J0();
            kotlin.jvm.internal.s.h(eVarA, "getOriginal(...)");
            T tC = typeMappingConfiguration.c(eVarA);
            if (tC == null) {
                if (eVar.getKind() == p40.f.ENUM_ENTRY) {
                    p40.m mVarB = eVar.b();
                    kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    eVar = (p40.e) mVarB;
                }
                p40.e eVarA2 = eVar.J0();
                kotlin.jvm.internal.s.h(eVarA2, "getOriginal(...)");
                t11 = (Object) factory.e(a(eVarA2, typeMappingConfiguration));
            } else {
                t11 = (Object) tC;
            }
        }
        writeGenericType.invoke(kotlinType, t11, mode);
        return t11;
    }

    public static /* synthetic */ Object e(t0 t0Var, t tVar, i0 i0Var, g0 g0Var, q qVar, z30.q qVar2, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            qVar2 = u60.i.l();
        }
        return d(t0Var, tVar, i0Var, g0Var, qVar, qVar2);
    }
}
