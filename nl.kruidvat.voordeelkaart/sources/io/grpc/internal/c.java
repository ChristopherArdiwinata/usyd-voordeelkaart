package io.grpc.internal;

import c30.j;
import io.grpc.internal.e;
import io.grpc.internal.l1;
import io.grpc.internal.q2;
import java.io.InputStream;

/* JADX INFO: compiled from: AbstractStream.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements p2 {

    /* JADX INFO: compiled from: AbstractStream.java */
    public static abstract class a implements e.h, l1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private z f38783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f38784b = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o2 f38785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final u2 f38786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final l1 f38787e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f38788f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f38789g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f38790h;

        /* JADX INFO: renamed from: io.grpc.internal.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractStream.java */
        class RunnableC0558a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k30.b f38791a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f38792b;

            RunnableC0558a(k30.b bVar, int i11) {
                this.f38791a = bVar;
                this.f38792b = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    k30.e eVarH = k30.c.h("AbstractStream.request");
                    try {
                        k30.c.e(this.f38791a);
                        a.this.f38783a.e(this.f38792b);
                        if (eVarH != null) {
                            eVarH.close();
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    a.this.d(th2);
                }
            }
        }

        protected a(int i11, o2 o2Var, u2 u2Var) {
            this.f38785c = (o2) ct.o.o(o2Var, "statsTraceCtx");
            this.f38786d = (u2) ct.o.o(u2Var, "transportTracer");
            l1 l1Var = new l1(this, j.b.f12189a, i11, o2Var, u2Var);
            this.f38787e = l1Var;
            this.f38783a = l1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean n() {
            boolean z11;
            synchronized (this.f38784b) {
                try {
                    z11 = this.f38789g && this.f38788f < 32768 && !this.f38790h;
                } finally {
                }
            }
            return z11;
        }

        private void p() {
            boolean zN;
            synchronized (this.f38784b) {
                zN = n();
            }
            if (zN) {
                o().c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(int i11) {
            synchronized (this.f38784b) {
                this.f38788f += i11;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(int i11) {
            f(new RunnableC0558a(k30.c.f(), i11));
        }

        @Override // io.grpc.internal.l1.b
        public void a(q2.a aVar) {
            o().a(aVar);
        }

        public final void b(int i11) {
            boolean z11;
            synchronized (this.f38784b) {
                ct.o.u(this.f38789g, "onStreamAllocated was not called, but it seems the stream is active");
                int i12 = this.f38788f;
                z11 = false;
                boolean z12 = i12 < 32768;
                int i13 = i12 - i11;
                this.f38788f = i13;
                boolean z13 = i13 < 32768;
                if (!z12 && z13) {
                    z11 = true;
                }
            }
            if (z11) {
                p();
            }
        }

        protected final void k(boolean z11) {
            if (z11) {
                this.f38783a.close();
            } else {
                this.f38783a.k();
            }
        }

        protected final void l(y1 y1Var) {
            try {
                this.f38783a.g(y1Var);
            } catch (Throwable th2) {
                d(th2);
            }
        }

        protected u2 m() {
            return this.f38786d;
        }

        protected abstract q2 o();

        protected void r() {
            ct.o.t(o() != null);
            synchronized (this.f38784b) {
                ct.o.u(!this.f38789g, "Already allocated");
                this.f38789g = true;
            }
            p();
        }

        protected final void s() {
            synchronized (this.f38784b) {
                this.f38790h = true;
            }
        }

        final void t() {
            this.f38787e.h0(this);
            this.f38783a = this.f38787e;
        }

        protected final void v(c30.r rVar) {
            this.f38783a.s(rVar);
        }

        protected void w(s0 s0Var) {
            this.f38787e.d0(s0Var);
            this.f38783a = new e(this, this, this.f38787e);
        }

        final void x(int i11) {
            this.f38783a.f(i11);
        }
    }

    @Override // io.grpc.internal.p2
    public boolean a() {
        return t().n();
    }

    @Override // io.grpc.internal.p2
    public final void b(c30.l lVar) {
        r().b((c30.l) ct.o.o(lVar, "compressor"));
    }

    @Override // io.grpc.internal.p2
    public final void d(InputStream inputStream) {
        ct.o.o(inputStream, "message");
        try {
            if (!r().isClosed()) {
                r().c(inputStream);
            }
        } finally {
            r0.e(inputStream);
        }
    }

    @Override // io.grpc.internal.p2
    public final void e(int i11) {
        t().u(i11);
    }

    @Override // io.grpc.internal.p2
    public final void flush() {
        if (r().isClosed()) {
            return;
        }
        r().flush();
    }

    @Override // io.grpc.internal.p2
    public void i() {
        t().t();
    }

    protected final void q() {
        r().close();
    }

    protected abstract p0 r();

    protected final void s(int i11) {
        t().q(i11);
    }

    protected abstract a t();
}
