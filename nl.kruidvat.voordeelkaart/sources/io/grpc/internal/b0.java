package io.grpc.internal;

import io.grpc.internal.k1;
import io.grpc.internal.s;
import io.grpc.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DelayedClientTransport.java */
/* JADX INFO: loaded from: classes5.dex */
final class b0 implements k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f38751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c30.n0 f38752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f38753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f38754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f38755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k1.a f38756h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.grpc.x f38758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n.j f38759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f38760l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.c0 f38749a = c30.c0.a(b0.class, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f38750b = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Collection<e> f38757i = new LinkedHashSet();

    /* JADX INFO: compiled from: DelayedClientTransport.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k1.a f38761a;

        a(k1.a aVar) {
            this.f38761a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38761a.c(true);
        }
    }

    /* JADX INFO: compiled from: DelayedClientTransport.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k1.a f38763a;

        b(k1.a aVar) {
            this.f38763a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38763a.c(false);
        }
    }

    /* JADX INFO: compiled from: DelayedClientTransport.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k1.a f38765a;

        c(k1.a aVar) {
            this.f38765a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38765a.e();
        }
    }

    /* JADX INFO: compiled from: DelayedClientTransport.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.grpc.x f38767a;

        d(io.grpc.x xVar) {
            this.f38767a = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.this.f38756h.a(this.f38767a);
        }
    }

    /* JADX INFO: compiled from: DelayedClientTransport.java */
    private class e extends c0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final n.g f38769j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final c30.p f38770k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final io.grpc.c[] f38771l;

        /* synthetic */ e(b0 b0Var, n.g gVar, io.grpc.c[] cVarArr, a aVar) {
            this(gVar, cVarArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Runnable A(t tVar) {
            c30.p pVarB = this.f38770k.b();
            try {
                r rVarC = tVar.c(this.f38769j.c(), this.f38769j.b(), this.f38769j.a(), this.f38771l);
                this.f38770k.f(pVarB);
                return w(rVarC);
            } catch (Throwable th2) {
                this.f38770k.f(pVarB);
                throw th2;
            }
        }

        @Override // io.grpc.internal.c0, io.grpc.internal.r
        public void c(io.grpc.x xVar) {
            super.c(xVar);
            synchronized (b0.this.f38750b) {
                try {
                    if (b0.this.f38755g != null) {
                        boolean zRemove = b0.this.f38757i.remove(this);
                        if (!b0.this.q() && zRemove) {
                            b0.this.f38752d.b(b0.this.f38754f);
                            if (b0.this.f38758j != null) {
                                b0.this.f38752d.b(b0.this.f38755g);
                                b0.this.f38755g = null;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            b0.this.f38752d.a();
        }

        @Override // io.grpc.internal.c0, io.grpc.internal.r
        public void m(x0 x0Var) {
            if (this.f38769j.a().j()) {
                x0Var.a("wait_for_ready");
            }
            super.m(x0Var);
        }

        @Override // io.grpc.internal.c0
        protected void u(io.grpc.x xVar) {
            for (io.grpc.c cVar : this.f38771l) {
                cVar.i(xVar);
            }
        }

        private e(n.g gVar, io.grpc.c[] cVarArr) {
            this.f38770k = c30.p.e();
            this.f38769j = gVar;
            this.f38771l = cVarArr;
        }
    }

    b0(Executor executor, c30.n0 n0Var) {
        this.f38751c = executor;
        this.f38752d = n0Var;
    }

    private e o(n.g gVar, io.grpc.c[] cVarArr) {
        e eVar = new e(this, gVar, cVarArr, null);
        this.f38757i.add(eVar);
        if (p() == 1) {
            this.f38752d.b(this.f38753e);
        }
        for (io.grpc.c cVar : cVarArr) {
            cVar.j();
        }
        return eVar;
    }

    @Override // io.grpc.internal.k1
    public final void b(io.grpc.x xVar) {
        Collection<e> collection;
        Runnable runnable;
        f(xVar);
        synchronized (this.f38750b) {
            try {
                collection = this.f38757i;
                runnable = this.f38755g;
                this.f38755g = null;
                if (!collection.isEmpty()) {
                    this.f38757i = Collections.EMPTY_LIST;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (runnable != null) {
            for (e eVar : collection) {
                Runnable runnableW = eVar.w(new g0(xVar, s.a.REFUSED, eVar.f38771l));
                if (runnableW != null) {
                    runnableW.run();
                }
            }
            this.f38752d.execute(runnable);
        }
    }

    @Override // io.grpc.internal.t
    public final r c(c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, io.grpc.c[] cVarArr) {
        r g0Var;
        try {
            w1 w1Var = new w1(h0Var, rVar, bVar);
            n.j jVar = null;
            long j11 = -1;
            while (true) {
                synchronized (this.f38750b) {
                    if (this.f38758j == null) {
                        n.j jVar2 = this.f38759k;
                        if (jVar2 != null) {
                            if (jVar != null && j11 == this.f38760l) {
                                g0Var = o(w1Var, cVarArr);
                                break;
                            }
                            j11 = this.f38760l;
                            t tVarK = r0.k(jVar2.a(w1Var), bVar.j());
                            if (tVarK != null) {
                                g0Var = tVarK.c(w1Var.c(), w1Var.b(), w1Var.a(), cVarArr);
                                break;
                            }
                            jVar = jVar2;
                        } else {
                            g0Var = o(w1Var, cVarArr);
                            break;
                        }
                    } else {
                        g0Var = new g0(this.f38758j, cVarArr);
                        break;
                    }
                }
            }
            return g0Var;
        } finally {
            this.f38752d.a();
        }
    }

    @Override // c30.e0
    public c30.c0 d() {
        return this.f38749a;
    }

    @Override // io.grpc.internal.k1
    public final void f(io.grpc.x xVar) {
        Runnable runnable;
        synchronized (this.f38750b) {
            try {
                if (this.f38758j != null) {
                    return;
                }
                this.f38758j = xVar;
                this.f38752d.b(new d(xVar));
                if (!q() && (runnable = this.f38755g) != null) {
                    this.f38752d.b(runnable);
                    this.f38755g = null;
                }
                this.f38752d.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.grpc.internal.k1
    public final Runnable g(k1.a aVar) {
        this.f38756h = aVar;
        this.f38753e = new a(aVar);
        this.f38754f = new b(aVar);
        this.f38755g = new c(aVar);
        return null;
    }

    final int p() {
        int size;
        synchronized (this.f38750b) {
            size = this.f38757i.size();
        }
        return size;
    }

    public final boolean q() {
        boolean z11;
        synchronized (this.f38750b) {
            z11 = !this.f38757i.isEmpty();
        }
        return z11;
    }

    final void r(n.j jVar) {
        Runnable runnable;
        synchronized (this.f38750b) {
            this.f38759k = jVar;
            this.f38760l++;
            if (jVar != null && q()) {
                ArrayList<e> arrayList = new ArrayList(this.f38757i);
                ArrayList arrayList2 = new ArrayList();
                for (e eVar : arrayList) {
                    n.f fVarA = jVar.a(eVar.f38769j);
                    io.grpc.b bVarA = eVar.f38769j.a();
                    t tVarK = r0.k(fVarA, bVarA.j());
                    if (tVarK != null) {
                        Executor executorE = this.f38751c;
                        if (bVarA.e() != null) {
                            executorE = bVarA.e();
                        }
                        Runnable runnableA = eVar.A(tVarK);
                        if (runnableA != null) {
                            executorE.execute(runnableA);
                        }
                        arrayList2.add(eVar);
                    }
                }
                synchronized (this.f38750b) {
                    try {
                        if (q()) {
                            this.f38757i.removeAll(arrayList2);
                            if (this.f38757i.isEmpty()) {
                                this.f38757i = new LinkedHashSet();
                            }
                            if (!q()) {
                                this.f38752d.b(this.f38754f);
                                if (this.f38758j != null && (runnable = this.f38755g) != null) {
                                    this.f38752d.b(runnable);
                                    this.f38755g = null;
                                }
                            }
                            this.f38752d.a();
                        }
                    } finally {
                    }
                }
            }
        }
    }
}
