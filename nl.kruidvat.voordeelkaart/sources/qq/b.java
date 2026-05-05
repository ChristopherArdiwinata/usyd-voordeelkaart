package qq;

import androidx.annotation.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f63590b = Executors.defaultThreadFactory();

    public b(@NonNull String str) {
        q.m(str, "Name must not be null");
        this.f63589a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread threadNewThread = this.f63590b.newThread(new c(runnable, 0));
        threadNewThread.setName(this.f63589a);
        return threadNewThread;
    }
}
