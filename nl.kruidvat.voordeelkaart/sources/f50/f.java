package f50;

import java.util.List;
import k60.t0;
import l30.s;
import l50.s1;
import p40.a;
import p40.a1;
import p40.b;
import p40.e0;
import p40.g1;
import p40.j;
import p40.m;
import p40.u;
import p40.y0;
import s40.k0;
import s40.l0;
import s40.m0;

/* JADX INFO: compiled from: JavaPropertyDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public class f extends k0 implements a {
    private final boolean M;
    private final s<a.InterfaceC0933a<?>, ?> N;
    private t0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected f(m mVar, q40.h hVar, e0 e0Var, u uVar, boolean z11, t50.f fVar, g1 g1Var, y0 y0Var, b.a aVar, boolean z12, s<a.InterfaceC0933a<?>, ?> sVar) {
        super(mVar, y0Var, hVar, e0Var, uVar, z11, fVar, aVar, g1Var, false, false, false, false, false, false);
        if (mVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (e0Var == null) {
            e0(2);
        }
        if (uVar == null) {
            e0(3);
        }
        if (fVar == null) {
            e0(4);
        }
        if (g1Var == null) {
            e0(5);
        }
        if (aVar == null) {
            e0(6);
        }
        this.Q = null;
        this.M = z12;
        this.N = sVar;
    }

    private static /* synthetic */ void e0(int i11) {
        String str = i11 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 21 ? 3 : 2];
        switch (i11) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i11 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    public static f e1(m mVar, q40.h hVar, e0 e0Var, u uVar, boolean z11, t50.f fVar, g1 g1Var, boolean z12) {
        if (mVar == null) {
            e0(7);
        }
        if (hVar == null) {
            e0(8);
        }
        if (e0Var == null) {
            e0(9);
        }
        if (uVar == null) {
            e0(10);
        }
        if (fVar == null) {
            e0(11);
        }
        if (g1Var == null) {
            e0(12);
        }
        return new f(mVar, hVar, e0Var, uVar, z11, fVar, g1Var, null, b.a.DECLARATION, z12, null);
    }

    @Override // s40.k0, p40.a
    public <V> V H(a.InterfaceC0933a<V> interfaceC0933a) {
        s<a.InterfaceC0933a<?>, ?> sVar = this.N;
        if (sVar == null || !sVar.c().equals(interfaceC0933a)) {
            return null;
        }
        return (V) this.N.d();
    }

    @Override // s40.k0
    protected k0 O0(m mVar, e0 e0Var, u uVar, y0 y0Var, b.a aVar, t50.f fVar, g1 g1Var) {
        if (mVar == null) {
            e0(13);
        }
        if (e0Var == null) {
            e0(14);
        }
        if (uVar == null) {
            e0(15);
        }
        if (aVar == null) {
            e0(16);
        }
        if (fVar == null) {
            e0(17);
        }
        if (g1Var == null) {
            e0(18);
        }
        return new f(mVar, getAnnotations(), e0Var, uVar, K(), fVar, g1Var, y0Var, aVar, this.M, this.N);
    }

    @Override // s40.k0
    public void Y0(t0 t0Var) {
        if (t0Var == null) {
            e0(22);
        }
        this.Q = t0Var;
    }

    @Override // s40.w0, p40.a
    public boolean d0() {
        return false;
    }

    @Override // s40.k0, p40.t1
    public boolean isConst() {
        t0 type = getType();
        if (this.M && j.a(type)) {
            return !s1.i(type) || m40.j.w0(type);
        }
        return false;
    }

    @Override // f50.a
    public a s0(t0 t0Var, List<t0> list, t0 t0Var2, s<a.InterfaceC0933a<?>, ?> sVar) {
        l0 l0Var;
        m0 m0Var;
        if (list == null) {
            e0(19);
        }
        if (t0Var2 == null) {
            e0(20);
        }
        y0 y0VarJ0 = J0() == this ? null : J0();
        f fVar = new f(b(), getAnnotations(), q(), getVisibility(), K(), getName(), g(), y0VarJ0, getKind(), this.M, sVar);
        l0 l0VarQ0 = getGetter();
        if (l0VarQ0 != null) {
            l0 l0Var2 = new l0(fVar, l0VarQ0.getAnnotations(), l0VarQ0.q(), l0VarQ0.getVisibility(), l0VarQ0.B(), l0VarQ0.X(), l0VarQ0.h(), getKind(), y0VarJ0 == null ? null : y0VarJ0.getGetter(), l0VarQ0.g());
            l0Var2.M0(l0VarQ0.n0());
            l0Var2.P0(t0Var2);
            l0Var = l0Var2;
        } else {
            l0Var = null;
        }
        a1 setter = getSetter();
        if (setter != null) {
            m0Var = new m0(fVar, setter.getAnnotations(), setter.q(), setter.getVisibility(), setter.B(), setter.X(), setter.h(), getKind(), y0VarJ0 == null ? null : y0VarJ0.getSetter(), setter.g());
            m0Var.M0(m0Var.n0());
            m0Var.Q0(setter.i().get(0));
        } else {
            m0Var = null;
        }
        fVar.U0(l0Var, m0Var, t0(), N());
        fVar.Z0(V0());
        z30.a<j60.j<y50.g<?>>> aVar = this.f67297h;
        if (aVar != null) {
            fVar.J0(this.f67296g, aVar);
        }
        fVar.C0(d());
        fVar.a1(t0Var2, getTypeParameters(), I(), t0Var != null ? w50.h.i(this, t0Var, q40.h.f62446x0.b()) : null, kotlin.collections.u.n());
        return fVar;
    }
}
