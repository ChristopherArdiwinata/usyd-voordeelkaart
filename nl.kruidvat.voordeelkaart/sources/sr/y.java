package sr;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f69370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z f69371b;

    y(z zVar, j jVar) {
        this.f69370a = jVar;
        Objects.requireNonNull(zVar);
        this.f69371b = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f69371b;
        synchronized (zVar.a()) {
            try {
                if (zVar.b() != null) {
                    zVar.b().a(this.f69370a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
