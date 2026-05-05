package sr;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f69312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b0 f69313b;

    a0(b0 b0Var, j jVar) {
        this.f69312a = jVar;
        Objects.requireNonNull(b0Var);
        this.f69313b = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f69313b;
        synchronized (b0Var.a()) {
            try {
                if (b0Var.b() != null) {
                    b0Var.b().d((Exception) kq.q.l(this.f69312a.k()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
