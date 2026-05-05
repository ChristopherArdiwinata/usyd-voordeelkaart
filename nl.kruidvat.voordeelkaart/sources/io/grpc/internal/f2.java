package io.grpc.internal;

import io.grpc.a;
import io.grpc.internal.f2;
import io.grpc.internal.f2.a;
import io.grpc.s;

/* JADX INFO: compiled from: RetryingNameResolver.java */
/* JADX INFO: loaded from: classes5.dex */
final class f2 extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final a.c<b> f39039e = a.c.a("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.grpc.s f39040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e2 f39041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c30.n0 f39042d;

    /* JADX INFO: compiled from: RetryingNameResolver.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f2.this.b();
        }
    }

    /* JADX INFO: compiled from: RetryingNameResolver.java */
    class b {
        b() {
        }

        public void a(io.grpc.x xVar) {
            if (xVar.o()) {
                f2.this.f39041c.reset();
            } else {
                f2.this.f39041c.a(f2.this.new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RetryingNameResolver.java */
    class c extends s.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s.e f39045a;

        c(s.e eVar) {
            this.f39045a = eVar;
        }

        @Override // io.grpc.s.e, io.grpc.s.f
        public void a(io.grpc.x xVar) {
            this.f39045a.a(xVar);
            f2.this.f39042d.execute(new Runnable() { // from class: io.grpc.internal.g2
                @Override // java.lang.Runnable
                public final void run() {
                    f2.c cVar = this.f39185a;
                    f2.this.f39041c.a(f2.this.new a());
                }
            });
        }

        @Override // io.grpc.s.e
        public void c(s.g gVar) {
            io.grpc.a aVarB = gVar.b();
            a.c<b> cVar = f2.f39039e;
            if (aVarB.b(cVar) != null) {
                throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
            }
            this.f39045a.c(gVar.e().c(gVar.b().d().d(cVar, f2.this.new b()).a()).a());
        }
    }

    f2(io.grpc.s sVar, e2 e2Var, c30.n0 n0Var) {
        super(sVar);
        this.f39040b = sVar;
        this.f39041c = e2Var;
        this.f39042d = n0Var;
    }

    @Override // io.grpc.internal.n0, io.grpc.s
    public void c() {
        super.c();
        this.f39041c.reset();
    }

    @Override // io.grpc.internal.n0, io.grpc.s
    public void d(s.e eVar) {
        super.d(new c(eVar));
    }
}
