package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class x implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f69367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f69368b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f69369c;

    public x(@NonNull Executor executor, @NonNull d dVar) {
        this.f69367a = executor;
        this.f69369c = dVar;
    }

    final /* synthetic */ Object a() {
        return this.f69368b;
    }

    final /* synthetic */ d b() {
        return this.f69369c;
    }

    @Override // sr.g0
    public final void c(@NonNull j jVar) {
        if (jVar.n()) {
            synchronized (this.f69368b) {
                try {
                    if (this.f69369c == null) {
                        return;
                    }
                    this.f69367a.execute(new w(this));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
