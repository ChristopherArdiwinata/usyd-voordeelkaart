package androidx.work;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.c;
import com.adyen.threeds2.R;
import com.google.common.util.concurrent.f;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ra.k;
import ra.z0;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/work/Worker;", "Landroidx/work/c;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "r", "()Landroidx/work/c$a;", "Lcom/google/common/util/concurrent/f;", "n", "()Lcom/google/common/util/concurrent/f;", "Lra/k;", "d", "s", "()Lra/k;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class Worker extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        s.i(context, "context");
        s.i(workerParams, "workerParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k t(Worker worker) {
        return worker.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c.a u(Worker worker) {
        return worker.r();
    }

    @Override // androidx.work.c
    public f<k> d() {
        Executor executorC = c();
        s.h(executorC, "getBackgroundExecutor(...)");
        return z0.e(executorC, new z30.a() { // from class: ra.s0
            @Override // z30.a
            public final Object invoke() {
                return Worker.t(this.f64936a);
            }
        });
    }

    @Override // androidx.work.c
    public final f<c.a> n() {
        Executor executorC = c();
        s.h(executorC, "getBackgroundExecutor(...)");
        return z0.e(executorC, new z30.a() { // from class: ra.r0
            @Override // z30.a
            public final Object invoke() {
                return Worker.u(this.f64932a);
            }
        });
    }

    public abstract c.a r();

    public k s() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}
