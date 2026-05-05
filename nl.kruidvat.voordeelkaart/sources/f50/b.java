package f50;

import java.util.List;
import k60.t0;
import kotlin.collections.u;
import l30.s;
import p40.a;
import p40.b;
import p40.g1;
import p40.m;
import p40.z;
import s40.i;

/* JADX INFO: compiled from: JavaClassConstructorDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends i implements a {
    private Boolean X;
    private Boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected b(p40.e eVar, b bVar, q40.h hVar, boolean z11, b.a aVar, g1 g1Var) {
        super(eVar, bVar, hVar, z11, aVar, g1Var);
        if (eVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (aVar == null) {
            e0(2);
        }
        if (g1Var == null) {
            e0(3);
        }
        this.X = null;
        this.Y = null;
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 11 || i11 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 11 || i11 == 18) ? 2 : 3];
        switch (i11) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i11 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i11 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 11 && i11 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static b s1(p40.e eVar, q40.h hVar, boolean z11, g1 g1Var) {
        if (eVar == null) {
            e0(4);
        }
        if (hVar == null) {
            e0(5);
        }
        if (g1Var == null) {
            e0(6);
        }
        return new b(eVar, null, hVar, z11, b.a.DECLARATION, g1Var);
    }

    @Override // s40.s
    public boolean P0() {
        return this.X.booleanValue();
    }

    @Override // s40.s
    public void X0(boolean z11) {
        this.X = Boolean.valueOf(z11);
    }

    @Override // s40.s
    public void Y0(boolean z11) {
        this.Y = Boolean.valueOf(z11);
    }

    @Override // s40.s, p40.a
    public boolean d0() {
        return this.Y.booleanValue();
    }

    protected b r1(p40.e eVar, b bVar, b.a aVar, g1 g1Var, q40.h hVar) {
        if (eVar == null) {
            e0(12);
        }
        if (aVar == null) {
            e0(13);
        }
        if (g1Var == null) {
            e0(14);
        }
        if (hVar == null) {
            e0(15);
        }
        return new b(eVar, bVar, hVar, this.Q, aVar, g1Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s40.i
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public b n1(m mVar, z zVar, b.a aVar, t50.f fVar, q40.h hVar, g1 g1Var) {
        if (mVar == null) {
            e0(7);
        }
        if (aVar == null) {
            e0(8);
        }
        if (hVar == null) {
            e0(9);
        }
        if (g1Var == null) {
            e0(10);
        }
        if (aVar == b.a.DECLARATION || aVar == b.a.SYNTHESIZED) {
            b bVarR1 = r1((p40.e) mVar, (b) zVar, aVar, g1Var, hVar);
            bVarR1.X0(P0());
            bVarR1.Y0(d0());
            return bVarR1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + mVar + "\nkind: " + aVar);
    }

    @Override // f50.a
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public b s0(t0 t0Var, List<t0> list, t0 t0Var2, s<a.InterfaceC0933a<?>, ?> sVar) {
        if (list == null) {
            e0(16);
        }
        if (t0Var2 == null) {
            e0(17);
        }
        b bVarN1 = n1(b(), null, getKind(), null, getAnnotations(), g());
        bVarN1.Q0(t0Var == null ? null : w50.h.i(bVarN1, t0Var, q40.h.f62446x0.b()), I(), u.n(), getTypeParameters(), h.a(list, i(), bVarN1), t0Var2, q(), getVisibility());
        if (sVar != null) {
            bVarN1.T0(sVar.c(), sVar.d());
        }
        return bVarN1;
    }
}
