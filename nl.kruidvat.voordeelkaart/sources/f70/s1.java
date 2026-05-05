package f70;

import com.adyen.threeds2.R;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000f*\u00020\u00072\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r2\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0096\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lf70/s1;", "Lf70/r1;", "Lf70/x0;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lp30/h;", "context", "", "timeMillis", "Ljava/util/concurrent/ScheduledFuture;", "Z1", "(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;Lp30/h;J)Ljava/util/concurrent/ScheduledFuture;", "Ljava/util/concurrent/RejectedExecutionException;", "exception", "Ll30/j0;", "Y1", "(Lp30/h;Ljava/util/concurrent/RejectedExecutionException;)V", "R1", "(Lp30/h;Ljava/lang/Runnable;)V", "Lf70/n;", "continuation", "D0", "(JLf70/n;)V", "Lf70/g1;", "b1", "(JLjava/lang/Runnable;Lp30/h;)Lf70/g1;", "close", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "Ljava/util/concurrent/Executor;", "X1", "()Ljava/util/concurrent/Executor;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s1 extends r1 implements x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Executor executor;

    public s1(Executor executor) {
        this.executor = executor;
        k70.a.a(getExecutor());
    }

    private final void Y1(p30.h context, RejectedExecutionException exception) {
        d2.d(context, p1.a("The task was rejected", exception));
    }

    private final ScheduledFuture<?> Z1(ScheduledExecutorService scheduledExecutorService, Runnable runnable, p30.h hVar, long j11) {
        try {
            return scheduledExecutorService.schedule(runnable, j11, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            Y1(hVar, e11);
            return null;
        }
    }

    @Override // f70.x0
    public void D0(long timeMillis, n<? super l30.j0> continuation) {
        long j11;
        Executor executor = getExecutor();
        ScheduledFuture<?> scheduledFutureZ1 = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            j11 = timeMillis;
            scheduledFutureZ1 = Z1(scheduledExecutorService, new s2(this, continuation), continuation.getContext(), j11);
        } else {
            j11 = timeMillis;
        }
        if (scheduledFutureZ1 != null) {
            r.c(continuation, new l(scheduledFutureZ1));
        } else {
            t0.f27563h.D0(j11, continuation);
        }
    }

    @Override // f70.k0
    public void R1(p30.h context, Runnable block) {
        try {
            Executor executor = getExecutor();
            c.a();
            executor.execute(block);
        } catch (RejectedExecutionException e11) {
            c.a();
            Y1(context, e11);
            e1.b().R1(context, block);
        }
    }

    @Override // f70.r1
    /* JADX INFO: renamed from: X1, reason: from getter */
    public Executor getExecutor() {
        return this.executor;
    }

    @Override // f70.x0
    public g1 b1(long timeMillis, Runnable block, p30.h context) {
        long j11;
        Runnable runnable;
        p30.h hVar;
        Executor executor = getExecutor();
        ScheduledFuture<?> scheduledFutureZ1 = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            j11 = timeMillis;
            runnable = block;
            hVar = context;
            scheduledFutureZ1 = Z1(scheduledExecutorService, runnable, hVar, j11);
        } else {
            j11 = timeMillis;
            runnable = block;
            hVar = context;
        }
        return scheduledFutureZ1 != null ? new f1(scheduledFutureZ1) : t0.f27563h.b1(j11, runnable, hVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executor = getExecutor();
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object other) {
        return (other instanceof s1) && ((s1) other).getExecutor() == getExecutor();
    }

    public int hashCode() {
        return System.identityHashCode(getExecutor());
    }

    @Override // f70.k0
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return getExecutor().toString();
    }
}
