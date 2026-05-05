package on;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import t0.j;

/* JADX INFO: compiled from: GlideExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f58290b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f58291c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f58292a;

    /* JADX INFO: compiled from: GlideExecutor.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f58293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f58294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f58295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        private ThreadFactory f58296d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        private e f58297e = e.f58311d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f58298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f58299g;

        b(boolean z11) {
            this.f58293a = z11;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f58298f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f58298f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f58294b, this.f58295c, this.f58299g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f58296d, this.f58298f, this.f58297e, this.f58293a));
            if (this.f58299g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public b b(String str) {
            this.f58298f = str;
            return this;
        }

        public b c(int i11) {
            this.f58294b = i11;
            this.f58295c = i11;
            return this;
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: on.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0898a extends Thread {
            C0898a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new C0898a(runnable);
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f58301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f58302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f58303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f58304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f58305e = new AtomicInteger();

        /* JADX INFO: renamed from: on.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class RunnableC0899a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f58306a;

            RunnableC0899a(Runnable runnable) {
                this.f58306a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f58304d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f58306a.run();
                } catch (Throwable th2) {
                    d.this.f58303c.a(th2);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z11) {
            this.f58301a = threadFactory;
            this.f58302b = str;
            this.f58303c = eVar;
            this.f58304d = z11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread threadNewThread = this.f58301a.newThread(new RunnableC0899a(runnable));
            threadNewThread.setName("glide-" + this.f58302b + "-thread-" + this.f58305e.getAndIncrement());
            return threadNewThread;
        }
    }

    a(ExecutorService executorService) {
        this.f58292a = executorService;
    }

    public static b A() {
        return new b(false).c(f()).b("source");
    }

    public static a E() {
        return A().a();
    }

    public static a I() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f58290b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f58311d, false)));
    }

    static int e() {
        return f() >= 4 ? 2 : 1;
    }

    public static int f() {
        if (f58291c == 0) {
            f58291c = Math.min(4, on.b.a());
        }
        return f58291c;
    }

    public static b g() {
        return new b(true).c(e()).b("animation");
    }

    public static a k() {
        return g().a();
    }

    public static b s() {
        return new b(true).c(1).b("disk-cache");
    }

    public static a u() {
        return s().a();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j11, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f58292a.awaitTermination(j11, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        j.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f58292a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f58292a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f58292a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f58292a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f58292a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f58292a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f58292a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f58292a.submit(runnable);
    }

    public String toString() {
        return this.f58292a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j11, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f58292a.invokeAll(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f58292a.invokeAny(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t11) {
        return this.f58292a.submit(runnable, t11);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f58292a.submit(callable);
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f58308a = new C0900a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f58309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f58310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f58311d;

        /* JADX INFO: compiled from: GlideExecutor.java */
        class b implements e {
            b() {
            }

            @Override // on.a.e
            public void a(Throwable th2) {
                if (th2 == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th2);
            }
        }

        /* JADX INFO: compiled from: GlideExecutor.java */
        class c implements e {
            c() {
            }

            @Override // on.a.e
            public void a(Throwable th2) {
                if (th2 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th2);
                }
            }
        }

        static {
            b bVar = new b();
            f58309b = bVar;
            f58310c = new c();
            f58311d = bVar;
        }

        void a(Throwable th2);

        /* JADX INFO: renamed from: on.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0900a implements e {
            C0900a() {
            }

            @Override // on.a.e
            public void a(Throwable th2) {
            }
        }
    }
}
