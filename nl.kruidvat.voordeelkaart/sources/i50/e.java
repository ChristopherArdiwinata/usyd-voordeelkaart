package i50;

import d50.v0;
import g50.p;
import java.util.ArrayList;
import java.util.List;
import k50.a0;
import k50.c0;
import k50.v;
import k50.x;
import k50.y;
import k60.c2;
import k60.d2;
import k60.e1;
import k60.f2;
import k60.k2;
import k60.l2;
import k60.p2;
import k60.t0;
import k60.t1;
import k60.u1;
import k60.w0;
import k60.x1;
import k60.z0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import m40.m;
import m60.l;
import p40.l1;
import q40.o;

/* JADX INFO: compiled from: JavaTypeResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g50.k f36587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f36588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f36589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c2 f36590d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(g50.k c11, p typeParameterResolver) {
        s.i(c11, "c");
        s.i(typeParameterResolver, "typeParameterResolver");
        this.f36587a = c11;
        this.f36588b = typeParameterResolver;
        g gVar = new g();
        this.f36589c = gVar;
        this.f36590d = new c2(gVar, null, 2, 0 == true ? 1 : 0);
    }

    private final boolean b(k50.j jVar, p40.e eVar) {
        p2 p2VarK;
        if (!a0.a((x) u.G0(jVar.z()))) {
            return false;
        }
        List<l1> parameters = o40.d.f56170a.b(eVar).j().getParameters();
        s.h(parameters, "getParameters(...)");
        l1 l1Var = (l1) u.G0(parameters);
        return (l1Var == null || (p2VarK = l1Var.k()) == null || p2VarK == p2.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<k60.d2> c(k50.j r10, i50.a r11, k60.x1 r12) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i50.e.c(k50.j, i50.a, k60.x1):java.util.List");
    }

    private final List<d2> d(k50.j jVar, List<? extends l1> list, x1 x1Var, a aVar) {
        k50.j jVar2;
        x1 x1Var2;
        a aVar2;
        d2 d2VarA;
        ArrayList arrayList = new ArrayList(u.y(list, 10));
        for (l1 l1Var : list) {
            if (p60.d.q(l1Var, null, aVar.c())) {
                d2VarA = l2.t(l1Var, aVar);
                jVar2 = jVar;
                x1Var2 = x1Var;
                aVar2 = aVar;
            } else {
                jVar2 = jVar;
                x1Var2 = x1Var;
                aVar2 = aVar;
                d2VarA = this.f36589c.a(l1Var, aVar2.j(jVar2.t()), this.f36590d, new z0(this.f36587a.e(), new d(this, l1Var, aVar2, x1Var2, jVar2)));
            }
            arrayList.add(d2VarA);
            aVar = aVar2;
            x1Var = x1Var2;
            jVar = jVar2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 e(e eVar, l1 l1Var, a aVar, x1 x1Var, k50.j jVar) {
        c2 c2Var = eVar.f36590d;
        p40.h hVarH = x1Var.h();
        return c2Var.e(l1Var, aVar.k(hVarH != null ? hVarH.o() : null).j(jVar.t()));
    }

    private final e1 f(k50.j jVar, a aVar, e1 e1Var) {
        k50.j jVar2;
        t1 t1VarB;
        if (e1Var == null || (t1VarB = e1Var.L0()) == null) {
            jVar2 = jVar;
            t1VarB = u1.b(new g50.g(this.f36587a, jVar2, false, 4, null));
        } else {
            jVar2 = jVar;
        }
        t1 t1Var = t1VarB;
        x1 x1VarG = g(jVar2, aVar);
        if (x1VarG == null) {
            return null;
        }
        boolean zJ = j(aVar);
        return (s.e(e1Var != null ? e1Var.M0() : null, x1VarG) && !jVar2.t() && zJ) ? e1Var.Q0(true) : w0.k(t1Var, x1VarG, c(jVar2, aVar, x1VarG), zJ, null, 16, null);
    }

    private final x1 g(k50.j jVar, a aVar) {
        x1 x1VarJ;
        k50.i iVarD = jVar.d();
        if (iVarD == null) {
            return h(jVar);
        }
        if (!(iVarD instanceof k50.g)) {
            if (iVarD instanceof y) {
                l1 l1VarA = this.f36588b.a((y) iVarD);
                if (l1VarA != null) {
                    return l1VarA.j();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + iVarD);
        }
        k50.g gVar = (k50.g) iVarD;
        t50.c cVarE = gVar.e();
        if (cVarE != null) {
            p40.e eVarK = k(jVar, aVar, cVarE);
            if (eVarK == null) {
                eVarK = this.f36587a.a().n().a(gVar);
            }
            return (eVarK == null || (x1VarJ = eVarK.j()) == null) ? h(jVar) : x1VarJ;
        }
        throw new AssertionError("Class type should have a FQ name: " + iVarD);
    }

    private final x1 h(k50.j jVar) {
        x1 x1VarJ = this.f36587a.a().b().f().r().d(t50.b.f71088d.c(new t50.c(jVar.F())), u.e(0)).j();
        s.h(x1VarJ, "getTypeConstructor(...)");
        return x1VarJ;
    }

    private final boolean i(p2 p2Var, l1 l1Var) {
        return (l1Var.k() == p2.INVARIANT || p2Var == l1Var.k()) ? false : true;
    }

    private final boolean j(a aVar) {
        return (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.h() || aVar.b() == k2.SUPERTYPE) ? false : true;
    }

    private final p40.e k(k50.j jVar, a aVar, t50.c cVar) {
        if (aVar.h() && s.e(cVar, f.f36591a)) {
            return this.f36587a.a().p().d();
        }
        o40.d dVar = o40.d.f56170a;
        p40.e eVarF = o40.d.f(dVar, cVar, this.f36587a.d().f(), null, 4, null);
        if (eVarF == null) {
            return null;
        }
        return (dVar.d(eVarF) && (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.b() == k2.SUPERTYPE || b(jVar, eVarF))) ? dVar.b(eVarF) : eVarF;
    }

    public static /* synthetic */ t0 m(e eVar, k50.f fVar, a aVar, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return eVar.l(fVar, aVar, z11);
    }

    private final t0 n(k50.j jVar, a aVar) {
        boolean z11 = (aVar.h() || aVar.b() == k2.SUPERTYPE) ? false : true;
        boolean zT = jVar.t();
        if (!zT && !z11) {
            e1 e1VarF = f(jVar, aVar, null);
            return e1VarF != null ? e1VarF : o(jVar);
        }
        e1 e1VarF2 = f(jVar, aVar.l(c.FLEXIBLE_LOWER_BOUND), null);
        if (e1VarF2 == null) {
            return o(jVar);
        }
        e1 e1VarF3 = f(jVar, aVar.l(c.FLEXIBLE_UPPER_BOUND), e1VarF2);
        return e1VarF3 == null ? o(jVar) : zT ? new k(e1VarF2, e1VarF3) : w0.e(e1VarF2, e1VarF3);
    }

    private static final m60.i o(k50.j jVar) {
        return l.d(m60.k.UNRESOLVED_JAVA_CLASS, jVar.D());
    }

    private final d2 q(x xVar, a aVar, l1 l1Var) {
        if (!(xVar instanceof c0)) {
            return new f2(p2.INVARIANT, p(xVar, aVar));
        }
        c0 c0Var = (c0) xVar;
        x xVarX = c0Var.x();
        p2 p2Var = c0Var.K() ? p2.OUT_VARIANCE : p2.IN_VARIANCE;
        if (xVarX == null || i(p2Var, l1Var)) {
            d2 d2VarT = l2.t(l1Var, aVar);
            s.h(d2VarT, "makeStarProjection(...)");
            return d2VarT;
        }
        q40.c cVarA = v0.a(this.f36587a, c0Var);
        t0 t0VarP = p(xVarX, b.b(k2.COMMON, false, false, null, 7, null));
        if (cVarA != null) {
            t0VarP = p60.d.C(t0VarP, q40.h.f62446x0.a(u.O0(t0VarP.getAnnotations(), cVarA)));
        }
        return p60.d.k(t0VarP, p2Var, l1Var);
    }

    public final t0 l(k50.f arrayType, a attr, boolean z11) {
        s.i(arrayType, "arrayType");
        s.i(attr, "attr");
        x xVarH = arrayType.h();
        v vVar = xVarH instanceof v ? (v) xVarH : null;
        m type = vVar != null ? vVar.getType() : null;
        g50.g gVar = new g50.g(this.f36587a, arrayType, true);
        if (type != null) {
            e1 e1VarP = this.f36587a.d().f().P(type);
            s.f(e1VarP);
            t0 t0VarC = p60.d.C(e1VarP, new o(e1VarP.getAnnotations(), gVar));
            s.g(t0VarC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            e1 e1Var = (e1) t0VarC;
            return attr.h() ? e1Var : w0.e(e1Var, e1Var.Q0(true));
        }
        t0 t0VarP = p(xVarH, b.b(k2.COMMON, attr.h(), false, null, 6, null));
        if (attr.h()) {
            e1 e1VarN = this.f36587a.d().f().n(z11 ? p2.OUT_VARIANCE : p2.INVARIANT, t0VarP, gVar);
            s.h(e1VarN, "getArrayType(...)");
            return e1VarN;
        }
        e1 e1VarN2 = this.f36587a.d().f().n(p2.INVARIANT, t0VarP, gVar);
        s.h(e1VarN2, "getArrayType(...)");
        return w0.e(e1VarN2, this.f36587a.d().f().n(p2.OUT_VARIANCE, t0VarP, gVar).Q0(true));
    }

    public final t0 p(x xVar, a attr) {
        t0 t0VarP;
        s.i(attr, "attr");
        if (xVar instanceof v) {
            m type = ((v) xVar).getType();
            e1 e1VarS = type != null ? this.f36587a.d().f().S(type) : this.f36587a.d().f().a0();
            s.f(e1VarS);
            return e1VarS;
        }
        if (xVar instanceof k50.j) {
            return n((k50.j) xVar, attr);
        }
        if (xVar instanceof k50.f) {
            return m(this, (k50.f) xVar, attr, false, 4, null);
        }
        if (xVar instanceof c0) {
            x xVarX = ((c0) xVar).x();
            if (xVarX != null && (t0VarP = p(xVarX, attr)) != null) {
                return t0VarP;
            }
            e1 e1VarZ = this.f36587a.d().f().z();
            s.h(e1VarZ, "getDefaultBound(...)");
            return e1VarZ;
        }
        if (xVar == null) {
            e1 e1VarZ2 = this.f36587a.d().f().z();
            s.h(e1VarZ2, "getDefaultBound(...)");
            return e1VarZ2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + xVar);
    }
}
