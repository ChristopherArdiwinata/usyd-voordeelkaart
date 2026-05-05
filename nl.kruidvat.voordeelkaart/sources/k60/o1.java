package k60;

import d60.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k60.q1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeAliasExpander.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f43232c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final o1 f43233d = new o1(q1.a.f43252a, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q1 f43234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f43235b;

    /* JADX INFO: compiled from: TypeAliasExpander.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i11, p40.k1 k1Var) {
            if (i11 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + k1Var.getName());
        }

        private a() {
        }
    }

    public o1(q1 reportStrategy, boolean z11) {
        kotlin.jvm.internal.s.i(reportStrategy, "reportStrategy");
        this.f43234a = reportStrategy;
        this.f43235b = z11;
    }

    private final void a(q40.h hVar, q40.h hVar2) {
        HashSet hashSet = new HashSet();
        Iterator<q40.c> it = hVar.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().e());
        }
        for (q40.c cVar : hVar2) {
            if (hashSet.contains(cVar.e())) {
                this.f43234a.b(cVar);
            }
        }
    }

    private final void b(t0 t0Var, t0 t0Var2) {
        i2 i2VarG = i2.g(t0Var2);
        kotlin.jvm.internal.s.h(i2VarG, "create(...)");
        int i11 = 0;
        for (Object obj : t0Var2.K0()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            d2 d2Var = (d2) obj;
            if (!d2Var.a()) {
                t0 type = d2Var.getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                if (!p60.d.g(type)) {
                    d2 d2Var2 = t0Var.K0().get(i11);
                    p40.l1 l1Var = t0Var.M0().getParameters().get(i11);
                    if (this.f43235b) {
                        q1 q1Var = this.f43234a;
                        t0 type2 = d2Var2.getType();
                        kotlin.jvm.internal.s.h(type2, "getType(...)");
                        t0 type3 = d2Var.getType();
                        kotlin.jvm.internal.s.h(type3, "getType(...)");
                        kotlin.jvm.internal.s.f(l1Var);
                        q1Var.a(i2VarG, type2, type3, l1Var);
                    }
                }
            }
            i11 = i12;
        }
    }

    private final f0 c(f0 f0Var, t1 t1Var) {
        return f0Var.S0(h(f0Var, t1Var));
    }

    private final e1 d(e1 e1Var, t1 t1Var) {
        return x0.a(e1Var) ? e1Var : h2.f(e1Var, null, h(e1Var, t1Var), 1, null);
    }

    private final e1 e(e1 e1Var, t0 t0Var) {
        e1 e1VarR = l2.r(e1Var, t0Var.N0());
        kotlin.jvm.internal.s.h(e1VarR, "makeNullableIfNeeded(...)");
        return e1VarR;
    }

    private final e1 f(e1 e1Var, t0 t0Var) {
        return d(e(e1Var, t0Var), t0Var.L0());
    }

    private final e1 g(p1 p1Var, t1 t1Var, boolean z11) {
        x1 x1VarJ = p1Var.b().j();
        kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
        return w0.m(t1Var, x1VarJ, p1Var.a(), z11, k.b.f23280b);
    }

    private final t1 h(t0 t0Var, t1 t1Var) {
        return x0.a(t0Var) ? t0Var.L0() : t1Var.j(t0Var.L0());
    }

    private final d2 j(d2 d2Var, p1 p1Var, int i11) {
        o2 o2VarP0 = d2Var.getType().P0();
        if (!g0.a(o2VarP0)) {
            e1 e1VarA = h2.a(o2VarP0);
            if (!x0.a(e1VarA) && p60.d.E(e1VarA)) {
                x1 x1VarM0 = e1VarA.M0();
                p40.h hVarH = x1VarM0.h();
                x1VarM0.getParameters().size();
                e1VarA.K0().size();
                if (!(hVarH instanceof p40.l1)) {
                    if (!(hVarH instanceof p40.k1)) {
                        e1 e1VarM = m(e1VarA, p1Var, i11);
                        b(e1VarA, e1VarM);
                        return new f2(d2Var.b(), e1VarM);
                    }
                    p40.k1 k1Var = (p40.k1) hVarH;
                    if (p1Var.d(k1Var)) {
                        this.f43234a.d(k1Var);
                        p2 p2Var = p2.INVARIANT;
                        m60.k kVar = m60.k.RECURSIVE_TYPE_ALIAS;
                        String string = k1Var.getName().toString();
                        kotlin.jvm.internal.s.h(string, "toString(...)");
                        return new f2(p2Var, m60.l.d(kVar, string));
                    }
                    List<d2> listK0 = e1VarA.K0();
                    ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listK0, 10));
                    int i12 = 0;
                    for (Object obj : listK0) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            kotlin.collections.u.x();
                        }
                        arrayList.add(l((d2) obj, p1Var, x1VarM0.getParameters().get(i12), i11 + 1));
                        i12 = i13;
                    }
                    e1 e1VarK = k(p1.f43239e.a(p1Var, k1Var, arrayList), e1VarA.L0(), e1VarA.N0(), i11 + 1, false);
                    e1 e1VarM2 = m(e1VarA, p1Var, i11);
                    if (!g0.a(e1VarK)) {
                        e1VarK = i1.j(e1VarK, e1VarM2);
                    }
                    return new f2(d2Var.b(), e1VarK);
                }
            }
        }
        return d2Var;
    }

    private final e1 k(p1 p1Var, t1 t1Var, boolean z11, int i11, boolean z12) {
        d2 d2VarL = l(new f2(p2.INVARIANT, p1Var.b().o0()), p1Var, null, i11);
        t0 type = d2VarL.getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        e1 e1VarA = h2.a(type);
        if (x0.a(e1VarA)) {
            return e1VarA;
        }
        d2VarL.b();
        a(e1VarA.getAnnotations(), u.a(t1Var));
        e1 e1VarR = l2.r(d(e1VarA, t1Var), z11);
        kotlin.jvm.internal.s.h(e1VarR, "let(...)");
        return z12 ? i1.j(e1VarR, g(p1Var, t1Var, z11)) : e1VarR;
    }

    private final d2 l(d2 d2Var, p1 p1Var, p40.l1 l1Var, int i11) {
        p2 p2VarK;
        p2 p2Var;
        p2 p2Var2;
        f43232c.b(i11, p1Var.b());
        if (d2Var.a()) {
            kotlin.jvm.internal.s.f(l1Var);
            d2 d2VarS = l2.s(l1Var);
            kotlin.jvm.internal.s.h(d2VarS, "makeStarProjection(...)");
            return d2VarS;
        }
        t0 type = d2Var.getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        d2 d2VarC = p1Var.c(type.M0());
        if (d2VarC == null) {
            return j(d2Var, p1Var, i11);
        }
        if (d2VarC.a()) {
            kotlin.jvm.internal.s.f(l1Var);
            d2 d2VarS2 = l2.s(l1Var);
            kotlin.jvm.internal.s.h(d2VarS2, "makeStarProjection(...)");
            return d2VarS2;
        }
        o2 o2VarP0 = d2VarC.getType().P0();
        p2 p2VarB = d2VarC.b();
        kotlin.jvm.internal.s.h(p2VarB, "getProjectionKind(...)");
        p2 p2VarB2 = d2Var.b();
        kotlin.jvm.internal.s.h(p2VarB2, "getProjectionKind(...)");
        if (p2VarB2 != p2VarB && p2VarB2 != (p2Var2 = p2.INVARIANT)) {
            if (p2VarB == p2Var2) {
                p2VarB = p2VarB2;
            } else {
                this.f43234a.c(p1Var.b(), l1Var, o2VarP0);
            }
        }
        if (l1Var == null || (p2VarK = l1Var.k()) == null) {
            p2VarK = p2.INVARIANT;
        }
        if (p2VarK != p2VarB && p2VarK != (p2Var = p2.INVARIANT)) {
            if (p2VarB == p2Var) {
                p2VarB = p2Var;
            } else {
                this.f43234a.c(p1Var.b(), l1Var, o2VarP0);
            }
        }
        a(type.getAnnotations(), o2VarP0.getAnnotations());
        return new f2(p2VarB, o2VarP0 instanceof f0 ? c((f0) o2VarP0, type.L0()) : f(h2.a(o2VarP0), type));
    }

    private final e1 m(e1 e1Var, p1 p1Var, int i11) {
        x1 x1VarM0 = e1Var.M0();
        List<d2> listK0 = e1Var.K0();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listK0, 10));
        int i12 = 0;
        for (Object obj : listK0) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.u.x();
            }
            d2 d2Var = (d2) obj;
            d2 d2VarL = l(d2Var, p1Var, x1VarM0.getParameters().get(i12), i11 + 1);
            if (!d2VarL.a()) {
                d2VarL = new f2(d2VarL.b(), l2.q(d2VarL.getType(), d2Var.getType().N0()));
            }
            arrayList.add(d2VarL);
            i12 = i13;
        }
        return h2.f(e1Var, arrayList, null, 2, null);
    }

    public final e1 i(p1 typeAliasExpansion, t1 attributes) {
        kotlin.jvm.internal.s.i(typeAliasExpansion, "typeAliasExpansion");
        kotlin.jvm.internal.s.i(attributes, "attributes");
        return k(typeAliasExpansion, attributes, false, 0, true);
    }
}
