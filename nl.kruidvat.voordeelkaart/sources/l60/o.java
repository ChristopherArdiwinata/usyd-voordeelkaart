package l60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.d2;
import k60.e1;
import k60.i2;
import k60.o2;
import k60.p2;
import k60.t0;
import k60.w0;
import k60.y1;
import l60.f;
import p40.l1;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o {
    private static final List<d2> a(o2 o2Var, o60.b bVar) {
        if (o2Var.K0().size() != o2Var.M0().getParameters().size()) {
            return null;
        }
        List<d2> listK0 = o2Var.K0();
        if (listK0 == null || !listK0.isEmpty()) {
            Iterator<T> it = listK0.iterator();
            while (it.hasNext()) {
                if (((d2) it.next()).b() != p2.INVARIANT) {
                    List<l1> parameters = o2Var.M0().getParameters();
                    kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
                    List<l30.s> listU1 = kotlin.collections.u.u1(listK0, parameters);
                    ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listU1, 10));
                    for (l30.s sVar : listU1) {
                        d2 d2VarD = (d2) sVar.a();
                        l1 l1Var = (l1) sVar.b();
                        if (d2VarD.b() != p2.INVARIANT) {
                            o2 o2VarP0 = (d2VarD.a() || d2VarD.b() != p2.IN_VARIANCE) ? null : d2VarD.getType().P0();
                            kotlin.jvm.internal.s.f(l1Var);
                            d2VarD = p60.d.d(new i(bVar, o2VarP0, d2VarD, l1Var));
                        }
                        arrayList.add(d2VarD);
                    }
                    i2 i2VarC = y1.f43300c.b(o2Var.M0(), arrayList).c();
                    int size = listK0.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        d2 d2Var = listK0.get(i11);
                        d2 d2Var2 = (d2) arrayList.get(i11);
                        if (d2Var.b() != p2.INVARIANT) {
                            List<t0> upperBounds = o2Var.M0().getParameters().get(i11).getUpperBounds();
                            kotlin.jvm.internal.s.h(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(f.a.f46345a.a(i2VarC.o((t0) it2.next(), p2.INVARIANT).P0()));
                            }
                            if (!d2Var.a() && d2Var.b() == p2.OUT_VARIANCE) {
                                arrayList2.add(f.a.f46345a.a(d2Var.getType().P0()));
                            }
                            t0 type = d2Var2.getType();
                            kotlin.jvm.internal.s.g(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((i) type).M0().o(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    public static final e1 b(e1 type, o60.b status) {
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(status, "status");
        List<d2> listA = a(type, status);
        if (listA != null) {
            return c(type, listA);
        }
        return null;
    }

    private static final e1 c(o2 o2Var, List<? extends d2> list) {
        return w0.k(o2Var.L0(), o2Var.M0(), list, o2Var.N0(), null, 16, null);
    }
}
