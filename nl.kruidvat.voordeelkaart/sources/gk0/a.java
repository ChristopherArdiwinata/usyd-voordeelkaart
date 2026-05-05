package gk0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AndroidMainExecutor.java */
/* JADX INFO: loaded from: classes6.dex */
final class a implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f32542a = new Handler(Looper.getMainLooper());

    a() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f32542a.post(runnable);
    }
}
