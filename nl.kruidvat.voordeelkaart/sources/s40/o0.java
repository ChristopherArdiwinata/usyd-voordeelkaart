package s40;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p40.a;
import p40.b;
import p40.b1;
import p40.f1;
import p40.g1;
import p40.l1;
import p40.s1;
import p40.z;

/* JADX INFO: compiled from: SimpleFunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class o0 extends s implements f1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected o0(p40.m mVar, f1 f1Var, q40.h hVar, t50.f fVar, b.a aVar, g1 g1Var) {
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
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 13 || i11 == 18 || i11 == 23 || i11 == 24 || i11 == 29 || i11 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 13 || i11 == 18 || i11 == 23 || i11 == 24 || i11 == 29 || i11 == 30) ? 2 : 3];
        switch (i11) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i11 == 13 || i11 == 18 || i11 == 23) {
            objArr[1] = "initialize";
        } else if (i11 == 24) {
            objArr[1] = "getOriginal";
        } else if (i11 == 29) {
            objArr[1] = "copy";
        } else if (i11 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i11) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 13 && i11 != 18 && i11 != 23 && i11 != 24 && i11 != 29 && i11 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static o0 k1(p40.m mVar, q40.h hVar, t50.f fVar, b.a aVar, g1 g1Var) {
        if (mVar == null) {
            e0(5);
        }
        if (hVar == null) {
            e0(6);
        }
        if (fVar == null) {
            e0(7);
        }
        if (aVar == null) {
            e0(8);
        }
        if (g1Var == null) {
            e0(9);
        }
        return new o0(mVar, null, hVar, fVar, aVar, g1Var);
    }

    @Override // s40.s
    /* JADX INFO: renamed from: K0 */
    protected s n1(p40.m mVar, p40.z zVar, b.a aVar, t50.f fVar, q40.h hVar, g1 g1Var) {
        if (mVar == null) {
            e0(25);
        }
        if (aVar == null) {
            e0(26);
        }
        if (hVar == null) {
            e0(27);
        }
        if (g1Var == null) {
            e0(28);
        }
        f1 f1Var = (f1) zVar;
        if (fVar == null) {
            fVar = getName();
        }
        return new o0(mVar, f1Var, hVar, fVar, aVar, g1Var);
    }

    @Override // s40.s, p40.b
    /* JADX INFO: renamed from: j1 */
    public f1 Q(p40.m mVar, p40.e0 e0Var, p40.u uVar, b.a aVar, boolean z11) {
        f1 f1Var = (f1) super.Q(mVar, e0Var, uVar, aVar, z11);
        if (f1Var == null) {
            e0(29);
        }
        return f1Var;
    }

    @Override // s40.s, s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public f1 J0() {
        f1 f1Var = (f1) super.J0();
        if (f1Var == null) {
            e0(24);
        }
        return f1Var;
    }

    @Override // s40.s
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public o0 Q0(b1 b1Var, b1 b1Var2, List<b1> list, List<? extends l1> list2, List<s1> list3, k60.t0 t0Var, p40.e0 e0Var, p40.u uVar) {
        if (list == null) {
            e0(14);
        }
        if (list2 == null) {
            e0(15);
        }
        if (list3 == null) {
            e0(16);
        }
        if (uVar == null) {
            e0(17);
        }
        o0 o0VarN1 = n1(b1Var, b1Var2, list, list2, list3, t0Var, e0Var, uVar, null);
        if (o0VarN1 == null) {
            e0(18);
        }
        return o0VarN1;
    }

    public o0 n1(b1 b1Var, b1 b1Var2, List<b1> list, List<? extends l1> list2, List<s1> list3, k60.t0 t0Var, p40.e0 e0Var, p40.u uVar, Map<? extends a.InterfaceC0933a<?>, ?> map) {
        if (list == null) {
            e0(19);
        }
        if (list2 == null) {
            e0(20);
        }
        if (list3 == null) {
            e0(21);
        }
        if (uVar == null) {
            e0(22);
        }
        super.Q0(b1Var, b1Var2, list, list2, list3, t0Var, e0Var, uVar);
        if (map != null && !map.isEmpty()) {
            this.N = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // s40.s, p40.z, p40.f1
    public z.a<? extends f1> t() {
        z.a aVarT = super.t();
        if (aVarT == null) {
            e0(30);
        }
        return aVarT;
    }
}
