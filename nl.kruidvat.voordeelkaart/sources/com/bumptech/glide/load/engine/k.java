package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.o;
import go.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EngineJob.java */
/* JADX INFO: loaded from: classes3.dex */
class k<R> implements h.b<R>, a.f {
    private static final c F = new c();
    private boolean A;
    o<?> B;
    private h<R> C;
    private volatile boolean D;
    private boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f14206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final go.c f14207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o.a f14208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n7.d<k<?>> f14209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f14210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f14211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final on.a f14212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final on.a f14213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final on.a f14214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final on.a f14215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f14216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private jn.e f14217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f14218m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f14219n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f14220o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f14221p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ln.c<?> f14222q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    jn.a f14223r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14224x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    GlideException f14225y;

    /* JADX INFO: compiled from: EngineJob.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ao.j f14226a;

        a(ao.j jVar) {
            this.f14226a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f14226a.h()) {
                synchronized (k.this) {
                    try {
                        if (k.this.f14206a.b(this.f14226a)) {
                            k.this.f(this.f14226a);
                        }
                        k.this.i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ao.j f14228a;

        b(ao.j jVar) {
            this.f14228a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f14228a.h()) {
                synchronized (k.this) {
                    try {
                        if (k.this.f14206a.b(this.f14228a)) {
                            k.this.B.c();
                            k.this.g(this.f14228a);
                            k.this.r(this.f14228a);
                        }
                        k.this.i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static class c {
        c() {
        }

        public <R> o<R> a(ln.c<R> cVar, boolean z11, jn.e eVar, o.a aVar) {
            return new o<>(cVar, z11, true, eVar, aVar);
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ao.j f14230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f14231b;

        d(ao.j jVar, Executor executor) {
            this.f14230a = jVar;
            this.f14231b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f14230a.equals(((d) obj).f14230a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14230a.hashCode();
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f14232a;

        e() {
            this(new ArrayList(2));
        }

        private static d d(ao.j jVar) {
            return new d(jVar, fo.e.a());
        }

        void a(ao.j jVar, Executor executor) {
            this.f14232a.add(new d(jVar, executor));
        }

        boolean b(ao.j jVar) {
            return this.f14232a.contains(d(jVar));
        }

        e c() {
            return new e(new ArrayList(this.f14232a));
        }

        void clear() {
            this.f14232a.clear();
        }

        void f(ao.j jVar) {
            this.f14232a.remove(d(jVar));
        }

        boolean isEmpty() {
            return this.f14232a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.f14232a.iterator();
        }

        int size() {
            return this.f14232a.size();
        }

        e(List<d> list) {
            this.f14232a = list;
        }
    }

    k(on.a aVar, on.a aVar2, on.a aVar3, on.a aVar4, l lVar, o.a aVar5, n7.d<k<?>> dVar) {
        this(aVar, aVar2, aVar3, aVar4, lVar, aVar5, dVar, F);
    }

    private on.a j() {
        return this.f14219n ? this.f14214i : this.f14220o ? this.f14215j : this.f14213h;
    }

    private boolean m() {
        return this.A || this.f14224x || this.D;
    }

    private synchronized void q() {
        if (this.f14217l == null) {
            throw new IllegalArgumentException();
        }
        this.f14206a.clear();
        this.f14217l = null;
        this.B = null;
        this.f14222q = null;
        this.A = false;
        this.D = false;
        this.f14224x = false;
        this.E = false;
        this.C.z(false);
        this.C = null;
        this.f14225y = null;
        this.f14223r = null;
        this.f14209d.a(this);
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void a(h<?> hVar) {
        j().execute(hVar);
    }

    synchronized void b(ao.j jVar, Executor executor) {
        try {
            this.f14207b.c();
            this.f14206a.a(jVar, executor);
            if (this.f14224x) {
                k(1);
                executor.execute(new b(jVar));
            } else if (this.A) {
                k(1);
                executor.execute(new a(jVar));
            } else {
                fo.k.b(!this.D, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // go.a.f
    @NonNull
    public go.c c() {
        return this.f14207b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.h.b
    public void d(ln.c<R> cVar, jn.a aVar, boolean z11) {
        synchronized (this) {
            this.f14222q = cVar;
            this.f14223r = aVar;
            this.E = z11;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void e(GlideException glideException) {
        synchronized (this) {
            this.f14225y = glideException;
        }
        n();
    }

    void f(ao.j jVar) {
        try {
            jVar.e(this.f14225y);
        } catch (Throwable th2) {
            throw new com.bumptech.glide.load.engine.b(th2);
        }
    }

    void g(ao.j jVar) {
        try {
            jVar.d(this.B, this.f14223r, this.E);
        } catch (Throwable th2) {
            throw new com.bumptech.glide.load.engine.b(th2);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.D = true;
        this.C.b();
        this.f14211f.d(this, this.f14217l);
    }

    void i() {
        o<?> oVar;
        synchronized (this) {
            try {
                this.f14207b.c();
                fo.k.b(m(), "Not yet complete!");
                int iDecrementAndGet = this.f14216k.decrementAndGet();
                fo.k.b(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    oVar = this.B;
                    q();
                } else {
                    oVar = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (oVar != null) {
            oVar.g();
        }
    }

    synchronized void k(int i11) {
        o<?> oVar;
        fo.k.b(m(), "Not yet complete!");
        if (this.f14216k.getAndAdd(i11) == 0 && (oVar = this.B) != null) {
            oVar.c();
        }
    }

    synchronized k<R> l(jn.e eVar, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f14217l = eVar;
        this.f14218m = z11;
        this.f14219n = z12;
        this.f14220o = z13;
        this.f14221p = z14;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f14207b.c();
                if (this.D) {
                    q();
                    return;
                }
                if (this.f14206a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.A) {
                    throw new IllegalStateException("Already failed once");
                }
                this.A = true;
                jn.e eVar = this.f14217l;
                e eVarC = this.f14206a.c();
                k(eVarC.size() + 1);
                this.f14211f.a(this, eVar, null);
                for (d dVar : eVarC) {
                    dVar.f14231b.execute(new a(dVar.f14230a));
                }
                i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void o() {
        synchronized (this) {
            try {
                this.f14207b.c();
                if (this.D) {
                    this.f14222q.b();
                    q();
                    return;
                }
                if (this.f14206a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f14224x) {
                    throw new IllegalStateException("Already have resource");
                }
                this.B = this.f14210e.a(this.f14222q, this.f14218m, this.f14217l, this.f14208c);
                this.f14224x = true;
                e eVarC = this.f14206a.c();
                k(eVarC.size() + 1);
                this.f14211f.a(this, this.f14217l, this.B);
                for (d dVar : eVarC) {
                    dVar.f14231b.execute(new b(dVar.f14230a));
                }
                i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    boolean p() {
        return this.f14221p;
    }

    synchronized void r(ao.j jVar) {
        try {
            this.f14207b.c();
            this.f14206a.f(jVar);
            if (this.f14206a.isEmpty()) {
                h();
                if (this.f14224x || this.A) {
                    if (this.f14216k.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void s(h<R> hVar) {
        try {
            this.C = hVar;
            (hVar.J() ? this.f14212g : j()).execute(hVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    k(on.a aVar, on.a aVar2, on.a aVar3, on.a aVar4, l lVar, o.a aVar5, n7.d<k<?>> dVar, c cVar) {
        this.f14206a = new e();
        this.f14207b = go.c.a();
        this.f14216k = new AtomicInteger();
        this.f14212g = aVar;
        this.f14213h = aVar2;
        this.f14214i = aVar3;
        this.f14215j = aVar4;
        this.f14211f = lVar;
        this.f14208c = aVar5;
        this.f14209d = dVar;
        this.f14210e = cVar;
    }
}
