package q60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.d2;
import k60.e1;
import k60.f2;
import k60.h2;
import k60.i2;
import k60.l2;
import k60.n0;
import k60.n2;
import k60.o2;
import k60.p2;
import k60.t0;
import k60.w0;
import k60.x1;
import k60.y1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import m40.j;
import p40.l1;
import x50.e;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62534a;

        static {
            int[] iArr = new int[p2.values().length];
            try {
                iArr[p2.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p2.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p2.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f62534a = iArr;
        }
    }

    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public static final class b extends y1 {
        b() {
        }

        @Override // k60.y1
        public d2 k(x1 key) {
            s.i(key, "key");
            x50.b bVar = key instanceof x50.b ? (x50.b) key : null;
            if (bVar == null) {
                return null;
            }
            return bVar.s().a() ? new f2(p2.OUT_VARIANCE, bVar.s().getType()) : bVar.s();
        }
    }

    public static final q60.a<t0> b(t0 type) {
        Object objG;
        s.i(type, "type");
        if (n0.b(type)) {
            q60.a<t0> aVarB = b(n0.c(type));
            q60.a<t0> aVarB2 = b(n0.d(type));
            return new q60.a<>(n2.b(w0.e(n0.c(aVarB.c()), n0.d(aVarB2.c())), type), n2.b(w0.e(n0.c(aVarB.d()), n0.d(aVarB2.d())), type));
        }
        x1 x1VarM0 = type.M0();
        if (e.f(type)) {
            s.g(x1VarM0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            d2 d2VarS = ((x50.b) x1VarM0).s();
            t0 type2 = d2VarS.getType();
            s.h(type2, "getType(...)");
            t0 t0VarC = c(type2, type);
            int i11 = a.f62534a[d2VarS.b().ordinal()];
            if (i11 == 2) {
                return new q60.a<>(t0VarC, p60.d.n(type).J());
            }
            if (i11 == 3) {
                e1 e1VarI = p60.d.n(type).I();
                s.h(e1VarI, "getNothingType(...)");
                return new q60.a<>(c(e1VarI, type), t0VarC);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + d2VarS);
        }
        if (type.K0().isEmpty() || type.K0().size() != x1VarM0.getParameters().size()) {
            return new q60.a<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<d2> listK0 = type.K0();
        List<l1> parameters = x1VarM0.getParameters();
        s.h(parameters, "getParameters(...)");
        for (l30.s sVar : u.u1(listK0, parameters)) {
            d2 d2Var = (d2) sVar.a();
            l1 l1Var = (l1) sVar.b();
            s.f(l1Var);
            d dVarI = i(d2Var, l1Var);
            if (d2Var.a()) {
                arrayList.add(dVarI);
                arrayList2.add(dVarI);
            } else {
                q60.a<d> aVarF = f(dVarI);
                d dVarA = aVarF.a();
                d dVarB = aVarF.b();
                arrayList.add(dVarA);
                arrayList2.add(dVarB);
            }
        }
        boolean z11 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((d) it.next()).d()) {
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            objG = p60.d.n(type).I();
            s.h(objG, "getNothingType(...)");
        } else {
            objG = g(type, arrayList);
        }
        return new q60.a<>(objG, g(type, arrayList2));
    }

    private static final t0 c(t0 t0Var, t0 t0Var2) {
        t0 t0VarQ = l2.q(t0Var, t0Var2.N0());
        s.h(t0VarQ, "makeNullableIfNeeded(...)");
        return t0VarQ;
    }

    public static final d2 d(d2 d2Var, boolean z11) {
        if (d2Var == null) {
            return null;
        }
        if (!d2Var.a()) {
            t0 type = d2Var.getType();
            s.h(type, "getType(...)");
            if (l2.c(type, q60.b.f62533a)) {
                p2 p2VarB = d2Var.b();
                s.h(p2VarB, "getProjectionKind(...)");
                return p2VarB == p2.OUT_VARIANCE ? new f2(p2VarB, b(type).d()) : z11 ? new f2(p2VarB, b(type).c()) : h(d2Var);
            }
        }
        return d2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e(o2 o2Var) {
        s.f(o2Var);
        return Boolean.valueOf(e.f(o2Var));
    }

    private static final q60.a<d> f(d dVar) {
        q60.a<t0> aVarB = b(dVar.a());
        t0 t0VarA = aVarB.a();
        t0 t0VarB = aVarB.b();
        q60.a<t0> aVarB2 = b(dVar.b());
        return new q60.a<>(new d(dVar.c(), t0VarB, aVarB2.a()), new d(dVar.c(), t0VarA, aVarB2.b()));
    }

    private static final t0 g(t0 t0Var, List<d> list) {
        t0Var.K0().size();
        list.size();
        ArrayList arrayList = new ArrayList(u.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(j((d) it.next()));
        }
        return h2.e(t0Var, arrayList, null, null, 6, null);
    }

    private static final d2 h(d2 d2Var) {
        i2 i2VarH = i2.h(new b());
        s.h(i2VarH, "create(...)");
        return i2VarH.u(d2Var);
    }

    private static final d i(d2 d2Var, l1 l1Var) {
        int i11 = a.f62534a[i2.c(l1Var.k(), d2Var).ordinal()];
        if (i11 == 1) {
            t0 type = d2Var.getType();
            s.h(type, "getType(...)");
            t0 type2 = d2Var.getType();
            s.h(type2, "getType(...)");
            return new d(l1Var, type, type2);
        }
        if (i11 == 2) {
            t0 type3 = d2Var.getType();
            s.h(type3, "getType(...)");
            e1 e1VarJ = a60.e.m(l1Var).J();
            s.h(e1VarJ, "getNullableAnyType(...)");
            return new d(l1Var, type3, e1VarJ);
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        e1 e1VarI = a60.e.m(l1Var).I();
        s.h(e1VarI, "getNothingType(...)");
        t0 type4 = d2Var.getType();
        s.h(type4, "getType(...)");
        return new d(l1Var, e1VarI, type4);
    }

    private static final d2 j(d dVar) {
        dVar.d();
        if (!s.e(dVar.a(), dVar.b())) {
            p2 p2VarK = dVar.c().k();
            p2 p2Var = p2.IN_VARIANCE;
            if (p2VarK != p2Var) {
                return (!j.o0(dVar.a()) || dVar.c().k() == p2Var) ? j.q0(dVar.b()) ? new f2(k(dVar, p2Var), dVar.a()) : new f2(k(dVar, p2.OUT_VARIANCE), dVar.b()) : new f2(k(dVar, p2.OUT_VARIANCE), dVar.b());
            }
        }
        return new f2(dVar.a());
    }

    private static final p2 k(d dVar, p2 p2Var) {
        return p2Var == dVar.c().k() ? p2.INVARIANT : p2Var;
    }
}
