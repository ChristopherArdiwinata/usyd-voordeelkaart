package s40;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p40.b;
import p40.g1;
import p40.s1;
import p40.y0;
import p40.z0;

/* JADX INFO: compiled from: PropertyGetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class l0 extends j0 implements z0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k60.t0 f67196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z0 f67197n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(y0 y0Var, q40.h hVar, p40.e0 e0Var, p40.u uVar, boolean z11, boolean z12, boolean z13, b.a aVar, z0 z0Var, g1 g1Var) {
        super(e0Var, uVar, y0Var, hVar, t50.f.l("<get-" + y0Var.getName() + ">"), z11, z12, z13, aVar, g1Var);
        if (y0Var == null) {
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
        if (aVar == null) {
            e0(4);
        }
        if (g1Var == null) {
            e0(5);
        }
        this.f67197n = z0Var != null ? z0Var : this;
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 6 || i11 == 7 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 6 || i11 == 7 || i11 == 8) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i11 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i11 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i11 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i11 != 6 && i11 != 7 && i11 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 6 && i11 != 7 && i11 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // s40.j0, s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public z0 J0() {
        z0 z0Var = this.f67197n;
        if (z0Var == null) {
            e0(8);
        }
        return z0Var;
    }

    public void P0(k60.t0 t0Var) {
        if (t0Var == null) {
            t0Var = T().getType();
        }
        this.f67196m = t0Var;
    }

    @Override // p40.z, p40.b, p40.a
    public Collection<? extends z0> d() {
        Collection<p40.x0> collectionK0 = super.K0(true);
        if (collectionK0 == null) {
            e0(6);
        }
        return collectionK0;
    }

    @Override // p40.a
    public k60.t0 getReturnType() {
        return this.f67196m;
    }

    @Override // p40.a
    public List<s1> i() {
        List<s1> list = Collections.EMPTY_LIST;
        if (list == null) {
            e0(7);
        }
        return list;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return oVar.m(this, d11);
    }
}
