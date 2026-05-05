package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v6 {
    public static p a(Object obj) {
        if (obj == null) {
            return p.f15591z;
        }
        if (obj instanceof String) {
            return new t((String) obj);
        }
        if (obj instanceof Double) {
            return new i((Double) obj);
        }
        if (obj instanceof Long) {
            return new i(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new i(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            f fVar = new f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                fVar.r(fVar.o(), a(it.next()));
            }
            return fVar;
        }
        m mVar = new m();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            p pVarA = a(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                mVar.c((String) string, pVarA);
            }
        }
        return mVar;
    }

    public static p b(b8 b8Var) {
        if (b8Var == null) {
            return p.f15590w;
        }
        int iN = b8Var.N() - 1;
        if (iN == 1) {
            return b8Var.G() ? new t(b8Var.H()) : p.P;
        }
        if (iN == 2) {
            return b8Var.K() ? new i(Double.valueOf(b8Var.L())) : new i(null);
        }
        if (iN == 3) {
            return b8Var.I() ? new g(Boolean.valueOf(b8Var.J())) : new g(null);
        }
        if (iN != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listE = b8Var.E();
        ArrayList arrayList = new ArrayList();
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(b((b8) it.next()));
        }
        return new q(b8Var.F(), arrayList);
    }
}
