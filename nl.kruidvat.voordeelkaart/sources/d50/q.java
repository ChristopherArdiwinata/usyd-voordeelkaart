package d50;

import java.util.List;
import k60.c2;
import p40.b1;
import p40.f1;
import p40.l1;
import p40.s1;
import w50.j;
import w50.o;

/* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements w50.j {

    /* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23189a;

        static {
            int[] iArr = new int[o.i.a.values().length];
            try {
                iArr[o.i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f23189a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k60.t0 d(s1 s1Var) {
        return s1Var.getType();
    }

    @Override // w50.j
    public j.a a() {
        return j.a.SUCCESS_ONLY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w50.j
    public j.b b(p40.a superDescriptor, p40.a subDescriptor, p40.e eVar) {
        kotlin.jvm.internal.s.i(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.s.i(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof f50.e) {
            f50.e eVar2 = (f50.e) subDescriptor;
            List<l1> typeParameters = eVar2.getTypeParameters();
            kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
            if (typeParameters.isEmpty()) {
                o.i iVarW = w50.o.w(superDescriptor, subDescriptor);
                c2 c2Var = null;
                Object[] objArr = 0;
                if ((iVarW != null ? iVarW.c() : null) != null) {
                    return j.b.UNKNOWN;
                }
                List<s1> listI = eVar2.i();
                kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
                w60.h hVarR = w60.k.R(kotlin.collections.u.e0(listI), p.f23188a);
                k60.t0 returnType = eVar2.getReturnType();
                kotlin.jvm.internal.s.f(returnType);
                w60.h hVarV = w60.k.V(hVarR, returnType);
                b1 b1VarM = eVar2.M();
                for (k60.t0 t0Var : w60.k.U(hVarV, kotlin.collections.u.r(b1VarM != null ? b1VarM.getType() : null))) {
                    if (!t0Var.K0().isEmpty() && !(t0Var.P0() instanceof i50.k)) {
                        return j.b.UNKNOWN;
                    }
                }
                p40.a aVarC = superDescriptor.c(new i50.i(c2Var, 1, objArr == true ? 1 : 0).c());
                if (aVarC == null) {
                    return j.b.UNKNOWN;
                }
                if (aVarC instanceof f1) {
                    f1 f1Var = (f1) aVarC;
                    List<l1> typeParameters2 = f1Var.getTypeParameters();
                    kotlin.jvm.internal.s.h(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        aVarC = f1Var.t().p(kotlin.collections.u.n()).build();
                        kotlin.jvm.internal.s.f(aVarC);
                    }
                }
                o.i.a aVarC2 = w50.o.f83018f.F(aVarC, subDescriptor, false).c();
                kotlin.jvm.internal.s.h(aVarC2, "getResult(...)");
                return a.f23189a[aVarC2.ordinal()] == 1 ? j.b.OVERRIDABLE : j.b.UNKNOWN;
            }
        }
        return j.b.UNKNOWN;
    }
}
