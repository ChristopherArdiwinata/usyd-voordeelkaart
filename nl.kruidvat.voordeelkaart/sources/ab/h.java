package ab;

import android.os.Build;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import ra.q0;
import za.i0;

/* JADX INFO: compiled from: EnqueueUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\f\u001a%\u0010\u0011\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/a;", "configuration", "Lsa/e0;", "continuation", "Ll30/j0;", "a", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/a;Lsa/e0;)V", "Lza/i0;", "workSpec", "c", "(Lza/i0;)Lza/i0;", "b", "", "Lsa/u;", "schedulers", "d", "(Ljava/util/List;Lza/i0;)Lza/i0;", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final void a(WorkDatabase workDatabase, androidx.work.a configuration, sa.e0 continuation) {
        int i11;
        kotlin.jvm.internal.s.i(workDatabase, "workDatabase");
        kotlin.jvm.internal.s.i(configuration, "configuration");
        kotlin.jvm.internal.s.i(continuation, "continuation");
        List listT = kotlin.collections.u.t(continuation);
        int i12 = 0;
        while (!listT.isEmpty()) {
            sa.e0 e0Var = (sa.e0) kotlin.collections.u.N(listT);
            List<? extends q0> listG = e0Var.g();
            kotlin.jvm.internal.s.h(listG, "getWork(...)");
            if (listG == null || !listG.isEmpty()) {
                Iterator<T> it = listG.iterator();
                i11 = 0;
                while (it.hasNext()) {
                    if (((q0) it.next()).getWorkSpec().constraints.g() && (i11 = i11 + 1) < 0) {
                        kotlin.collections.u.w();
                    }
                }
            } else {
                i11 = 0;
            }
            i12 += i11;
            List<sa.e0> listF = e0Var.f();
            if (listF != null) {
                listT.addAll(listF);
            }
        }
        if (i12 == 0) {
            return;
        }
        int iA = workDatabase.W().A();
        int contentUriTriggerWorkersLimit = configuration.getContentUriTriggerWorkersLimit();
        if (iA + i12 <= contentUriTriggerWorkersLimit) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + contentUriTriggerWorkersLimit + ";\nalready enqueued count: " + iA + ";\ncurrent enqueue operation count: " + i12 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    public static final i0 b(i0 workSpec) {
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        ra.d dVar = workSpec.constraints;
        String str = workSpec.workerClassName;
        if (kotlin.jvm.internal.s.e(str, ConstraintTrackingWorker.class.getName()) || !(dVar.getRequiresBatteryNotLow() || dVar.getRequiresStorageNotLow())) {
            return workSpec;
        }
        androidx.work.b bVarA = new b.a().c(workSpec.input).g("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).a();
        String name = ConstraintTrackingWorker.class.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        return i0.e(workSpec, null, null, name, null, bVarA, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554411, null);
    }

    public static final i0 c(i0 workSpec) {
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        boolean zE = workSpec.input.e("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean zE2 = workSpec.input.e("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean zE3 = workSpec.input.e("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (zE || !zE2 || !zE3) {
            return workSpec;
        }
        return i0.e(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, new b.a().c(workSpec.input).g("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", workSpec.workerClassName).a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554411, null);
    }

    public static final i0 d(List<? extends sa.u> schedulers, i0 workSpec) {
        kotlin.jvm.internal.s.i(schedulers, "schedulers");
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        i0 i0VarC = c(workSpec);
        return Build.VERSION.SDK_INT <= 25 ? b(i0VarC) : i0VarC;
    }
}
