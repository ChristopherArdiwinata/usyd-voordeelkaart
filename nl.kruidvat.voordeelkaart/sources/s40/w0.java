package s40;

import java.util.Collections;
import java.util.List;
import p40.b1;
import p40.g1;
import p40.l1;
import p40.s1;
import p40.t1;

/* JADX INFO: compiled from: VariableDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w0 extends n implements t1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected k60.t0 f67288e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(p40.m mVar, q40.h hVar, t50.f fVar, k60.t0 t0Var, g1 g1Var) {
        super(mVar, hVar, fVar, g1Var);
        if (mVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (fVar == null) {
            e0(2);
        }
        if (g1Var == null) {
            e0(3);
        }
        this.f67288e = t0Var;
    }

    private static /* synthetic */ void e0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public void F0(k60.t0 t0Var) {
        this.f67288e = t0Var;
    }

    public b1 I() {
        return null;
    }

    public b1 M() {
        return null;
    }

    public boolean d0() {
        return false;
    }

    public k60.t0 getReturnType() {
        k60.t0 type = getType();
        if (type == null) {
            e0(10);
        }
        return type;
    }

    @Override // p40.r1
    public k60.t0 getType() {
        k60.t0 t0Var = this.f67288e;
        if (t0Var == null) {
            e0(4);
        }
        return t0Var;
    }

    public List<l1> getTypeParameters() {
        List<l1> list = Collections.EMPTY_LIST;
        if (list == null) {
            e0(8);
        }
        return list;
    }

    @Override // p40.a
    public List<s1> i() {
        List<s1> list = Collections.EMPTY_LIST;
        if (list == null) {
            e0(6);
        }
        return list;
    }
}
