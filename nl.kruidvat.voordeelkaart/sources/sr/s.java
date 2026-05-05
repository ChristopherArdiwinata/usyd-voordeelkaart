package sr;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f69356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f69357b;

    s(t tVar, j jVar) {
        this.f69356a = jVar;
        Objects.requireNonNull(tVar);
        this.f69357b = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f69356a;
        if (jVar.n()) {
            this.f69357b.b().w();
            return;
        }
        try {
            this.f69357b.b().s(this.f69357b.a().a(jVar));
        } catch (RuntimeExecutionException e11) {
            if (!(e11.getCause() instanceof Exception)) {
                this.f69357b.b().u(e11);
                return;
            }
            t tVar = this.f69357b;
            tVar.b().u((Exception) e11.getCause());
        } catch (Exception e12) {
            this.f69357b.b().u(e12);
        }
    }
}
