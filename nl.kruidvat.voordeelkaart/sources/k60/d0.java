package k60;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: DescriptorSubstitutor.java */
/* JADX INFO: loaded from: classes5.dex */
public class d0 {
    private static /* synthetic */ void a(int i11) {
        String str = i11 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 4 ? 3 : 2];
        switch (i11) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i11 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i11 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static i2 b(List<p40.l1> list, g2 g2Var, p40.m mVar, List<p40.l1> list2) {
        if (list == null) {
            a(0);
        }
        if (g2Var == null) {
            a(1);
        }
        if (mVar == null) {
            a(2);
        }
        if (list2 == null) {
            a(3);
        }
        i2 i2VarC = c(list, g2Var, mVar, list2, null);
        if (i2VarC != null) {
            return i2VarC;
        }
        throw new AssertionError("Substitution failed");
    }

    public static i2 c(List<p40.l1> list, g2 g2Var, p40.m mVar, List<p40.l1> list2, boolean[] zArr) {
        if (list == null) {
            a(5);
        }
        if (g2Var == null) {
            a(6);
        }
        if (mVar == null) {
            a(7);
        }
        if (list2 == null) {
            a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i11 = 0;
        for (p40.l1 l1Var : list) {
            s40.t0 t0VarO0 = s40.t0.O0(mVar, l1Var.getAnnotations(), l1Var.v(), l1Var.k(), l1Var.getName(), i11, p40.g1.f60915a, l1Var.J());
            map.put(l1Var.j(), new f2(t0VarO0.o()));
            map2.put(l1Var, t0VarO0);
            list2.add(t0VarO0);
            i11++;
        }
        y1 y1VarJ = y1.j(map);
        i2 i2VarI = i2.i(g2Var, y1VarJ);
        i2 i2VarI2 = i2.i(g2Var.h(), y1VarJ);
        for (p40.l1 l1Var2 : list) {
            s40.t0 t0Var = (s40.t0) map2.get(l1Var2);
            for (t0 t0Var2 : l1Var2.getUpperBounds()) {
                p40.h hVarH = t0Var2.M0().h();
                t0 t0VarQ = (((hVarH instanceof p40.l1) && p60.d.p((p40.l1) hVarH)) ? i2VarI : i2VarI2).q(t0Var2, p2.OUT_VARIANCE);
                if (t0VarQ == null) {
                    return null;
                }
                if (t0VarQ != t0Var2 && zArr != null) {
                    zArr[0] = true;
                }
                t0Var.L0(t0VarQ);
            }
            t0Var.U0();
        }
        return i2VarI;
    }
}
