package k60;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: AbstractTypeConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j60.i<b> f43244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f43245c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    final class a implements x1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l60.g f43246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l30.m f43247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f43248c;

        public a(q qVar, l60.g kotlinTypeRefiner) {
            kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f43248c = qVar;
            this.f43246a = kotlinTypeRefiner;
            this.f43247b = l30.n.a(l30.q.PUBLICATION, new p(this, qVar));
        }

        private final List<t0> c() {
            return (List) this.f43247b.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List e(a aVar, q qVar) {
            return l60.h.b(aVar.f43246a, qVar.m());
        }

        @Override // k60.x1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<t0> m() {
            return c();
        }

        public boolean equals(Object obj) {
            return this.f43248c.equals(obj);
        }

        @Override // k60.x1
        public m40.j f() {
            m40.j jVarF = this.f43248c.f();
            kotlin.jvm.internal.s.h(jVarF, "getBuiltIns(...)");
            return jVarF;
        }

        @Override // k60.x1
        public x1 g(l60.g kotlinTypeRefiner) {
            kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f43248c.g(kotlinTypeRefiner);
        }

        @Override // k60.x1
        public List<p40.l1> getParameters() {
            List<p40.l1> parameters = this.f43248c.getParameters();
            kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
            return parameters;
        }

        @Override // k60.x1
        public p40.h h() {
            return this.f43248c.h();
        }

        public int hashCode() {
            return this.f43248c.hashCode();
        }

        @Override // k60.x1
        public boolean i() {
            return this.f43248c.i();
        }

        public String toString() {
            return this.f43248c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection<t0> f43249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<? extends t0> f43250b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Collection<? extends t0> allSupertypes) {
            kotlin.jvm.internal.s.i(allSupertypes, "allSupertypes");
            this.f43249a = allSupertypes;
            this.f43250b = kotlin.collections.u.e(m60.l.f49483a.l());
        }

        public final Collection<t0> a() {
            return this.f43249a;
        }

        public final List<t0> b() {
            return this.f43250b;
        }

        public final void c(List<? extends t0> list) {
            kotlin.jvm.internal.s.i(list, "<set-?>");
            this.f43250b = list;
        }
    }

    public q(j60.n storageManager) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        this.f43244b = storageManager.a(new i(this), j.f43205a, new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b B(q qVar) {
        return new b(qVar.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b C(boolean z11) {
        return new b(kotlin.collections.u.e(m60.l.f49483a.l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(q qVar, b supertypes) {
        kotlin.jvm.internal.s.i(supertypes, "supertypes");
        Collection<t0> collectionA = qVar.w().a(qVar, supertypes.a(), new l(qVar), new m(qVar));
        if (collectionA.isEmpty()) {
            t0 t0VarT = qVar.t();
            collectionA = t0VarT != null ? kotlin.collections.u.e(t0VarT) : null;
            if (collectionA == null) {
                collectionA = kotlin.collections.u.n();
            }
        }
        if (qVar.v()) {
            qVar.w().a(qVar, collectionA, new n(qVar), new o(qVar));
        }
        List<t0> listK1 = collectionA instanceof List ? (List) collectionA : null;
        if (listK1 == null) {
            listK1 = kotlin.collections.u.k1(collectionA);
        }
        supertypes.c(qVar.y(listK1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable E(q qVar, x1 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return qVar.q(it, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(q qVar, t0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        qVar.A(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable G(q qVar, x1 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return qVar.q(it, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(q qVar, t0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        qVar.z(it);
        return l30.j0.f45804a;
    }

    private final Collection<t0> q(x1 x1Var, boolean z11) {
        List listP0;
        q qVar = x1Var instanceof q ? (q) x1Var : null;
        if (qVar != null && (listP0 = kotlin.collections.u.P0(qVar.f43244b.invoke().a(), qVar.u(z11))) != null) {
            return listP0;
        }
        Collection<t0> collectionM = x1Var.m();
        kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
        return collectionM;
    }

    protected void A(t0 type) {
        kotlin.jvm.internal.s.i(type, "type");
    }

    @Override // k60.x1
    public x1 g(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this, kotlinTypeRefiner);
    }

    protected abstract Collection<t0> r();

    protected abstract t0 t();

    protected Collection<t0> u(boolean z11) {
        return kotlin.collections.u.n();
    }

    protected boolean v() {
        return this.f43245c;
    }

    protected abstract p40.j1 w();

    @Override // k60.x1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public List<t0> m() {
        return this.f43244b.invoke().b();
    }

    protected List<t0> y(List<t0> supertypes) {
        kotlin.jvm.internal.s.i(supertypes, "supertypes");
        return supertypes;
    }

    protected void z(t0 type) {
        kotlin.jvm.internal.s.i(type, "type");
    }
}
