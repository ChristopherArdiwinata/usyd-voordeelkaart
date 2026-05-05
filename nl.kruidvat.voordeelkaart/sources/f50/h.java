package f50;

import d60.k;
import h50.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import k60.t0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.g1;
import p40.s1;
import s40.u0;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static final List<s1> a(Collection<? extends t0> newValueParameterTypes, Collection<? extends s1> oldValueParameters, p40.a aVar) {
        s.i(newValueParameterTypes, "newValueParameterTypes");
        s.i(oldValueParameters, "oldValueParameters");
        p40.a newOwner = aVar;
        s.i(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List<l30.s> listU1 = u.u1(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(u.y(listU1, 10));
        for (l30.s sVar : listU1) {
            t0 t0Var = (t0) sVar.a();
            s1 s1Var = (s1) sVar.b();
            int index = s1Var.getIndex();
            q40.h annotations = s1Var.getAnnotations();
            t50.f name = s1Var.getName();
            s.h(name, "getName(...)");
            boolean zY0 = s1Var.y0();
            boolean zM0 = s1Var.m0();
            boolean zL0 = s1Var.l0();
            t0 t0VarK = s1Var.q0() != null ? a60.e.s(newOwner).f().k(t0Var) : null;
            g1 g1VarG = s1Var.g();
            s.h(g1VarG, "getSource(...)");
            arrayList.add(new u0(newOwner, null, index, annotations, name, t0Var, zY0, zM0, zL0, t0VarK, g1VarG));
            newOwner = aVar;
        }
        return arrayList;
    }

    public static final z0 b(p40.e eVar) {
        s.i(eVar, "<this>");
        p40.e eVarX = a60.e.x(eVar);
        if (eVarX == null) {
            return null;
        }
        k kVarI0 = eVarX.i0();
        z0 z0Var = kVarI0 instanceof z0 ? (z0) kVarI0 : null;
        return z0Var == null ? b(eVarX) : z0Var;
    }
}
