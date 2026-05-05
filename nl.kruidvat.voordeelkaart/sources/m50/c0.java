package m50;

import java.util.Iterator;
import java.util.List;
import k60.t0;
import m40.p;
import m50.s;
import p40.b1;
import p40.f1;
import p40.s1;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {
    private static final void a(StringBuilder sb2, t0 t0Var) {
        sb2.append(g(t0Var));
    }

    public static final String b(p40.z zVar, boolean z11, boolean z12) {
        String strB;
        kotlin.jvm.internal.s.i(zVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z12) {
            if (zVar instanceof p40.l) {
                strB = "<init>";
            } else {
                strB = zVar.getName().b();
                kotlin.jvm.internal.s.h(strB, "asString(...)");
            }
            sb2.append(strB);
        }
        sb2.append("(");
        b1 b1VarM = zVar.M();
        if (b1VarM != null) {
            t0 type = b1VarM.getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            a(sb2, type);
        }
        Iterator<s1> it = zVar.i().iterator();
        while (it.hasNext()) {
            t0 type2 = it.next().getType();
            kotlin.jvm.internal.s.h(type2, "getType(...)");
            a(sb2, type2);
        }
        sb2.append(")");
        if (z11) {
            if (j.c(zVar)) {
                sb2.append("V");
            } else {
                t0 returnType = zVar.getReturnType();
                kotlin.jvm.internal.s.f(returnType);
                a(sb2, returnType);
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ String c(p40.z zVar, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        return b(zVar, z11, z12);
    }

    public static final String d(p40.a aVar) {
        kotlin.jvm.internal.s.i(aVar, "<this>");
        f0 f0Var = f0.f49353a;
        if (w50.i.E(aVar)) {
            return null;
        }
        p40.m mVarB = aVar.b();
        p40.e eVar = mVarB instanceof p40.e ? (p40.e) mVarB : null;
        if (eVar == null || eVar.getName().j()) {
            return null;
        }
        p40.a aVarA = aVar.a();
        f1 f1Var = aVarA instanceof f1 ? (f1) aVarA : null;
        if (f1Var == null) {
            return null;
        }
        return b0.a(f0Var, eVar, c(f1Var, false, false, 3, null));
    }

    public static final boolean e(p40.a f11) {
        p40.z zVarL;
        kotlin.jvm.internal.s.i(f11, "f");
        if (!(f11 instanceof p40.z)) {
            return false;
        }
        p40.z zVar = (p40.z) f11;
        if (kotlin.jvm.internal.s.e(zVar.getName().b(), "remove") && zVar.i().size() == 1 && !d50.t0.n((p40.b) f11)) {
            List<s1> listI = zVar.a().i();
            kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
            t0 type = ((s1) kotlin.collections.u.T0(listI)).getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            s sVarG = g(type);
            s.d dVar = sVarG instanceof s.d ? (s.d) sVarG : null;
            if ((dVar != null ? dVar.i() : null) != b60.e.INT || (zVarL = d50.i.l(zVar)) == null) {
                return false;
            }
            List<s1> listI2 = zVarL.a().i();
            kotlin.jvm.internal.s.h(listI2, "getValueParameters(...)");
            t0 type2 = ((s1) kotlin.collections.u.T0(listI2)).getType();
            kotlin.jvm.internal.s.h(type2, "getType(...)");
            s sVarG2 = g(type2);
            p40.m mVarB = zVarL.b();
            kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
            if (kotlin.jvm.internal.s.e(a60.e.p(mVarB), p.a.f49270f0.i()) && (sVarG2 instanceof s.c) && kotlin.jvm.internal.s.e(((s.c) sVarG2).i(), "java/lang/Object")) {
                return true;
            }
        }
        return false;
    }

    public static final String f(p40.e eVar) {
        kotlin.jvm.internal.s.i(eVar, "<this>");
        t50.b bVarN = o40.c.f56150a.n(a60.e.o(eVar).i());
        if (bVarN == null) {
            return j.b(eVar, null, 2, null);
        }
        String strH = b60.d.h(bVarN);
        kotlin.jvm.internal.s.h(strH, "internalNameByClassId(...)");
        return strH;
    }

    public static final s g(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        return (s) j.e(t0Var, u.f49443a, i0.f49387q, h0.f49381a, null, null, 32, null);
    }
}
