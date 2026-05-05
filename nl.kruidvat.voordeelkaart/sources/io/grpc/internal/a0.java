package io.grpc.internal;

import c30.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: DelayedClientCall.java */
/* JADX INFO: loaded from: classes5.dex */
public class a0<ReqT, RespT> extends c30.e<ReqT, RespT> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f38700j = Logger.getLogger(a0.class.getName());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final c30.e<Object, Object> f38701k = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledFuture<?> f38702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f38703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c30.p f38704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f38705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e.a<RespT> f38706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c30.e<ReqT, RespT> f38707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.grpc.x f38708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<Runnable> f38709h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k<RespT> f38710i;

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class a extends y {
        a(c30.p pVar) {
            super(pVar);
        }

        @Override // io.grpc.internal.y
        public void a() {
            a0.this.m();
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f38712a;

        b(StringBuilder sb2) {
            this.f38712a = sb2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.k(io.grpc.x.f39800i.q(this.f38712a.toString()), true);
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class c extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f38714b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k kVar) {
            super(a0.this.f38704c);
            this.f38714b = kVar;
        }

        @Override // io.grpc.internal.y
        public void a() {
            this.f38714b.g();
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e.a f38716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ io.grpc.r f38717b;

        d(e.a aVar, io.grpc.r rVar) {
            this.f38716a = aVar;
            this.f38717b = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f38707f.e(this.f38716a, this.f38717b);
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.grpc.x f38719a;

        e(io.grpc.x xVar) {
            this.f38719a = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f38707f.a(this.f38719a.n(), this.f38719a.l());
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f38721a;

        f(Object obj) {
            this.f38721a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            a0.this.f38707f.d(this.f38721a);
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f38723a;

        g(int i11) {
            this.f38723a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f38707f.c(this.f38723a);
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f38707f.b();
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    private final class j extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e.a<RespT> f38726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.grpc.x f38727c;

        j(e.a<RespT> aVar, io.grpc.x xVar) {
            super(a0.this.f38704c);
            this.f38726b = aVar;
            this.f38727c = xVar;
        }

        @Override // io.grpc.internal.y
        public void a() {
            this.f38726b.a(this.f38727c, new io.grpc.r());
        }
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    private static final class k<RespT> extends e.a<RespT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e.a<RespT> f38729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f38730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<Runnable> f38731c = new ArrayList();

        /* JADX INFO: compiled from: DelayedClientCall.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ io.grpc.r f38732a;

            a(io.grpc.r rVar) {
                this.f38732a = rVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f38729a.b(this.f38732a);
            }
        }

        /* JADX INFO: compiled from: DelayedClientCall.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f38734a;

            b(Object obj) {
                this.f38734a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f38729a.c(this.f38734a);
            }
        }

        /* JADX INFO: compiled from: DelayedClientCall.java */
        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ io.grpc.x f38736a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ io.grpc.r f38737b;

            c(io.grpc.x xVar, io.grpc.r rVar) {
                this.f38736a = xVar;
                this.f38737b = rVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f38729a.a(this.f38736a, this.f38737b);
            }
        }

        /* JADX INFO: compiled from: DelayedClientCall.java */
        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f38729a.d();
            }
        }

        public k(e.a<RespT> aVar) {
            this.f38729a = aVar;
        }

        private void f(Runnable runnable) {
            synchronized (this) {
                try {
                    if (this.f38730b) {
                        runnable.run();
                    } else {
                        this.f38731c.add(runnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // c30.e.a
        public void a(io.grpc.x xVar, io.grpc.r rVar) {
            f(new c(xVar, rVar));
        }

        @Override // c30.e.a
        public void b(io.grpc.r rVar) {
            if (this.f38730b) {
                this.f38729a.b(rVar);
            } else {
                f(new a(rVar));
            }
        }

        @Override // c30.e.a
        public void c(RespT respt) {
            if (this.f38730b) {
                this.f38729a.c(respt);
            } else {
                f(new b(respt));
            }
        }

        @Override // c30.e.a
        public void d() {
            if (this.f38730b) {
                this.f38729a.d();
            } else {
                f(new d());
            }
        }

        void g() {
            List<Runnable> list;
            List<Runnable> arrayList = new ArrayList<>();
            while (true) {
                synchronized (this) {
                    try {
                        if (this.f38731c.isEmpty()) {
                            this.f38731c = null;
                            this.f38730b = true;
                            return;
                        } else {
                            list = this.f38731c;
                            this.f38731c = arrayList;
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

    protected a0(Executor executor, ScheduledExecutorService scheduledExecutorService, c30.q qVar) {
        this.f38703b = (Executor) ct.o.o(executor, "callExecutor");
        ct.o.o(scheduledExecutorService, "scheduler");
        this.f38704c = c30.p.e();
        this.f38702a = o(scheduledExecutorService, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(io.grpc.x xVar, boolean z11) {
        boolean z12;
        e.a<RespT> aVar;
        synchronized (this) {
            try {
                if (this.f38707f == null) {
                    q(f38701k);
                    aVar = this.f38706e;
                    this.f38708g = xVar;
                    z12 = false;
                } else {
                    if (z11) {
                        return;
                    }
                    z12 = true;
                    aVar = null;
                }
                if (z12) {
                    l(new e(xVar));
                } else {
                    if (aVar != null) {
                        this.f38703b.execute(new j(aVar, xVar));
                    }
                    m();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void l(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f38705d) {
                    runnable.run();
                } else {
                    this.f38709h.add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        r0.next().run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.f38709h     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            r0 = 0
            r3.f38709h = r0     // Catch: java.lang.Throwable -> L24
            r0 = 1
            r3.f38705d = r0     // Catch: java.lang.Throwable -> L24
            io.grpc.internal.a0$k<RespT> r0 = r3.f38710i     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.f38703b
            io.grpc.internal.a0$c r2 = new io.grpc.internal.a0$c
            r2.<init>(r0)
            r1.execute(r2)
        L23:
            return
        L24:
            r0 = move-exception
            goto L44
        L26:
            java.util.List<java.lang.Runnable> r1 = r3.f38709h     // Catch: java.lang.Throwable -> L24
            r3.f38709h = r0     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            java.util.Iterator r0 = r1.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2f
        L3f:
            r1.clear()
            r0 = r1
            goto L5
        L44:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.a0.m():void");
    }

    private boolean n(c30.q qVar, c30.q qVar2) {
        if (qVar2 == null) {
            return true;
        }
        if (qVar == null) {
            return false;
        }
        return qVar.j(qVar2);
    }

    private ScheduledFuture<?> o(ScheduledExecutorService scheduledExecutorService, c30.q qVar) {
        c30.q qVarG = this.f38704c.g();
        if (qVar == null && qVarG == null) {
            return null;
        }
        long jM = qVar != null ? qVar.m(TimeUnit.NANOSECONDS) : Long.MAX_VALUE;
        if (qVarG != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (qVarG.m(timeUnit) < jM) {
                jM = qVarG.m(timeUnit);
                Logger logger = f38700j;
                if (logger.isLoggable(Level.FINE)) {
                    Locale locale = Locale.US;
                    StringBuilder sb2 = new StringBuilder(String.format(locale, "Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(jM)));
                    if (qVar == null) {
                        sb2.append(" Explicit call timeout was not set.");
                    } else {
                        sb2.append(String.format(locale, " Explicit call timeout was '%d' ns.", Long.valueOf(qVar.m(timeUnit))));
                    }
                    logger.fine(sb2.toString());
                }
            }
        }
        long jAbs = Math.abs(jM);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit2.toNanos(1L);
        long jAbs2 = Math.abs(jM) % timeUnit2.toNanos(1L);
        StringBuilder sb3 = new StringBuilder();
        String str = n(qVarG, qVar) ? "Context" : "CallOptions";
        if (jM < 0) {
            sb3.append("ClientCall started after ");
            sb3.append(str);
            sb3.append(" deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb3.append("Deadline ");
            sb3.append(str);
            sb3.append(" will be exceeded in ");
        }
        sb3.append(nanos);
        sb3.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb3.append("s. ");
        return scheduledExecutorService.schedule(new b(sb3), jM, TimeUnit.NANOSECONDS);
    }

    private void q(c30.e<ReqT, RespT> eVar) {
        c30.e<ReqT, RespT> eVar2 = this.f38707f;
        ct.o.w(eVar2 == null, "realCall already set to %s", eVar2);
        ScheduledFuture<?> scheduledFuture = this.f38702a;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f38707f = eVar;
    }

    @Override // c30.e
    public final void a(String str, Throwable th2) {
        io.grpc.x xVar = io.grpc.x.f39797f;
        io.grpc.x xVarQ = str != null ? xVar.q(str) : xVar.q("Call cancelled without message");
        if (th2 != null) {
            xVarQ = xVarQ.p(th2);
        }
        k(xVarQ, false);
    }

    @Override // c30.e
    public final void b() {
        l(new h());
    }

    @Override // c30.e
    public final void c(int i11) {
        if (this.f38705d) {
            this.f38707f.c(i11);
        } else {
            l(new g(i11));
        }
    }

    @Override // c30.e
    public final void d(ReqT reqt) {
        if (this.f38705d) {
            this.f38707f.d(reqt);
        } else {
            l(new f(reqt));
        }
    }

    @Override // c30.e
    public final void e(e.a<RespT> aVar, io.grpc.r rVar) {
        io.grpc.x xVar;
        boolean z11;
        ct.o.u(this.f38706e == null, "already started");
        synchronized (this) {
            try {
                this.f38706e = (e.a) ct.o.o(aVar, "listener");
                xVar = this.f38708g;
                z11 = this.f38705d;
                if (!z11) {
                    k<RespT> kVar = new k<>(aVar);
                    this.f38710i = kVar;
                    aVar = kVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (xVar != null) {
            this.f38703b.execute(new j(aVar, xVar));
        } else if (z11) {
            this.f38707f.e(aVar, rVar);
        } else {
            l(new d(aVar, rVar));
        }
    }

    public final Runnable p(c30.e<ReqT, RespT> eVar) {
        synchronized (this) {
            try {
                if (this.f38707f != null) {
                    return null;
                }
                q((c30.e) ct.o.o(eVar, "call"));
                return new a(this.f38704c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        return ct.i.c(this).d("realCall", this.f38707f).toString();
    }

    /* JADX INFO: compiled from: DelayedClientCall.java */
    class i extends c30.e<Object, Object> {
        i() {
        }

        @Override // c30.e
        public void b() {
        }

        @Override // c30.e
        public void c(int i11) {
        }

        @Override // c30.e
        public void d(Object obj) {
        }

        @Override // c30.e
        public void a(String str, Throwable th2) {
        }

        @Override // c30.e
        public void e(e.a<Object> aVar, io.grpc.r rVar) {
        }
    }

    protected void j() {
    }
}
