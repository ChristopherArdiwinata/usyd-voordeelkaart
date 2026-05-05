package io.grpc.internal;

import c30.d;
import c30.e;
import c30.n0;
import c30.q;
import c30.y;
import io.grpc.a;
import io.grpc.c;
import io.grpc.i;
import io.grpc.internal.c2;
import io.grpc.internal.f0;
import io.grpc.internal.f2;
import io.grpc.internal.i;
import io.grpc.internal.j;
import io.grpc.internal.j1;
import io.grpc.internal.k1;
import io.grpc.internal.n;
import io.grpc.internal.q;
import io.grpc.internal.y0;
import io.grpc.n;
import io.grpc.s;
import java.lang.Thread;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: ManagedChannelImpl.java */
/* JADX INFO: loaded from: classes5.dex */
final class g1 extends c30.g0 implements c30.b0<Object> {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    static final Logger f39056m0 = Logger.getLogger(g1.class.getName());

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    static final Pattern f39057n0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    static final io.grpc.x f39058o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final io.grpc.x f39059p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    static final io.grpc.x f39060q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final j1 f39061r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final io.grpc.i f39062s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final c30.e<Object, Object> f39063t0;
    private final List<c30.i> A;
    private final String B;
    private io.grpc.s C;
    private boolean D;
    private s E;
    private volatile n.j F;
    private boolean G;
    private final Set<y0> H;
    private Collection<u.g<?, ?>> I;
    private final Object J;
    private final Set<q1> K;
    private final b0 L;
    private final y M;
    private final AtomicBoolean N;
    private boolean O;
    private boolean P;
    private volatile boolean Q;
    private final CountDownLatch R;
    private final n.b S;
    private final io.grpc.internal.n T;
    private final io.grpc.internal.p U;
    private final c30.d V;
    private final c30.x W;
    private final u X;
    private v Y;
    private j1 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.c0 f39064a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final j1 f39065a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39066b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f39067b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39068c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final boolean f39069c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.grpc.u f39070d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final c2.t f39071d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s.b f39072e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final long f39073e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.grpc.internal.i f39074f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final long f39075f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final io.grpc.internal.u f39076g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final boolean f39077g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final io.grpc.internal.u f39078h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final q.c f39079h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.grpc.internal.u f39080i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final k1.a f39081i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f39082j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    final w0<Object> f39083j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Executor f39084k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final m f39085k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p1<? extends Executor> f39086l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final b2 f39087l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p1<? extends Executor> f39088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p f39089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p f39090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r2 f39091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f39092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final c30.n0 f39093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f39094s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c30.s f39095t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c30.m f39096u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ct.u<ct.s> f39097v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f39098w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final io.grpc.internal.x f39099x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final j.a f39100y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c30.b f39101z;

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    class a extends io.grpc.i {
        a() {
        }

        @Override // io.grpc.i
        public i.b a(n.g gVar) {
            throw new IllegalStateException("Resolution is pending");
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g1.this.v0(true);
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class c implements n.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r2 f39103a;

        c(r2 r2Var) {
            this.f39103a = r2Var;
        }

        @Override // io.grpc.internal.n.b
        public io.grpc.internal.n a() {
            return new io.grpc.internal.n(this.f39103a);
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f39105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c30.n f39106b;

        d(Runnable runnable, c30.n nVar) {
            this.f39105a = runnable;
            this.f39106b = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g1.this.f39099x.c(this.f39105a, g1.this.f39084k, this.f39106b);
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class e extends n.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.f f39108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f39109b;

        e(Throwable th2) {
            this.f39109b = th2;
            this.f39108a = n.f.e(io.grpc.x.f39810s.q("Panic! This is a bug!").p(th2));
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            return this.f39108a;
        }

        public String toString() {
            return ct.i.b(e.class).d("panicPickResult", this.f39108a).toString();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g1.this.N.get() || g1.this.E == null) {
                return;
            }
            g1.this.v0(false);
            g1.this.w0();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g1.this.x0();
            if (g1.this.F != null) {
                g1.this.F.b();
            }
            if (g1.this.E != null) {
                g1.this.E.f39135a.c();
            }
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g1.this.V.a(d.a.INFO, "Entering SHUTDOWN state");
            g1.this.f39099x.b(c30.n.SHUTDOWN);
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g1.this.O) {
                return;
            }
            g1.this.O = true;
            g1.this.B0();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    class j implements Thread.UncaughtExceptionHandler {
        j() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th2) {
            g1.f39056m0.log(Level.SEVERE, "[" + g1.this.d() + "] Uncaught exception in the SynchronizationContext. Panic!", th2);
            g1.this.D0(th2);
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    class k extends n0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39116b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(io.grpc.s sVar, String str) {
            super(sVar);
            this.f39116b = str;
        }

        @Override // io.grpc.internal.n0, io.grpc.s
        public String a() {
            return this.f39116b;
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private final class m implements q.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile c2.d0 f39117a;

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g1.this.x0();
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class b<ReqT> extends c2<ReqT> {
            final /* synthetic */ c30.h0 E;
            final /* synthetic */ io.grpc.r F;
            final /* synthetic */ io.grpc.b G;
            final /* synthetic */ d2 H;
            final /* synthetic */ t0 I;
            final /* synthetic */ c30.p J;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c30.h0 h0Var, io.grpc.r rVar, io.grpc.b bVar, d2 d2Var, t0 t0Var, c30.p pVar) {
                super(h0Var, rVar, g1.this.f39071d0, g1.this.f39073e0, g1.this.f39075f0, g1.this.y0(bVar), g1.this.f39078h.G0(), d2Var, t0Var, m.this.f39117a);
                this.E = h0Var;
                this.F = rVar;
                this.G = bVar;
                this.H = d2Var;
                this.I = t0Var;
                this.J = pVar;
            }

            @Override // io.grpc.internal.c2
            io.grpc.internal.r i0(io.grpc.r rVar, c.a aVar, int i11, boolean z11) {
                io.grpc.b bVarR = this.G.r(aVar);
                io.grpc.c[] cVarArrF = r0.f(bVarR, rVar, i11, z11);
                io.grpc.internal.t tVarC = m.this.c(new w1(this.E, rVar, bVarR));
                c30.p pVarB = this.J.b();
                try {
                    return tVarC.c(this.E, rVar, bVarR, cVarArrF);
                } finally {
                    this.J.f(pVarB);
                }
            }

            @Override // io.grpc.internal.c2
            void j0() {
                g1.this.M.d(this);
            }

            @Override // io.grpc.internal.c2
            io.grpc.x k0() {
                return g1.this.M.a(this);
            }
        }

        private m() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public io.grpc.internal.t c(n.g gVar) {
            n.j jVar = g1.this.F;
            if (g1.this.N.get()) {
                return g1.this.L;
            }
            if (jVar == null) {
                g1.this.f39093r.execute(new a());
                return g1.this.L;
            }
            io.grpc.internal.t tVarK = r0.k(jVar.a(gVar), gVar.a().j());
            return tVarK != null ? tVarK : g1.this.L;
        }

        @Override // io.grpc.internal.q.e
        public io.grpc.internal.r a(c30.h0<?, ?> h0Var, io.grpc.b bVar, io.grpc.r rVar, c30.p pVar) {
            if (g1.this.f39077g0) {
                j1.b bVar2 = (j1.b) bVar.h(j1.b.f39246g);
                return new b(h0Var, rVar, bVar, bVar2 == null ? null : bVar2.f39251e, bVar2 != null ? bVar2.f39252f : null, pVar);
            }
            io.grpc.internal.t tVarC = c(new w1(h0Var, rVar, bVar));
            c30.p pVarB = pVar.b();
            try {
                return tVarC.c(h0Var, rVar, bVar, r0.f(bVar, rVar, 0, false));
            } finally {
                pVar.f(pVarB);
            }
        }

        /* synthetic */ m(g1 g1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    static final class n<ReqT, RespT> extends c30.u<ReqT, RespT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.grpc.i f39120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c30.b f39121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Executor f39122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c30.h0<ReqT, RespT> f39123d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final c30.p f39124e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private io.grpc.b f39125f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c30.e<ReqT, RespT> f39126g;

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        class a extends io.grpc.internal.y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e.a f39127b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ io.grpc.x f39128c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e.a aVar, io.grpc.x xVar) {
                super(n.this.f39124e);
                this.f39127b = aVar;
                this.f39128c = xVar;
            }

            @Override // io.grpc.internal.y
            public void a() {
                this.f39127b.a(this.f39128c, new io.grpc.r());
            }
        }

        n(io.grpc.i iVar, c30.b bVar, Executor executor, c30.h0<ReqT, RespT> h0Var, io.grpc.b bVar2) {
            this.f39120a = iVar;
            this.f39121b = bVar;
            this.f39123d = h0Var;
            executor = bVar2.e() != null ? bVar2.e() : executor;
            this.f39122c = executor;
            this.f39125f = bVar2.n(executor);
            this.f39124e = c30.p.e();
        }

        private void h(e.a<RespT> aVar, io.grpc.x xVar) {
            this.f39122c.execute(new a(aVar, xVar));
        }

        @Override // c30.u, c30.i0, c30.e
        public void a(String str, Throwable th2) {
            c30.e<ReqT, RespT> eVar = this.f39126g;
            if (eVar != null) {
                eVar.a(str, th2);
            }
        }

        @Override // c30.u, c30.e
        public void e(e.a<RespT> aVar, io.grpc.r rVar) {
            i.b bVarA = this.f39120a.a(new w1(this.f39123d, rVar, this.f39125f));
            io.grpc.x xVarC = bVarA.c();
            if (!xVarC.o()) {
                h(aVar, r0.o(xVarC));
                this.f39126g = g1.f39063t0;
                return;
            }
            c30.f fVarB = bVarA.b();
            j1.b bVarF = ((j1) bVarA.a()).f(this.f39123d);
            if (bVarF != null) {
                this.f39125f = this.f39125f.q(j1.b.f39246g, bVarF);
            }
            if (fVarB != null) {
                this.f39126g = fVarB.a(this.f39123d, this.f39125f, this.f39121b);
            } else {
                this.f39126g = this.f39121b.h(this.f39123d, this.f39125f);
            }
            this.f39126g.e(aVar, rVar);
        }

        @Override // c30.u, c30.i0
        protected c30.e<ReqT, RespT> f() {
            return this.f39126g;
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private final class o implements k1.a {
        private o() {
        }

        @Override // io.grpc.internal.k1.a
        public void a(io.grpc.x xVar) {
            ct.o.u(g1.this.N.get(), "Channel must have been shut down");
        }

        @Override // io.grpc.internal.k1.a
        public void c(boolean z11) {
            g1 g1Var = g1.this;
            g1Var.f39083j0.e(g1Var.L, z11);
        }

        @Override // io.grpc.internal.k1.a
        public void e() {
            ct.o.u(g1.this.N.get(), "Channel must have been shut down");
            g1.this.P = true;
            g1.this.H0(false);
            g1.this.B0();
            g1.this.C0();
        }

        /* synthetic */ o(g1 g1Var, a aVar) {
            this();
        }

        @Override // io.grpc.internal.k1.a
        public void b() {
        }

        @Override // io.grpc.internal.k1.a
        public io.grpc.a d(io.grpc.a aVar) {
            return aVar;
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    static final class p implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p1<? extends Executor> f39131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f39132b;

        p(p1<? extends Executor> p1Var) {
            this.f39131a = (p1) ct.o.o(p1Var, "executorPool");
        }

        synchronized Executor a() {
            try {
                if (this.f39132b == null) {
                    this.f39132b = (Executor) ct.o.p(this.f39131a.a(), "%s.getObject()", this.f39132b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f39132b;
        }

        synchronized void b() {
            Executor executor = this.f39132b;
            if (executor != null) {
                this.f39132b = this.f39131a.b(executor);
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a().execute(runnable);
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private final class q extends w0<Object> {
        private q() {
        }

        @Override // io.grpc.internal.w0
        protected void b() {
            g1.this.x0();
        }

        @Override // io.grpc.internal.w0
        protected void c() {
            if (g1.this.N.get()) {
                return;
            }
            g1.this.F0();
        }

        /* synthetic */ q(g1 g1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private class r implements Runnable {
        private r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g1.this.E == null) {
                return;
            }
            g1.this.w0();
        }

        /* synthetic */ r(g1 g1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private final class s extends n.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i.b f39135a;

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g1.this.E0();
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n.j f39138a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c30.n f39139b;

            b(n.j jVar, c30.n nVar) {
                this.f39138a = jVar;
                this.f39139b = nVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                s sVar = s.this;
                if (sVar != g1.this.E) {
                    return;
                }
                g1.this.J0(this.f39138a);
                if (this.f39139b != c30.n.SHUTDOWN) {
                    g1.this.V.b(d.a.INFO, "Entering {0} state with picker: {1}", this.f39139b, this.f39138a);
                    g1.this.f39099x.b(this.f39139b);
                }
            }
        }

        private s() {
        }

        @Override // io.grpc.n.e
        public c30.d b() {
            return g1.this.V;
        }

        @Override // io.grpc.n.e
        public ScheduledExecutorService c() {
            return g1.this.f39082j;
        }

        @Override // io.grpc.n.e
        public c30.n0 d() {
            return g1.this.f39093r;
        }

        @Override // io.grpc.n.e
        public void e() {
            g1.this.f39093r.e();
            g1.this.f39093r.execute(new a());
        }

        @Override // io.grpc.n.e
        public void f(c30.n nVar, n.j jVar) {
            g1.this.f39093r.e();
            ct.o.o(nVar, "newState");
            ct.o.o(jVar, "newPicker");
            g1.this.f39093r.execute(new b(jVar, nVar));
        }

        @Override // io.grpc.n.e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public io.grpc.internal.d a(n.b bVar) {
            g1.this.f39093r.e();
            ct.o.u(!g1.this.P, "Channel is being terminated");
            return g1.this.new x(bVar);
        }

        /* synthetic */ s(g1 g1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    final class t extends s.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final s f39141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.grpc.s f39142b;

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ io.grpc.x f39144a;

            a(io.grpc.x xVar) {
                this.f39144a = xVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t.this.e(this.f39144a);
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ s.g f39146a;

            b(s.g gVar) {
                this.f39146a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                j1 j1Var;
                if (g1.this.C != t.this.f39142b) {
                    return;
                }
                List<io.grpc.e> listA = this.f39146a.a();
                c30.d dVar = g1.this.V;
                d.a aVar = d.a.DEBUG;
                dVar.b(aVar, "Resolved address: {0}, config={1}", listA, this.f39146a.b());
                v vVar = g1.this.Y;
                v vVar2 = v.SUCCESS;
                if (vVar != vVar2) {
                    g1.this.V.b(d.a.INFO, "Address resolved: {0}", listA);
                    g1.this.Y = vVar2;
                }
                s.c cVarC = this.f39146a.c();
                f2.b bVar = (f2.b) this.f39146a.b().b(f2.f39039e);
                io.grpc.i iVar = (io.grpc.i) this.f39146a.b().b(io.grpc.i.f38668a);
                j1 j1Var2 = (cVarC == null || cVarC.c() == null) ? null : (j1) cVarC.c();
                io.grpc.x xVarD = cVarC != null ? cVarC.d() : null;
                if (g1.this.f39069c0) {
                    if (j1Var2 != null) {
                        if (iVar != null) {
                            g1.this.X.p(iVar);
                            if (j1Var2.c() != null) {
                                g1.this.V.a(aVar, "Method configs in service config will be discarded due to presence ofconfig-selector");
                            }
                        } else {
                            g1.this.X.p(j1Var2.c());
                        }
                    } else if (g1.this.f39065a0 != null) {
                        j1Var2 = g1.this.f39065a0;
                        g1.this.X.p(j1Var2.c());
                        g1.this.V.a(d.a.INFO, "Received no service config, using default service config");
                    } else if (xVarD == null) {
                        j1Var2 = g1.f39061r0;
                        g1.this.X.p(null);
                    } else {
                        if (!g1.this.f39067b0) {
                            g1.this.V.a(d.a.INFO, "Fallback to error due to invalid first service config without default config");
                            t.this.a(cVarC.d());
                            if (bVar != null) {
                                bVar.a(cVarC.d());
                                return;
                            }
                            return;
                        }
                        j1Var2 = g1.this.Z;
                    }
                    if (!j1Var2.equals(g1.this.Z)) {
                        g1.this.V.b(d.a.INFO, "Service config changed{0}", j1Var2 == g1.f39061r0 ? " to empty" : "");
                        g1.this.Z = j1Var2;
                        g1.this.f39085k0.f39117a = j1Var2.g();
                    }
                    try {
                        g1.this.f39067b0 = true;
                    } catch (RuntimeException e11) {
                        g1.f39056m0.log(Level.WARNING, "[" + g1.this.d() + "] Unexpected exception from parsing service config", (Throwable) e11);
                    }
                    j1Var = j1Var2;
                } else {
                    if (j1Var2 != null) {
                        g1.this.V.a(d.a.INFO, "Service config from name resolver discarded by channel settings");
                    }
                    j1Var = g1.this.f39065a0 == null ? g1.f39061r0 : g1.this.f39065a0;
                    if (iVar != null) {
                        g1.this.V.a(d.a.INFO, "Config selector from name resolver discarded by channel settings");
                    }
                    g1.this.X.p(j1Var.c());
                }
                io.grpc.a aVarB = this.f39146a.b();
                t tVar = t.this;
                if (tVar.f39141a == g1.this.E) {
                    a.b bVarC = aVarB.d().c(io.grpc.i.f38668a);
                    Map<String, ?> mapD = j1Var.d();
                    if (mapD != null) {
                        bVarC.d(io.grpc.n.f39661b, mapD).a();
                    }
                    io.grpc.x xVarE = t.this.f39141a.f39135a.e(n.h.d().b(listA).c(bVarC.a()).d(j1Var.e()).a());
                    if (bVar != null) {
                        bVar.a(xVarE);
                    }
                }
            }
        }

        t(s sVar, io.grpc.s sVar2) {
            this.f39141a = (s) ct.o.o(sVar, "helperImpl");
            this.f39142b = (io.grpc.s) ct.o.o(sVar2, "resolver");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(io.grpc.x xVar) {
            g1.f39056m0.log(Level.WARNING, "[{0}] Failed to resolve name. status={1}", new Object[]{g1.this.d(), xVar});
            g1.this.X.m();
            v vVar = g1.this.Y;
            v vVar2 = v.ERROR;
            if (vVar != vVar2) {
                g1.this.V.b(d.a.WARNING, "Failed to resolve name: {0}", xVar);
                g1.this.Y = vVar2;
            }
            if (this.f39141a != g1.this.E) {
                return;
            }
            this.f39141a.f39135a.b(xVar);
        }

        @Override // io.grpc.s.e, io.grpc.s.f
        public void a(io.grpc.x xVar) {
            ct.o.e(!xVar.o(), "the error status must not be OK");
            g1.this.f39093r.execute(new a(xVar));
        }

        @Override // io.grpc.s.e
        public void c(s.g gVar) {
            g1.this.f39093r.execute(new b(gVar));
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private class u extends c30.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference<io.grpc.i> f39148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f39149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c30.b f39150c;

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        class a extends c30.b {
            a() {
            }

            @Override // c30.b
            public String a() {
                return u.this.f39149b;
            }

            @Override // c30.b
            public <RequestT, ResponseT> c30.e<RequestT, ResponseT> h(c30.h0<RequestT, ResponseT> h0Var, io.grpc.b bVar) {
                return new io.grpc.internal.q(h0Var, g1.this.y0(bVar), bVar, g1.this.f39085k0, g1.this.Q ? null : g1.this.f39078h.G0(), g1.this.T, null).E(g1.this.f39094s).D(g1.this.f39095t).C(g1.this.f39096u);
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g1.this.I == null) {
                    if (u.this.f39148a.get() == g1.f39062s0) {
                        u.this.f39148a.set(null);
                    }
                    g1.this.M.b(g1.f39059p0);
                }
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (u.this.f39148a.get() == g1.f39062s0) {
                    u.this.f39148a.set(null);
                }
                if (g1.this.I != null) {
                    Iterator it = g1.this.I.iterator();
                    while (it.hasNext()) {
                        ((g) it.next()).a("Channel is forcefully shutdown", null);
                    }
                }
                g1.this.M.c(g1.f39058o0);
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g1.this.x0();
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        class f implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g f39157a;

            f(g gVar) {
                this.f39157a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (u.this.f39148a.get() != g1.f39062s0) {
                    this.f39157a.r();
                    return;
                }
                if (g1.this.I == null) {
                    g1.this.I = new LinkedHashSet();
                    g1 g1Var = g1.this;
                    g1Var.f39083j0.e(g1Var.J, true);
                }
                g1.this.I.add(this.f39157a);
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        private final class g<ReqT, RespT> extends a0<ReqT, RespT> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final c30.p f39159l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final c30.h0<ReqT, RespT> f39160m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final io.grpc.b f39161n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private final long f39162o;

            /* JADX INFO: compiled from: ManagedChannelImpl.java */
            class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Runnable f39164a;

                a(Runnable runnable) {
                    this.f39164a = runnable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.f39164a.run();
                    g gVar = g.this;
                    g1.this.f39093r.execute(new b());
                }
            }

            /* JADX INFO: compiled from: ManagedChannelImpl.java */
            final class b implements Runnable {
                b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (g1.this.I != null) {
                        g1.this.I.remove(g.this);
                        if (g1.this.I.isEmpty()) {
                            g1 g1Var = g1.this;
                            g1Var.f39083j0.e(g1Var.J, false);
                            g1.this.I = null;
                            if (g1.this.N.get()) {
                                g1.this.M.b(g1.f39059p0);
                            }
                        }
                    }
                }
            }

            g(c30.p pVar, c30.h0<ReqT, RespT> h0Var, io.grpc.b bVar) {
                super(g1.this.y0(bVar), g1.this.f39082j, bVar.d());
                this.f39159l = pVar;
                this.f39160m = h0Var;
                this.f39161n = bVar;
                this.f39162o = g1.this.f39079h0.a();
            }

            @Override // io.grpc.internal.a0
            protected void j() {
                super.j();
                g1.this.f39093r.execute(new b());
            }

            void r() {
                c30.p pVarB = this.f39159l.b();
                try {
                    c30.e<ReqT, RespT> eVarL = u.this.l(this.f39160m, this.f39161n.q(io.grpc.c.f38654a, Long.valueOf(g1.this.f39079h0.a() - this.f39162o)));
                    this.f39159l.f(pVarB);
                    Runnable runnableP = p(eVarL);
                    if (runnableP == null) {
                        g1.this.f39093r.execute(new b());
                    } else {
                        g1.this.y0(this.f39161n).execute(new a(runnableP));
                    }
                } catch (Throwable th2) {
                    this.f39159l.f(pVarB);
                    throw th2;
                }
            }
        }

        /* synthetic */ u(g1 g1Var, String str, a aVar) {
            this(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <ReqT, RespT> c30.e<ReqT, RespT> l(c30.h0<ReqT, RespT> h0Var, io.grpc.b bVar) {
            io.grpc.i iVar = this.f39148a.get();
            if (iVar == null) {
                return this.f39150c.h(h0Var, bVar);
            }
            if (!(iVar instanceof j1.c)) {
                return new n(iVar, this.f39150c, g1.this.f39084k, h0Var, bVar);
            }
            j1.b bVarF = ((j1.c) iVar).f39253b.f(h0Var);
            if (bVarF != null) {
                bVar = bVar.q(j1.b.f39246g, bVarF);
            }
            return this.f39150c.h(h0Var, bVar);
        }

        @Override // c30.b
        public String a() {
            return this.f39149b;
        }

        @Override // c30.b
        public <ReqT, RespT> c30.e<ReqT, RespT> h(c30.h0<ReqT, RespT> h0Var, io.grpc.b bVar) {
            if (this.f39148a.get() != g1.f39062s0) {
                return l(h0Var, bVar);
            }
            g1.this.f39093r.execute(new d());
            if (this.f39148a.get() != g1.f39062s0) {
                return l(h0Var, bVar);
            }
            if (g1.this.N.get()) {
                return new e();
            }
            g gVar = new g(c30.p.e(), h0Var, bVar);
            g1.this.f39093r.execute(new f(gVar));
            return gVar;
        }

        void m() {
            if (this.f39148a.get() == g1.f39062s0) {
                p(null);
            }
        }

        void n() {
            g1.this.f39093r.execute(new b());
        }

        void o() {
            g1.this.f39093r.execute(new c());
        }

        void p(io.grpc.i iVar) {
            io.grpc.i iVar2 = this.f39148a.get();
            this.f39148a.set(iVar);
            if (iVar2 != g1.f39062s0 || g1.this.I == null) {
                return;
            }
            Iterator it = g1.this.I.iterator();
            while (it.hasNext()) {
                ((g) it.next()).r();
            }
        }

        private u(String str) {
            this.f39148a = new AtomicReference<>(g1.f39062s0);
            this.f39150c = new a();
            this.f39149b = (String) ct.o.o(str, "authority");
        }

        /* JADX INFO: Add missing generic type declarations: [ReqT, RespT] */
        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        class e<ReqT, RespT> extends c30.e<ReqT, RespT> {
            e() {
            }

            @Override // c30.e
            public void e(e.a<RespT> aVar, io.grpc.r rVar) {
                aVar.a(g1.f39059p0, new io.grpc.r());
            }

            @Override // c30.e
            public void b() {
            }

            @Override // c30.e
            public void c(int i11) {
            }

            @Override // c30.e
            public void d(ReqT reqt) {
            }

            @Override // c30.e
            public void a(String str, Throwable th2) {
            }
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    enum v {
        NO_RESOLUTION,
        SUCCESS,
        ERROR
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private static final class w implements ScheduledExecutorService, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ScheduledExecutorService f39167a;

        /* synthetic */ w(ScheduledExecutorService scheduledExecutorService, a aVar) {
            this(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j11, TimeUnit timeUnit) throws InterruptedException {
            return this.f39167a.awaitTermination(j11, timeUnit);
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            t0.j.a(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f39167a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
            return this.f39167a.invokeAll(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
            return (T) this.f39167a.invokeAny(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return this.f39167a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return this.f39167a.isTerminated();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j11, TimeUnit timeUnit) {
            return this.f39167a.schedule(callable, j11, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
            return this.f39167a.scheduleAtFixedRate(runnable, j11, j12, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
            return this.f39167a.scheduleWithFixedDelay(runnable, j11, j12, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Callable<T> callable) {
            return this.f39167a.submit(callable);
        }

        private w(ScheduledExecutorService scheduledExecutorService) {
            this.f39167a = (ScheduledExecutorService) ct.o.o(scheduledExecutorService, "delegate");
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j11, TimeUnit timeUnit) throws InterruptedException {
            return this.f39167a.invokeAll(collection, j11, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (T) this.f39167a.invokeAny(collection, j11, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> schedule(Runnable runnable, long j11, TimeUnit timeUnit) {
            return this.f39167a.schedule(runnable, j11, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public Future<?> submit(Runnable runnable) {
            return this.f39167a.submit(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Runnable runnable, T t11) {
            return this.f39167a.submit(runnable, t11);
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private final class x extends io.grpc.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n.b f39168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c30.c0 f39169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.grpc.internal.o f39170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.grpc.internal.p f39171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        List<io.grpc.e> f39172e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        y0 f39173f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f39174g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f39175h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        n0.d f39176i;

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class a extends y0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n.k f39178a;

            a(n.k kVar) {
                this.f39178a = kVar;
            }

            @Override // io.grpc.internal.y0.j
            void a(y0 y0Var) {
                g1.this.f39083j0.e(y0Var, true);
            }

            @Override // io.grpc.internal.y0.j
            void b(y0 y0Var) {
                g1.this.f39083j0.e(y0Var, false);
            }

            @Override // io.grpc.internal.y0.j
            void c(y0 y0Var, c30.o oVar) {
                ct.o.u(this.f39178a != null, "listener is null");
                this.f39178a.a(oVar);
            }

            @Override // io.grpc.internal.y0.j
            void d(y0 y0Var) {
                g1.this.H.remove(y0Var);
                g1.this.W.k(y0Var);
                g1.this.C0();
            }
        }

        /* JADX INFO: compiled from: ManagedChannelImpl.java */
        final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                x.this.f39173f.f(g1.f39060q0);
            }
        }

        x(n.b bVar) {
            ct.o.o(bVar, "args");
            this.f39172e = bVar.a();
            if (g1.this.f39068c != null) {
                bVar = bVar.e().e(j(bVar.a())).c();
            }
            this.f39168a = bVar;
            c30.c0 c0VarB = c30.c0.b("Subchannel", g1.this.a());
            this.f39169b = c0VarB;
            io.grpc.internal.p pVar = new io.grpc.internal.p(c0VarB, g1.this.f39092q, g1.this.f39091p.a(), "Subchannel for " + bVar.a());
            this.f39171d = pVar;
            this.f39170c = new io.grpc.internal.o(pVar, g1.this.f39091p);
        }

        private List<io.grpc.e> j(List<io.grpc.e> list) {
            ArrayList arrayList = new ArrayList();
            for (io.grpc.e eVar : list) {
                arrayList.add(new io.grpc.e(eVar.a(), eVar.b().d().c(io.grpc.e.f38661d).a()));
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // io.grpc.n.i
        public List<io.grpc.e> b() {
            g1.this.f39093r.e();
            ct.o.u(this.f39174g, "not started");
            return this.f39172e;
        }

        @Override // io.grpc.n.i
        public io.grpc.a c() {
            return this.f39168a.b();
        }

        @Override // io.grpc.n.i
        public c30.d d() {
            return this.f39170c;
        }

        @Override // io.grpc.n.i
        public Object e() {
            ct.o.u(this.f39174g, "Subchannel is not started");
            return this.f39173f;
        }

        @Override // io.grpc.n.i
        public void f() {
            g1.this.f39093r.e();
            ct.o.u(this.f39174g, "not started");
            this.f39173f.a();
        }

        @Override // io.grpc.n.i
        public void g() {
            n0.d dVar;
            g1.this.f39093r.e();
            if (this.f39173f == null) {
                this.f39175h = true;
                return;
            }
            if (!this.f39175h) {
                this.f39175h = true;
            } else {
                if (!g1.this.P || (dVar = this.f39176i) == null) {
                    return;
                }
                dVar.a();
                this.f39176i = null;
            }
            if (g1.this.P) {
                this.f39173f.f(g1.f39059p0);
            } else {
                this.f39176i = g1.this.f39093r.c(new d1(new b()), 5L, TimeUnit.SECONDS, g1.this.f39078h.G0());
            }
        }

        @Override // io.grpc.n.i
        public void h(n.k kVar) {
            g1.this.f39093r.e();
            ct.o.u(!this.f39174g, "already started");
            ct.o.u(!this.f39175h, "already shutdown");
            ct.o.u(!g1.this.P, "Channel is being terminated");
            this.f39174g = true;
            y0 y0Var = new y0(this.f39168a.a(), g1.this.a(), g1.this.B, g1.this.f39100y, g1.this.f39078h, g1.this.f39078h.G0(), g1.this.f39097v, g1.this.f39093r, new a(kVar), g1.this.W, g1.this.S.a(), this.f39171d, this.f39169b, this.f39170c, g1.this.A);
            g1.this.U.e(new y.a().b("Child Subchannel started").c(y.b.CT_INFO).e(g1.this.f39091p.a()).d(y0Var).a());
            this.f39173f = y0Var;
            g1.this.W.e(y0Var);
            g1.this.H.add(y0Var);
        }

        @Override // io.grpc.n.i
        public void i(List<io.grpc.e> list) {
            g1.this.f39093r.e();
            this.f39172e = list;
            if (g1.this.f39068c != null) {
                list = j(list);
            }
            this.f39173f.V(list);
        }

        public String toString() {
            return this.f39169b.toString();
        }
    }

    static {
        io.grpc.x xVar = io.grpc.x.f39811t;
        f39058o0 = xVar.q("Channel shutdownNow invoked");
        f39059p0 = xVar.q("Channel shutdown invoked");
        f39060q0 = xVar.q("Subchannel shutdown invoked");
        f39061r0 = j1.a();
        f39062s0 = new a();
        f39063t0 = new l();
    }

    g1(h1 h1Var, io.grpc.internal.u uVar, j.a aVar, p1<? extends Executor> p1Var, ct.u<ct.s> uVar2, List<c30.f> list, r2 r2Var) {
        a aVar2;
        c30.n0 n0Var = new c30.n0(new j());
        this.f39093r = n0Var;
        this.f39099x = new io.grpc.internal.x();
        this.H = new HashSet(16, 0.75f);
        this.J = new Object();
        this.K = new HashSet(1, 0.75f);
        a aVar3 = null;
        this.M = new y(this, aVar3);
        this.N = new AtomicBoolean(false);
        this.R = new CountDownLatch(1);
        this.Y = v.NO_RESOLUTION;
        this.Z = f39061r0;
        this.f39067b0 = false;
        this.f39071d0 = new c2.t();
        this.f39079h0 = c30.q.i();
        o oVar = new o(this, aVar3);
        this.f39081i0 = oVar;
        this.f39083j0 = new q(this, aVar3);
        this.f39085k0 = new m(this, aVar3);
        String str = (String) ct.o.o(h1Var.f39194f, "target");
        this.f39066b = str;
        c30.c0 c0VarB = c30.c0.b("Channel", str);
        this.f39064a = c0VarB;
        this.f39091p = (r2) ct.o.o(r2Var, "timeProvider");
        p1<? extends Executor> p1Var2 = (p1) ct.o.o(h1Var.f39189a, "executorPool");
        this.f39086l = p1Var2;
        Executor executor = (Executor) ct.o.o(p1Var2.a(), "executor");
        this.f39084k = executor;
        this.f39076g = uVar;
        p pVar = new p((p1) ct.o.o(h1Var.f39190b, "offloadExecutorPool"));
        this.f39090o = pVar;
        io.grpc.internal.m mVar = new io.grpc.internal.m(uVar, h1Var.f39195g, pVar);
        this.f39078h = mVar;
        this.f39080i = new io.grpc.internal.m(uVar, null, pVar);
        w wVar = new w(mVar.G0(), aVar3);
        this.f39082j = wVar;
        this.f39092q = h1Var.f39210v;
        io.grpc.internal.p pVar2 = new io.grpc.internal.p(c0VarB, h1Var.f39210v, r2Var.a(), "Channel for '" + str + "'");
        this.U = pVar2;
        io.grpc.internal.o oVar2 = new io.grpc.internal.o(pVar2, r2Var);
        this.V = oVar2;
        c30.k0 k0Var = h1Var.f39213y;
        k0Var = k0Var == null ? r0.f39452q : k0Var;
        boolean z11 = h1Var.f39208t;
        this.f39077g0 = z11;
        io.grpc.internal.i iVar = new io.grpc.internal.i(h1Var.f39199k);
        this.f39074f = iVar;
        io.grpc.u uVar3 = h1Var.f39192d;
        this.f39070d = uVar3;
        h2 h2Var = new h2(z11, h1Var.f39204p, h1Var.f39205q, iVar);
        String str2 = h1Var.f39198j;
        this.f39068c = str2;
        s.b bVarA = s.b.g().c(h1Var.e()).f(k0Var).i(n0Var).g(wVar).h(h2Var).b(oVar2).d(pVar).e(str2).a();
        this.f39072e = bVarA;
        this.C = A0(str, str2, uVar3, bVarA, mVar.O1());
        this.f39088m = (p1) ct.o.o(p1Var, "balancerRpcExecutorPool");
        this.f39089n = new p(p1Var);
        b0 b0Var = new b0(executor, n0Var);
        this.L = b0Var;
        b0Var.g(oVar);
        this.f39100y = aVar;
        Map<String, ?> map = h1Var.f39211w;
        if (map != null) {
            s.c cVarA = h2Var.a(map);
            ct.o.w(cVarA.d() == null, "Default config is invalid: %s", cVarA.d());
            j1 j1Var = (j1) cVarA.c();
            this.f39065a0 = j1Var;
            this.Z = j1Var;
            aVar2 = null;
        } else {
            aVar2 = null;
            this.f39065a0 = null;
        }
        boolean z12 = h1Var.f39212x;
        this.f39069c0 = z12;
        u uVar4 = new u(this, this.C.a(), aVar2);
        this.X = uVar4;
        this.f39101z = c30.h.a(uVar4, list);
        this.A = new ArrayList(h1Var.f39193e);
        this.f39097v = (ct.u) ct.o.o(uVar2, "stopwatchSupplier");
        long j11 = h1Var.f39203o;
        if (j11 == -1) {
            this.f39098w = j11;
        } else {
            ct.o.i(j11 >= h1.J, "invalid idleTimeoutMillis %s", j11);
            this.f39098w = h1Var.f39203o;
        }
        this.f39087l0 = new b2(new r(this, null), n0Var, mVar.G0(), uVar2.get());
        this.f39094s = h1Var.f39200l;
        this.f39095t = (c30.s) ct.o.o(h1Var.f39201m, "decompressorRegistry");
        this.f39096u = (c30.m) ct.o.o(h1Var.f39202n, "compressorRegistry");
        this.B = h1Var.f39197i;
        this.f39075f0 = h1Var.f39206r;
        this.f39073e0 = h1Var.f39207s;
        c cVar = new c(r2Var);
        this.S = cVar;
        this.T = cVar.a();
        c30.x xVar = (c30.x) ct.o.n(h1Var.f39209u);
        this.W = xVar;
        xVar.d(this);
        if (z12) {
            return;
        }
        if (this.f39065a0 != null) {
            oVar2.a(d.a.INFO, "Service config look-up disabled, using default service config");
        }
        this.f39067b0 = true;
    }

    static io.grpc.s A0(String str, String str2, io.grpc.u uVar, s.b bVar, Collection<Class<? extends SocketAddress>> collection) {
        f2 f2Var = new f2(z0(str, uVar, bVar, collection), new io.grpc.internal.l(new f0.a(), bVar.d(), bVar.f()), bVar.f());
        return str2 == null ? f2Var : new k(f2Var, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        if (this.O) {
            Iterator<y0> it = this.H.iterator();
            while (it.hasNext()) {
                it.next().b(f39058o0);
            }
            Iterator<q1> it2 = this.K.iterator();
            while (it2.hasNext()) {
                it2.next().m().b(f39058o0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        if (!this.Q && this.N.get() && this.H.isEmpty() && this.K.isEmpty()) {
            this.V.a(d.a.INFO, "Terminated");
            this.W.j(this);
            this.f39086l.b(this.f39084k);
            this.f39089n.b();
            this.f39090o.b();
            this.f39078h.close();
            this.Q = true;
            this.R.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        this.f39093r.e();
        if (this.D) {
            this.C.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        long j11 = this.f39098w;
        if (j11 == -1) {
            return;
        }
        this.f39087l0.k(j11, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(boolean z11) {
        this.f39093r.e();
        if (z11) {
            ct.o.u(this.D, "nameResolver is not started");
            ct.o.u(this.E != null, "lbHelper is null");
        }
        io.grpc.s sVar = this.C;
        if (sVar != null) {
            sVar.c();
            this.D = false;
            if (z11) {
                this.C = A0(this.f39066b, this.f39068c, this.f39070d, this.f39072e, this.f39078h.O1());
            } else {
                this.C = null;
            }
        }
        s sVar2 = this.E;
        if (sVar2 != null) {
            sVar2.f39135a.d();
            this.E = null;
        }
        this.F = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(n.j jVar) {
        this.F = jVar;
        this.L.r(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(boolean z11) {
        this.f39087l0.i(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        H0(true);
        this.L.r(null);
        this.V.a(d.a.INFO, "Entering IDLE state");
        this.f39099x.b(c30.n.IDLE);
        if (this.f39083j0.a(this.J, this.L)) {
            x0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Executor y0(io.grpc.b bVar) {
        Executor executorE = bVar.e();
        return executorE == null ? this.f39084k : executorE;
    }

    private static io.grpc.s z0(String str, io.grpc.u uVar, s.b bVar, Collection<Class<? extends SocketAddress>> collection) {
        URI uri;
        StringBuilder sb2 = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e11) {
            sb2.append(e11.getMessage());
            uri = null;
        }
        io.grpc.t tVarE = uri != null ? uVar.e(uri.getScheme()) : null;
        String str2 = "";
        if (tVarE == null && !f39057n0.matcher(str).matches()) {
            try {
                uri = new URI(uVar.c(), "", "/" + str, null);
                tVarE = uVar.e(uri.getScheme());
            } catch (URISyntaxException e12) {
                throw new IllegalArgumentException(e12);
            }
        }
        if (tVarE == null) {
            if (sb2.length() > 0) {
                str2 = " (" + ((Object) sb2) + ")";
            }
            throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", str, str2));
        }
        if (collection != null && !collection.containsAll(tVarE.c())) {
            throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
        }
        io.grpc.s sVarB = tVarE.b(uri, bVar);
        if (sVarB != null) {
            return sVarB;
        }
        if (sb2.length() > 0) {
            str2 = " (" + ((Object) sb2) + ")";
        }
        throw new IllegalArgumentException(String.format("cannot create a NameResolver for %s%s", str, str2));
    }

    void D0(Throwable th2) {
        if (this.G) {
            return;
        }
        this.G = true;
        v0(true);
        H0(false);
        J0(new e(th2));
        this.X.p(null);
        this.V.a(d.a.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
        this.f39099x.b(c30.n.TRANSIENT_FAILURE);
    }

    public g1 G0() {
        this.V.a(d.a.DEBUG, "shutdown() called");
        if (!this.N.compareAndSet(false, true)) {
            return this;
        }
        this.f39093r.execute(new h());
        this.X.n();
        this.f39093r.execute(new b());
        return this;
    }

    @Override // c30.g0
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public g1 l() {
        this.V.a(d.a.DEBUG, "shutdownNow() called");
        G0();
        this.X.o();
        this.f39093r.execute(new i());
        return this;
    }

    @Override // c30.b
    public String a() {
        return this.f39101z.a();
    }

    @Override // c30.e0
    public c30.c0 d() {
        return this.f39064a;
    }

    @Override // c30.b
    public <ReqT, RespT> c30.e<ReqT, RespT> h(c30.h0<ReqT, RespT> h0Var, io.grpc.b bVar) {
        return this.f39101z.h(h0Var, bVar);
    }

    @Override // c30.g0
    public void i() {
        this.f39093r.execute(new f());
    }

    @Override // c30.g0
    public c30.n j(boolean z11) {
        c30.n nVarA = this.f39099x.a();
        if (z11 && nVarA == c30.n.IDLE) {
            this.f39093r.execute(new g());
        }
        return nVarA;
    }

    @Override // c30.g0
    public void k(c30.n nVar, Runnable runnable) {
        this.f39093r.execute(new d(runnable, nVar));
    }

    public String toString() {
        return ct.i.c(this).c("logId", this.f39064a.d()).d("target", this.f39066b).toString();
    }

    void x0() {
        this.f39093r.e();
        if (this.N.get() || this.G) {
            return;
        }
        if (this.f39083j0.d()) {
            v0(false);
        } else {
            F0();
        }
        if (this.E != null) {
            return;
        }
        this.V.a(d.a.INFO, "Exiting idle mode");
        s sVar = new s(this, null);
        sVar.f39135a = this.f39074f.e(sVar);
        this.E = sVar;
        this.C.d(new t(sVar, this.C));
        this.D = true;
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    private final class y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f39181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection<io.grpc.internal.r> f39182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.grpc.x f39183c;

        private y() {
            this.f39181a = new Object();
            this.f39182b = new HashSet();
        }

        io.grpc.x a(c2<?> c2Var) {
            synchronized (this.f39181a) {
                try {
                    io.grpc.x xVar = this.f39183c;
                    if (xVar != null) {
                        return xVar;
                    }
                    this.f39182b.add(c2Var);
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        void b(io.grpc.x xVar) {
            synchronized (this.f39181a) {
                try {
                    if (this.f39183c != null) {
                        return;
                    }
                    this.f39183c = xVar;
                    boolean zIsEmpty = this.f39182b.isEmpty();
                    if (zIsEmpty) {
                        g1.this.L.f(xVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        void c(io.grpc.x xVar) {
            ArrayList arrayList;
            b(xVar);
            synchronized (this.f39181a) {
                arrayList = new ArrayList(this.f39182b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((io.grpc.internal.r) it.next()).c(xVar);
            }
            g1.this.L.b(xVar);
        }

        void d(c2<?> c2Var) {
            io.grpc.x xVar;
            synchronized (this.f39181a) {
                try {
                    this.f39182b.remove(c2Var);
                    if (this.f39182b.isEmpty()) {
                        xVar = this.f39183c;
                        this.f39182b = new HashSet();
                    } else {
                        xVar = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (xVar != null) {
                g1.this.L.f(xVar);
            }
        }

        /* synthetic */ y(g1 g1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelImpl.java */
    class l extends c30.e<Object, Object> {
        l() {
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
}
