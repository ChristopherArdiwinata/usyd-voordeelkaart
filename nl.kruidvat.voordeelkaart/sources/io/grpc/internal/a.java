package io.grpc.internal;

import c30.j;
import io.grpc.internal.c;
import io.grpc.internal.m1;
import io.grpc.internal.s;
import io.grpc.r;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AbstractClientStream.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends io.grpc.internal.c implements r, m1.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f38674g = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u2 f38675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0 f38676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f38678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.grpc.r f38679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f38680f;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: AbstractClientStream.java */
    public interface b {
        void c(io.grpc.x xVar);

        void d(v2 v2Var, boolean z11, boolean z12, int i11);

        void e(io.grpc.r rVar, byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: AbstractClientStream.java */
    public static abstract class c extends c.a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final o2 f38686i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f38687j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private s f38688k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f38689l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private c30.s f38690m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f38691n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Runnable f38692o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private volatile boolean f38693p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f38694q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f38695r;

        /* JADX INFO: renamed from: io.grpc.internal.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractClientStream.java */
        class RunnableC0557a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ io.grpc.x f38696a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s.a f38697b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ io.grpc.r f38698c;

            RunnableC0557a(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
                this.f38696a = xVar;
                this.f38697b = aVar;
                this.f38698c = rVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.C(this.f38696a, this.f38697b, this.f38698c);
            }
        }

        protected c(int i11, o2 o2Var, u2 u2Var) {
            super(i11, o2Var, u2Var);
            this.f38690m = c30.s.c();
            this.f38691n = false;
            this.f38686i = (o2) ct.o.o(o2Var, "statsTraceCtx");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C(io.grpc.x xVar, s.a aVar, io.grpc.r rVar) {
            if (this.f38687j) {
                return;
            }
            this.f38687j = true;
            this.f38686i.m(xVar);
            if (m() != null) {
                m().f(xVar.o());
            }
            o().d(xVar, aVar, rVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I(c30.s sVar) {
            ct.o.u(this.f38688k == null, "Already called start");
            this.f38690m = (c30.s) ct.o.o(sVar, "decompressorRegistry");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void J(boolean z11) {
            this.f38689l = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void L() {
            this.f38693p = true;
        }

        protected void D(y1 y1Var) throws Throwable {
            ct.o.o(y1Var, "frame");
            boolean z11 = true;
            try {
                if (this.f38694q) {
                    a.f38674g.log(Level.INFO, "Received data on closed stream");
                    y1Var.close();
                    return;
                } else {
                    try {
                        l(y1Var);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = false;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (z11) {
                y1Var.close();
            }
            throw th;
        }

        protected void E(io.grpc.r rVar) {
            boolean z11 = true;
            ct.o.u(!this.f38694q, "Received headers on closed stream");
            this.f38686i.a();
            String str = (String) rVar.g(r0.f39442g);
            if (!this.f38689l || str == null) {
                z11 = false;
            } else if (str.equalsIgnoreCase("gzip")) {
                w(new s0());
            } else {
                if (!str.equalsIgnoreCase("identity")) {
                    d(io.grpc.x.f39810s.q(String.format("Can't find full stream decompressor for %s", str)).d());
                    return;
                }
                z11 = false;
            }
            String str2 = (String) rVar.g(r0.f39440e);
            if (str2 != null) {
                c30.r rVarE = this.f38690m.e(str2);
                if (rVarE == null) {
                    d(io.grpc.x.f39810s.q(String.format("Can't find decompressor for %s", str2)).d());
                    return;
                } else if (rVarE != j.b.f12189a) {
                    if (z11) {
                        d(io.grpc.x.f39810s.q("Full stream and gRPC message encoding cannot both be set").d());
                        return;
                    }
                    v(rVarE);
                }
            }
            o().b(rVar);
        }

        protected void F(io.grpc.r rVar, io.grpc.x xVar) {
            ct.o.o(xVar, "status");
            ct.o.o(rVar, "trailers");
            if (this.f38694q) {
                a.f38674g.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{xVar, rVar});
            } else {
                this.f38686i.b(rVar);
                N(xVar, false, rVar);
            }
        }

        protected final boolean G() {
            return this.f38693p;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.internal.c.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public final s o() {
            return this.f38688k;
        }

        public final void K(s sVar) {
            ct.o.u(this.f38688k == null, "Already called setListener");
            this.f38688k = (s) ct.o.o(sVar, "listener");
        }

        public final void M(io.grpc.x xVar, s.a aVar, boolean z11, io.grpc.r rVar) {
            ct.o.o(xVar, "status");
            ct.o.o(rVar, "trailers");
            if (!this.f38694q || z11) {
                this.f38694q = true;
                this.f38695r = xVar.o();
                s();
                if (this.f38691n) {
                    this.f38692o = null;
                    C(xVar, aVar, rVar);
                } else {
                    this.f38692o = new RunnableC0557a(xVar, aVar, rVar);
                    k(z11);
                }
            }
        }

        public final void N(io.grpc.x xVar, boolean z11, io.grpc.r rVar) {
            M(xVar, s.a.PROCESSED, z11, rVar);
        }

        public void e(boolean z11) {
            ct.o.u(this.f38694q, "status should have been reported on deframer closed");
            this.f38691n = true;
            if (this.f38695r && z11) {
                N(io.grpc.x.f39810s.q("Encountered end-of-stream mid-frame"), true, new io.grpc.r());
            }
            Runnable runnable = this.f38692o;
            if (runnable != null) {
                runnable.run();
                this.f38692o = null;
            }
        }
    }

    protected a(w2 w2Var, o2 o2Var, u2 u2Var, io.grpc.r rVar, io.grpc.b bVar, boolean z11) {
        ct.o.o(rVar, "headers");
        this.f38675a = (u2) ct.o.o(u2Var, "transportTracer");
        this.f38677c = r0.p(bVar);
        this.f38678d = z11;
        if (z11) {
            this.f38676b = new C0556a(rVar, o2Var);
        } else {
            this.f38676b = new m1(this, w2Var, o2Var);
            this.f38679e = rVar;
        }
    }

    @Override // io.grpc.internal.c, io.grpc.internal.p2
    public final boolean a() {
        return super.a() && !this.f38680f;
    }

    @Override // io.grpc.internal.r
    public final void c(io.grpc.x xVar) {
        ct.o.e(!xVar.o(), "Should not cancel with OK status");
        this.f38680f = true;
        u().c(xVar);
    }

    @Override // io.grpc.internal.r
    public void f(int i11) {
        t().x(i11);
    }

    @Override // io.grpc.internal.r
    public void g(int i11) {
        this.f38676b.g(i11);
    }

    @Override // io.grpc.internal.r
    public void h(c30.q qVar) {
        io.grpc.r rVar = this.f38679e;
        r.g<Long> gVar = r0.f39439d;
        rVar.e(gVar);
        this.f38679e.p(gVar, Long.valueOf(Math.max(0L, qVar.m(TimeUnit.NANOSECONDS))));
    }

    @Override // io.grpc.internal.r
    public final void j(boolean z11) {
        t().J(z11);
    }

    @Override // io.grpc.internal.r
    public final void k(c30.s sVar) {
        t().I(sVar);
    }

    @Override // io.grpc.internal.r
    public final void m(x0 x0Var) {
        x0Var.b("remote_addr", getAttributes().b(io.grpc.h.f38665a));
    }

    @Override // io.grpc.internal.r
    public final void n() {
        if (t().G()) {
            return;
        }
        t().L();
        q();
    }

    @Override // io.grpc.internal.r
    public final void o(s sVar) {
        t().K(sVar);
        if (this.f38678d) {
            return;
        }
        u().e(this.f38679e, null);
        this.f38679e = null;
    }

    @Override // io.grpc.internal.m1.d
    public final void p(v2 v2Var, boolean z11, boolean z12, int i11) {
        ct.o.e(v2Var != null || z11, "null frame before EOS");
        u().d(v2Var, z11, z12, i11);
    }

    @Override // io.grpc.internal.c
    protected final p0 r() {
        return this.f38676b;
    }

    protected abstract b u();

    protected u2 w() {
        return this.f38675a;
    }

    public final boolean x() {
        return this.f38677c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.internal.c
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public abstract c t();

    /* JADX INFO: renamed from: io.grpc.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractClientStream.java */
    private class C0556a implements p0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private io.grpc.r f38681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f38682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o2 f38683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f38684d;

        public C0556a(io.grpc.r rVar, o2 o2Var) {
            this.f38681a = (io.grpc.r) ct.o.o(rVar, "headers");
            this.f38683c = (o2) ct.o.o(o2Var, "statsTraceCtx");
        }

        @Override // io.grpc.internal.p0
        public void c(InputStream inputStream) {
            ct.o.u(this.f38684d == null, "writePayload should not be called multiple times");
            try {
                this.f38684d = et.a.d(inputStream);
                this.f38683c.i(0);
                o2 o2Var = this.f38683c;
                byte[] bArr = this.f38684d;
                o2Var.j(0, bArr.length, bArr.length);
                this.f38683c.k(this.f38684d.length);
                this.f38683c.l(this.f38684d.length);
            } catch (IOException e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // io.grpc.internal.p0
        public void close() {
            this.f38682b = true;
            ct.o.u(this.f38684d != null, "Lack of request message. GET request is only supported for unary requests");
            a.this.u().e(this.f38681a, this.f38684d);
            this.f38684d = null;
            this.f38681a = null;
        }

        @Override // io.grpc.internal.p0
        public boolean isClosed() {
            return this.f38682b;
        }

        @Override // io.grpc.internal.p0
        public void flush() {
        }

        @Override // io.grpc.internal.p0
        public p0 b(c30.l lVar) {
            return this;
        }

        @Override // io.grpc.internal.p0
        public void g(int i11) {
        }
    }
}
