package s40;

import d60.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k60.e1;
import k60.x1;
import p40.g1;
import p40.l1;
import p40.q1;

/* JADX INFO: compiled from: MutableClassDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public class g0 extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p40.f f67124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f67125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p40.e0 f67126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p40.u f67127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private x1 f67128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<l1> f67129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Collection<k60.t0> f67130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j60.n f67131p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(p40.m mVar, p40.f fVar, boolean z11, boolean z12, t50.f fVar2, g1 g1Var, j60.n nVar) {
        super(nVar, mVar, fVar2, g1Var, z12);
        if (mVar == null) {
            D0(0);
        }
        if (fVar == null) {
            D0(1);
        }
        if (fVar2 == null) {
            D0(2);
        }
        if (g1Var == null) {
            D0(3);
        }
        if (nVar == null) {
            D0(4);
        }
        this.f67130o = new ArrayList();
        this.f67131p = nVar;
        this.f67124i = fVar;
        this.f67125j = z11;
    }

    private static /* synthetic */ void D0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i12 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i11) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p40.e
    public boolean H0() {
        return false;
    }

    public void J0() {
        this.f67128m = new k60.v(this, this.f67129n, this.f67130o, this.f67131p);
        Iterator<p40.d> it = l().iterator();
        while (it.hasNext()) {
            ((i) it.next()).f1(o());
        }
    }

    @Override // p40.e
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public Set<p40.d> l() {
        Set<p40.d> set = Collections.EMPTY_SET;
        if (set == null) {
            D0(13);
        }
        return set;
    }

    public void L0(p40.e0 e0Var) {
        if (e0Var == null) {
            D0(6);
        }
        this.f67126k = e0Var;
    }

    public void M0(List<l1> list) {
        if (list == null) {
            D0(14);
        }
        if (this.f67129n == null) {
            this.f67129n = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    public void N0(p40.u uVar) {
        if (uVar == null) {
            D0(9);
        }
        this.f67127l = uVar;
    }

    @Override // p40.e
    public q1<e1> S() {
        return null;
    }

    @Override // p40.d0
    public boolean V() {
        return false;
    }

    @Override // p40.e
    public boolean Y() {
        return false;
    }

    @Override // p40.e
    public boolean b0() {
        return false;
    }

    @Override // p40.d0
    public boolean g0() {
        return false;
    }

    @Override // q40.a
    public q40.h getAnnotations() {
        q40.h hVarB = q40.h.f62446x0.b();
        if (hVarB == null) {
            D0(5);
        }
        return hVarB;
    }

    @Override // p40.e
    public p40.f getKind() {
        p40.f fVar = this.f67124i;
        if (fVar == null) {
            D0(8);
        }
        return fVar;
    }

    @Override // p40.e, p40.d0, p40.q
    public p40.u getVisibility() {
        p40.u uVar = this.f67127l;
        if (uVar == null) {
            D0(10);
        }
        return uVar;
    }

    @Override // p40.e
    public boolean h() {
        return false;
    }

    @Override // p40.e
    public d60.k i0() {
        k.b bVar = k.b.f23280b;
        if (bVar == null) {
            D0(18);
        }
        return bVar;
    }

    @Override // p40.h
    public x1 j() {
        x1 x1Var = this.f67128m;
        if (x1Var == null) {
            D0(11);
        }
        return x1Var;
    }

    @Override // p40.e
    public p40.e j0() {
        return null;
    }

    @Override // p40.e, p40.i
    public List<l1> p() {
        List<l1> list = this.f67129n;
        if (list == null) {
            D0(15);
        }
        return list;
    }

    @Override // p40.e, p40.d0
    public p40.e0 q() {
        p40.e0 e0Var = this.f67126k;
        if (e0Var == null) {
            D0(7);
        }
        return e0Var;
    }

    @Override // p40.e
    public boolean r() {
        return false;
    }

    public String toString() {
        return m.z0(this);
    }

    @Override // p40.i
    public boolean w() {
        return this.f67125j;
    }

    @Override // p40.e
    public p40.d z() {
        return null;
    }

    @Override // s40.z
    public d60.k z0(l60.g gVar) {
        if (gVar == null) {
            D0(16);
        }
        k.b bVar = k.b.f23280b;
        if (bVar == null) {
            D0(17);
        }
        return bVar;
    }
}
