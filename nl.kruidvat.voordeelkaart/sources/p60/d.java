package p60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k60.d2;
import k60.e1;
import k60.f2;
import k60.h2;
import k60.k0;
import k60.l2;
import k60.n1;
import k60.n2;
import k60.o2;
import k60.p2;
import k60.t0;
import k60.u1;
import k60.w0;
import k60.x1;
import k60.z;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.IndexedValue;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import m40.j;
import p40.e;
import p40.f;
import p40.i;
import p40.k1;
import p40.l1;
import q40.h;
import z30.l;

/* JADX INFO: compiled from: TypeUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final t0 A(t0 t0Var) {
        s.i(t0Var, "<this>");
        t0 t0VarN = l2.n(t0Var);
        s.h(t0VarN, "makeNotNullable(...)");
        return t0VarN;
    }

    public static final t0 B(t0 t0Var) {
        s.i(t0Var, "<this>");
        t0 t0VarO = l2.o(t0Var);
        s.h(t0VarO, "makeNullable(...)");
        return t0VarO;
    }

    public static final t0 C(t0 t0Var, h newAnnotations) {
        s.i(t0Var, "<this>");
        s.i(newAnnotations, "newAnnotations");
        return (t0Var.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? t0Var : t0Var.P0().S0(u1.a(t0Var.L0(), newAnnotations));
    }

    public static final t0 D(t0 t0Var) {
        o2 o2VarF;
        s.i(t0Var, "<this>");
        o2 o2VarP0 = t0Var.P0();
        if (o2VarP0 instanceof k0) {
            k0 k0Var = (k0) o2VarP0;
            e1 e1VarU0 = k0Var.U0();
            if (!e1VarU0.M0().getParameters().isEmpty() && e1VarU0.M0().h() != null) {
                List<l1> parameters = e1VarU0.M0().getParameters();
                s.h(parameters, "getParameters(...)");
                ArrayList arrayList = new ArrayList(u.y(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new k60.l1((l1) it.next()));
                }
                e1VarU0 = h2.f(e1VarU0, arrayList, null, 2, null);
            }
            e1 e1VarV0 = k0Var.V0();
            if (!e1VarV0.M0().getParameters().isEmpty() && e1VarV0.M0().h() != null) {
                List<l1> parameters2 = e1VarV0.M0().getParameters();
                s.h(parameters2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(u.y(parameters2, 10));
                Iterator<T> it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new k60.l1((l1) it2.next()));
                }
                e1VarV0 = h2.f(e1VarV0, arrayList2, null, 2, null);
            }
            o2VarF = w0.e(e1VarU0, e1VarV0);
        } else {
            if (!(o2VarP0 instanceof e1)) {
                throw new NoWhenBranchMatchedException();
            }
            e1 e1Var = (e1) o2VarP0;
            boolean zIsEmpty = e1Var.M0().getParameters().isEmpty();
            o2VarF = e1Var;
            if (!zIsEmpty) {
                p40.h hVarH = e1Var.M0().h();
                o2VarF = e1Var;
                if (hVarH != null) {
                    List<l1> parameters3 = e1Var.M0().getParameters();
                    s.h(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(u.y(parameters3, 10));
                    Iterator<T> it3 = parameters3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new k60.l1((l1) it3.next()));
                    }
                    o2VarF = h2.f(e1Var, arrayList3, null, 2, null);
                }
            }
        }
        return n2.b(o2VarF, o2VarP0);
    }

    public static final boolean E(t0 t0Var) {
        s.i(t0Var, "<this>");
        return e(t0Var, c.f61094a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(o2 it) {
        s.i(it, "it");
        p40.h hVarH = it.M0().h();
        if (hVarH != null) {
            return (hVarH instanceof k1) || (hVarH instanceof l1);
        }
        return false;
    }

    public static final d2 d(t0 t0Var) {
        s.i(t0Var, "<this>");
        return new f2(t0Var);
    }

    public static final boolean e(t0 t0Var, l<? super o2, Boolean> predicate) {
        s.i(t0Var, "<this>");
        s.i(predicate, "predicate");
        return l2.c(t0Var, predicate);
    }

    private static final boolean f(t0 t0Var, x1 x1Var, Set<? extends l1> set) {
        boolean zF;
        if (s.e(t0Var.M0(), x1Var)) {
            return true;
        }
        p40.h hVarH = t0Var.M0().h();
        i iVar = hVarH instanceof i ? (i) hVarH : null;
        List<l1> listP = iVar != null ? iVar.p() : null;
        Iterable<IndexedValue> iterableS1 = u.s1(t0Var.K0());
        if ((iterableS1 instanceof Collection) && ((Collection) iterableS1).isEmpty()) {
            return false;
        }
        for (IndexedValue indexedValue : iterableS1) {
            int index = indexedValue.getIndex();
            d2 d2Var = (d2) indexedValue.b();
            l1 l1Var = listP != null ? (l1) u.v0(listP, index) : null;
            if ((l1Var == null || set == null || !set.contains(l1Var)) && !d2Var.a()) {
                t0 type = d2Var.getType();
                s.h(type, "getType(...)");
                zF = f(type, x1Var, set);
            } else {
                zF = false;
            }
            if (zF) {
                return true;
            }
        }
        return false;
    }

    public static final boolean g(t0 t0Var) {
        s.i(t0Var, "<this>");
        return e(t0Var, b.f61093a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(o2 it) {
        s.i(it, "it");
        p40.h hVarH = it.M0().h();
        if (hVarH != null) {
            return x(hVarH);
        }
        return false;
    }

    public static final boolean i(t0 t0Var) {
        s.i(t0Var, "<this>");
        return l2.c(t0Var, a.f61092a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean j(o2 o2Var) {
        return Boolean.valueOf(l2.m(o2Var));
    }

    public static final d2 k(t0 type, p2 projectionKind, l1 l1Var) {
        s.i(type, "type");
        s.i(projectionKind, "projectionKind");
        if ((l1Var != null ? l1Var.k() : null) == projectionKind) {
            projectionKind = p2.INVARIANT;
        }
        return new f2(projectionKind, type);
    }

    public static final Set<l1> l(t0 t0Var, Set<? extends l1> set) {
        s.i(t0Var, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m(t0Var, t0Var, linkedHashSet, set);
        return linkedHashSet;
    }

    private static final void m(t0 t0Var, t0 t0Var2, Set<l1> set, Set<? extends l1> set2) {
        p40.h hVarH = t0Var.M0().h();
        if (hVarH instanceof l1) {
            if (!s.e(t0Var.M0(), t0Var2.M0())) {
                set.add(hVarH);
                return;
            }
            for (t0 t0Var3 : ((l1) hVarH).getUpperBounds()) {
                s.f(t0Var3);
                m(t0Var3, t0Var2, set, set2);
            }
            return;
        }
        p40.h hVarH2 = t0Var.M0().h();
        i iVar = hVarH2 instanceof i ? (i) hVarH2 : null;
        List<l1> listP = iVar != null ? iVar.p() : null;
        int i11 = 0;
        for (d2 d2Var : t0Var.K0()) {
            int i12 = i11 + 1;
            l1 l1Var = listP != null ? (l1) u.v0(listP, i11) : null;
            if ((l1Var == null || set2 == null || !set2.contains(l1Var)) && !d2Var.a() && !u.h0(set, d2Var.getType().M0().h()) && !s.e(d2Var.getType().M0(), t0Var2.M0())) {
                t0 type = d2Var.getType();
                s.h(type, "getType(...)");
                m(type, t0Var2, set, set2);
            }
            i11 = i12;
        }
    }

    public static final j n(t0 t0Var) {
        s.i(t0Var, "<this>");
        j jVarF = t0Var.M0().f();
        s.h(jVarF, "getBuiltIns(...)");
        return jVarF;
    }

    public static final t0 o(l1 l1Var) {
        Object obj;
        s.i(l1Var, "<this>");
        List<t0> upperBounds = l1Var.getUpperBounds();
        s.h(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<t0> upperBounds2 = l1Var.getUpperBounds();
        s.h(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            p40.h hVarH = ((t0) next).M0().h();
            e eVar = hVarH instanceof e ? (e) hVarH : null;
            if (eVar != null && eVar.getKind() != f.INTERFACE && eVar.getKind() != f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        t0 t0Var = (t0) obj;
        if (t0Var != null) {
            return t0Var;
        }
        List<t0> upperBounds3 = l1Var.getUpperBounds();
        s.h(upperBounds3, "getUpperBounds(...)");
        Object objS0 = u.s0(upperBounds3);
        s.h(objS0, "first(...)");
        return (t0) objS0;
    }

    public static final boolean p(l1 typeParameter) {
        s.i(typeParameter, "typeParameter");
        return r(typeParameter, null, null, 6, null);
    }

    public static final boolean q(l1 typeParameter, x1 x1Var, Set<? extends l1> set) {
        s.i(typeParameter, "typeParameter");
        List<t0> upperBounds = typeParameter.getUpperBounds();
        s.h(upperBounds, "getUpperBounds(...)");
        if (upperBounds != null && upperBounds.isEmpty()) {
            return false;
        }
        for (t0 t0Var : upperBounds) {
            s.f(t0Var);
            if (f(t0Var, typeParameter.o().M0(), set) && (x1Var == null || s.e(t0Var.M0(), x1Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean r(l1 l1Var, x1 x1Var, Set set, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            x1Var = null;
        }
        if ((i11 & 4) != 0) {
            set = null;
        }
        return q(l1Var, x1Var, set);
    }

    public static final boolean s(t0 t0Var) {
        s.i(t0Var, "<this>");
        return j.g0(t0Var);
    }

    public static final boolean t(t0 t0Var) {
        s.i(t0Var, "<this>");
        return j.o0(t0Var);
    }

    public static final boolean u(t0 t0Var) {
        s.i(t0Var, "<this>");
        if (t0Var instanceof k60.e) {
            return true;
        }
        return (t0Var instanceof z) && (((z) t0Var).Y0() instanceof k60.e);
    }

    public static final boolean v(t0 t0Var) {
        s.i(t0Var, "<this>");
        if (t0Var instanceof n1) {
            return true;
        }
        return (t0Var instanceof z) && (((z) t0Var).Y0() instanceof n1);
    }

    public static final boolean w(t0 t0Var, t0 superType) {
        s.i(t0Var, "<this>");
        s.i(superType, "superType");
        return l60.e.f46344a.c(t0Var, superType);
    }

    public static final boolean x(p40.h hVar) {
        s.i(hVar, "<this>");
        return (hVar instanceof l1) && (((l1) hVar).b() instanceof k1);
    }

    public static final boolean y(t0 t0Var) {
        s.i(t0Var, "<this>");
        return l2.m(t0Var);
    }

    public static final boolean z(t0 type) {
        s.i(type, "type");
        return (type instanceof m60.i) && ((m60.i) type).W0().c();
    }
}
