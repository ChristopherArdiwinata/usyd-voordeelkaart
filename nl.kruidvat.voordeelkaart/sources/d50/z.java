package d50;

import d50.u0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m50.s;
import p40.s1;
import w50.j;

/* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements w50.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23232a = new a(null);

    /* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(p40.z zVar) {
            if (zVar.i().size() != 1) {
                return false;
            }
            p40.m mVarB = zVar.b();
            p40.e eVar = mVarB instanceof p40.e ? (p40.e) mVarB : null;
            if (eVar == null) {
                return false;
            }
            List<s1> listI = zVar.i();
            kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
            p40.h hVarH = ((s1) kotlin.collections.u.T0(listI)).getType().M0().h();
            p40.e eVar2 = hVarH instanceof p40.e ? (p40.e) hVarH : null;
            return eVar2 != null && m40.j.s0(eVar) && kotlin.jvm.internal.s.e(a60.e.o(eVar), a60.e.o(eVar2));
        }

        private final m50.s c(p40.z zVar, s1 s1Var) {
            if (m50.c0.e(zVar) || b(zVar)) {
                k60.t0 type = s1Var.getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                return m50.c0.g(p60.d.B(type));
            }
            k60.t0 type2 = s1Var.getType();
            kotlin.jvm.internal.s.h(type2, "getType(...)");
            return m50.c0.g(type2);
        }

        public final boolean a(p40.a superDescriptor, p40.a subDescriptor) {
            kotlin.jvm.internal.s.i(superDescriptor, "superDescriptor");
            kotlin.jvm.internal.s.i(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof f50.e) && (superDescriptor instanceof p40.z)) {
                f50.e eVar = (f50.e) subDescriptor;
                eVar.i().size();
                p40.z zVar = (p40.z) superDescriptor;
                zVar.i().size();
                List<s1> listI = eVar.J0().i();
                kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
                List<s1> listI2 = zVar.J0().i();
                kotlin.jvm.internal.s.h(listI2, "getValueParameters(...)");
                for (l30.s sVar : kotlin.collections.u.u1(listI, listI2)) {
                    s1 s1Var = (s1) sVar.a();
                    s1 s1Var2 = (s1) sVar.b();
                    kotlin.jvm.internal.s.f(s1Var);
                    boolean z11 = c((p40.z) subDescriptor, s1Var) instanceof s.d;
                    kotlin.jvm.internal.s.f(s1Var2);
                    if (z11 != (c(zVar, s1Var2) instanceof s.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private a() {
        }
    }

    private final boolean c(p40.a aVar, p40.a aVar2, p40.e eVar) {
        if ((aVar instanceof p40.b) && (aVar2 instanceof p40.z) && !m40.j.h0(aVar2)) {
            i iVar = i.f23118o;
            p40.z zVar = (p40.z) aVar2;
            t50.f name = zVar.getName();
            kotlin.jvm.internal.s.h(name, "getName(...)");
            if (!iVar.n(name)) {
                u0.a aVar3 = u0.f23199a;
                t50.f name2 = zVar.getName();
                kotlin.jvm.internal.s.h(name2, "getName(...)");
                if (!aVar3.k(name2)) {
                    return false;
                }
            }
            p40.b bVarJ = t0.j((p40.b) aVar);
            boolean z11 = aVar instanceof p40.z;
            p40.z zVar2 = z11 ? (p40.z) aVar : null;
            if (!(zVar2 != null && zVar.B0() == zVar2.B0()) && (bVarJ == null || !zVar.B0())) {
                return true;
            }
            if ((eVar instanceof f50.c) && zVar.n0() == null && bVarJ != null && !t0.l(eVar, bVarJ)) {
                if ((bVarJ instanceof p40.z) && z11 && i.l((p40.z) bVarJ) != null) {
                    String strC = m50.c0.c(zVar, false, false, 2, null);
                    p40.z zVarJ0 = ((p40.z) aVar).J0();
                    kotlin.jvm.internal.s.h(zVarJ0, "getOriginal(...)");
                    if (kotlin.jvm.internal.s.e(strC, m50.c0.c(zVarJ0, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // w50.j
    public j.a a() {
        return j.a.CONFLICTS_ONLY;
    }

    @Override // w50.j
    public j.b b(p40.a superDescriptor, p40.a subDescriptor, p40.e eVar) {
        kotlin.jvm.internal.s.i(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.s.i(subDescriptor, "subDescriptor");
        return c(superDescriptor, subDescriptor, eVar) ? j.b.INCOMPATIBLE : f23232a.a(superDescriptor, subDescriptor) ? j.b.INCOMPATIBLE : j.b.UNKNOWN;
    }
}
