package sr;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f69323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f0 f69324b;

    e0(f0 f0Var, j jVar) {
        this.f69323a = jVar;
        Objects.requireNonNull(f0Var);
        this.f69324b = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            j jVarA = this.f69324b.e().a(this.f69323a.l());
            if (jVarA == null) {
                this.f69324b.d(new NullPointerException("Continuation returned null"));
                return;
            }
            f0 f0Var = this.f69324b;
            Executor executor = l.f69335b;
            jVarA.g(executor, f0Var);
            jVarA.e(executor, f0Var);
            jVarA.a(executor, f0Var);
        } catch (RuntimeExecutionException e11) {
            if (e11.getCause() instanceof Exception) {
                this.f69324b.d((Exception) e11.getCause());
            } else {
                this.f69324b.d(e11);
            }
        } catch (CancellationException unused) {
            this.f69324b.b();
        } catch (Exception e12) {
            this.f69324b.d(e12);
        }
    }
}
