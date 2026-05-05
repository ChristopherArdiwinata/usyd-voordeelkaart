package k1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: MainThreadExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ScheduledExecutorService f42955a;

    private f() {
    }

    static ScheduledExecutorService a() {
        if (f42955a != null) {
            return f42955a;
        }
        synchronized (f.class) {
            try {
                if (f42955a == null) {
                    f42955a = new c(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42955a;
    }
}
