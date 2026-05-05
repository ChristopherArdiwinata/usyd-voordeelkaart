package i60;

import java.util.List;
import k60.e1;
import k60.h2;
import k60.i2;
import k60.p2;
import k60.x0;
import p40.g1;
import p40.k1;
import p40.l1;
import p40.p1;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends s40.g implements t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final o50.s f36774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q50.d f36775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final q50.h f36776m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final q50.j f36777n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final s f36778o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private e1 f36779p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e1 f36780q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<? extends l1> f36781r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private e1 f36782x;

    /* JADX WARN: Illegal instructions before constructor call */
    public p0(j60.n storageManager, p40.m containingDeclaration, q40.h annotations, t50.f name, p40.u visibility, o50.s proto, q50.d nameResolver, q50.h typeTable, q50.j versionRequirementTable, s sVar) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(visibility, "visibility");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        kotlin.jvm.internal.s.i(versionRequirementTable, "versionRequirementTable");
        g1 NO_SOURCE = g1.f60915a;
        kotlin.jvm.internal.s.h(NO_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f36774k = proto;
        this.f36775l = nameResolver;
        this.f36776m = typeTable;
        this.f36777n = versionRequirementTable;
        this.f36778o = sVar;
    }

    @Override // i60.t
    public q50.h A() {
        return this.f36776m;
    }

    @Override // p40.k1
    public e1 C() {
        e1 e1Var = this.f36780q;
        if (e1Var != null) {
            return e1Var;
        }
        kotlin.jvm.internal.s.y("expandedType");
        return null;
    }

    @Override // i60.t
    public q50.d F() {
        return this.f36775l;
    }

    @Override // i60.t
    public s G() {
        return this.f36778o;
    }

    @Override // s40.g
    protected List<l1> Q0() {
        List list = this.f36781r;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.s.y("typeConstructorParameters");
        return null;
    }

    @Override // i60.t
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public o50.s c0() {
        return this.f36774k;
    }

    public q50.j U0() {
        return this.f36777n;
    }

    public final void V0(List<? extends l1> declaredTypeParameters, e1 underlyingType, e1 expandedType) {
        kotlin.jvm.internal.s.i(declaredTypeParameters, "declaredTypeParameters");
        kotlin.jvm.internal.s.i(underlyingType, "underlyingType");
        kotlin.jvm.internal.s.i(expandedType, "expandedType");
        R0(declaredTypeParameters);
        this.f36779p = underlyingType;
        this.f36780q = expandedType;
        this.f36781r = p1.g(this);
        this.f36782x = L0();
    }

    @Override // p40.i1
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public k1 c(i2 substitutor) {
        kotlin.jvm.internal.s.i(substitutor, "substitutor");
        if (substitutor.l()) {
            return this;
        }
        j60.n nVarJ = J();
        p40.m mVarB = b();
        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
        q40.h annotations = getAnnotations();
        kotlin.jvm.internal.s.h(annotations, "<get-annotations>(...)");
        t50.f name = getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        p0 p0Var = new p0(nVarJ, mVarB, annotations, name, getVisibility(), c0(), F(), A(), U0(), G());
        List<l1> listP = p();
        e1 e1VarO0 = o0();
        p2 p2Var = p2.INVARIANT;
        k60.t0 t0VarO = substitutor.o(e1VarO0, p2Var);
        kotlin.jvm.internal.s.h(t0VarO, "safeSubstitute(...)");
        e1 e1VarA = h2.a(t0VarO);
        k60.t0 t0VarO2 = substitutor.o(C(), p2Var);
        kotlin.jvm.internal.s.h(t0VarO2, "safeSubstitute(...)");
        p0Var.V0(listP, e1VarA, h2.a(t0VarO2));
        return p0Var;
    }

    @Override // p40.h
    public e1 o() {
        e1 e1Var = this.f36782x;
        if (e1Var != null) {
            return e1Var;
        }
        kotlin.jvm.internal.s.y("defaultTypeImpl");
        return null;
    }

    @Override // p40.k1
    public e1 o0() {
        e1 e1Var = this.f36779p;
        if (e1Var != null) {
            return e1Var;
        }
        kotlin.jvm.internal.s.y("underlyingType");
        return null;
    }

    @Override // p40.k1
    public p40.e s() {
        if (x0.a(C())) {
            return null;
        }
        p40.h hVarH = C().M0().h();
        if (hVarH instanceof p40.e) {
            return (p40.e) hVarH;
        }
        return null;
    }
}
