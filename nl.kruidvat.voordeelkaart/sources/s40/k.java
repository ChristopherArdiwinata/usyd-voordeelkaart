package s40;

import d60.k;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import k60.e1;
import k60.x1;
import p40.g1;
import p40.l1;
import p40.q1;

/* JADX INFO: compiled from: ClassDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class k extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p40.e0 f67163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p40.f f67164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final x1 f67165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d60.k f67166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Set<p40.d> f67167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p40.d f67168n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p40.m mVar, t50.f fVar, p40.e0 e0Var, p40.f fVar2, Collection<k60.t0> collection, g1 g1Var, boolean z11, j60.n nVar) {
        super(nVar, mVar, fVar, g1Var, z11);
        if (mVar == null) {
            D0(0);
        }
        if (fVar == null) {
            D0(1);
        }
        if (e0Var == null) {
            D0(2);
        }
        if (fVar2 == null) {
            D0(3);
        }
        if (collection == null) {
            D0(4);
        }
        if (g1Var == null) {
            D0(5);
        }
        if (nVar == null) {
            D0(6);
        }
        this.f67163i = e0Var;
        this.f67164j = fVar2;
        this.f67165k = new k60.v(this, Collections.EMPTY_LIST, collection, nVar);
    }

    private static /* synthetic */ void D0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i12 = 2;
                break;
            case 12:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i11) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p40.e
    public boolean H0() {
        return false;
    }

    public final void J0(d60.k kVar, Set<p40.d> set, p40.d dVar) {
        if (kVar == null) {
            D0(7);
        }
        if (set == null) {
            D0(8);
        }
        this.f67166l = kVar;
        this.f67167m = set;
        this.f67168n = dVar;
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
            D0(9);
        }
        return hVarB;
    }

    @Override // p40.e
    public p40.f getKind() {
        p40.f fVar = this.f67164j;
        if (fVar == null) {
            D0(15);
        }
        return fVar;
    }

    @Override // p40.e, p40.d0, p40.q
    public p40.u getVisibility() {
        p40.u uVar = p40.t.f60943e;
        if (uVar == null) {
            D0(17);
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
            D0(14);
        }
        return bVar;
    }

    @Override // p40.h
    public x1 j() {
        x1 x1Var = this.f67165k;
        if (x1Var == null) {
            D0(10);
        }
        return x1Var;
    }

    @Override // p40.e
    public p40.e j0() {
        return null;
    }

    @Override // p40.e
    public Collection<p40.d> l() {
        Set<p40.d> set = this.f67167m;
        if (set == null) {
            D0(11);
        }
        return set;
    }

    @Override // p40.e, p40.i
    public List<l1> p() {
        List<l1> list = Collections.EMPTY_LIST;
        if (list == null) {
            D0(18);
        }
        return list;
    }

    @Override // p40.e, p40.d0
    public p40.e0 q() {
        p40.e0 e0Var = this.f67163i;
        if (e0Var == null) {
            D0(16);
        }
        return e0Var;
    }

    @Override // p40.e
    public boolean r() {
        return false;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // p40.i
    public boolean w() {
        return false;
    }

    @Override // p40.e
    public p40.d z() {
        return this.f67168n;
    }

    @Override // s40.z
    public d60.k z0(l60.g gVar) {
        if (gVar == null) {
            D0(12);
        }
        d60.k kVar = this.f67166l;
        if (kVar == null) {
            D0(13);
        }
        return kVar;
    }
}
