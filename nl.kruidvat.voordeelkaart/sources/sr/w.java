package sr;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x f69366a;

    w(x xVar) {
        Objects.requireNonNull(xVar);
        this.f69366a = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.f69366a;
        synchronized (xVar.a()) {
            try {
                if (xVar.b() != null) {
                    xVar.b().b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
