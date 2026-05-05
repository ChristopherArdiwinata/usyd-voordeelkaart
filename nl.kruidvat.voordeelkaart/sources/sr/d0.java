package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class d0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f69320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f69321b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f69322c;

    public d0(@NonNull Executor executor, @NonNull g gVar) {
        this.f69320a = executor;
        this.f69322c = gVar;
    }

    final /* synthetic */ Object a() {
        return this.f69321b;
    }

    final /* synthetic */ g b() {
        return this.f69322c;
    }

    @Override // sr.g0
    public final void c(@NonNull j jVar) {
        if (jVar.p()) {
            synchronized (this.f69321b) {
                try {
                    if (this.f69322c == null) {
                        return;
                    }
                    this.f69320a.execute(new c0(this, jVar));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
