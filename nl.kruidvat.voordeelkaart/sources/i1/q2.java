package i1;

import b1.i1;

/* JADX INFO: compiled from: TimeoutRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public final class q2 implements b1.i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b1.i1 f35970e;

    public q2(long j11, b1.i1 i1Var) {
        n7.g.b(j11 >= 0, "Timeout must be non-negative.");
        this.f35969d = j11;
        this.f35970e = i1Var;
    }

    @Override // b1.i1
    public i1.c a(i1.b bVar) {
        i1.c cVarA = this.f35970e.a(bVar);
        return (b() <= 0 || bVar.c() < b() - cVarA.b()) ? cVarA : i1.c.f9444d;
    }

    @Override // b1.i1
    public long b() {
        return this.f35969d;
    }
}
