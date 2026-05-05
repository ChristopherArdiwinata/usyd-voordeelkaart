package sr;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f69361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ v f69362b;

    u(v vVar, j jVar) {
        this.f69361a = jVar;
        Objects.requireNonNull(vVar);
        this.f69362b = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            j jVar = (j) this.f69362b.e().a(this.f69361a);
            if (jVar == null) {
                this.f69362b.d(new NullPointerException("Continuation returned null"));
                return;
            }
            v vVar = this.f69362b;
            Executor executor = l.f69335b;
            jVar.g(executor, vVar);
            jVar.e(executor, vVar);
            jVar.a(executor, vVar);
        } catch (RuntimeExecutionException e11) {
            if (!(e11.getCause() instanceof Exception)) {
                this.f69362b.f().u(e11);
                return;
            }
            v vVar2 = this.f69362b;
            vVar2.f().u((Exception) e11.getCause());
        } catch (Exception e12) {
            this.f69362b.f().u(e12);
        }
    }
}
