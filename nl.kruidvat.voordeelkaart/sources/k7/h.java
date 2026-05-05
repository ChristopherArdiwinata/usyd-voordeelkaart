package k7;

import android.os.Handler;
import android.os.Process;
import androidx.core.util.Consumer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f43357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f43358b;

        /* JADX INFO: renamed from: k7.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestExecutor.java */
        private static class C0620a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f43359a;

            C0620a(Runnable runnable, String str, int i11) {
                super(runnable, str);
                this.f43359a = i11;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f43359a);
                super.run();
            }
        }

        a(String str, int i11) {
            this.f43357a = str;
            this.f43358b = i11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0620a(runnable, this.f43357a, this.f43358b);
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f43360a;

        b(Handler handler) {
            this.f43360a = (Handler) n7.g.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f43360a.post((Runnable) n7.g.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f43360a + " is shutting down");
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class c<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable<T> f43361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Consumer<T> f43362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f43363c;

        /* JADX INFO: compiled from: RequestExecutor.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Consumer f43364a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f43365b;

            a(Consumer consumer, Object obj) {
                this.f43364a = consumer;
                this.f43365b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f43364a.accept(this.f43365b);
            }
        }

        c(Handler handler, Callable<T> callable, Consumer<T> consumer) {
            this.f43361a = callable;
            this.f43362b = consumer;
            this.f43363c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f43361a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f43363c.post(new a(this.f43362b, tCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i11, int i12) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i12, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i11));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static <T> void c(Executor executor, Callable<T> callable, Consumer<T> consumer) {
        executor.execute(new c(k7.b.a(), callable, consumer));
    }

    static <T> T d(ExecutorService executorService, Callable<T> callable, int i11) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i11, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e11) {
            throw e11;
        } catch (ExecutionException e12) {
            throw new RuntimeException(e12);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
