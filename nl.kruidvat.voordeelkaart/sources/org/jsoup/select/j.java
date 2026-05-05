package org.jsoup.select;

import aj0.m;
import aj0.n;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Supplier;
import org.jsoup.nodes.s;
import org.jsoup.nodes.t;
import org.jsoup.nodes.u;
import org.jsoup.nodes.z;
import org.jsoup.select.j;

/* JADX INFO: compiled from: StructuralEvaluator.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class j extends org.jsoup.select.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.jsoup.select.d f59000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f59001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadLocal<IdentityHashMap<t, IdentityHashMap<t, Boolean>>> f59002c = new m(new Supplier() { // from class: cj0.k
        @Override // java.util.function.Supplier
        public final Object get() {
            return new IdentityHashMap();
        }
    });

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class a extends j {
        public a(org.jsoup.select.d dVar) {
            super(dVar);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return this.f59000a.e() * 8;
        }

        @Override // org.jsoup.select.j
        boolean l(org.jsoup.nodes.m mVar, t tVar) {
            if (mVar == tVar) {
                return false;
            }
            do {
                tVar = tVar.T();
                if (tVar == null) {
                    break;
                }
                if (m(mVar, tVar)) {
                    return true;
                }
            } while (tVar != mVar);
            return false;
        }

        public String toString() {
            return String.format("%s ", this.f59000a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class b extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final n<u<t>> f59003e = new n<>(new Supplier() { // from class: org.jsoup.select.k
            @Override // java.util.function.Supplier
            public final Object get() {
                return j.b.n();
            }
        });

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f59004d;

        public b(org.jsoup.select.d dVar) {
            super(dVar);
            this.f59004d = o(dVar);
        }

        public static /* synthetic */ u n() {
            return new u(new z(""), t.class);
        }

        private static boolean o(org.jsoup.select.d dVar) {
            if (!(dVar instanceof org.jsoup.select.c)) {
                return false;
            }
            for (org.jsoup.select.d dVar2 : ((org.jsoup.select.c) dVar).f58957a) {
                if ((dVar2 instanceof g) || (dVar2 instanceof d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return this.f59000a.e() * 10;
        }

        @Override // org.jsoup.select.j, org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            if (this.f59004d) {
                for (org.jsoup.nodes.m mVarU0 = mVar2.U0(); mVarU0 != null; mVarU0 = mVarU0.G()) {
                    if (mVarU0 != mVar2 && this.f59000a.f(mVar2, mVarU0)) {
                        return true;
                    }
                }
            }
            u<t> uVarB = f59003e.b();
            uVarB.d(mVar2);
            while (uVarB.hasNext()) {
                try {
                    t next = uVarB.next();
                    if (next != mVar2 && this.f59000a.h(mVar2, next)) {
                        return true;
                    }
                } finally {
                    f59003e.d(uVarB);
                }
            }
            f59003e.d(uVarB);
            return false;
        }

        @Override // org.jsoup.select.j
        boolean l(org.jsoup.nodes.m mVar, t tVar) {
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.f59000a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class c extends j {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final ArrayList<org.jsoup.select.d> f59005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f59006e;

        public c(org.jsoup.select.d dVar) {
            super(dVar);
            ArrayList<org.jsoup.select.d> arrayList = new ArrayList<>();
            this.f59005d = arrayList;
            this.f59006e = 2;
            arrayList.add(dVar);
            this.f59006e += dVar.e();
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return this.f59006e;
        }

        @Override // org.jsoup.select.j, org.jsoup.select.d
        protected void i() {
            Iterator<org.jsoup.select.d> it = this.f59005d.iterator();
            while (it.hasNext()) {
                it.next().i();
            }
            super.i();
        }

        @Override // org.jsoup.select.j
        boolean l(org.jsoup.nodes.m mVar, t tVar) {
            if (tVar == mVar) {
                return false;
            }
            for (int size = this.f59005d.size() - 1; size >= 0; size--) {
                if (tVar == null || !this.f59005d.get(size).h(mVar, tVar)) {
                    return false;
                }
                tVar = tVar.T();
            }
            return true;
        }

        void n(org.jsoup.select.d dVar) {
            this.f59005d.add(dVar);
            this.f59006e += dVar.e();
            this.f59001b = dVar.j() | this.f59001b;
        }

        public String toString() {
            return aj0.t.p(this.f59005d, " > ");
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class d extends j {
        public d(org.jsoup.select.d dVar) {
            super(dVar);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return this.f59000a.e() + 2;
        }

        @Override // org.jsoup.select.j
        boolean l(org.jsoup.nodes.m mVar, t tVar) {
            if (mVar == tVar) {
                return false;
            }
            t tVarX = this.f59001b ? tVar.X() : tVar.W();
            return tVarX != null && m(mVar, tVarX);
        }

        public String toString() {
            return String.format("%s + ", this.f59000a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class e extends j {
        public e(org.jsoup.select.d dVar) {
            super(dVar);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return this.f59000a.e() + 2;
        }

        @Override // org.jsoup.select.j
        boolean l(org.jsoup.nodes.m mVar, t tVar) {
            return this.f59000a.h(mVar, tVar);
        }

        public String toString() {
            return String.format(":is(%s)", this.f59000a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class f extends j {
        public f(org.jsoup.select.d dVar) {
            super(dVar);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return this.f59000a.e() + 2;
        }

        @Override // org.jsoup.select.j
        boolean l(org.jsoup.nodes.m mVar, t tVar) {
            return !m(mVar, tVar);
        }

        public String toString() {
            return String.format(":not(%s)", this.f59000a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class g extends j {
        public g(org.jsoup.select.d dVar) {
            super(dVar);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return this.f59000a.e() * 3;
        }

        @Override // org.jsoup.select.j
        boolean l(org.jsoup.nodes.m mVar, t tVar) {
            if (mVar == tVar) {
                return false;
            }
            for (t tVarY = tVar.y(); tVarY != null && tVarY != tVar; tVarY = tVarY.H()) {
                if (m(mVar, tVarY)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("%s ~ ", this.f59000a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class h extends org.jsoup.select.d {
        h() {
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 1;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar == mVar2;
        }

        public String toString() {
            return ">";
        }
    }

    public j(org.jsoup.select.d dVar) {
        this.f59000a = dVar;
        this.f59001b = dVar.j();
    }

    @Override // org.jsoup.select.d
    public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
        return l(mVar, mVar2);
    }

    @Override // org.jsoup.select.d
    boolean g(org.jsoup.nodes.m mVar, s sVar) {
        return l(mVar, sVar);
    }

    @Override // org.jsoup.select.d
    protected void i() {
        this.f59002c.get().clear();
        this.f59000a.i();
        super.i();
    }

    @Override // org.jsoup.select.d
    boolean j() {
        return this.f59001b;
    }

    abstract boolean l(org.jsoup.nodes.m mVar, t tVar);

    boolean m(final org.jsoup.nodes.m mVar, t tVar) {
        return this.f59002c.get().computeIfAbsent(mVar, aj0.e.e()).computeIfAbsent(tVar, new Function() { // from class: org.jsoup.select.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.f58998a.f59000a.h(mVar, (t) obj));
            }
        }).booleanValue();
    }
}
