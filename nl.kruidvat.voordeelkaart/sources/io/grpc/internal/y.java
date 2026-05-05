package io.grpc.internal;

/* JADX INFO: compiled from: ContextRunnable.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.p f39589a;

    protected y(c30.p pVar) {
        this.f39589a = pVar;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        c30.p pVarB = this.f39589a.b();
        try {
            a();
        } finally {
            this.f39589a.f(pVarB);
        }
    }
}
