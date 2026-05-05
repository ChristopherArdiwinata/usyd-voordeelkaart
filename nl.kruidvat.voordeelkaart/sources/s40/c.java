package s40;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import k60.i2;
import k60.p2;
import p40.b1;
import p40.g1;
import p40.l1;
import p40.s1;

/* JADX INFO: compiled from: AbstractReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends m implements b1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(q40.h hVar) {
        super(hVar, t50.h.f71117i);
        if (hVar == null) {
            e0(0);
        }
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
            case 11:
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
            case 11:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i11) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p40.a
    public b1 I() {
        return null;
    }

    @Override // p40.a
    public b1 M() {
        return null;
    }

    @Override // p40.a
    public Collection<? extends p40.a> d() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            e0(8);
        }
        return set;
    }

    @Override // p40.a
    public boolean d0() {
        return false;
    }

    @Override // p40.p
    public g1 g() {
        g1 g1Var = g1.f60915a;
        if (g1Var == null) {
            e0(11);
        }
        return g1Var;
    }

    @Override // p40.a
    public k60.t0 getReturnType() {
        return getType();
    }

    @Override // p40.r1
    public k60.t0 getType() {
        k60.t0 type = getValue().getType();
        if (type == null) {
            e0(6);
        }
        return type;
    }

    @Override // p40.a
    public List<l1> getTypeParameters() {
        List<l1> list = Collections.EMPTY_LIST;
        if (list == null) {
            e0(5);
        }
        return list;
    }

    @Override // p40.q
    public p40.u getVisibility() {
        p40.u uVar = p40.t.f60944f;
        if (uVar == null) {
            e0(9);
        }
        return uVar;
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
        return oVar.b(this, d11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(q40.h hVar, t50.f fVar) {
        super(hVar, fVar);
        if (hVar == null) {
            e0(1);
        }
        if (fVar == null) {
            e0(2);
        }
    }

    @Override // p40.i1
    public b1 c(i2 i2Var) {
        if (i2Var == null) {
            e0(3);
        }
        if (!i2Var.l()) {
            k60.t0 t0VarQ = b() instanceof p40.e ? i2Var.q(getType(), p2.OUT_VARIANCE) : i2Var.q(getType(), p2.INVARIANT);
            if (t0VarQ == null) {
                return null;
            }
            if (t0VarQ != getType()) {
                return new n0(b(), new e60.j(t0VarQ), getAnnotations());
            }
        }
        return this;
    }

    @Override // s40.m, p40.m
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public p40.v0 a() {
        return this;
    }
}
