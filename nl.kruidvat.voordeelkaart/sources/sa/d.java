package sa;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: DefaultRunnableScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements ra.j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f67457a = j7.h.a(Looper.getMainLooper());

    @Override // ra.j0
    public void a(Runnable runnable) {
        this.f67457a.removeCallbacks(runnable);
    }

    @Override // ra.j0
    public void b(long j11, Runnable runnable) {
        this.f67457a.postDelayed(runnable, j11);
    }
}
