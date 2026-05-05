package h50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k60.f2;
import k60.k2;
import k60.p2;
import k60.t1;
import k60.x1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.e1;
import p40.j1;
import p40.l1;
import p40.m0;
import p40.p1;
import p40.q1;
import p40.w1;

/* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends s40.j implements f50.c {
    public static final a E = new a(null);
    private static final Set<String> F = kotlin.collections.a1.i("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");
    private final d60.g A;
    private final z0 B;
    private final q40.h C;
    private final j60.i<List<l1>> D;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g50.k f34561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k50.g f34562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p40.e f34563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g50.k f34564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final l30.m f34565m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p40.f f34566n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p40.e0 f34567o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final w1 f34568p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f34569q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f34570r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final z f34571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final e1<z> f34572y;

    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    final class b extends k60.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j60.i<List<l1>> f34573d;

        public b() {
            super(n.this.f34564l.e());
            this.f34573d = n.this.f34564l.e().f(new o(n.this));
        }

        private final k60.t0 L() {
            t50.c cVarB;
            ArrayList arrayList;
            t50.c cVarM = M();
            if (cVarM == null || cVarM.c() || !cVarM.h(m40.p.A)) {
                cVarM = null;
            }
            if (cVarM == null) {
                cVarB = d50.r.f23191a.b(a60.e.o(n.this));
                if (cVarB == null) {
                    return null;
                }
            } else {
                cVarB = cVarM;
            }
            p40.e eVarB = a60.e.B(n.this.f34564l.d(), cVarB, x40.d.FROM_JAVA_LOADER);
            if (eVarB == null) {
                return null;
            }
            int size = eVarB.j().getParameters().size();
            List<l1> parameters = n.this.j().getParameters();
            kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
            int size2 = parameters.size();
            if (size2 == size) {
                arrayList = new ArrayList(kotlin.collections.u.y(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new f2(p2.INVARIANT, ((l1) it.next()).o()));
                }
            } else {
                if (size2 != 1 || size <= 1 || cVarM != null) {
                    return null;
                }
                f2 f2Var = new f2(p2.INVARIANT, ((l1) kotlin.collections.u.T0(parameters)).o());
                f40.g gVar = new f40.g(1, size);
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(gVar, 10));
                Iterator<Integer> it2 = gVar.iterator();
                while (it2.hasNext()) {
                    ((kotlin.collections.o0) it2).nextInt();
                    arrayList2.add(f2Var);
                }
                arrayList = arrayList2;
            }
            return k60.w0.h(t1.f43260b.k(), eVarB, arrayList);
        }

        private final t50.c M() {
            String strB;
            q40.h annotations = n.this.getAnnotations();
            t50.c PURELY_IMPLEMENTS_ANNOTATION = d50.j0.f23147r;
            kotlin.jvm.internal.s.h(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            q40.c cVarK = annotations.k(PURELY_IMPLEMENTS_ANNOTATION);
            if (cVarK == null) {
                return null;
            }
            Object objU0 = kotlin.collections.u.U0(cVarK.a().values());
            y50.y yVar = objU0 instanceof y50.y ? (y50.y) objU0 : null;
            if (yVar == null || (strB = yVar.b()) == null || !t50.e.e(strB)) {
                return null;
            }
            return new t50.c(strB);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List N(n nVar) {
            return p1.g(nVar);
        }

        @Override // k60.w, k60.x1
        /* JADX INFO: renamed from: J */
        public p40.e h() {
            return n.this;
        }

        @Override // k60.x1
        public List<l1> getParameters() {
            return this.f34573d.invoke();
        }

        @Override // k60.x1
        public boolean i() {
            return true;
        }

        @Override // k60.q
        protected Collection<k60.t0> r() {
            Collection<k50.j> collectionM = n.this.R0().m();
            ArrayList arrayList = new ArrayList(collectionM.size());
            ArrayList<k50.x> arrayList2 = new ArrayList(0);
            k60.t0 t0VarL = L();
            Iterator<k50.j> it = collectionM.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                k50.j next = it.next();
                k60.t0 t0VarQ = n.this.f34564l.a().r().q(n.this.f34564l.g().p(next, i50.b.b(k2.SUPERTYPE, false, false, null, 7, null)), n.this.f34564l);
                if (t0VarQ.M0().h() instanceof m0.b) {
                    arrayList2.add(next);
                }
                if (!kotlin.jvm.internal.s.e(t0VarQ.M0(), t0VarL != null ? t0VarL.M0() : null) && !m40.j.c0(t0VarQ)) {
                    arrayList.add(t0VarQ);
                }
            }
            p40.e eVar = n.this.f34563k;
            u60.a.a(arrayList, eVar != null ? o40.y.a(eVar, n.this).c().q(eVar.o(), p2.INVARIANT) : null);
            u60.a.a(arrayList, t0VarL);
            if (!arrayList2.isEmpty()) {
                g60.w wVarC = n.this.f34564l.a().c();
                p40.e eVarH = h();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(arrayList2, 10));
                for (k50.x xVar : arrayList2) {
                    kotlin.jvm.internal.s.g(xVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((k50.j) xVar).D());
                }
                wVarC.a(eVarH, arrayList3);
            }
            return !arrayList.isEmpty() ? kotlin.collections.u.k1(arrayList) : kotlin.collections.u.e(n.this.f34564l.d().f().i());
        }

        public String toString() {
            String strB = n.this.getName().b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            return strB;
        }

        @Override // k60.q
        protected j1 w() {
            return n.this.f34564l.a().v();
        }
    }

    public /* synthetic */ n(g50.k kVar, p40.m mVar, k50.g gVar, p40.e eVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, mVar, gVar, (i11 & 8) != 0 ? null : eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List P0(n nVar) {
        List<k50.y> typeParameters = nVar.f34562j.getTypeParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(typeParameters, 10));
        for (k50.y yVar : typeParameters) {
            l1 l1VarA = nVar.f34564l.f().a(yVar);
            if (l1VarA == null) {
                throw new AssertionError("Parameter " + yVar + " surely belongs to class " + nVar.f34562j + ", so it must be resolved");
            }
            arrayList.add(l1VarA);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List V0(n nVar) {
        t50.b bVarN = a60.e.n(nVar);
        if (bVarN != null) {
            return nVar.f34561i.a().f().a(bVarN);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z W0(n nVar, l60.g it) {
        kotlin.jvm.internal.s.i(it, "it");
        return new z(nVar.f34564l, nVar, nVar.f34562j, nVar.f34563k != null, nVar.f34571x);
    }

    @Override // p40.e
    public boolean H0() {
        return false;
    }

    public final n O0(e50.j javaResolverCache, p40.e eVar) {
        kotlin.jvm.internal.s.i(javaResolverCache, "javaResolverCache");
        g50.k kVar = this.f34564l;
        g50.k kVarM = g50.c.m(kVar, kVar.a().x(javaResolverCache));
        p40.m mVarB = b();
        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
        return new n(kVarM, mVarB, this.f34562j, eVar);
    }

    @Override // p40.e
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public List<p40.d> l() {
        return this.f34571x.a1().invoke();
    }

    @Override // s40.a, p40.e
    public d60.k R() {
        return this.A;
    }

    public final k50.g R0() {
        return this.f34562j;
    }

    @Override // p40.e
    public q1<k60.e1> S() {
        return null;
    }

    public final List<k50.a> S0() {
        return (List) this.f34565m.getValue();
    }

    @Override // s40.a, p40.e
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public z U() {
        d60.k kVarU = super.U();
        kotlin.jvm.internal.s.g(kVarU, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (z) kVarU;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s40.z
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public z z0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (z) this.f34572y.c(kotlinTypeRefiner);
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
        return this.C;
    }

    @Override // p40.e
    public p40.f getKind() {
        return this.f34566n;
    }

    @Override // p40.e, p40.d0, p40.q
    public p40.u getVisibility() {
        if (!kotlin.jvm.internal.s.e(this.f34568p, p40.t.f60939a) || this.f34562j.n() != null) {
            return d50.v0.d(this.f34568p);
        }
        p40.u uVar = d50.y.f23228a;
        kotlin.jvm.internal.s.f(uVar);
        return uVar;
    }

    @Override // p40.e
    public boolean h() {
        return false;
    }

    @Override // p40.e
    public d60.k i0() {
        return this.B;
    }

    @Override // p40.h
    public x1 j() {
        return this.f34570r;
    }

    @Override // p40.e
    public p40.e j0() {
        return null;
    }

    @Override // p40.e, p40.i
    public List<l1> p() {
        return this.D.invoke();
    }

    @Override // p40.e, p40.d0
    public p40.e0 q() {
        return this.f34567o;
    }

    @Override // p40.e
    public boolean r() {
        return false;
    }

    public String toString() {
        return "Lazy Java class " + a60.e.p(this);
    }

    @Override // p40.i
    public boolean w() {
        return this.f34569q;
    }

    @Override // p40.e
    public p40.d z() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(g50.k outerContext, p40.m containingDeclaration, k50.g jClass, p40.e eVar) {
        p40.e0 e0VarA;
        super(outerContext.e(), containingDeclaration, jClass.getName(), outerContext.a().t().a(jClass), false);
        kotlin.jvm.internal.s.i(outerContext, "outerContext");
        kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.s.i(jClass, "jClass");
        this.f34561i = outerContext;
        this.f34562j = jClass;
        this.f34563k = eVar;
        g50.k kVarF = g50.c.f(outerContext, this, jClass, 0, 4, null);
        this.f34564l = kVarF;
        kVarF.a().h().c(jClass, this);
        jClass.J();
        this.f34565m = l30.n.b(new k(this));
        this.f34566n = jClass.p() ? p40.f.ANNOTATION_CLASS : jClass.I() ? p40.f.INTERFACE : jClass.w() ? p40.f.ENUM_CLASS : p40.f.CLASS;
        if (jClass.p() || jClass.w()) {
            e0VarA = p40.e0.FINAL;
        } else {
            e0VarA = p40.e0.Companion.a(jClass.y(), jClass.y() || jClass.isAbstract() || jClass.I(), !jClass.isFinal());
        }
        this.f34567o = e0VarA;
        this.f34568p = jClass.getVisibility();
        this.f34569q = (jClass.n() == null || jClass.g()) ? false : true;
        this.f34570r = new b();
        z zVar = new z(kVarF, this, jClass, eVar != null, null, 16, null);
        this.f34571x = zVar;
        this.f34572y = e1.f60908e.a(this, kVarF.e(), kVarF.a().k().d(), new l(this));
        this.A = new d60.g(zVar);
        this.B = new z0(kVarF, jClass, this);
        this.C = g50.h.a(kVarF, jClass);
        this.D = kVarF.e().f(new m(this));
    }
}
