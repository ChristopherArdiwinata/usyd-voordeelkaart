package f50;

import java.util.List;
import java.util.Map;
import k60.t0;
import p40.a;
import p40.b;
import p40.b1;
import p40.e0;
import p40.f1;
import p40.g1;
import p40.l1;
import p40.m;
import p40.s1;
import p40.u;
import p40.z;
import r60.s;
import s40.o0;

/* JADX INFO: compiled from: JavaMethodDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends o0 implements f50.a {
    public static final a.InterfaceC0933a<s1> Y = new a();
    public static final a.InterfaceC0933a<Boolean> Z = new b();
    private c Q;
    private final boolean X;

    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    static class a implements a.InterfaceC0933a<s1> {
        a() {
        }
    }

    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    static class b implements a.InterfaceC0933a<Boolean> {
        b() {
        }
    }

    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    private enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);

        public final boolean isStable;
        public final boolean isSynthesized;

        c(boolean z11, boolean z12) {
            this.isStable = z11;
            this.isSynthesized = z12;
        }

        private static /* synthetic */ void a(int i11) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }

        public static c b(boolean z11, boolean z12) {
            c cVar = z11 ? z12 ? STABLE_SYNTHESIZED : STABLE_DECLARED : z12 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            if (cVar == null) {
                a(0);
            }
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected e(m mVar, f1 f1Var, q40.h hVar, t50.f fVar, b.a aVar, g1 g1Var, boolean z11) {
        super(mVar, f1Var, hVar, fVar, aVar, g1Var);
        if (mVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (fVar == null) {
            e0(2);
        }
        if (aVar == null) {
            e0(3);
        }
        if (g1Var == null) {
            e0(4);
        }
        this.Q = null;
        this.X = z11;
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 13 || i11 == 18 || i11 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 13 || i11 == 18 || i11 == 21) ? 2 : 3];
        switch (i11) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i11 == 13) {
            objArr[1] = "initialize";
        } else if (i11 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i11 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 13 && i11 != 18 && i11 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static e o1(m mVar, q40.h hVar, t50.f fVar, g1 g1Var, boolean z11) {
        if (mVar == null) {
            e0(5);
        }
        if (hVar == null) {
            e0(6);
        }
        if (fVar == null) {
            e0(7);
        }
        if (g1Var == null) {
            e0(8);
        }
        return new e(mVar, null, hVar, fVar, b.a.DECLARATION, g1Var, z11);
    }

    @Override // s40.s
    public boolean P0() {
        return this.Q.isStable;
    }

    @Override // s40.s, p40.a
    public boolean d0() {
        return this.Q.isSynthesized;
    }

    @Override // s40.o0
    public o0 n1(b1 b1Var, b1 b1Var2, List<b1> list, List<? extends l1> list2, List<s1> list3, t0 t0Var, e0 e0Var, u uVar, Map<? extends a.InterfaceC0933a<?>, ?> map) {
        if (list == null) {
            e0(9);
        }
        if (list2 == null) {
            e0(10);
        }
        if (list3 == null) {
            e0(11);
        }
        if (uVar == null) {
            e0(12);
        }
        o0 o0VarN1 = super.n1(b1Var, b1Var2, list, list2, list3, t0Var, e0Var, uVar, map);
        e1(s.f64766a.a(o0VarN1).a());
        if (o0VarN1 == null) {
            e0(13);
        }
        return o0VarN1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s40.o0, s40.s
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public e n1(m mVar, z zVar, b.a aVar, t50.f fVar, q40.h hVar, g1 g1Var) {
        if (mVar == null) {
            e0(14);
        }
        if (aVar == null) {
            e0(15);
        }
        if (hVar == null) {
            e0(16);
        }
        if (g1Var == null) {
            e0(17);
        }
        f1 f1Var = (f1) zVar;
        if (fVar == null) {
            fVar = getName();
        }
        e eVar = new e(mVar, f1Var, hVar, fVar, aVar, g1Var, this.X);
        eVar.r1(P0(), d0());
        return eVar;
    }

    @Override // f50.a
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public e s0(t0 t0Var, List<t0> list, t0 t0Var2, l30.s<a.InterfaceC0933a<?>, ?> sVar) {
        if (list == null) {
            e0(19);
        }
        if (t0Var2 == null) {
            e0(20);
        }
        e eVar = (e) t().b(h.a(list, i(), this)).k(t0Var2).s(t0Var == null ? null : w50.h.i(this, t0Var, q40.h.f62446x0.b())).a().m().build();
        if (sVar != null) {
            eVar.T0(sVar.c(), sVar.d());
        }
        if (eVar == null) {
            e0(21);
        }
        return eVar;
    }

    public void r1(boolean z11, boolean z12) {
        this.Q = c.b(z11, z12);
    }
}
