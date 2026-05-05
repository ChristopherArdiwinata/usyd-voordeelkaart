package io.grpc.internal;

/* JADX INFO: compiled from: CallTracer.java */
/* JADX INFO: loaded from: classes5.dex */
final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f39342f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r2 f39343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f39344b = f1.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e1 f39345c = f1.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e1 f39346d = f1.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile long f39347e;

    /* JADX INFO: compiled from: CallTracer.java */
    class a implements b {
        a() {
        }

        @Override // io.grpc.internal.n.b
        public n a() {
            return new n(r2.f39463a);
        }
    }

    /* JADX INFO: compiled from: CallTracer.java */
    public interface b {
        n a();
    }

    n(r2 r2Var) {
        this.f39343a = r2Var;
    }

    public void a(boolean z11) {
        if (z11) {
            this.f39345c.add(1L);
        } else {
            this.f39346d.add(1L);
        }
    }

    public void b() {
        this.f39344b.add(1L);
        this.f39347e = this.f39343a.a();
    }
}
