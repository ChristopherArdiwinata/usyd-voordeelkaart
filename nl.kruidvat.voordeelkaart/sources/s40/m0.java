package s40;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import k60.e1;
import p40.a1;
import p40.b;
import p40.g1;
import p40.s1;
import p40.y0;

/* JADX INFO: compiled from: PropertySetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class m0 extends j0 implements a1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private s1 f67199m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a1 f67200n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(y0 y0Var, q40.h hVar, p40.e0 e0Var, p40.u uVar, boolean z11, boolean z12, boolean z13, b.a aVar, a1 a1Var, g1 g1Var) {
        super(e0Var, uVar, y0Var, hVar, t50.f.l("<set-" + y0Var.getName() + ">"), z11, z12, z13, aVar, g1Var);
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
        this.f67200n = a1Var != null ? a1Var : this;
    }

    public static u0 O0(a1 a1Var, k60.t0 t0Var, q40.h hVar) {
        if (a1Var == null) {
            e0(7);
        }
        if (t0Var == null) {
            e0(8);
        }
        if (hVar == null) {
            e0(9);
        }
        return new u0(a1Var, null, 0, hVar, t50.h.f71124p, t0Var, false, false, false, null, g1.f60915a);
    }

    private static /* synthetic */ void e0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i11) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i11) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // s40.j0, s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a1 J0() {
        a1 a1Var = this.f67200n;
        if (a1Var == null) {
            e0(13);
        }
        return a1Var;
    }

    public void Q0(s1 s1Var) {
        if (s1Var == null) {
            e0(6);
        }
        this.f67199m = s1Var;
    }

    @Override // p40.z, p40.b, p40.a
    public Collection<? extends a1> d() {
        Collection<p40.x0> collectionK0 = super.K0(false);
        if (collectionK0 == null) {
            e0(10);
        }
        return collectionK0;
    }

    @Override // p40.a
    public k60.t0 getReturnType() {
        e1 e1VarA0 = a60.e.m(this).a0();
        if (e1VarA0 == null) {
            e0(12);
        }
        return e1VarA0;
    }

    @Override // p40.a
    public List<s1> i() {
        s1 s1Var = this.f67199m;
        if (s1Var == null) {
            throw new IllegalStateException();
        }
        List<s1> listSingletonList = Collections.singletonList(s1Var);
        if (listSingletonList == null) {
            e0(11);
        }
        return listSingletonList;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return oVar.f(this, d11);
    }
}
