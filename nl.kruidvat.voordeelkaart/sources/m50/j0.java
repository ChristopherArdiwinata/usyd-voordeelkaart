package m50;

import java.util.Iterator;
import java.util.List;
import k60.j2;
import l50.t1;
import o40.c;

/* JADX INFO: compiled from: typeSignatureMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 {
    public static final <T> T a(t<T> tVar, T possiblyPrimitiveType, boolean z11) {
        kotlin.jvm.internal.s.i(tVar, "<this>");
        kotlin.jvm.internal.s.i(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z11 ? tVar.c(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    public static final <T> T b(j2 j2Var, o60.i type, t<T> typeFactory, i0 mode) {
        List<c.a> listI;
        kotlin.jvm.internal.s.i(j2Var, "<this>");
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(typeFactory, "typeFactory");
        kotlin.jvm.internal.s.i(mode, "mode");
        o60.p pVarQ0 = j2Var.Q0(type);
        if (!j2Var.O(pVarQ0)) {
            return null;
        }
        m40.m mVarT = j2Var.t(pVarQ0);
        if (mVarT != null) {
            return (T) a(typeFactory, typeFactory.b(mVarT), j2Var.P(type) || t1.c(j2Var, type));
        }
        m40.m mVarD0 = j2Var.D0(pVarQ0);
        if (mVarD0 != null) {
            return typeFactory.a('[' + b60.e.c(mVarD0).d());
        }
        if (j2Var.Q(pVarQ0)) {
            t50.d dVarJ0 = j2Var.j0(pVarQ0);
            t50.b bVarN = dVarJ0 != null ? o40.c.f56150a.n(dVarJ0) : null;
            if (bVarN != null) {
                if (!mode.a() && ((listI = o40.c.f56150a.i()) == null || !listI.isEmpty())) {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.s.e(((c.a) it.next()).d(), bVarN)) {
                            return null;
                        }
                    }
                }
                String strH = b60.d.h(bVarN);
                kotlin.jvm.internal.s.h(strH, "internalNameByClassId(...)");
                return typeFactory.e(strH);
            }
        }
        return null;
    }
}
