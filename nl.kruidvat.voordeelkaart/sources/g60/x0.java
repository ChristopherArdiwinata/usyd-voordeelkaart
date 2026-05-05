package g60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k60.d2;
import k60.e1;
import k60.f2;
import k60.i1;
import k60.j1;
import k60.p2;
import k60.s1;
import k60.t1;
import k60.x1;
import k60.z;
import o50.r;
import p40.k1;
import p40.l1;

/* JADX INFO: compiled from: TypeDeserializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f31451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0 f31452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f31454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z30.l<Integer, p40.h> f31455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z30.l<Integer, p40.h> f31456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, l1> f31457g;

    public x0(p c11, x0 x0Var, List<o50.t> typeParameterProtos, String debugName, String containerPresentableName) {
        Map<Integer, l1> linkedHashMap;
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.s.i(debugName, "debugName");
        kotlin.jvm.internal.s.i(containerPresentableName, "containerPresentableName");
        this.f31451a = c11;
        this.f31452b = x0Var;
        this.f31453c = debugName;
        this.f31454d = containerPresentableName;
        this.f31455e = c11.h().i(new s0(this));
        this.f31456f = c11.h().i(new t0(this));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = kotlin.collections.r0.i();
        } else {
            linkedHashMap = new LinkedHashMap<>();
            int i11 = 0;
            for (o50.t tVar : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(tVar.I()), new i60.r0(this.f31451a, tVar, i11));
                i11++;
            }
        }
        this.f31457g = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(o50.r it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.h f(x0 x0Var, int i11) {
        return x0Var.g(i11);
    }

    private final p40.h g(int i11) {
        t50.b bVarA = m0.a(this.f31451a.g(), i11);
        return bVarA.i() ? this.f31451a.c().b(bVarA) : p40.y.c(this.f31451a.c().q(), bVarA);
    }

    private final e1 h(int i11) {
        if (m0.a(this.f31451a.g(), i11).i()) {
            return this.f31451a.c().o().a();
        }
        return null;
    }

    private final p40.h i(int i11) {
        t50.b bVarA = m0.a(this.f31451a.g(), i11);
        if (bVarA.i()) {
            return null;
        }
        return p40.y.f(this.f31451a.c().q(), bVarA);
    }

    private final e1 j(k60.t0 t0Var, k60.t0 t0Var2) {
        m40.j jVarN = p60.d.n(t0Var);
        q40.h annotations = t0Var.getAnnotations();
        k60.t0 t0VarK = m40.i.k(t0Var);
        List<k60.t0> listE = m40.i.e(t0Var);
        List listK0 = kotlin.collections.u.k0(m40.i.m(t0Var), 1);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listK0, 10));
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            arrayList.add(((d2) it.next()).getType());
        }
        return m40.i.b(jVarN, annotations, t0VarK, listE, arrayList, null, t0Var2, true).Q0(t0Var.N0());
    }

    private final e1 k(t1 t1Var, x1 x1Var, List<? extends d2> list, boolean z11) {
        List<? extends d2> list2;
        e1 e1VarL;
        int size;
        int size2 = x1Var.getParameters().size() - list.size();
        if (size2 != 0) {
            e1VarL = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                x1 x1VarJ = x1Var.f().Y(size).j();
                kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
                list2 = list;
                e1VarL = k60.w0.k(t1Var, x1VarJ, list2, z11, null, 16, null);
            } else {
                list2 = list;
            }
        } else {
            list2 = list;
            e1VarL = l(t1Var, x1Var, list2, z11);
        }
        return e1VarL == null ? m60.l.f49483a.f(m60.k.INCONSISTENT_SUSPEND_FUNCTION, list2, x1Var, new String[0]) : e1VarL;
    }

    private final e1 l(t1 t1Var, x1 x1Var, List<? extends d2> list, boolean z11) {
        e1 e1VarK = k60.w0.k(t1Var, x1Var, list, z11, null, 16, null);
        if (m40.i.q(e1VarK)) {
            return t(e1VarK);
        }
        return null;
    }

    private final l1 n(int i11) {
        l1 l1Var = this.f31457g.get(Integer.valueOf(i11));
        if (l1Var != null) {
            return l1Var;
        }
        x0 x0Var = this.f31452b;
        if (x0Var != null) {
            return x0Var.n(i11);
        }
        return null;
    }

    private static final List<r.b> p(o50.r rVar, x0 x0Var) {
        List<r.b> listR = rVar.R();
        kotlin.jvm.internal.s.h(listR, "getArgumentList(...)");
        o50.r rVarK = q50.g.k(rVar, x0Var.f31451a.j());
        List<r.b> listP = rVarK != null ? p(rVarK, x0Var) : null;
        if (listP == null) {
            listP = kotlin.collections.u.n();
        }
        return kotlin.collections.u.P0(listR, listP);
    }

    public static /* synthetic */ e1 q(x0 x0Var, o50.r rVar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return x0Var.o(rVar, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(x0 x0Var, o50.r rVar) {
        return x0Var.f31451a.c().d().e(rVar, x0Var.f31451a.g());
    }

    private final t1 s(List<? extends s1> list, q40.h hVar, x1 x1Var, p40.m mVar) {
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((s1) it.next()).a(hVar, x1Var, mVar));
        }
        return t1.f43260b.j(kotlin.collections.u.A(arrayList));
    }

    private final e1 t(k60.t0 t0Var) {
        k60.t0 type;
        d2 d2Var = (d2) kotlin.collections.u.G0(m40.i.m(t0Var));
        if (d2Var == null || (type = d2Var.getType()) == null) {
            return null;
        }
        p40.h hVarH = type.M0().h();
        t50.c cVarO = hVarH != null ? a60.e.o(hVarH) : null;
        if (type.K0().size() != 1 || (!kotlin.jvm.internal.s.e(cVarO, m40.p.f49255w) && !kotlin.jvm.internal.s.e(cVarO, y0.f31464a))) {
            return (e1) t0Var;
        }
        k60.t0 type2 = ((d2) kotlin.collections.u.T0(type.K0())).getType();
        kotlin.jvm.internal.s.h(type2, "getType(...)");
        p40.m mVarE = this.f31451a.e();
        p40.a aVar = mVarE instanceof p40.a ? (p40.a) mVarE : null;
        return kotlin.jvm.internal.s.e(aVar != null ? a60.e.k(aVar) : null, r0.f31432a) ? j(t0Var, type2) : j(t0Var, type2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.h v(x0 x0Var, int i11) {
        return x0Var.i(i11);
    }

    private final d2 w(l1 l1Var, r.b bVar) {
        if (bVar.r() == r.b.c.STAR) {
            return l1Var == null ? new j1(this.f31451a.c().q().f()) : new k60.l1(l1Var);
        }
        p0 p0Var = p0.f31418a;
        r.b.c cVarR = bVar.r();
        kotlin.jvm.internal.s.h(cVarR, "getProjection(...)");
        p2 p2VarC = p0Var.c(cVarR);
        o50.r rVarQ = q50.g.q(bVar, this.f31451a.j());
        return rVarQ == null ? new f2(m60.l.d(m60.k.NO_RECORDED_TYPE, bVar.toString())) : new f2(p2VarC, u(rVarQ));
    }

    private final x1 x(o50.r rVar) {
        p40.h hVarInvoke;
        Object next;
        if (rVar.h0()) {
            hVarInvoke = this.f31455e.invoke(Integer.valueOf(rVar.S()));
            if (hVarInvoke == null) {
                hVarInvoke = y(this, rVar, rVar.S());
            }
        } else if (rVar.q0()) {
            hVarInvoke = n(rVar.d0());
            if (hVarInvoke == null) {
                return m60.l.f49483a.e(m60.k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(rVar.d0()), this.f31454d);
            }
        } else if (rVar.r0()) {
            String string = this.f31451a.g().getString(rVar.e0());
            Iterator<T> it = m().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.s.e(((l1) next).getName().b(), string)) {
                    break;
                }
            }
            hVarInvoke = (l1) next;
            if (hVarInvoke == null) {
                return m60.l.f49483a.e(m60.k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, this.f31451a.e().toString());
            }
        } else {
            if (!rVar.p0()) {
                return m60.l.f49483a.e(m60.k.UNKNOWN_TYPE, new String[0]);
            }
            hVarInvoke = this.f31456f.invoke(Integer.valueOf(rVar.c0()));
            if (hVarInvoke == null) {
                hVarInvoke = y(this, rVar, rVar.c0());
            }
        }
        x1 x1VarJ = hVarInvoke.j();
        kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
        return x1VarJ;
    }

    private static final p40.e y(x0 x0Var, o50.r rVar, int i11) {
        t50.b bVarA = m0.a(x0Var.f31451a.g(), i11);
        List<Integer> listA0 = w60.k.a0(w60.k.R(w60.k.n(rVar, new v0(x0Var)), w0.f31449a));
        int iB = w60.k.B(w60.k.n(bVarA, new kotlin.jvm.internal.f0() { // from class: g60.x0.a
            @Override // kotlin.jvm.internal.f0, g40.n
            public Object get(Object obj) {
                return ((t50.b) obj).e();
            }
        }));
        while (listA0.size() < iB) {
            listA0.add(0);
        }
        return x0Var.f31451a.c().r().d(bVarA, listA0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o50.r z(x0 x0Var, o50.r it) {
        kotlin.jvm.internal.s.i(it, "it");
        return q50.g.k(it, x0Var.f31451a.j());
    }

    public final List<l1> m() {
        return kotlin.collections.u.k1(this.f31457g.values());
    }

    public final e1 o(o50.r proto, boolean z11) {
        e1 e1VarC;
        e1 e1VarJ;
        kotlin.jvm.internal.s.i(proto, "proto");
        e1 e1VarH = proto.h0() ? h(proto.S()) : proto.p0() ? h(proto.c0()) : null;
        if (e1VarH != null) {
            return e1VarH;
        }
        x1 x1VarX = x(proto);
        if (m60.l.m(x1VarX.h())) {
            return m60.l.f49483a.c(m60.k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, x1VarX, x1VarX.toString());
        }
        i60.a aVar = new i60.a(this.f31451a.h(), new u0(this, proto));
        t1 t1VarS = s(this.f31451a.c().v(), aVar, x1VarX, this.f31451a.e());
        List<r.b> listP = p(proto, this);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listP, 10));
        int i11 = 0;
        for (Object obj : listP) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            List<l1> parameters = x1VarX.getParameters();
            kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
            arrayList.add(w((l1) kotlin.collections.u.v0(parameters, i11), (r.b) obj));
            i11 = i12;
        }
        List<? extends d2> listK1 = kotlin.collections.u.k1(arrayList);
        p40.h hVarH = x1VarX.h();
        if (z11 && (hVarH instanceof k1)) {
            e1 e1VarC2 = k60.w0.c((k1) hVarH, listK1);
            e1VarC = e1VarC2.Q0(k60.x0.b(e1VarC2) || proto.Z()).S0(s(this.f31451a.c().v(), q40.h.f62446x0.a(kotlin.collections.u.N0(aVar, e1VarC2.getAnnotations())), x1VarX, this.f31451a.e()));
        } else if (q50.b.f62472a.d(proto.V()).booleanValue()) {
            e1VarC = k(t1VarS, x1VarX, listK1, proto.Z());
        } else {
            e1 e1VarK = k60.w0.k(t1VarS, x1VarX, listK1, proto.Z(), null, 16, null);
            if (q50.b.f62473b.d(proto.V()).booleanValue()) {
                e1VarC = z.a.c(k60.z.f43303d, e1VarK, true, false, 4, null);
                if (e1VarC == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + e1VarK + '\'').toString());
                }
            } else {
                e1VarC = e1VarK;
            }
        }
        o50.r rVarA = q50.g.a(proto, this.f31451a.j());
        return (rVarA == null || (e1VarJ = i1.j(e1VarC, o(rVarA, false))) == null) ? e1VarC : e1VarJ;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f31453c);
        if (this.f31452b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f31452b.f31453c;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public final k60.t0 u(o50.r proto) {
        kotlin.jvm.internal.s.i(proto, "proto");
        if (!proto.j0()) {
            return o(proto, true);
        }
        String string = this.f31451a.g().getString(proto.W());
        e1 e1VarQ = q(this, proto, false, 2, null);
        o50.r rVarF = q50.g.f(proto, this.f31451a.j());
        kotlin.jvm.internal.s.f(rVarF);
        return this.f31451a.c().m().a(proto, string, e1VarQ, q(this, rVarF, false, 2, null));
    }
}
