package io.grpc.internal;

import io.grpc.internal.f;
import io.grpc.internal.l1;
import io.grpc.internal.q2;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ApplicationThreadDeframer.java */
/* JADX INFO: loaded from: classes5.dex */
public class e implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1.b f39006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.grpc.internal.f f39007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l1 f39008c;

    /* JADX INFO: compiled from: ApplicationThreadDeframer.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f39009a;

        a(int i11) {
            this.f39009a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f39008c.isClosed()) {
                return;
            }
            try {
                e.this.f39008c.e(this.f39009a);
            } catch (Throwable th2) {
                e.this.f39007b.d(th2);
                e.this.f39008c.close();
            }
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframer.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y1 f39011a;

        b(y1 y1Var) {
            this.f39011a = y1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e.this.f39008c.g(this.f39011a);
            } catch (Throwable th2) {
                e.this.f39007b.d(th2);
                e.this.f39008c.close();
            }
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframer.java */
    class c implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y1 f39013a;

        c(y1 y1Var) {
            this.f39013a = y1Var;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f39013a.close();
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframer.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f39008c.k();
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApplicationThreadDeframer.java */
    class RunnableC0559e implements Runnable {
        RunnableC0559e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f39008c.close();
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframer.java */
    private class f extends g implements Closeable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Closeable f39017d;

        public f(Runnable runnable, Closeable closeable) {
            super(e.this, runnable, null);
            this.f39017d = closeable;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f39017d.close();
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframer.java */
    private class g implements q2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f39019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f39020b;

        /* synthetic */ g(e eVar, Runnable runnable, a aVar) {
            this(runnable);
        }

        private void e() {
            if (this.f39020b) {
                return;
            }
            this.f39019a.run();
            this.f39020b = true;
        }

        @Override // io.grpc.internal.q2.a
        public InputStream next() {
            e();
            return e.this.f39007b.f();
        }

        private g(Runnable runnable) {
            this.f39020b = false;
            this.f39019a = runnable;
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframer.java */
    interface h extends f.d {
    }

    e(l1.b bVar, h hVar, l1 l1Var) {
        n2 n2Var = new n2((l1.b) ct.o.o(bVar, "listener"));
        this.f39006a = n2Var;
        io.grpc.internal.f fVar = new io.grpc.internal.f(n2Var, hVar);
        this.f39007b = fVar;
        l1Var.h0(fVar);
        this.f39008c = l1Var;
    }

    @Override // io.grpc.internal.z
    public void close() {
        this.f39008c.i0();
        this.f39006a.a(new g(this, new RunnableC0559e(), null));
    }

    @Override // io.grpc.internal.z
    public void e(int i11) {
        this.f39006a.a(new g(this, new a(i11), null));
    }

    @Override // io.grpc.internal.z
    public void f(int i11) {
        this.f39008c.f(i11);
    }

    @Override // io.grpc.internal.z
    public void g(y1 y1Var) {
        this.f39006a.a(new f(new b(y1Var), new c(y1Var)));
    }

    @Override // io.grpc.internal.z
    public void k() {
        this.f39006a.a(new g(this, new d(), null));
    }

    @Override // io.grpc.internal.z
    public void s(c30.r rVar) {
        this.f39008c.s(rVar);
    }
}
