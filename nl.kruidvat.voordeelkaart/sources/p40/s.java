package p40;

/* JADX INFO: compiled from: descriptorUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s {
    public static final h a(m mVar) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        m mVarB = mVar.b();
        if (mVarB != null && !(mVar instanceof n0)) {
            if (!b(mVarB)) {
                return a(mVarB);
            }
            if (mVarB instanceof h) {
                return (h) mVarB;
            }
        }
        return null;
    }

    public static final boolean b(m mVar) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        return mVar.b() instanceof n0;
    }

    public static final boolean c(z zVar) {
        k60.e1 e1VarO;
        k60.t0 t0VarD;
        k60.t0 returnType;
        kotlin.jvm.internal.s.i(zVar, "<this>");
        m mVarB = zVar.b();
        e eVar = mVarB instanceof e ? (e) mVarB : null;
        if (eVar != null) {
            e eVar2 = w50.k.g(eVar) ? eVar : null;
            if (eVar2 != null && (e1VarO = eVar2.o()) != null && (t0VarD = p60.d.D(e1VarO)) != null && (returnType = zVar.getReturnType()) != null && kotlin.jvm.internal.s.e(zVar.getName(), r60.t.f64776e) && ((p60.d.s(returnType) || p60.d.t(returnType)) && zVar.i().size() == 1)) {
                k60.t0 type = zVar.i().get(0).getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                if (kotlin.jvm.internal.s.e(p60.d.D(type), t0VarD) && zVar.u0().isEmpty() && zVar.M() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final e d(h0 h0Var, t50.c fqName, x40.b lookupLocation) {
        d60.k kVarR;
        kotlin.jvm.internal.s.i(h0Var, "<this>");
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(lookupLocation, "lookupLocation");
        if (fqName.c()) {
            return null;
        }
        h hVarG = h0Var.p0(fqName.d()).m().g(fqName.f(), lookupLocation);
        e eVar = hVarG instanceof e ? (e) hVarG : null;
        if (eVar != null) {
            return eVar;
        }
        e eVarD = d(h0Var, fqName.d(), lookupLocation);
        h hVarG2 = (eVarD == null || (kVarR = eVarD.R()) == null) ? null : kVarR.g(fqName.f(), lookupLocation);
        if (hVarG2 instanceof e) {
            return (e) hVarG2;
        }
        return null;
    }
}
