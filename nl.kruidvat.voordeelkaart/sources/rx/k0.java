package rx;

import java.io.Closeable;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f66382a;

    /* synthetic */ k0(o oVar, j0 j0Var) {
        this.f66382a = oVar;
        kq.q.p(((Thread) oVar.f66414d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f66382a.f66414d.set(null);
        this.f66382a.d();
    }
}
