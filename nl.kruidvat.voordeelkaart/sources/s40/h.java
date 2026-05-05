package s40;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import k60.e1;
import k60.p2;
import k60.t1;
import k60.x1;
import p40.g1;
import p40.j1;
import p40.l1;

/* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends n implements l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p2 f67132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f67133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f67134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j60.i<x1> f67135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j60.i<e1> f67136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j60.n f67137j;

    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    class a implements z30.a<x1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j60.n f67138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j1 f67139b;

        a(j60.n nVar, j1 j1Var) {
            this.f67138a = nVar;
            this.f67139b = j1Var;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public x1 invoke() {
            return new c(h.this, this.f67138a, this.f67139b);
        }
    }

    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    class b implements z30.a<e1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t50.f f67141a;

        /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
        class a implements z30.a<d60.k> {
            a() {
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d60.k invoke() {
                return d60.x.m("Scope for type parameter " + b.this.f67141a.b(), h.this.getUpperBounds());
            }
        }

        b(t50.f fVar) {
            this.f67141a = fVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e1 invoke() {
            return k60.w0.m(t1.f43260b.k(), h.this.j(), Collections.EMPTY_LIST, false, new d60.i(new a()));
        }
    }

    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    private class c extends k60.q {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j1 f67144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h f67145e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar, j60.n nVar, j1 j1Var) {
            super(nVar);
            if (nVar == null) {
                I(0);
            }
            this.f67145e = hVar;
            this.f67144d = j1Var;
        }

        private static /* synthetic */ void I(int i11) {
            String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 8) ? 2 : 3];
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i11 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i11 == 2) {
                objArr[1] = "getParameters";
            } else if (i11 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i11 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i11 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i11 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4 && i11 != 5 && i11 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // k60.q
        protected void A(k60.t0 t0Var) {
            if (t0Var == null) {
                I(6);
            }
            this.f67145e.J0(t0Var);
        }

        @Override // k60.w
        protected boolean d(p40.h hVar) {
            if (hVar == null) {
                I(9);
            }
            return (hVar instanceof l1) && w50.g.f83011a.m(this.f67145e, (l1) hVar, true);
        }

        @Override // k60.x1
        public m40.j f() {
            m40.j jVarM = a60.e.m(this.f67145e);
            if (jVarM == null) {
                I(4);
            }
            return jVarM;
        }

        @Override // k60.x1
        public List<l1> getParameters() {
            List<l1> list = Collections.EMPTY_LIST;
            if (list == null) {
                I(2);
            }
            return list;
        }

        @Override // k60.w, k60.x1
        public p40.h h() {
            h hVar = this.f67145e;
            if (hVar == null) {
                I(3);
            }
            return hVar;
        }

        @Override // k60.x1
        public boolean i() {
            return true;
        }

        @Override // k60.q
        protected Collection<k60.t0> r() {
            List<k60.t0> listK0 = this.f67145e.K0();
            if (listK0 == null) {
                I(1);
            }
            return listK0;
        }

        @Override // k60.q
        protected k60.t0 t() {
            return m60.l.d(m60.k.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        public String toString() {
            return this.f67145e.getName().toString();
        }

        @Override // k60.q
        protected j1 w() {
            j1 j1Var = this.f67144d;
            if (j1Var == null) {
                I(5);
            }
            return j1Var;
        }

        @Override // k60.q
        protected List<k60.t0> y(List<k60.t0> list) {
            if (list == null) {
                I(7);
            }
            List<k60.t0> listF0 = this.f67145e.F0(list);
            if (listF0 == null) {
                I(8);
            }
            return listF0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected h(j60.n nVar, p40.m mVar, q40.h hVar, t50.f fVar, p2 p2Var, boolean z11, int i11, g1 g1Var, j1 j1Var) {
        super(mVar, hVar, fVar, g1Var);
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
        this.f67132e = p2Var;
        this.f67133f = z11;
        this.f67134g = i11;
        this.f67135h = nVar.f(new a(nVar, j1Var));
        this.f67136i = nVar.f(new b(fVar));
        this.f67137j = nVar;
    }

    private static /* synthetic */ void e0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i11) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    protected List<k60.t0> F0(List<k60.t0> list) {
        if (list == null) {
            e0(12);
        }
        if (list == null) {
            e0(13);
        }
        return list;
    }

    @Override // p40.l1
    public j60.n J() {
        j60.n nVar = this.f67137j;
        if (nVar == null) {
            e0(14);
        }
        return nVar;
    }

    protected abstract void J0(k60.t0 t0Var);

    protected abstract List<k60.t0> K0();

    @Override // p40.l1
    public boolean O() {
        return false;
    }

    @Override // p40.l1
    public int getIndex() {
        return this.f67134g;
    }

    @Override // p40.l1
    public List<k60.t0> getUpperBounds() {
        List<k60.t0> listM = ((c) j()).m();
        if (listM == null) {
            e0(8);
        }
        return listM;
    }

    @Override // p40.l1, p40.h
    public final x1 j() {
        x1 x1VarInvoke = this.f67135h.invoke();
        if (x1VarInvoke == null) {
            e0(9);
        }
        return x1VarInvoke;
    }

    @Override // p40.l1
    public p2 k() {
        p2 p2Var = this.f67132e;
        if (p2Var == null) {
            e0(7);
        }
        return p2Var;
    }

    @Override // p40.h
    public e1 o() {
        e1 e1VarInvoke = this.f67136i.invoke();
        if (e1VarInvoke == null) {
            e0(10);
        }
        return e1VarInvoke;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return oVar.c(this, d11);
    }

    @Override // p40.l1
    public boolean v() {
        return this.f67133f;
    }

    @Override // s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l1 J0() {
        l1 l1Var = (l1) super.J0();
        if (l1Var == null) {
            e0(11);
        }
        return l1Var;
    }
}
