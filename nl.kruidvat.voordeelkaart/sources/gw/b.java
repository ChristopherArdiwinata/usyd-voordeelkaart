package gw;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PoolableExecutors.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final gw.a f32983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile gw.a f32984b;

    /* JADX INFO: renamed from: gw.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PoolableExecutors.java */
    private static class C0462b implements gw.a {
        private C0462b() {
        }

        @Override // gw.a
        @NonNull
        public ExecutorService a(ThreadFactory threadFactory, c cVar) {
            return b(1, threadFactory, cVar);
        }

        @NonNull
        public ExecutorService b(int i11, ThreadFactory threadFactory, c cVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i11, i11, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        C0462b c0462b = new C0462b();
        f32983a = c0462b;
        f32984b = c0462b;
    }

    public static gw.a a() {
        return f32984b;
    }
}
