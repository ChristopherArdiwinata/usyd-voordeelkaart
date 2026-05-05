package m40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.d2;
import k60.e1;
import k60.p2;
import k60.t1;
import k60.w0;
import k60.x1;
import kotlin.collections.u;
import p40.e0;
import p40.g1;
import s40.g0;
import s40.t0;

/* JADX INFO: compiled from: suspendFunctionTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g0 f49311a;

    static {
        s40.p pVar = new s40.p(m60.l.f49483a.i(), p.f49251s);
        p40.f fVar = p40.f.INTERFACE;
        t50.f fVarF = p.f49255w.f();
        g1 g1Var = g1.f60915a;
        j60.n nVar = j60.f.f41432e;
        g0 g0Var = new g0(pVar, fVar, false, false, fVarF, g1Var, nVar);
        g0Var.L0(e0.ABSTRACT);
        g0Var.N0(p40.t.f60943e);
        g0Var.M0(u.e(t0.Q0(g0Var, q40.h.f62446x0.b(), false, p2.IN_VARIANCE, t50.f.i("T"), 0, nVar)));
        g0Var.J0();
        f49311a = g0Var;
    }

    public static final e1 a(k60.t0 suspendFunType) {
        kotlin.jvm.internal.s.i(suspendFunType, "suspendFunType");
        i.s(suspendFunType);
        j jVarN = p60.d.n(suspendFunType);
        q40.h annotations = suspendFunType.getAnnotations();
        k60.t0 t0VarK = i.k(suspendFunType);
        List<k60.t0> listE = i.e(suspendFunType);
        List<d2> listM = i.m(suspendFunType);
        ArrayList arrayList = new ArrayList(u.y(listM, 10));
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(((d2) it.next()).getType());
        }
        t1 t1VarK = t1.f43260b.k();
        x1 x1VarJ = f49311a.j();
        kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
        List listQ0 = u.Q0(arrayList, w0.k(t1VarK, x1VarJ, u.e(p60.d.d(i.l(suspendFunType))), false, null, 16, null));
        e1 e1VarJ = p60.d.n(suspendFunType).J();
        kotlin.jvm.internal.s.h(e1VarJ, "getNullableAnyType(...)");
        return i.b(jVarN, annotations, t0VarK, listE, listQ0, null, e1VarJ, (128 & 128) != 0 ? false : false).Q0(suspendFunType.N0());
    }
}
