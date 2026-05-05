package rx;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class j extends ar.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f66377b = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f66378a;

    public j() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: rx.w
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new Runnable() { // from class: rx.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.k(runnable);
                    }
                });
            }
        });
        this.f66378a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    static /* synthetic */ void k(Runnable runnable) {
        f66377b.set(new ArrayDeque());
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(Deque deque, Runnable runnable) {
        kq.q.l(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // ar.b1
    @NonNull
    protected final /* synthetic */ Object e() {
        return this.f66378a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull final Runnable runnable) {
        Deque deque = (Deque) f66377b.get();
        if (deque == null || deque.size() > 1) {
            this.f66378a.execute(new Runnable() { // from class: rx.v
                @Override // java.lang.Runnable
                public final void run() {
                    j.s((Deque) j.f66377b.get(), runnable);
                }
            });
        } else {
            s(deque, runnable);
        }
    }

    @Override // ar.u
    @NonNull
    protected final ExecutorService f() {
        return this.f66378a;
    }
}
