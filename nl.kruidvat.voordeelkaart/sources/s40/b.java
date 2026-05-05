package s40;

import k60.p2;
import p40.g1;
import p40.j1;

/* JADX INFO: compiled from: AbstractLazyTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j60.n nVar, p40.m mVar, q40.h hVar, t50.f fVar, p2 p2Var, boolean z11, int i11, g1 g1Var, j1 j1Var) {
        super(nVar, mVar, hVar, fVar, p2Var, z11, i11, g1Var, j1Var);
        if (nVar == null) {
            e0(0);
        }
        if (mVar == null) {
            e0(1);
        }
        if (hVar == null) {
            e0(2);
        }
        if (fVar == null) {
            e0(3);
        }
        if (p2Var == null) {
            e0(4);
        }
        if (g1Var == null) {
            e0(5);
        }
        if (j1Var == null) {
            e0(6);
        }
    }

    private static /* synthetic */ void e0(int i11) {
        Object[] objArr = new Object[3];
        switch (i11) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // s40.m
    public String toString() {
        String str = "";
        String str2 = v() ? "reified " : "";
        if (k() != p2.INVARIANT) {
            str = k() + " ";
        }
        return String.format("%s%s%s", str2, str, getName());
    }
}
