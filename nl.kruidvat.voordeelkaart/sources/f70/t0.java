package f70;

import com.adyen.threeds2.R;
import f70.l1;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u001b\u0010\u0010\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00122\n\u0010\u001a\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010'\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\u0005R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\rR\u0014\u00100\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\rR\u0014\u00102\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\n¨\u00063"}, d2 = {"Lf70/t0;", "Lf70/l1;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "Ll30/j0;", "I2", "Ljava/lang/Thread;", "E2", "()Ljava/lang/Thread;", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21755p, "()Z", "D2", "task", "p2", "(Ljava/lang/Runnable;)V", "", "now", "Lf70/l1$c;", "delayedTask", "k2", "(JLf70/l1$c;)V", "shutdown", "timeMillis", "block", "Lp30/h;", "context", "Lf70/g1;", "b1", "(JLjava/lang/Runnable;Lp30/h;)Lf70/g1;", "run", "", "toString", "()Ljava/lang/String;", "i", "J", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "", "debugStatus", "I", "F2", "isShutDown", "G2", "isShutdownRequested", "j2", "thread", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t0 extends l1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t0 f27563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final long KEEP_ALIVE_NANOS;

    static {
        Long l11;
        t0 t0Var = new t0();
        f27563h = t0Var;
        k1.d2(t0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l11 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l11 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l11.longValue());
    }

    private t0() {
    }

    private final synchronized void D2() {
        if (G2()) {
            debugStatus = 3;
            x2();
            kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread E2() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f27563h.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean F2() {
        return debugStatus == 4;
    }

    private final boolean G2() {
        int i11 = debugStatus;
        return i11 == 2 || i11 == 3;
    }

    private final synchronized boolean H2() {
        if (G2()) {
            return false;
        }
        debugStatus = 1;
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void I2() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // f70.l1, f70.x0
    public g1 b1(long timeMillis, Runnable block, p30.h context) {
        return A2(timeMillis, block);
    }

    @Override // f70.m1
    /* JADX INFO: renamed from: j2 */
    protected Thread getThread() {
        Thread thread = _thread;
        return thread == null ? E2() : thread;
    }

    @Override // f70.m1
    protected void k2(long now, l1.c delayedTask) {
        I2();
    }

    @Override // f70.l1
    public void p2(Runnable task) {
        if (F2()) {
            I2();
        }
        super.p2(task);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zV2;
        z2.f27578a.d(this);
        c.a();
        try {
            if (!H2()) {
                if (zV2) {
                    return;
                } else {
                    return;
                }
            }
            long j11 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jG2 = g2();
                if (jG2 == Long.MAX_VALUE) {
                    c.a();
                    long jNanoTime = System.nanoTime();
                    if (j11 == Long.MAX_VALUE) {
                        j11 = KEEP_ALIVE_NANOS + jNanoTime;
                    }
                    long j12 = j11 - jNanoTime;
                    if (j12 <= 0) {
                        _thread = null;
                        D2();
                        c.a();
                        if (v2()) {
                            return;
                        }
                        getThread();
                        return;
                    }
                    jG2 = f40.k.k(jG2, j12);
                } else {
                    j11 = Long.MAX_VALUE;
                }
                if (jG2 > 0) {
                    if (G2()) {
                        _thread = null;
                        D2();
                        c.a();
                        if (v2()) {
                            return;
                        }
                        getThread();
                        return;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jG2);
                }
            }
        } finally {
            _thread = null;
            D2();
            c.a();
            if (!v2()) {
                getThread();
            }
        }
    }

    @Override // f70.l1, f70.k1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // f70.k0
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "DefaultExecutor";
    }
}
