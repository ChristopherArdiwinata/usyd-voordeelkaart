package s40;

import d60.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import k60.e1;
import k60.l2;
import k60.x1;
import p40.g1;
import p40.k1;
import p40.l1;
import s40.s0;

/* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends n implements k1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f67117j = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(g.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.n f67118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p40.u f67119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j60.i f67120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<? extends l1> f67121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f67122i;

    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class a implements x1 {
        a() {
        }

        @Override // k60.x1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k1 h() {
            return g.this;
        }

        @Override // k60.x1
        public m40.j f() {
            return a60.e.m(h());
        }

        @Override // k60.x1
        public x1 g(l60.g kotlinTypeRefiner) {
            kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this;
        }

        @Override // k60.x1
        public List<l1> getParameters() {
            return g.this.Q0();
        }

        @Override // k60.x1
        public boolean i() {
            return true;
        }

        @Override // k60.x1
        public Collection<k60.t0> m() {
            Collection<k60.t0> collectionM = h().o0().M0().m();
            kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
            return collectionM;
        }

        public String toString() {
            return "[typealias " + h().getName().b() + ']';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j60.n storageManager, p40.m containingDeclaration, q40.h annotations, t50.f name, g1 sourceElement, p40.u visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(sourceElement, "sourceElement");
        kotlin.jvm.internal.s.i(visibilityImpl, "visibilityImpl");
        this.f67118e = storageManager;
        this.f67119f = visibilityImpl;
        this.f67120g = storageManager.f(new d(this));
        this.f67122i = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 M0(g gVar, l60.g gVar2) {
        p40.h hVarF = gVar2.f(gVar);
        if (hVarF != null) {
            return hVarF.o();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection N0(g gVar) {
        return gVar.P0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Boolean S0(s40.g r1, k60.o2 r2) {
        /*
            kotlin.jvm.internal.s.f(r2)
            boolean r0 = k60.x0.a(r2)
            if (r0 != 0) goto L23
            k60.x1 r2 = r2.M0()
            p40.h r2 = r2.h()
            boolean r0 = r2 instanceof p40.l1
            if (r0 == 0) goto L23
            p40.l1 r2 = (p40.l1) r2
            p40.m r2 = r2.b()
            boolean r1 = kotlin.jvm.internal.s.e(r2, r1)
            if (r1 != 0) goto L23
            r1 = 1
            goto L24
        L23:
            r1 = 0
        L24:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s40.g.S0(s40.g, k60.o2):java.lang.Boolean");
    }

    protected final j60.n J() {
        return this.f67118e;
    }

    protected final e1 L0() {
        d60.k kVarU;
        p40.e eVarS = s();
        if (eVarS == null || (kVarU = eVarS.U()) == null) {
            kVarU = k.b.f23280b;
        }
        e1 e1VarV = l2.v(this, kVarU, new f(this));
        kotlin.jvm.internal.s.h(e1VarV, "makeUnsubstitutedType(...)");
        return e1VarV;
    }

    @Override // s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public k1 a() {
        p40.p pVarA = super.a();
        kotlin.jvm.internal.s.g(pVarA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (k1) pVarA;
    }

    public final Collection<q0> P0() {
        p40.e eVarS = s();
        if (eVarS == null) {
            return kotlin.collections.u.n();
        }
        Collection<p40.d> collectionL = eVarS.l();
        kotlin.jvm.internal.s.h(collectionL, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (p40.d dVar : collectionL) {
            s0.a aVar = s0.f67269d1;
            j60.n nVar = this.f67118e;
            kotlin.jvm.internal.s.f(dVar);
            q0 q0VarB = aVar.b(nVar, this, dVar);
            if (q0VarB != null) {
                arrayList.add(q0VarB);
            }
        }
        return arrayList;
    }

    protected abstract List<l1> Q0();

    public final void R0(List<? extends l1> declaredTypeParameters) {
        kotlin.jvm.internal.s.i(declaredTypeParameters, "declaredTypeParameters");
        this.f67121h = declaredTypeParameters;
    }

    @Override // p40.d0
    public boolean V() {
        return false;
    }

    @Override // p40.d0
    public boolean X() {
        return false;
    }

    @Override // p40.d0
    public boolean g0() {
        return false;
    }

    @Override // p40.d0, p40.q
    public p40.u getVisibility() {
        return this.f67119f;
    }

    @Override // p40.h
    public x1 j() {
        return this.f67122i;
    }

    @Override // p40.i
    public List<l1> p() {
        List list = this.f67121h;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.s.y("declaredTypeParametersImpl");
        return null;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> visitor, D d11) {
        kotlin.jvm.internal.s.i(visitor, "visitor");
        return visitor.g(this, d11);
    }

    @Override // s40.m
    public String toString() {
        return "typealias " + getName().b();
    }

    @Override // p40.i
    public boolean w() {
        return l2.c(o0(), new e(this));
    }
}
