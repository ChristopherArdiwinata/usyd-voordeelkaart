package s40;

import java.util.ArrayList;
import java.util.List;
import k60.p2;
import p40.g1;
import p40.j1;
import p40.l1;

/* JADX INFO: compiled from: TypeParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class t0 extends h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final z30.l<k60.t0, Void> f67273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<k60.t0> f67274l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f67275m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private t0(p40.m mVar, q40.h hVar, boolean z11, p2 p2Var, t50.f fVar, int i11, g1 g1Var, z30.l<k60.t0, Void> lVar, j1 j1Var, j60.n nVar) {
        super(nVar, mVar, hVar, fVar, p2Var, z11, i11, g1Var, j1Var);
        if (mVar == null) {
            e0(19);
        }
        if (hVar == null) {
            e0(20);
        }
        if (p2Var == null) {
            e0(21);
        }
        if (fVar == null) {
            e0(22);
        }
        if (g1Var == null) {
            e0(23);
        }
        if (j1Var == null) {
            e0(24);
        }
        if (nVar == null) {
            e0(25);
        }
        this.f67274l = new ArrayList(1);
        this.f67275m = false;
        this.f67273k = lVar;
    }

    private void M0() {
        if (this.f67275m) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + T0());
    }

    private void N0() {
        if (this.f67275m) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + T0());
        }
    }

    public static t0 O0(p40.m mVar, q40.h hVar, boolean z11, p2 p2Var, t50.f fVar, int i11, g1 g1Var, j60.n nVar) {
        if (mVar == null) {
            e0(6);
        }
        if (hVar == null) {
            e0(7);
        }
        if (p2Var == null) {
            e0(8);
        }
        if (fVar == null) {
            e0(9);
        }
        if (g1Var == null) {
            e0(10);
        }
        if (nVar == null) {
            e0(11);
        }
        return P0(mVar, hVar, z11, p2Var, fVar, i11, g1Var, null, j1.a.f60920a, nVar);
    }

    public static t0 P0(p40.m mVar, q40.h hVar, boolean z11, p2 p2Var, t50.f fVar, int i11, g1 g1Var, z30.l<k60.t0, Void> lVar, j1 j1Var, j60.n nVar) {
        if (mVar == null) {
            e0(12);
        }
        if (hVar == null) {
            e0(13);
        }
        if (p2Var == null) {
            e0(14);
        }
        if (fVar == null) {
            e0(15);
        }
        if (g1Var == null) {
            e0(16);
        }
        if (j1Var == null) {
            e0(17);
        }
        if (nVar == null) {
            e0(18);
        }
        return new t0(mVar, hVar, z11, p2Var, fVar, i11, g1Var, lVar, j1Var, nVar);
    }

    public static l1 Q0(p40.m mVar, q40.h hVar, boolean z11, p2 p2Var, t50.f fVar, int i11, j60.n nVar) {
        if (mVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (p2Var == null) {
            e0(2);
        }
        if (fVar == null) {
            e0(3);
        }
        if (nVar == null) {
            e0(4);
        }
        t0 t0VarO0 = O0(mVar, hVar, z11, p2Var, fVar, i11, g1.f60915a, nVar);
        t0VarO0.L0(a60.e.m(mVar).z());
        t0VarO0.U0();
        return t0VarO0;
    }

    private void R0(k60.t0 t0Var) {
        if (k60.x0.a(t0Var)) {
            return;
        }
        this.f67274l.add(t0Var);
    }

    private String T0() {
        return getName() + " declared in " + w50.i.m(b());
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 5 || i11 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 5 || i11 == 28) ? 2 : 3];
        switch (i11) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i11 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i11 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i11) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 5 && i11 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // s40.h
    protected void J0(k60.t0 t0Var) {
        if (t0Var == null) {
            e0(27);
        }
        z30.l<k60.t0, Void> lVar = this.f67273k;
        if (lVar == null) {
            return;
        }
        lVar.invoke(t0Var);
    }

    @Override // s40.h
    protected List<k60.t0> K0() {
        M0();
        List<k60.t0> list = this.f67274l;
        if (list == null) {
            e0(28);
        }
        return list;
    }

    public void L0(k60.t0 t0Var) {
        if (t0Var == null) {
            e0(26);
        }
        N0();
        R0(t0Var);
    }

    public boolean S0() {
        return this.f67275m;
    }

    public void U0() {
        N0();
        this.f67275m = true;
    }
}
