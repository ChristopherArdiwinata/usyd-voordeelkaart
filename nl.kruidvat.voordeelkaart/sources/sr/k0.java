package sr;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f69333a = new fr.a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f69333a.post(runnable);
    }
}
