package p40;

import d60.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k60.p2;

/* JADX INFO: compiled from: NotFoundClasses.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j60.n f60923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f60924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.g<t50.c, n0> f60925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.g<a, e> f60926d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t50.b f60927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<Integer> f60928b;

        public a(t50.b classId, List<Integer> typeParametersCount) {
            kotlin.jvm.internal.s.i(classId, "classId");
            kotlin.jvm.internal.s.i(typeParametersCount, "typeParametersCount");
            this.f60927a = classId;
            this.f60928b = typeParametersCount;
        }

        public final t50.b a() {
            return this.f60927a;
        }

        public final List<Integer> b() {
            return this.f60928b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.s.e(this.f60927a, aVar.f60927a) && kotlin.jvm.internal.s.e(this.f60928b, aVar.f60928b);
        }

        public int hashCode() {
            return (this.f60927a.hashCode() * 31) + this.f60928b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f60927a + ", typeParametersCount=" + this.f60928b + ')';
        }
    }

    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class b extends s40.j {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f60929i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final List<l1> f60930j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final k60.v f60931k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(j60.n storageManager, m container, t50.f name, boolean z11, int i11) {
            super(storageManager, container, name, g1.f60915a, false);
            kotlin.jvm.internal.s.i(storageManager, "storageManager");
            kotlin.jvm.internal.s.i(container, "container");
            kotlin.jvm.internal.s.i(name, "name");
            this.f60929i = z11;
            f40.g gVarW = f40.k.w(0, i11);
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(gVarW, 10));
            Iterator<Integer> it = gVarW.iterator();
            while (it.hasNext()) {
                int iNextInt = ((kotlin.collections.o0) it).nextInt();
                q40.h hVarB = q40.h.f62446x0.b();
                p2 p2Var = p2.INVARIANT;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('T');
                sb2.append(iNextInt);
                arrayList.add(s40.t0.Q0(this, hVarB, false, p2Var, t50.f.i(sb2.toString()), iNextInt, storageManager));
            }
            this.f60930j = arrayList;
            this.f60931k = new k60.v(this, p1.g(this), kotlin.collections.a1.c(a60.e.s(this).f().i()), storageManager);
        }

        @Override // p40.e
        public boolean H0() {
            return false;
        }

        @Override // p40.e
        /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
        public k.b i0() {
            return k.b.f23280b;
        }

        @Override // p40.h
        /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
        public k60.v j() {
            return this.f60931k;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // s40.z
        /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
        public k.b z0(l60.g kotlinTypeRefiner) {
            kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
            return k.b.f23280b;
        }

        @Override // p40.e
        public q1<k60.e1> S() {
            return null;
        }

        @Override // p40.d0
        public boolean V() {
            return false;
        }

        @Override // s40.j, p40.d0
        public boolean X() {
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
            return q40.h.f62446x0.b();
        }

        @Override // p40.e
        public f getKind() {
            return f.CLASS;
        }

        @Override // p40.e, p40.d0, p40.q
        public u getVisibility() {
            u PUBLIC = t.f60943e;
            kotlin.jvm.internal.s.h(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // p40.e
        public boolean h() {
            return false;
        }

        @Override // p40.e
        public e j0() {
            return null;
        }

        @Override // p40.e
        public Collection<d> l() {
            return kotlin.collections.a1.d();
        }

        @Override // p40.e, p40.i
        public List<l1> p() {
            return this.f60930j;
        }

        @Override // p40.e, p40.d0
        public e0 q() {
            return e0.FINAL;
        }

        @Override // p40.e
        public boolean r() {
            return false;
        }

        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // p40.i
        public boolean w() {
            return this.f60929i;
        }

        @Override // p40.e
        public d z() {
            return null;
        }
    }

    public m0(j60.n storageManager, h0 module) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(module, "module");
        this.f60923a = storageManager;
        this.f60924b = module;
        this.f60925c = storageManager.c(new k0(this));
        this.f60926d = storageManager.c(new l0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e c(m0 m0Var, a aVar) {
        n0 n0VarInvoke;
        kotlin.jvm.internal.s.i(aVar, "<destruct>");
        t50.b bVarA = aVar.a();
        List<Integer> listB = aVar.b();
        if (bVarA.i()) {
            throw new UnsupportedOperationException("Unresolved local class: " + bVarA);
        }
        t50.b bVarE = bVarA.e();
        if (bVarE == null || (n0VarInvoke = m0Var.d(bVarE, kotlin.collections.u.j0(listB, 1))) == null) {
            n0VarInvoke = m0Var.f60925c.invoke(bVarA.f());
        }
        m mVar = n0VarInvoke;
        boolean zJ = bVarA.j();
        j60.n nVar = m0Var.f60923a;
        t50.f fVarH = bVarA.h();
        Integer num = (Integer) kotlin.collections.u.u0(listB);
        return new b(nVar, mVar, fVarH, zJ, num != null ? num.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 e(m0 m0Var, t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return new s40.p(m0Var.f60924b, fqName);
    }

    public final e d(t50.b classId, List<Integer> typeParametersCount) {
        kotlin.jvm.internal.s.i(classId, "classId");
        kotlin.jvm.internal.s.i(typeParametersCount, "typeParametersCount");
        return this.f60926d.invoke(new a(classId, typeParametersCount));
    }
}
