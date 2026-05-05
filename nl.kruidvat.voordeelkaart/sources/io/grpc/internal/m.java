package io.grpc.internal;

import c30.a;
import io.grpc.internal.n1;
import io.grpc.internal.u;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CallCredentialsApplyingTransportFactory.java */
/* JADX INFO: loaded from: classes5.dex */
final class m implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f39308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c30.a f39309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f39310c;

    /* JADX INFO: compiled from: CallCredentialsApplyingTransportFactory.java */
    private class a extends k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f39311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f39312b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile io.grpc.x f39314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private io.grpc.x f39315e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private io.grpc.x f39316f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicInteger f39313c = new AtomicInteger(-2147483647);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final n1.a f39317g = new C0560a();

        /* JADX INFO: renamed from: io.grpc.internal.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CallCredentialsApplyingTransportFactory.java */
        class C0560a implements n1.a {
            C0560a() {
            }

            @Override // io.grpc.internal.n1.a
            public void onComplete() {
                if (a.this.f39313c.decrementAndGet() == 0) {
                    a.this.j();
                }
            }
        }

        /* JADX INFO: compiled from: CallCredentialsApplyingTransportFactory.java */
        class b extends a.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c30.h0 f39320a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ io.grpc.b f39321b;

            b(c30.h0 h0Var, io.grpc.b bVar) {
                this.f39320a = h0Var;
                this.f39321b = bVar;
            }
        }

        a(w wVar, String str) {
            this.f39311a = (w) ct.o.o(wVar, "delegate");
            this.f39312b = (String) ct.o.o(str, "authority");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j() {
            synchronized (this) {
                try {
                    if (this.f39313c.get() != 0) {
                        return;
                    }
                    io.grpc.x xVar = this.f39315e;
                    io.grpc.x xVar2 = this.f39316f;
                    this.f39315e = null;
                    this.f39316f = null;
                    if (xVar != null) {
                        super.f(xVar);
                    }
                    if (xVar2 != null) {
                        super.b(xVar2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.grpc.internal.k0
        protected w a() {
            return this.f39311a;
        }

        @Override // io.grpc.internal.k0, io.grpc.internal.k1
        public void b(io.grpc.x xVar) {
            ct.o.o(xVar, "status");
            synchronized (this) {
                try {
                    if (this.f39313c.get() < 0) {
                        this.f39314d = xVar;
                        this.f39313c.addAndGet(Integer.MAX_VALUE);
                    } else if (this.f39316f != null) {
                        return;
                    }
                    if (this.f39313c.get() != 0) {
                        this.f39316f = xVar;
                    } else {
                        super.b(xVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.grpc.internal.k0, io.grpc.internal.t
        public r c(c30.h0<?, ?> h0Var, io.grpc.r rVar, io.grpc.b bVar, io.grpc.c[] cVarArr) {
            c30.a aVarC = bVar.c();
            if (aVarC == null) {
                aVarC = m.this.f39309b;
            } else if (m.this.f39309b != null) {
                aVarC = new c30.k(m.this.f39309b, aVarC);
            }
            if (aVarC == null) {
                return this.f39313c.get() >= 0 ? new g0(this.f39314d, cVarArr) : this.f39311a.c(h0Var, rVar, bVar, cVarArr);
            }
            n1 n1Var = new n1(this.f39311a, h0Var, rVar, bVar, this.f39317g, cVarArr);
            if (this.f39313c.incrementAndGet() > 0) {
                this.f39317g.onComplete();
                return new g0(this.f39314d, cVarArr);
            }
            try {
                aVarC.a(new b(h0Var, bVar), ((aVarC instanceof c30.d0) && ((c30.d0) aVarC).a() && bVar.e() != null) ? bVar.e() : m.this.f39310c, n1Var);
            } catch (Throwable th2) {
                n1Var.b(io.grpc.x.f39804m.q("Credentials should use fail() instead of throwing exceptions").p(th2));
            }
            return n1Var.d();
        }

        @Override // io.grpc.internal.k0, io.grpc.internal.k1
        public void f(io.grpc.x xVar) {
            ct.o.o(xVar, "status");
            synchronized (this) {
                try {
                    if (this.f39313c.get() < 0) {
                        this.f39314d = xVar;
                        this.f39313c.addAndGet(Integer.MAX_VALUE);
                        if (this.f39313c.get() != 0) {
                            this.f39315e = xVar;
                        } else {
                            super.f(xVar);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    m(u uVar, c30.a aVar, Executor executor) {
        this.f39308a = (u) ct.o.o(uVar, "delegate");
        this.f39309b = aVar;
        this.f39310c = (Executor) ct.o.o(executor, "appExecutor");
    }

    @Override // io.grpc.internal.u
    public ScheduledExecutorService G0() {
        return this.f39308a.G0();
    }

    @Override // io.grpc.internal.u
    public Collection<Class<? extends SocketAddress>> O1() {
        return this.f39308a.O1();
    }

    @Override // io.grpc.internal.u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f39308a.close();
    }

    @Override // io.grpc.internal.u
    public w n1(SocketAddress socketAddress, u.a aVar, c30.d dVar) {
        return new a(this.f39308a.n1(socketAddress, aVar, dVar), aVar.a());
    }
}
