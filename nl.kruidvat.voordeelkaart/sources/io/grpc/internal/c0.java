package io.grpc.internal;

import io.grpc.internal.q2;
import io.grpc.internal.s;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DelayedStream.java */
/* JADX INFO: loaded from: classes5.dex */
class c0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f38794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f38795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f38796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.grpc.x f38797d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o f38799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f38801h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Runnable> f38798e = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<Runnable> f38802i = new ArrayList();

    /* JADX INFO: compiled from: DelayedStream.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f38803a;

        a(int i11) {
            this.f38803a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.e(this.f38803a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.i();
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c30.l f38806a;

        c(c30.l lVar) {
            this.f38806a = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.b(this.f38806a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f38808a;

        d(boolean z11) {
            this.f38808a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.j(this.f38808a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c30.s f38810a;

        e(c30.s sVar) {
            this.f38810a = sVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.k(this.f38810a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f38812a;

        f(int i11) {
            this.f38812a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.f(this.f38812a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f38814a;

        g(int i11) {
            this.f38814a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.g(this.f38814a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c30.q f38816a;

        h(c30.q qVar) {
            this.f38816a = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.h(this.f38816a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.s();
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f38819a;

        j(String str) {
            this.f38819a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.l(this.f38819a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f38821a;

        k(InputStream inputStream) {
            this.f38821a = inputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.d(this.f38821a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.flush();
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.grpc.x f38824a;

        m(io.grpc.x xVar) {
            this.f38824a = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.c(this.f38824a);
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f38796c.n();
        }
    }

    /* JADX INFO: compiled from: DelayedStream.java */
    private static class o implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f38827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f38828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<Runnable> f38829c = new ArrayList();

        /* JADX INFO: compiled from: DelayedStream.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q2.a f38830a;

            a(q2.a aVar) {
                this.f38830a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f38827a.a(this.f38830a);
            }
        }

        /* JADX INFO: compiled from: DelayedStream.java */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f38827a.c();
            }
        }

        /* JADX INFO: compiled from: DelayedStream.java */
        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ io.grpc.r f38833a;

            c(io.grpc.r rVar) {
                this.f38833a = rVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f38827a.b(this.f38833a);
            }
        }

        /* JADX INFO: compiled from: DelayedStream.java */
        class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ io.grpc.x f38835a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s.a f38836b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ io.grpc.r f38837c;

            d(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
                this.f38835a = xVar;
                this.f38836b = aVar;
                this.f38837c = rVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f38827a.d(this.f38835a, this.f38836b, this.f38837c);
            }
        }

        public o(s sVar) {
            this.f38827a = sVar;
        }

        private void f(Runnable runnable) {
            synchronized (this) {
                try {
                    if (this.f38828b) {
                        runnable.run();
                    } else {
                        this.f38829c.add(runnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.grpc.internal.q2
        public void a(q2.a aVar) {
            if (this.f38828b) {
                this.f38827a.a(aVar);
            } else {
                f(new a(aVar));
            }
        }

        @Override // io.grpc.internal.s
        public void b(io.grpc.r rVar) {
            f(new c(rVar));
        }

        @Override // io.grpc.internal.q2
        public void c() {
            if (this.f38828b) {
                this.f38827a.c();
            } else {
                f(new b());
            }
        }

        @Override // io.grpc.internal.s
        public void d(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
            f(new d(xVar, aVar, rVar));
        }

        public void g() {
            List<Runnable> list;
            List<Runnable> arrayList = new ArrayList<>();
            while (true) {
                synchronized (this) {
                    try {
                        if (this.f38829c.isEmpty()) {
                            this.f38829c = null;
                            this.f38828b = true;
                            return;
                        } else {
                            list = this.f38829c;
                            this.f38829c = arrayList;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Iterator<Runnable> it = list.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                list.clear();
                arrayList = list;
            }
        }
    }

    c0() {
    }

    private void r(Runnable runnable) {
        ct.o.u(this.f38795b != null, "May only be called after start");
        synchronized (this) {
            try {
                if (this.f38794a) {
                    runnable.run();
                } else {
                    this.f38798e.add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        r0.next().run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.f38798e     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            r0 = 0
            r3.f38798e = r0     // Catch: java.lang.Throwable -> L1d
            r0 = 1
            r3.f38794a = r0     // Catch: java.lang.Throwable -> L1d
            io.grpc.internal.c0$o r0 = r3.f38799f     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1c
            r0.g()
        L1c:
            return
        L1d:
            r0 = move-exception
            goto L3d
        L1f:
            java.util.List<java.lang.Runnable> r1 = r3.f38798e     // Catch: java.lang.Throwable -> L1d
            r3.f38798e = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r0 = r1.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L28
        L38:
            r1.clear()
            r0 = r1
            goto L5
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.c0.s():void");
    }

    private void t(s sVar) {
        Iterator<Runnable> it = this.f38802i.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.f38802i = null;
        this.f38796c.o(sVar);
    }

    private void v(r rVar) {
        r rVar2 = this.f38796c;
        ct.o.w(rVar2 == null, "realStream already set to %s", rVar2);
        this.f38796c = rVar;
        this.f38801h = System.nanoTime();
    }

    @Override // io.grpc.internal.p2
    public boolean a() {
        if (this.f38794a) {
            return this.f38796c.a();
        }
        return false;
    }

    @Override // io.grpc.internal.p2
    public void b(c30.l lVar) {
        ct.o.u(this.f38795b == null, "May only be called before start");
        ct.o.o(lVar, "compressor");
        this.f38802i.add(new c(lVar));
    }

    @Override // io.grpc.internal.r
    public void c(io.grpc.x xVar) {
        boolean z11 = false;
        ct.o.u(this.f38795b != null, "May only be called after start");
        ct.o.o(xVar, "reason");
        synchronized (this) {
            try {
                if (this.f38796c == null) {
                    v(o1.f39366a);
                    this.f38797d = xVar;
                } else {
                    z11 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            r(new m(xVar));
            return;
        }
        s();
        u(xVar);
        this.f38795b.d(xVar, s.a.PROCESSED, new io.grpc.r());
    }

    @Override // io.grpc.internal.p2
    public void d(InputStream inputStream) {
        ct.o.u(this.f38795b != null, "May only be called after start");
        ct.o.o(inputStream, "message");
        if (this.f38794a) {
            this.f38796c.d(inputStream);
        } else {
            r(new k(inputStream));
        }
    }

    @Override // io.grpc.internal.p2
    public void e(int i11) {
        ct.o.u(this.f38795b != null, "May only be called after start");
        if (this.f38794a) {
            this.f38796c.e(i11);
        } else {
            r(new a(i11));
        }
    }

    @Override // io.grpc.internal.r
    public void f(int i11) {
        ct.o.u(this.f38795b == null, "May only be called before start");
        this.f38802i.add(new f(i11));
    }

    @Override // io.grpc.internal.p2
    public void flush() {
        ct.o.u(this.f38795b != null, "May only be called after start");
        if (this.f38794a) {
            this.f38796c.flush();
        } else {
            r(new l());
        }
    }

    @Override // io.grpc.internal.r
    public void g(int i11) {
        ct.o.u(this.f38795b == null, "May only be called before start");
        this.f38802i.add(new g(i11));
    }

    @Override // io.grpc.internal.r
    public void h(c30.q qVar) {
        ct.o.u(this.f38795b == null, "May only be called before start");
        this.f38802i.add(new h(qVar));
    }

    @Override // io.grpc.internal.p2
    public void i() {
        ct.o.u(this.f38795b == null, "May only be called before start");
        this.f38802i.add(new b());
    }

    @Override // io.grpc.internal.r
    public void j(boolean z11) {
        ct.o.u(this.f38795b == null, "May only be called before start");
        this.f38802i.add(new d(z11));
    }

    @Override // io.grpc.internal.r
    public void k(c30.s sVar) {
        ct.o.u(this.f38795b == null, "May only be called before start");
        ct.o.o(sVar, "decompressorRegistry");
        this.f38802i.add(new e(sVar));
    }

    @Override // io.grpc.internal.r
    public void l(String str) {
        ct.o.u(this.f38795b == null, "May only be called before start");
        ct.o.o(str, "authority");
        this.f38802i.add(new j(str));
    }

    @Override // io.grpc.internal.r
    public void m(x0 x0Var) {
        synchronized (this) {
            try {
                if (this.f38795b == null) {
                    return;
                }
                if (this.f38796c != null) {
                    x0Var.b("buffered_nanos", Long.valueOf(this.f38801h - this.f38800g));
                    this.f38796c.m(x0Var);
                } else {
                    x0Var.b("buffered_nanos", Long.valueOf(System.nanoTime() - this.f38800g));
                    x0Var.a("waiting_for_connection");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.grpc.internal.r
    public void n() {
        ct.o.u(this.f38795b != null, "May only be called after start");
        r(new n());
    }

    @Override // io.grpc.internal.r
    public void o(s sVar) {
        io.grpc.x xVar;
        boolean z11;
        ct.o.o(sVar, "listener");
        ct.o.u(this.f38795b == null, "already started");
        synchronized (this) {
            try {
                xVar = this.f38797d;
                z11 = this.f38794a;
                if (!z11) {
                    o oVar = new o(sVar);
                    this.f38799f = oVar;
                    sVar = oVar;
                }
                this.f38795b = sVar;
                this.f38800g = System.nanoTime();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (xVar != null) {
            sVar.d(xVar, s.a.PROCESSED, new io.grpc.r());
        } else if (z11) {
            t(sVar);
        }
    }

    final Runnable w(r rVar) {
        synchronized (this) {
            try {
                if (this.f38796c != null) {
                    return null;
                }
                v((r) ct.o.o(rVar, "stream"));
                s sVar = this.f38795b;
                if (sVar == null) {
                    this.f38798e = null;
                    this.f38794a = true;
                }
                if (sVar == null) {
                    return null;
                }
                t(sVar);
                return new i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected void u(io.grpc.x xVar) {
    }
}
