package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class z implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f69372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f69373b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f69374c;

    public z(@NonNull Executor executor, @NonNull e eVar) {
        this.f69372a = executor;
        this.f69374c = eVar;
    }

    final /* synthetic */ Object a() {
        return this.f69373b;
    }

    final /* synthetic */ e b() {
        return this.f69374c;
    }

    @Override // sr.g0
    public final void c(@NonNull j jVar) {
        synchronized (this.f69373b) {
            try {
                if (this.f69374c == null) {
                    return;
                }
                this.f69372a.execute(new y(this, jVar));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
