package sr;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f69318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d0 f69319b;

    c0(d0 d0Var, j jVar) {
        this.f69318a = jVar;
        Objects.requireNonNull(d0Var);
        this.f69319b = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = this.f69319b;
        synchronized (d0Var.a()) {
            try {
                if (d0Var.b() != null) {
                    d0Var.b().a(this.f69318a.l());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
