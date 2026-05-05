package io.grpc.internal;

/* JADX INFO: compiled from: TransportTracer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f39538l = new b(r2.f39463a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r2 f39539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f39540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f39541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f39542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f39543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f39544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f39545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f39546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f39547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final e1 f39548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile long f39549k;

    /* JADX INFO: compiled from: TransportTracer.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r2 f39550a;

        public b(r2 r2Var) {
            this.f39550a = r2Var;
        }

        public u2 a() {
            return new u2(this.f39550a);
        }
    }

    /* JADX INFO: compiled from: TransportTracer.java */
    public interface c {
    }

    public static b a() {
        return f39538l;
    }

    public void b() {
        this.f39544f++;
    }

    public void c() {
        this.f39540b++;
        this.f39541c = this.f39539a.a();
    }

    public void d() {
        this.f39548j.add(1L);
        this.f39549k = this.f39539a.a();
    }

    public void e(int i11) {
        if (i11 == 0) {
            return;
        }
        this.f39546h += (long) i11;
        this.f39547i = this.f39539a.a();
    }

    public void f(boolean z11) {
        if (z11) {
            this.f39542d++;
        } else {
            this.f39543e++;
        }
    }

    public void g(c cVar) {
        this.f39545g = (c) ct.o.n(cVar);
    }

    public u2() {
        this.f39548j = f1.a();
        this.f39539a = r2.f39463a;
    }

    private u2(r2 r2Var) {
        this.f39548j = f1.a();
        this.f39539a = r2Var;
    }
}
