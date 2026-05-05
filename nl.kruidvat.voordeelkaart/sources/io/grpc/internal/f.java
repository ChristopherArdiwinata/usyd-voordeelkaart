package io.grpc.internal;

import io.grpc.internal.l1;
import io.grpc.internal.q2;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: ApplicationThreadDeframerListener.java */
/* JADX INFO: loaded from: classes5.dex */
final class f implements l1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f39024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l1.b f39025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<InputStream> f39026c = new ArrayDeque();

    /* JADX INFO: compiled from: ApplicationThreadDeframerListener.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f39027a;

        a(int i11) {
            this.f39027a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f39025b.c(this.f39027a);
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframerListener.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f39029a;

        b(boolean z11) {
            this.f39029a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f39025b.e(this.f39029a);
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframerListener.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f39031a;

        c(Throwable th2) {
            this.f39031a = th2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f39025b.d(this.f39031a);
        }
    }

    /* JADX INFO: compiled from: ApplicationThreadDeframerListener.java */
    public interface d {
        void f(Runnable runnable);
    }

    public f(l1.b bVar, d dVar) {
        this.f39025b = (l1.b) ct.o.o(bVar, "listener");
        this.f39024a = (d) ct.o.o(dVar, "transportExecutor");
    }

    @Override // io.grpc.internal.l1.b
    public void a(q2.a aVar) {
        while (true) {
            InputStream next = aVar.next();
            if (next == null) {
                return;
            } else {
                this.f39026c.add(next);
            }
        }
    }

    @Override // io.grpc.internal.l1.b
    public void c(int i11) {
        this.f39024a.f(new a(i11));
    }

    @Override // io.grpc.internal.l1.b
    public void d(Throwable th2) {
        this.f39024a.f(new c(th2));
    }

    @Override // io.grpc.internal.l1.b
    public void e(boolean z11) {
        this.f39024a.f(new b(z11));
    }

    public InputStream f() {
        return this.f39026c.poll();
    }
}
