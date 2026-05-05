package g60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p40.q1;

/* JADX INFO: compiled from: ValueClassUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 {
    public static final <T extends o60.j> q1<T> a(o50.c cVar, boolean z11, q50.d nameResolver, q50.h typeTable, z30.l<? super o50.r, ? extends T> typeDeserializer, z30.l<? super t50.f, ? extends T> typeOfPublicProperty) {
        T tInvoke;
        kotlin.jvm.internal.s.i(cVar, "<this>");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        kotlin.jvm.internal.s.i(typeDeserializer, "typeDeserializer");
        kotlin.jvm.internal.s.i(typeOfPublicProperty, "typeOfPublicProperty");
        if (cVar.f1()) {
            t50.f fVarB = m0.b(nameResolver, cVar.H0());
            o50.r rVarI = q50.g.i(cVar, typeTable);
            if ((rVarI != null && (tInvoke = typeDeserializer.invoke(rVarI)) != null) || (tInvoke = typeOfPublicProperty.invoke(fVarB)) != null) {
                return new p40.a0(fVarB, tInvoke);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + m0.b(nameResolver, cVar.D0()) + " with property " + fVarB).toString());
        }
        if (!z11 || !q50.b.f62482k.d(cVar.C0()).booleanValue()) {
            return null;
        }
        List<o50.e> listS0 = cVar.s0();
        kotlin.jvm.internal.s.h(listS0, "getConstructorList(...)");
        Iterator<T> it = listS0.iterator();
        boolean z12 = false;
        Object obj = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (!q50.b.f62485n.d(((o50.e) next).O()).booleanValue()) {
                    if (z12) {
                        break;
                    }
                    z12 = true;
                    obj = next;
                }
            } else if (!z12) {
                break;
            }
        }
        obj = null;
        o50.e eVar = (o50.e) obj;
        if (eVar == null) {
            return null;
        }
        List<o50.v> listR = eVar.R();
        kotlin.jvm.internal.s.h(listR, "getValueParameterList(...)");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listR, 10));
        for (o50.v vVar : listR) {
            t50.f fVarB2 = m0.b(nameResolver, vVar.O());
            kotlin.jvm.internal.s.f(vVar);
            arrayList.add(l30.z.a(fVarB2, typeDeserializer.invoke(q50.g.r(vVar, typeTable))));
        }
        return new p40.i0(arrayList);
    }
}
