package io.grpc.internal;

import c30.e;
import c30.h0;
import c30.j;
import c30.p;
import io.grpc.internal.j1;
import io.grpc.internal.q2;
import io.grpc.internal.s;
import io.grpc.r;
import io.grpc.x;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ClientCallImpl.java */
/* JADX INFO: loaded from: classes5.dex */
final class q<ReqT, RespT> extends c30.e<ReqT, RespT> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Logger f39379t = Logger.getLogger(q.class.getName());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte[] f39380u = "gzip".getBytes(Charset.forName("US-ASCII"));

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final double f39381v = TimeUnit.SECONDS.toNanos(1) * 1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.h0<ReqT, RespT> f39382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k30.d f39383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f39384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f39385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f39386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c30.p f39387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile ScheduledFuture<?> f39388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f39389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.grpc.b f39390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r f39391j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f39392k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f39393l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f39394m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e f39395n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ScheduledExecutorService f39397p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f39398q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final q<ReqT, RespT>.f f39396o = new f();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c30.s f39399r = c30.s.c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c30.m f39400s = c30.m.a();

    /* JADX INFO: compiled from: ClientCallImpl.java */
    class b extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e.a f39401b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e.a aVar) {
            super(q.this.f39387f);
            this.f39401b = aVar;
        }

        @Override // io.grpc.internal.y
        public void a() {
            q qVar = q.this;
            qVar.t(this.f39401b, io.grpc.d.a(qVar.f39387f), new io.grpc.r());
        }
    }

    /* JADX INFO: compiled from: ClientCallImpl.java */
    class c extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e.a f39403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f39404c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e.a aVar, String str) {
            super(q.this.f39387f);
            this.f39403b = aVar;
            this.f39404c = str;
        }

        @Override // io.grpc.internal.y
        public void a() {
            q.this.t(this.f39403b, io.grpc.x.f39810s.q(String.format("Unable to find compressor by name %s", this.f39404c)), new io.grpc.r());
        }
    }

    /* JADX INFO: compiled from: ClientCallImpl.java */
    private class d implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e.a<RespT> f39406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private io.grpc.x f39407b;

        /* JADX INFO: compiled from: ClientCallImpl.java */
        final class a extends y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k30.b f39409b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ io.grpc.r f39410c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k30.b bVar, io.grpc.r rVar) {
                super(q.this.f39387f);
                this.f39409b = bVar;
                this.f39410c = rVar;
            }

            private void b() {
                if (d.this.f39407b != null) {
                    return;
                }
                try {
                    d.this.f39406a.b(this.f39410c);
                } catch (Throwable th2) {
                    d.this.i(io.grpc.x.f39797f.p(th2).q("Failed to read headers"));
                }
            }

            @Override // io.grpc.internal.y
            public void a() {
                k30.e eVarH = k30.c.h("ClientCall$Listener.headersRead");
                try {
                    k30.c.a(q.this.f39383b);
                    k30.c.e(this.f39409b);
                    b();
                    if (eVarH != null) {
                        eVarH.close();
                    }
                } catch (Throwable th2) {
                    if (eVarH != null) {
                        try {
                            eVarH.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }

        /* JADX INFO: compiled from: ClientCallImpl.java */
        final class b extends y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k30.b f39412b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ q2.a f39413c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(k30.b bVar, q2.a aVar) {
                super(q.this.f39387f);
                this.f39412b = bVar;
                this.f39413c = aVar;
            }

            private void b() {
                if (d.this.f39407b != null) {
                    r0.d(this.f39413c);
                    return;
                }
                while (true) {
                    try {
                        InputStream next = this.f39413c.next();
                        if (next == null) {
                            return;
                        }
                        try {
                            d.this.f39406a.c(q.this.f39382a.i(next));
                            next.close();
                        } finally {
                        }
                    } catch (Throwable th2) {
                        r0.d(this.f39413c);
                        d.this.i(io.grpc.x.f39797f.p(th2).q("Failed to read message."));
                        return;
                    }
                }
            }

            @Override // io.grpc.internal.y
            public void a() {
                k30.e eVarH = k30.c.h("ClientCall$Listener.messagesAvailable");
                try {
                    k30.c.a(q.this.f39383b);
                    k30.c.e(this.f39412b);
                    b();
                    if (eVarH != null) {
                        eVarH.close();
                    }
                } catch (Throwable th2) {
                    if (eVarH != null) {
                        try {
                            eVarH.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }

        /* JADX INFO: compiled from: ClientCallImpl.java */
        final class c extends y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k30.b f39415b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ io.grpc.x f39416c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ io.grpc.r f39417d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(k30.b bVar, io.grpc.x xVar, io.grpc.r rVar) {
                super(q.this.f39387f);
                this.f39415b = bVar;
                this.f39416c = xVar;
                this.f39417d = rVar;
            }

            private void b() {
                io.grpc.x xVar = this.f39416c;
                io.grpc.r rVar = this.f39417d;
                if (d.this.f39407b != null) {
                    xVar = d.this.f39407b;
                    rVar = new io.grpc.r();
                }
                q.this.f39392k = true;
                try {
                    d dVar = d.this;
                    q.this.t(dVar.f39406a, xVar, rVar);
                } finally {
                    q.this.A();
                    q.this.f39386e.a(xVar.o());
                }
            }

            @Override // io.grpc.internal.y
            public void a() {
                k30.e eVarH = k30.c.h("ClientCall$Listener.onClose");
                try {
                    k30.c.a(q.this.f39383b);
                    k30.c.e(this.f39415b);
                    b();
                    if (eVarH != null) {
                        eVarH.close();
                    }
                } catch (Throwable th2) {
                    if (eVarH != null) {
                        try {
                            eVarH.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: io.grpc.internal.q$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ClientCallImpl.java */
        final class C0561d extends y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k30.b f39419b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0561d(k30.b bVar) {
                super(q.this.f39387f);
                this.f39419b = bVar;
            }

            private void b() {
                if (d.this.f39407b != null) {
                    return;
                }
                try {
                    d.this.f39406a.d();
                } catch (Throwable th2) {
                    d.this.i(io.grpc.x.f39797f.p(th2).q("Failed to call onReady."));
                }
            }

            @Override // io.grpc.internal.y
            public void a() {
                k30.e eVarH = k30.c.h("ClientCall$Listener.onReady");
                try {
                    k30.c.a(q.this.f39383b);
                    k30.c.e(this.f39419b);
                    b();
                    if (eVarH != null) {
                        eVarH.close();
                    }
                } catch (Throwable th2) {
                    if (eVarH != null) {
                        try {
                            eVarH.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }

        public d(e.a<RespT> aVar) {
            this.f39406a = (e.a) ct.o.o(aVar, "observer");
        }

        private void h(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
            c30.q qVarU = q.this.u();
            if (xVar.m() == x.b.CANCELLED && qVarU != null && qVarU.k()) {
                x0 x0Var = new x0();
                q.this.f39391j.m(x0Var);
                xVar = io.grpc.x.f39800i.e("ClientCall was cancelled at or after deadline. " + x0Var);
                rVar = new io.grpc.r();
            }
            q.this.f39384c.execute(new c(k30.c.f(), xVar, rVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(io.grpc.x xVar) {
            this.f39407b = xVar;
            q.this.f39391j.c(xVar);
        }

        @Override // io.grpc.internal.q2
        public void a(q2.a aVar) {
            k30.e eVarH = k30.c.h("ClientStreamListener.messagesAvailable");
            try {
                k30.c.a(q.this.f39383b);
                q.this.f39384c.execute(new b(k30.c.f(), aVar));
                if (eVarH != null) {
                    eVarH.close();
                }
            } catch (Throwable th2) {
                if (eVarH != null) {
                    try {
                        eVarH.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        @Override // io.grpc.internal.s
        public void b(io.grpc.r rVar) {
            k30.e eVarH = k30.c.h("ClientStreamListener.headersRead");
            try {
                k30.c.a(q.this.f39383b);
                q.this.f39384c.execute(new a(k30.c.f(), rVar));
                if (eVarH != null) {
                    eVarH.close();
                }
            } catch (Throwable th2) {
                if (eVarH != null) {
                    try {
                        eVarH.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        @Override // io.grpc.internal.q2
        public void c() {
            if (q.this.f39382a.e().a()) {
                return;
            }
            k30.e eVarH = k30.c.h("ClientStreamListener.onReady");
            try {
                k30.c.a(q.this.f39383b);
                q.this.f39384c.execute(new C0561d(k30.c.f()));
                if (eVarH != null) {
                    eVarH.close();
                }
            } catch (Throwable th2) {
                if (eVarH != null) {
                    try {
                        eVarH.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        @Override // io.grpc.internal.s
        public void d(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
            k30.e eVarH = k30.c.h("ClientStreamListener.closed");
            try {
                k30.c.a(q.this.f39383b);
                h(xVar, aVar, rVar);
                if (eVarH != null) {
                    eVarH.close();
                }
            } catch (Throwable th2) {
                if (eVarH != null) {
                    try {
                        eVarH.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: ClientCallImpl.java */
    interface e {
        r a(c30.h0<?, ?> h0Var, io.grpc.b bVar, io.grpc.r rVar, c30.p pVar);
    }

    /* JADX INFO: compiled from: ClientCallImpl.java */
    private final class f implements p.a {
        private f() {
        }
    }

    /* JADX INFO: compiled from: ClientCallImpl.java */
    private class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f39422a;

        g(long j11) {
            this.f39422a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            x0 x0Var = new x0();
            q.this.f39391j.m(x0Var);
            long jAbs = Math.abs(this.f39422a);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long nanos = jAbs / timeUnit.toNanos(1L);
            long jAbs2 = Math.abs(this.f39422a) % timeUnit.toNanos(1L);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("deadline exceeded after ");
            if (this.f39422a < 0) {
                sb2.append('-');
            }
            sb2.append(nanos);
            Locale locale = Locale.US;
            sb2.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
            sb2.append("s. ");
            sb2.append(String.format(locale, "Name resolution delay %.9f seconds. ", Double.valueOf(((Long) q.this.f39390i.h(io.grpc.c.f38654a)) == null ? 0.0d : r2.longValue() / q.f39381v)));
            sb2.append(x0Var);
            q.this.f39391j.c(io.grpc.x.f39800i.e(sb2.toString()));
        }
    }

    q(c30.h0<ReqT, RespT> h0Var, Executor executor, io.grpc.b bVar, e eVar, ScheduledExecutorService scheduledExecutorService, n nVar, io.grpc.i iVar) {
        this.f39382a = h0Var;
        k30.d dVarC = k30.c.c(h0Var.c(), System.identityHashCode(this));
        this.f39383b = dVarC;
        if (executor == com.google.common.util.concurrent.g.a()) {
            this.f39384c = new i2();
            this.f39385d = true;
        } else {
            this.f39384c = new j2(executor);
            this.f39385d = false;
        }
        this.f39386e = nVar;
        this.f39387f = c30.p.e();
        this.f39389h = h0Var.e() == h0.d.UNARY || h0Var.e() == h0.d.SERVER_STREAMING;
        this.f39390i = bVar;
        this.f39395n = eVar;
        this.f39397p = scheduledExecutorService;
        k30.c.d("ClientCall.<init>", dVarC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        this.f39387f.i(this.f39396o);
        ScheduledFuture<?> scheduledFuture = this.f39388g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    private void B(ReqT reqt) {
        ct.o.u(this.f39391j != null, "Not started");
        ct.o.u(!this.f39393l, "call was cancelled");
        ct.o.u(!this.f39394m, "call was half-closed");
        try {
            r rVar = this.f39391j;
            if (rVar instanceof c2) {
                ((c2) rVar).n0(reqt);
            } else {
                rVar.d(this.f39382a.j(reqt));
            }
            if (this.f39389h) {
                return;
            }
            this.f39391j.flush();
        } catch (Error e11) {
            this.f39391j.c(io.grpc.x.f39797f.q("Client sendMessage() failed with Error"));
            throw e11;
        } catch (RuntimeException e12) {
            this.f39391j.c(io.grpc.x.f39797f.p(e12).q("Failed to stream message"));
        }
    }

    private ScheduledFuture<?> F(c30.q qVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jM = qVar.m(timeUnit);
        return this.f39397p.schedule(new d1(new g(jM)), jM, timeUnit);
    }

    private void G(e.a<RespT> aVar, io.grpc.r rVar) {
        c30.l lVarB;
        ct.o.u(this.f39391j == null, "Already started");
        ct.o.u(!this.f39393l, "call was cancelled");
        ct.o.o(aVar, "observer");
        ct.o.o(rVar, "headers");
        if (this.f39387f.h()) {
            this.f39391j = o1.f39366a;
            this.f39384c.execute(new b(aVar));
            return;
        }
        r();
        String strB = this.f39390i.b();
        if (strB != null) {
            lVarB = this.f39400s.b(strB);
            if (lVarB == null) {
                this.f39391j = o1.f39366a;
                this.f39384c.execute(new c(aVar, strB));
                return;
            }
        } else {
            lVarB = j.b.f12189a;
        }
        z(rVar, this.f39399r, lVarB, this.f39398q);
        c30.q qVarU = u();
        if (qVarU == null || !qVarU.k()) {
            x(qVarU, this.f39387f.g(), this.f39390i.d());
            this.f39391j = this.f39395n.a(this.f39382a, this.f39390i, rVar, this.f39387f);
        } else {
            io.grpc.c[] cVarArrF = r0.f(this.f39390i, rVar, 0, false);
            String str = w(this.f39390i.d(), this.f39387f.g()) ? "CallOptions" : "Context";
            Long l11 = (Long) this.f39390i.h(io.grpc.c.f38654a);
            double dM = qVarU.m(TimeUnit.NANOSECONDS);
            double d11 = f39381v;
            this.f39391j = new g0(io.grpc.x.f39800i.q(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(dM / d11), Double.valueOf(l11 == null ? 0.0d : l11.longValue() / d11))), cVarArrF);
        }
        if (this.f39385d) {
            this.f39391j.i();
        }
        if (this.f39390i.a() != null) {
            this.f39391j.l(this.f39390i.a());
        }
        if (this.f39390i.f() != null) {
            this.f39391j.f(this.f39390i.f().intValue());
        }
        if (this.f39390i.g() != null) {
            this.f39391j.g(this.f39390i.g().intValue());
        }
        if (qVarU != null) {
            this.f39391j.h(qVarU);
        }
        this.f39391j.b(lVarB);
        boolean z11 = this.f39398q;
        if (z11) {
            this.f39391j.j(z11);
        }
        this.f39391j.k(this.f39399r);
        this.f39386e.b();
        this.f39391j.o(new d(aVar));
        this.f39387f.a(this.f39396o, com.google.common.util.concurrent.g.a());
        if (qVarU != null && !qVarU.equals(this.f39387f.g()) && this.f39397p != null) {
            this.f39388g = F(qVarU);
        }
        if (this.f39392k) {
            A();
        }
    }

    private void r() {
        j1.b bVar = (j1.b) this.f39390i.h(j1.b.f39246g);
        if (bVar == null) {
            return;
        }
        Long l11 = bVar.f39247a;
        if (l11 != null) {
            c30.q qVarA = c30.q.a(l11.longValue(), TimeUnit.NANOSECONDS);
            c30.q qVarD = this.f39390i.d();
            if (qVarD == null || qVarA.compareTo(qVarD) < 0) {
                this.f39390i = this.f39390i.m(qVarA);
            }
        }
        Boolean bool = bVar.f39248b;
        if (bool != null) {
            this.f39390i = bool.booleanValue() ? this.f39390i.s() : this.f39390i.t();
        }
        if (bVar.f39249c != null) {
            Integer numF = this.f39390i.f();
            if (numF != null) {
                this.f39390i = this.f39390i.o(Math.min(numF.intValue(), bVar.f39249c.intValue()));
            } else {
                this.f39390i = this.f39390i.o(bVar.f39249c.intValue());
            }
        }
        if (bVar.f39250d != null) {
            Integer numG = this.f39390i.g();
            if (numG != null) {
                this.f39390i = this.f39390i.p(Math.min(numG.intValue(), bVar.f39250d.intValue()));
            } else {
                this.f39390i = this.f39390i.p(bVar.f39250d.intValue());
            }
        }
    }

    private void s(String str, Throwable th2) {
        if (str == null && th2 == null) {
            th2 = new CancellationException("Cancelled without a message or cause");
            f39379t.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th2);
        }
        if (this.f39393l) {
            return;
        }
        this.f39393l = true;
        try {
            if (this.f39391j != null) {
                io.grpc.x xVar = io.grpc.x.f39797f;
                io.grpc.x xVarQ = str != null ? xVar.q(str) : xVar.q("Call cancelled without message");
                if (th2 != null) {
                    xVarQ = xVarQ.p(th2);
                }
                this.f39391j.c(xVarQ);
            }
            A();
        } catch (Throwable th3) {
            A();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(e.a<RespT> aVar, io.grpc.x xVar, io.grpc.r rVar) {
        aVar.a(xVar, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c30.q u() {
        return y(this.f39390i.d(), this.f39387f.g());
    }

    private void v() {
        ct.o.u(this.f39391j != null, "Not started");
        ct.o.u(!this.f39393l, "call was cancelled");
        ct.o.u(!this.f39394m, "call already half-closed");
        this.f39394m = true;
        this.f39391j.n();
    }

    private static boolean w(c30.q qVar, c30.q qVar2) {
        if (qVar == null) {
            return false;
        }
        if (qVar2 == null) {
            return true;
        }
        return qVar.j(qVar2);
    }

    private static void x(c30.q qVar, c30.q qVar2, c30.q qVar3) {
        Logger logger = f39379t;
        if (logger.isLoggable(Level.FINE) && qVar != null && qVar.equals(qVar2)) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jMax = Math.max(0L, qVar.m(timeUnit));
            Locale locale = Locale.US;
            StringBuilder sb2 = new StringBuilder(String.format(locale, "Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(jMax)));
            if (qVar3 == null) {
                sb2.append(" Explicit call timeout was not set.");
            } else {
                sb2.append(String.format(locale, " Explicit call timeout was '%d' ns.", Long.valueOf(qVar3.m(timeUnit))));
            }
            logger.fine(sb2.toString());
        }
    }

    private static c30.q y(c30.q qVar, c30.q qVar2) {
        return qVar == null ? qVar2 : qVar2 == null ? qVar : qVar.l(qVar2);
    }

    static void z(io.grpc.r rVar, c30.s sVar, c30.l lVar, boolean z11) {
        rVar.e(r0.f39444i);
        r.g<String> gVar = r0.f39440e;
        rVar.e(gVar);
        if (lVar != j.b.f12189a) {
            rVar.p(gVar, lVar.getMessageEncoding());
        }
        r.g<byte[]> gVar2 = r0.f39441f;
        rVar.e(gVar2);
        byte[] bArrA = c30.z.a(sVar);
        if (bArrA.length != 0) {
            rVar.p(gVar2, bArrA);
        }
        rVar.e(r0.f39442g);
        r.g<byte[]> gVar3 = r0.f39443h;
        rVar.e(gVar3);
        if (z11) {
            rVar.p(gVar3, f39380u);
        }
    }

    q<ReqT, RespT> C(c30.m mVar) {
        this.f39400s = mVar;
        return this;
    }

    q<ReqT, RespT> D(c30.s sVar) {
        this.f39399r = sVar;
        return this;
    }

    q<ReqT, RespT> E(boolean z11) {
        this.f39398q = z11;
        return this;
    }

    @Override // c30.e
    public void a(String str, Throwable th2) {
        k30.e eVarH = k30.c.h("ClientCall.cancel");
        try {
            k30.c.a(this.f39383b);
            s(str, th2);
            if (eVarH != null) {
                eVarH.close();
            }
        } catch (Throwable th3) {
            if (eVarH != null) {
                try {
                    eVarH.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Override // c30.e
    public void b() {
        k30.e eVarH = k30.c.h("ClientCall.halfClose");
        try {
            k30.c.a(this.f39383b);
            v();
            if (eVarH != null) {
                eVarH.close();
            }
        } catch (Throwable th2) {
            if (eVarH != null) {
                try {
                    eVarH.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // c30.e
    public void c(int i11) {
        k30.e eVarH = k30.c.h("ClientCall.request");
        try {
            k30.c.a(this.f39383b);
            ct.o.u(this.f39391j != null, "Not started");
            ct.o.e(i11 >= 0, "Number requested must be non-negative");
            this.f39391j.e(i11);
            if (eVarH != null) {
                eVarH.close();
            }
        } catch (Throwable th2) {
            if (eVarH != null) {
                try {
                    eVarH.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // c30.e
    public void d(ReqT reqt) {
        k30.e eVarH = k30.c.h("ClientCall.sendMessage");
        try {
            k30.c.a(this.f39383b);
            B(reqt);
            if (eVarH != null) {
                eVarH.close();
            }
        } catch (Throwable th2) {
            if (eVarH != null) {
                try {
                    eVarH.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // c30.e
    public void e(e.a<RespT> aVar, io.grpc.r rVar) {
        k30.e eVarH = k30.c.h("ClientCall.start");
        try {
            k30.c.a(this.f39383b);
            G(aVar, rVar);
            if (eVarH != null) {
                eVarH.close();
            }
        } catch (Throwable th2) {
            if (eVarH != null) {
                try {
                    eVarH.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public String toString() {
        return ct.i.c(this).d("method", this.f39382a).toString();
    }
}
