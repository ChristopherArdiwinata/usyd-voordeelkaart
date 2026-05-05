package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f69315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f69316b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f69317c;

    public b0(@NonNull Executor executor, @NonNull f fVar) {
        this.f69315a = executor;
        this.f69317c = fVar;
    }

    final /* synthetic */ Object a() {
        return this.f69316b;
    }

    final /* synthetic */ f b() {
        return this.f69317c;
    }

    @Override // sr.g0
    public final void c(@NonNull j jVar) {
        if (jVar.p() || jVar.n()) {
            return;
        }
        synchronized (this.f69316b) {
            try {
                if (this.f69317c == null) {
                    return;
                }
                this.f69315a.execute(new a0(this, jVar));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
