package l1;

import b1.y0;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: classes.dex */
abstract class o<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static class a<V> extends o<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Throwable f45711a;

        a(Throwable th2) {
            this.f45711a = th2;
        }

        @Override // l1.o, java.util.concurrent.Future
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f45711a);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f45711a + "]]";
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class b<V> extends a<V> implements ScheduledFuture<V> {
        b(Throwable th2) {
            super(th2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class c<V> extends o<V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final o<Object> f45712b = new c(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final V f45713a;

        c(V v11) {
            this.f45713a = v11;
        }

        @Override // l1.o, java.util.concurrent.Future
        public V get() {
            return this.f45713a;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f45713a + "]]";
        }
    }

    o() {
    }

    public static <V> com.google.common.util.concurrent.f<V> a() {
        return c.f45712b;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract V get() throws ExecutionException;

    @Override // java.util.concurrent.Future
    public V get(long j11, TimeUnit timeUnit) throws ExecutionException {
        n7.g.g(timeUnit);
        return get();
    }

    @Override // com.google.common.util.concurrent.f
    public void h(Runnable runnable, Executor executor) {
        n7.g.g(runnable);
        n7.g.g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            y0.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e11);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
