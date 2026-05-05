package io.grpc.internal;

import io.grpc.c;
import io.grpc.internal.q2;
import io.grpc.internal.s;
import io.grpc.r;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: RetriableStream.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class c2<ReqT> implements io.grpc.internal.r {
    static final r.g<String> A;
    static final r.g<String> B;
    private static final io.grpc.x C;
    private static Random D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.h0<ReqT, ?> f38856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f38857b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f38859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.grpc.r f38860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d2 f38861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t0 f38862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f38863h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t f38865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f38866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f38867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d0 f38868m;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private y f38874s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f38875t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private io.grpc.internal.s f38876u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private u f38877v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private u f38878w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f38879x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private io.grpc.x f38880y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f38881z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f38858c = new c30.n0(new a());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f38864i = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final x0 f38869n = new x0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile a0 f38870o = new a0(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AtomicBoolean f38871p = new AtomicBoolean();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicInteger f38872q = new AtomicInteger();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicInteger f38873r = new AtomicInteger();

    /* JADX INFO: compiled from: RetriableStream.java */
    class a implements Thread.UncaughtExceptionHandler {
        a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th2) {
            throw io.grpc.x.k(th2).q("Uncaught exception in the SynchronizationContext. Re-thrown.").d();
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private static final class a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f38883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List<r> f38884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Collection<c0> f38885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Collection<c0> f38886d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f38887e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final c0 f38888f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final boolean f38889g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final boolean f38890h;

        a0(List<r> list, Collection<c0> collection, Collection<c0> collection2, c0 c0Var, boolean z11, boolean z12, boolean z13, int i11) {
            this.f38884b = list;
            this.f38885c = (Collection) ct.o.o(collection, "drainedSubstreams");
            this.f38888f = c0Var;
            this.f38886d = collection2;
            this.f38889g = z11;
            this.f38883a = z12;
            this.f38890h = z13;
            this.f38887e = i11;
            ct.o.u(!z12 || list == null, "passThrough should imply buffer is null");
            ct.o.u((z12 && c0Var == null) ? false : true, "passThrough should imply winningSubstream != null");
            ct.o.u(!z12 || (collection.size() == 1 && collection.contains(c0Var)) || (collection.size() == 0 && c0Var.f38912b), "passThrough should imply winningSubstream is drained");
            ct.o.u((z11 && c0Var == null) ? false : true, "cancelled should imply committed");
        }

        a0 a(c0 c0Var) {
            Collection collectionUnmodifiableCollection;
            ct.o.u(!this.f38890h, "hedging frozen");
            ct.o.u(this.f38888f == null, "already committed");
            if (this.f38886d == null) {
                collectionUnmodifiableCollection = Collections.singleton(c0Var);
            } else {
                ArrayList arrayList = new ArrayList(this.f38886d);
                arrayList.add(c0Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            return new a0(this.f38884b, this.f38885c, collectionUnmodifiableCollection, this.f38888f, this.f38889g, this.f38883a, this.f38890h, this.f38887e + 1);
        }

        a0 b() {
            return new a0(this.f38884b, this.f38885c, this.f38886d, this.f38888f, true, this.f38883a, this.f38890h, this.f38887e);
        }

        a0 c(c0 c0Var) {
            List<r> list;
            boolean z11;
            Collection collectionSingleton;
            ct.o.u(this.f38888f == null, "Already committed");
            List<r> list2 = this.f38884b;
            if (this.f38885c.contains(c0Var)) {
                collectionSingleton = Collections.singleton(c0Var);
                list = null;
                z11 = true;
            } else {
                list = list2;
                z11 = false;
                collectionSingleton = Collections.EMPTY_LIST;
            }
            return new a0(list, collectionSingleton, this.f38886d, c0Var, this.f38889g, z11, this.f38890h, this.f38887e);
        }

        a0 d() {
            return this.f38890h ? this : new a0(this.f38884b, this.f38885c, this.f38886d, this.f38888f, this.f38889g, this.f38883a, true, this.f38887e);
        }

        a0 e(c0 c0Var) {
            ArrayList arrayList = new ArrayList(this.f38886d);
            arrayList.remove(c0Var);
            return new a0(this.f38884b, this.f38885c, Collections.unmodifiableCollection(arrayList), this.f38888f, this.f38889g, this.f38883a, this.f38890h, this.f38887e);
        }

        a0 f(c0 c0Var, c0 c0Var2) {
            ArrayList arrayList = new ArrayList(this.f38886d);
            arrayList.remove(c0Var);
            arrayList.add(c0Var2);
            return new a0(this.f38884b, this.f38885c, Collections.unmodifiableCollection(arrayList), this.f38888f, this.f38889g, this.f38883a, this.f38890h, this.f38887e);
        }

        a0 g(c0 c0Var) {
            c0Var.f38912b = true;
            if (!this.f38885c.contains(c0Var)) {
                return this;
            }
            ArrayList arrayList = new ArrayList(this.f38885c);
            arrayList.remove(c0Var);
            return new a0(this.f38884b, Collections.unmodifiableCollection(arrayList), this.f38886d, this.f38888f, this.f38889g, this.f38883a, this.f38890h, this.f38887e);
        }

        a0 h(c0 c0Var) {
            Collection collectionUnmodifiableCollection;
            ct.o.u(!this.f38883a, "Already passThrough");
            if (c0Var.f38912b) {
                collectionUnmodifiableCollection = this.f38885c;
            } else if (this.f38885c.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(c0Var);
            } else {
                ArrayList arrayList = new ArrayList(this.f38885c);
                arrayList.add(c0Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            Collection collection = collectionUnmodifiableCollection;
            c0 c0Var2 = this.f38888f;
            boolean z11 = c0Var2 != null;
            List<r> list = this.f38884b;
            if (z11) {
                ct.o.u(c0Var2 == c0Var, "Another RPC attempt has already committed");
                list = null;
            }
            return new a0(list, collection, this.f38886d, this.f38888f, this.f38889g, z11, this.f38890h, this.f38887e);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class b implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f38891a;

        b(String str) {
            this.f38891a = str;
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.l(this.f38891a);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private final class b0 implements io.grpc.internal.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c0 f38893a;

        /* JADX INFO: compiled from: RetriableStream.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ io.grpc.r f38895a;

            a(io.grpc.r rVar) {
                this.f38895a = rVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c2.this.f38876u.b(this.f38895a);
            }
        }

        /* JADX INFO: compiled from: RetriableStream.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c0 f38897a;

            /* JADX INFO: compiled from: RetriableStream.java */
            class a implements Runnable {
                a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    b bVar = b.this;
                    c2.this.f0(bVar.f38897a);
                }
            }

            b(c0 c0Var) {
                this.f38897a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                c2.this.f38857b.execute(new a());
            }
        }

        /* JADX INFO: compiled from: RetriableStream.java */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c2.this.f38881z = true;
                c2.this.f38876u.d(c2.this.f38874s.f38960a, c2.this.f38874s.f38961b, c2.this.f38874s.f38962c);
            }
        }

        /* JADX INFO: compiled from: RetriableStream.java */
        class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c0 f38901a;

            d(c0 c0Var) {
                this.f38901a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                c2.this.f0(this.f38901a);
            }
        }

        /* JADX INFO: compiled from: RetriableStream.java */
        class e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q2.a f38903a;

            e(q2.a aVar) {
                this.f38903a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c2.this.f38876u.a(this.f38903a);
            }
        }

        /* JADX INFO: compiled from: RetriableStream.java */
        class f implements Runnable {
            f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c2.this.f38881z) {
                    return;
                }
                c2.this.f38876u.c();
            }
        }

        b0(c0 c0Var) {
            this.f38893a = c0Var;
        }

        private Integer e(io.grpc.r rVar) {
            String str = (String) rVar.g(c2.B);
            if (str == null) {
                return null;
            }
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                return -1;
            }
        }

        private v f(io.grpc.x xVar, io.grpc.r rVar) {
            Integer numE = e(rVar);
            boolean zContains = c2.this.f38862g.f39513c.contains(xVar.m());
            boolean z11 = (c2.this.f38868m == null || (!zContains && (numE == null || numE.intValue() >= 0))) ? false : !c2.this.f38868m.b();
            if (zContains && !z11 && !xVar.o() && numE != null && numE.intValue() > 0) {
                numE = 0;
            }
            return new v(zContains && !z11, numE);
        }

        private x g(io.grpc.x xVar, io.grpc.r rVar) {
            long nanos = 0;
            boolean z11 = false;
            if (c2.this.f38861f == null) {
                return new x(false, 0L);
            }
            boolean zContains = c2.this.f38861f.f39005f.contains(xVar.m());
            Integer numE = e(rVar);
            boolean z12 = (c2.this.f38868m == null || (!zContains && (numE == null || numE.intValue() >= 0))) ? false : !c2.this.f38868m.b();
            if (c2.this.f38861f.f39000a > this.f38893a.f38914d + 1 && !z12) {
                if (numE == null) {
                    if (zContains) {
                        nanos = (long) (c2.this.f38879x * c2.D.nextDouble());
                        c2.this.f38879x = Math.min((long) (r10.f38879x * c2.this.f38861f.f39003d), c2.this.f38861f.f39002c);
                        z11 = true;
                    }
                } else if (numE.intValue() >= 0) {
                    nanos = TimeUnit.MILLISECONDS.toNanos(numE.intValue());
                    c2 c2Var = c2.this;
                    c2Var.f38879x = c2Var.f38861f.f39001b;
                    z11 = true;
                }
            }
            return new x(z11, nanos);
        }

        @Override // io.grpc.internal.q2
        public void a(q2.a aVar) {
            a0 a0Var = c2.this.f38870o;
            ct.o.u(a0Var.f38888f != null, "Headers should be received prior to messages.");
            if (a0Var.f38888f != this.f38893a) {
                r0.d(aVar);
            } else {
                c2.this.f38858c.execute(new e(aVar));
            }
        }

        @Override // io.grpc.internal.s
        public void b(io.grpc.r rVar) {
            if (this.f38893a.f38914d > 0) {
                r.g<String> gVar = c2.A;
                rVar.e(gVar);
                rVar.p(gVar, String.valueOf(this.f38893a.f38914d));
            }
            c2.this.c0(this.f38893a);
            if (c2.this.f38870o.f38888f == this.f38893a) {
                if (c2.this.f38868m != null) {
                    c2.this.f38868m.c();
                }
                c2.this.f38858c.execute(new a(rVar));
            }
        }

        @Override // io.grpc.internal.q2
        public void c() {
            if (c2.this.a()) {
                c2.this.f38858c.execute(new f());
            }
        }

        @Override // io.grpc.internal.s
        public void d(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
            u uVar;
            synchronized (c2.this.f38864i) {
                c2 c2Var = c2.this;
                c2Var.f38870o = c2Var.f38870o.g(this.f38893a);
                c2.this.f38869n.a(xVar.m());
            }
            if (c2.this.f38873r.decrementAndGet() == Integer.MIN_VALUE) {
                c2.this.f38858c.execute(new c());
                return;
            }
            c0 c0Var = this.f38893a;
            if (c0Var.f38913c) {
                c2.this.c0(c0Var);
                if (c2.this.f38870o.f38888f == this.f38893a) {
                    c2.this.m0(xVar, aVar, rVar);
                    return;
                }
                return;
            }
            s.a aVar2 = s.a.MISCARRIED;
            if (aVar == aVar2 && c2.this.f38872q.incrementAndGet() > 1000) {
                c2.this.c0(this.f38893a);
                if (c2.this.f38870o.f38888f == this.f38893a) {
                    c2.this.m0(io.grpc.x.f39810s.q("Too many transparent retries. Might be a bug in gRPC").p(xVar.d()), aVar, rVar);
                    return;
                }
                return;
            }
            if (c2.this.f38870o.f38888f == null) {
                if (aVar == aVar2 || (aVar == s.a.REFUSED && c2.this.f38871p.compareAndSet(false, true))) {
                    c0 c0VarD0 = c2.this.d0(this.f38893a.f38914d, true);
                    if (c0VarD0 == null) {
                        return;
                    }
                    if (c2.this.f38863h) {
                        synchronized (c2.this.f38864i) {
                            c2 c2Var2 = c2.this;
                            c2Var2.f38870o = c2Var2.f38870o.f(this.f38893a, c0VarD0);
                        }
                    }
                    c2.this.f38857b.execute(new d(c0VarD0));
                    return;
                }
                if (aVar != s.a.DROPPED) {
                    c2.this.f38871p.set(true);
                    if (c2.this.f38863h) {
                        v vVarF = f(xVar, rVar);
                        if (vVarF.f38952a) {
                            c2.this.l0(vVarF.f38953b);
                        }
                        synchronized (c2.this.f38864i) {
                            try {
                                c2 c2Var3 = c2.this;
                                c2Var3.f38870o = c2Var3.f38870o.e(this.f38893a);
                                if (vVarF.f38952a) {
                                    c2 c2Var4 = c2.this;
                                    if (!c2Var4.h0(c2Var4.f38870o)) {
                                        if (!c2.this.f38870o.f38886d.isEmpty()) {
                                        }
                                    }
                                    return;
                                }
                            } finally {
                            }
                        }
                    } else {
                        x xVarG = g(xVar, rVar);
                        if (xVarG.f38958a) {
                            c0 c0VarD02 = c2.this.d0(this.f38893a.f38914d + 1, false);
                            if (c0VarD02 == null) {
                                return;
                            }
                            synchronized (c2.this.f38864i) {
                                c2 c2Var5 = c2.this;
                                uVar = new u(c2Var5.f38864i);
                                c2Var5.f38877v = uVar;
                            }
                            uVar.c(c2.this.f38859d.schedule(new b(c0VarD02), xVarG.f38959b, TimeUnit.NANOSECONDS));
                            return;
                        }
                    }
                } else if (c2.this.f38863h) {
                    c2.this.g0();
                }
            }
            c2.this.c0(this.f38893a);
            if (c2.this.f38870o.f38888f == this.f38893a) {
                c2.this.m0(xVar, aVar, rVar);
            }
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection f38906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c0 f38907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Future f38908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Future f38909d;

        c(Collection collection, c0 c0Var, Future future, Future future2) {
            this.f38906a = collection;
            this.f38907b = c0Var;
            this.f38908c = future;
            this.f38909d = future2;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (c0 c0Var : this.f38906a) {
                if (c0Var != this.f38907b) {
                    c0Var.f38911a.c(c2.C);
                }
            }
            Future future = this.f38908c;
            if (future != null) {
                future.cancel(false);
            }
            Future future2 = this.f38909d;
            if (future2 != null) {
                future2.cancel(false);
            }
            c2.this.j0();
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private static final class c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        io.grpc.internal.r f38911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f38912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f38913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f38914d;

        c0(int i11) {
            this.f38914d = i11;
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class d implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c30.l f38915a;

        d(c30.l lVar) {
            this.f38915a = lVar;
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.b(this.f38915a);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    static final class d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f38917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f38918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f38919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f38920d;

        d0(float f11, float f12) {
            AtomicInteger atomicInteger = new AtomicInteger();
            this.f38920d = atomicInteger;
            this.f38919c = (int) (f12 * 1000.0f);
            int i11 = (int) (f11 * 1000.0f);
            this.f38917a = i11;
            this.f38918b = i11 / 2;
            atomicInteger.set(i11);
        }

        boolean a() {
            return this.f38920d.get() > this.f38918b;
        }

        boolean b() {
            int i11;
            int i12;
            do {
                i11 = this.f38920d.get();
                if (i11 == 0) {
                    return false;
                }
                i12 = i11 - 1000;
            } while (!this.f38920d.compareAndSet(i11, Math.max(i12, 0)));
            return i12 > this.f38918b;
        }

        void c() {
            int i11;
            int i12;
            do {
                i11 = this.f38920d.get();
                i12 = this.f38917a;
                if (i11 == i12) {
                    return;
                }
            } while (!this.f38920d.compareAndSet(i11, Math.min(this.f38919c + i11, i12)));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d0)) {
                return false;
            }
            d0 d0Var = (d0) obj;
            return this.f38917a == d0Var.f38917a && this.f38919c == d0Var.f38919c;
        }

        public int hashCode() {
            return ct.k.b(Integer.valueOf(this.f38917a), Integer.valueOf(this.f38919c));
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class e implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c30.q f38921a;

        e(c30.q qVar) {
            this.f38921a = qVar;
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.h(this.f38921a);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class f implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c30.s f38923a;

        f(c30.s sVar) {
            this.f38923a = sVar;
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.k(this.f38923a);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class g implements r {
        g() {
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.flush();
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class h implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f38926a;

        h(boolean z11) {
            this.f38926a = z11;
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.j(this.f38926a);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class i implements r {
        i() {
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.n();
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class j implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f38929a;

        j(int i11) {
            this.f38929a = i11;
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.f(this.f38929a);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class k implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f38931a;

        k(int i11) {
            this.f38931a = i11;
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.g(this.f38931a);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class l implements r {
        l() {
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.i();
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class m implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f38934a;

        m(int i11) {
            this.f38934a = i11;
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.e(this.f38934a);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class n implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f38936a;

        n(Object obj) {
            this.f38936a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.d(c2.this.f38856a.j(this.f38936a));
            c0Var.f38911a.flush();
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class o extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.grpc.c f38938a;

        o(io.grpc.c cVar) {
            this.f38938a = cVar;
        }

        @Override // io.grpc.c.a
        public io.grpc.c a(c.b bVar, io.grpc.r rVar) {
            return this.f38938a;
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class p implements Runnable {
        p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c2.this.f38881z) {
                return;
            }
            c2.this.f38876u.c();
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.grpc.x f38941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s.a f38942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.grpc.r f38943c;

        q(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
            this.f38941a = xVar;
            this.f38942b = aVar;
            this.f38943c = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c2.this.f38881z = true;
            c2.this.f38876u.d(this.f38941a, this.f38942b, this.f38943c);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private interface r {
        void a(c0 c0Var);
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class s extends io.grpc.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c0 f38945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f38946c;

        s(c0 c0Var) {
            this.f38945b = c0Var;
        }

        @Override // c30.m0
        public void h(long j11) {
            if (c2.this.f38870o.f38888f != null) {
                return;
            }
            synchronized (c2.this.f38864i) {
                try {
                    if (c2.this.f38870o.f38888f == null && !this.f38945b.f38912b) {
                        long j12 = this.f38946c + j11;
                        this.f38946c = j12;
                        if (j12 <= c2.this.f38875t) {
                            return;
                        }
                        if (this.f38946c > c2.this.f38866k) {
                            this.f38945b.f38913c = true;
                        } else {
                            long jA = c2.this.f38865j.a(this.f38946c - c2.this.f38875t);
                            c2.this.f38875t = this.f38946c;
                            if (jA > c2.this.f38867l) {
                                this.f38945b.f38913c = true;
                            }
                        }
                        c0 c0Var = this.f38945b;
                        Runnable runnableB0 = c0Var.f38913c ? c2.this.b0(c0Var) : null;
                        if (runnableB0 != null) {
                            runnableB0.run();
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    static final class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicLong f38948a = new AtomicLong();

        t() {
        }

        long a(long j11) {
            return this.f38948a.addAndGet(j11);
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private static final class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f38949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Future<?> f38950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f38951c;

        u(Object obj) {
            this.f38949a = obj;
        }

        boolean a() {
            return this.f38951c;
        }

        Future<?> b() {
            this.f38951c = true;
            return this.f38950b;
        }

        void c(Future<?> future) {
            synchronized (this.f38949a) {
                try {
                    if (!this.f38951c) {
                        this.f38950b = future;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private static final class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f38952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Integer f38953b;

        public v(boolean z11, Integer num) {
            this.f38952a = z11;
            this.f38953b = num;
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private final class w implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u f38954a;

        /* JADX INFO: compiled from: RetriableStream.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c0 f38956a;

            a(c0 c0Var) {
                this.f38956a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u uVar;
                boolean z11;
                synchronized (c2.this.f38864i) {
                    try {
                        uVar = null;
                        if (w.this.f38954a.a()) {
                            z11 = true;
                        } else {
                            c2 c2Var = c2.this;
                            c2Var.f38870o = c2Var.f38870o.a(this.f38956a);
                            c2 c2Var2 = c2.this;
                            if (c2Var2.h0(c2Var2.f38870o) && (c2.this.f38868m == null || c2.this.f38868m.a())) {
                                c2 c2Var3 = c2.this;
                                uVar = new u(c2Var3.f38864i);
                                c2Var3.f38878w = uVar;
                            } else {
                                c2 c2Var4 = c2.this;
                                c2Var4.f38870o = c2Var4.f38870o.d();
                                c2.this.f38878w = null;
                            }
                            z11 = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z11) {
                    this.f38956a.f38911a.o(new b0(this.f38956a));
                    this.f38956a.f38911a.c(io.grpc.x.f39797f.q("Unneeded hedging"));
                } else {
                    if (uVar != null) {
                        uVar.c(c2.this.f38859d.schedule(new w(uVar), c2.this.f38862g.f39512b, TimeUnit.NANOSECONDS));
                    }
                    c2.this.f0(this.f38956a);
                }
            }
        }

        w(u uVar) {
            this.f38954a = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c2 c2Var = c2.this;
            c0 c0VarD0 = c2Var.d0(c2Var.f38870o.f38887e, false);
            if (c0VarD0 == null) {
                return;
            }
            c2.this.f38857b.execute(new a(c0VarD0));
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private static final class x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f38958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f38959b;

        x(boolean z11, long j11) {
            this.f38958a = z11;
            this.f38959b = j11;
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    private static final class y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.grpc.x f38960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s.a f38961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.grpc.r f38962c;

        y(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
            this.f38960a = xVar;
            this.f38961b = aVar;
            this.f38962c = rVar;
        }
    }

    /* JADX INFO: compiled from: RetriableStream.java */
    class z implements r {
        z() {
        }

        @Override // io.grpc.internal.c2.r
        public void a(c0 c0Var) {
            c0Var.f38911a.o(new b0(c0Var));
        }
    }

    static {
        r.d<String> dVar = io.grpc.r.f39747e;
        A = r.g.e("grpc-previous-rpc-attempts", dVar);
        B = r.g.e("grpc-retry-pushback-ms", dVar);
        C = io.grpc.x.f39797f.q("Stream thrown away because RetriableStream committed");
        D = new Random();
    }

    c2(c30.h0<ReqT, ?> h0Var, io.grpc.r rVar, t tVar, long j11, long j12, Executor executor, ScheduledExecutorService scheduledExecutorService, d2 d2Var, t0 t0Var, d0 d0Var) {
        this.f38856a = h0Var;
        this.f38865j = tVar;
        this.f38866k = j11;
        this.f38867l = j12;
        this.f38857b = executor;
        this.f38859d = scheduledExecutorService;
        this.f38860e = rVar;
        this.f38861f = d2Var;
        if (d2Var != null) {
            this.f38879x = d2Var.f39001b;
        }
        this.f38862g = t0Var;
        ct.o.e(d2Var == null || t0Var == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.f38863h = t0Var != null;
        this.f38868m = d0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable b0(c0 c0Var) {
        Future<?> future;
        Future<?> future2;
        synchronized (this.f38864i) {
            try {
                if (this.f38870o.f38888f != null) {
                    return null;
                }
                Collection<c0> collection = this.f38870o.f38885c;
                this.f38870o = this.f38870o.c(c0Var);
                this.f38865j.a(-this.f38875t);
                u uVar = this.f38877v;
                if (uVar != null) {
                    Future<?> futureB = uVar.b();
                    this.f38877v = null;
                    future = futureB;
                } else {
                    future = null;
                }
                u uVar2 = this.f38878w;
                if (uVar2 != null) {
                    Future<?> futureB2 = uVar2.b();
                    this.f38878w = null;
                    future2 = futureB2;
                } else {
                    future2 = null;
                }
                return new c(collection, c0Var, future, future2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(c0 c0Var) {
        Runnable runnableB0 = b0(c0Var);
        if (runnableB0 != null) {
            this.f38857b.execute(runnableB0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c0 d0(int i11, boolean z11) {
        int i12;
        do {
            i12 = this.f38873r.get();
            if (i12 < 0) {
                return null;
            }
        } while (!this.f38873r.compareAndSet(i12, i12 + 1));
        c0 c0Var = new c0(i11);
        c0Var.f38911a = i0(o0(this.f38860e, i11), new o(new s(c0Var)), i11, z11);
        return c0Var;
    }

    private void e0(r rVar) {
        Collection<c0> collection;
        synchronized (this.f38864i) {
            try {
                if (!this.f38870o.f38883a) {
                    this.f38870o.f38884b.add(rVar);
                }
                collection = this.f38870o.f38885c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator<c0> it = collection.iterator();
        while (it.hasNext()) {
            rVar.a(it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0036, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0038, code lost:
    
        r8.f38858c.execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003e, code lost:
    
        if (r2 != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0040, code lost:
    
        r9.f38911a.o(new io.grpc.internal.c2.b0(r8, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
    
        r0 = r9.f38911a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0050, code lost:
    
        if (r8.f38870o.f38888f != r9) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0052, code lost:
    
        r9 = r8.f38880y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0055, code lost:
    
        r9 = io.grpc.internal.c2.C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0057, code lost:
    
        r0.c(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        r0 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
    
        if (r0.hasNext() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
    
        r4 = (io.grpc.internal.c2.r) r0.next();
        r4.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
    
        if ((r4 instanceof io.grpc.internal.c2.z) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009f, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a0, code lost:
    
        r4 = r8.f38870o;
        r5 = r4.f38888f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a4, code lost:
    
        if (r5 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a6, code lost:
    
        if (r5 == r9) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ab, code lost:
    
        if (r4.f38889g == false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f0(io.grpc.internal.c2.c0 r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r1
        L4:
            java.lang.Object r4 = r8.f38864i
            monitor-enter(r4)
            io.grpc.internal.c2$a0 r5 = r8.f38870o     // Catch: java.lang.Throwable -> L11
            io.grpc.internal.c2$c0 r6 = r5.f38888f     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L14
            if (r6 == r9) goto L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            goto L36
        L11:
            r9 = move-exception
            goto Lb0
        L14:
            boolean r6 = r5.f38889g     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L1a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            goto L36
        L1a:
            java.util.List<io.grpc.internal.c2$r> r6 = r5.f38884b     // Catch: java.lang.Throwable -> L11
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L11
            if (r0 != r6) goto L5b
            io.grpc.internal.c2$a0 r0 = r5.h(r9)     // Catch: java.lang.Throwable -> L11
            r8.f38870o = r0     // Catch: java.lang.Throwable -> L11
            boolean r0 = r8.a()     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L30
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            return
        L30:
            io.grpc.internal.c2$p r1 = new io.grpc.internal.c2$p     // Catch: java.lang.Throwable -> L11
            r1.<init>()     // Catch: java.lang.Throwable -> L11
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
        L36:
            if (r1 == 0) goto L3e
            java.util.concurrent.Executor r9 = r8.f38858c
            r9.execute(r1)
            return
        L3e:
            if (r2 != 0) goto L4a
            io.grpc.internal.r r0 = r9.f38911a
            io.grpc.internal.c2$b0 r1 = new io.grpc.internal.c2$b0
            r1.<init>(r9)
            r0.o(r1)
        L4a:
            io.grpc.internal.r r0 = r9.f38911a
            io.grpc.internal.c2$a0 r1 = r8.f38870o
            io.grpc.internal.c2$c0 r1 = r1.f38888f
            if (r1 != r9) goto L55
            io.grpc.x r9 = r8.f38880y
            goto L57
        L55:
            io.grpc.x r9 = io.grpc.internal.c2.C
        L57:
            r0.c(r9)
            return
        L5b:
            boolean r6 = r9.f38912b     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L61
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            return
        L61:
            int r6 = r0 + 128
            java.util.List<io.grpc.internal.c2$r> r7 = r5.f38884b     // Catch: java.lang.Throwable -> L11
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L11
            int r6 = java.lang.Math.min(r6, r7)     // Catch: java.lang.Throwable -> L11
            if (r3 != 0) goto L7b
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11
            java.util.List<io.grpc.internal.c2$r> r5 = r5.f38884b     // Catch: java.lang.Throwable -> L11
            java.util.List r0 = r5.subList(r0, r6)     // Catch: java.lang.Throwable -> L11
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L11
            goto L87
        L7b:
            r3.clear()     // Catch: java.lang.Throwable -> L11
            java.util.List<io.grpc.internal.c2$r> r5 = r5.f38884b     // Catch: java.lang.Throwable -> L11
            java.util.List r0 = r5.subList(r0, r6)     // Catch: java.lang.Throwable -> L11
            r3.addAll(r0)     // Catch: java.lang.Throwable -> L11
        L87:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            java.util.Iterator r0 = r3.iterator()
        L8c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Lad
            java.lang.Object r4 = r0.next()
            io.grpc.internal.c2$r r4 = (io.grpc.internal.c2.r) r4
            r4.a(r9)
            boolean r4 = r4 instanceof io.grpc.internal.c2.z
            if (r4 == 0) goto La0
            r2 = 1
        La0:
            io.grpc.internal.c2$a0 r4 = r8.f38870o
            io.grpc.internal.c2$c0 r5 = r4.f38888f
            if (r5 == 0) goto La9
            if (r5 == r9) goto La9
            goto Lad
        La9:
            boolean r4 = r4.f38889g
            if (r4 == 0) goto L8c
        Lad:
            r0 = r6
            goto L4
        Lb0:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.c2.f0(io.grpc.internal.c2$c0):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0() {
        Future<?> future;
        synchronized (this.f38864i) {
            try {
                u uVar = this.f38878w;
                future = null;
                if (uVar != null) {
                    Future<?> futureB = uVar.b();
                    this.f38878w = null;
                    future = futureB;
                }
                this.f38870o = this.f38870o.d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h0(a0 a0Var) {
        return a0Var.f38888f == null && a0Var.f38887e < this.f38862g.f39511a && !a0Var.f38890h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            g0();
            return;
        }
        synchronized (this.f38864i) {
            try {
                u uVar = this.f38878w;
                if (uVar == null) {
                    return;
                }
                Future<?> futureB = uVar.b();
                u uVar2 = new u(this.f38864i);
                this.f38878w = uVar2;
                if (futureB != null) {
                    futureB.cancel(false);
                }
                uVar2.c(this.f38859d.schedule(new w(uVar2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
        this.f38874s = new y(xVar, aVar, rVar);
        if (this.f38873r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.f38858c.execute(new q(xVar, aVar, rVar));
        }
    }

    @Override // io.grpc.internal.p2
    public final boolean a() {
        Iterator<c0> it = this.f38870o.f38885c.iterator();
        while (it.hasNext()) {
            if (it.next().f38911a.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.grpc.internal.p2
    public final void b(c30.l lVar) {
        e0(new d(lVar));
    }

    @Override // io.grpc.internal.r
    public final void c(io.grpc.x xVar) {
        c0 c0Var;
        c0 c0Var2 = new c0(0);
        c0Var2.f38911a = new o1();
        Runnable runnableB0 = b0(c0Var2);
        if (runnableB0 != null) {
            synchronized (this.f38864i) {
                this.f38870o = this.f38870o.h(c0Var2);
            }
            runnableB0.run();
            m0(xVar, s.a.PROCESSED, new io.grpc.r());
            return;
        }
        synchronized (this.f38864i) {
            try {
                if (this.f38870o.f38885c.contains(this.f38870o.f38888f)) {
                    c0Var = this.f38870o.f38888f;
                } else {
                    this.f38880y = xVar;
                    c0Var = null;
                }
                this.f38870o = this.f38870o.b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c0Var != null) {
            c0Var.f38911a.c(xVar);
        }
    }

    @Override // io.grpc.internal.p2
    public final void d(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // io.grpc.internal.p2
    public final void e(int i11) {
        a0 a0Var = this.f38870o;
        if (a0Var.f38883a) {
            a0Var.f38888f.f38911a.e(i11);
        } else {
            e0(new m(i11));
        }
    }

    @Override // io.grpc.internal.r
    public final void f(int i11) {
        e0(new j(i11));
    }

    @Override // io.grpc.internal.p2
    public final void flush() {
        a0 a0Var = this.f38870o;
        if (a0Var.f38883a) {
            a0Var.f38888f.f38911a.flush();
        } else {
            e0(new g());
        }
    }

    @Override // io.grpc.internal.r
    public final void g(int i11) {
        e0(new k(i11));
    }

    @Override // io.grpc.internal.r
    public final void h(c30.q qVar) {
        e0(new e(qVar));
    }

    @Override // io.grpc.internal.p2
    public void i() {
        e0(new l());
    }

    abstract io.grpc.internal.r i0(io.grpc.r rVar, c.a aVar, int i11, boolean z11);

    @Override // io.grpc.internal.r
    public final void j(boolean z11) {
        e0(new h(z11));
    }

    abstract void j0();

    @Override // io.grpc.internal.r
    public final void k(c30.s sVar) {
        e0(new f(sVar));
    }

    abstract io.grpc.x k0();

    @Override // io.grpc.internal.r
    public final void l(String str) {
        e0(new b(str));
    }

    @Override // io.grpc.internal.r
    public void m(x0 x0Var) {
        a0 a0Var;
        synchronized (this.f38864i) {
            x0Var.b("closed", this.f38869n);
            a0Var = this.f38870o;
        }
        if (a0Var.f38888f != null) {
            x0 x0Var2 = new x0();
            a0Var.f38888f.f38911a.m(x0Var2);
            x0Var.b("committed", x0Var2);
            return;
        }
        x0 x0Var3 = new x0();
        for (c0 c0Var : a0Var.f38885c) {
            x0 x0Var4 = new x0();
            c0Var.f38911a.m(x0Var4);
            x0Var3.a(x0Var4);
        }
        x0Var.b("open", x0Var3);
    }

    @Override // io.grpc.internal.r
    public final void n() {
        e0(new i());
    }

    final void n0(ReqT reqt) {
        a0 a0Var = this.f38870o;
        if (a0Var.f38883a) {
            a0Var.f38888f.f38911a.d(this.f38856a.j(reqt));
        } else {
            e0(new n(reqt));
        }
    }

    @Override // io.grpc.internal.r
    public final void o(io.grpc.internal.s sVar) {
        u uVar;
        d0 d0Var;
        this.f38876u = sVar;
        io.grpc.x xVarK0 = k0();
        if (xVarK0 != null) {
            c(xVarK0);
            return;
        }
        synchronized (this.f38864i) {
            this.f38870o.f38884b.add(new z());
        }
        c0 c0VarD0 = d0(0, false);
        if (c0VarD0 == null) {
            return;
        }
        if (this.f38863h) {
            synchronized (this.f38864i) {
                try {
                    this.f38870o = this.f38870o.a(c0VarD0);
                    if (h0(this.f38870o) && ((d0Var = this.f38868m) == null || d0Var.a())) {
                        uVar = new u(this.f38864i);
                        this.f38878w = uVar;
                    } else {
                        uVar = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (uVar != null) {
                uVar.c(this.f38859d.schedule(new w(uVar), this.f38862g.f39512b, TimeUnit.NANOSECONDS));
            }
        }
        f0(c0VarD0);
    }

    final io.grpc.r o0(io.grpc.r rVar, int i11) {
        io.grpc.r rVar2 = new io.grpc.r();
        rVar2.m(rVar);
        if (i11 > 0) {
            rVar2.p(A, String.valueOf(i11));
        }
        return rVar2;
    }
}
