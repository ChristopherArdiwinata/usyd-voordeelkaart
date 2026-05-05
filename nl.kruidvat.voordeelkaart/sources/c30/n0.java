package c30;

import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SynchronizationContext.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f12201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue<Runnable> f12202b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference<Thread> f12203c = new AtomicReference<>();

    /* JADX INFO: compiled from: SynchronizationContext.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f12204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f12205b;

        a(c cVar, Runnable runnable) {
            this.f12204a = cVar;
            this.f12205b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            n0.this.execute(this.f12204a);
        }

        public String toString() {
            return this.f12205b.toString() + "(scheduled in SynchronizationContext)";
        }
    }

    /* JADX INFO: compiled from: SynchronizationContext.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f12207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f12208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f12209c;

        b(c cVar, Runnable runnable, long j11) {
            this.f12207a = cVar;
            this.f12208b = runnable;
            this.f12209c = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            n0.this.execute(this.f12207a);
        }

        public String toString() {
            return this.f12208b.toString() + "(scheduled in SynchronizationContext with delay of " + this.f12209c + ")";
        }
    }

    /* JADX INFO: compiled from: SynchronizationContext.java */
    private static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f12211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f12212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12213c;

        c(Runnable runnable) {
            this.f12211a = (Runnable) ct.o.o(runnable, "task");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12212b) {
                return;
            }
            this.f12213c = true;
            this.f12211a.run();
        }
    }

    /* JADX INFO: compiled from: SynchronizationContext.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f12214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledFuture<?> f12215b;

        /* synthetic */ d(c cVar, ScheduledFuture scheduledFuture, a aVar) {
            this(cVar, scheduledFuture);
        }

        public void a() {
            this.f12214a.f12212b = true;
            this.f12215b.cancel(false);
        }

        public boolean b() {
            c cVar = this.f12214a;
            return (cVar.f12213c || cVar.f12212b) ? false : true;
        }

        private d(c cVar, ScheduledFuture<?> scheduledFuture) {
            this.f12214a = (c) ct.o.o(cVar, "runnable");
            this.f12215b = (ScheduledFuture) ct.o.o(scheduledFuture, "future");
        }
    }

    public n0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f12201a = (Thread.UncaughtExceptionHandler) ct.o.o(uncaughtExceptionHandler, "uncaughtExceptionHandler");
    }

    public final void a() {
        while (androidx.camera.view.i.a(this.f12203c, null, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable runnablePoll = this.f12202b.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    try {
                        runnablePoll.run();
                    } catch (Throwable th2) {
                        this.f12201a.uncaughtException(Thread.currentThread(), th2);
                    }
                } catch (Throwable th3) {
                    this.f12203c.set(null);
                    throw th3;
                }
            }
            this.f12203c.set(null);
            if (this.f12202b.isEmpty()) {
                return;
            }
        }
    }

    public final void b(Runnable runnable) {
        this.f12202b.add((Runnable) ct.o.o(runnable, "runnable is null"));
    }

    public final d c(Runnable runnable, long j11, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        c cVar = new c(runnable);
        return new d(cVar, scheduledExecutorService.schedule(new a(cVar, runnable), j11, timeUnit), null);
    }

    public final d d(Runnable runnable, long j11, long j12, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        c cVar = new c(runnable);
        return new d(cVar, scheduledExecutorService.scheduleWithFixedDelay(new b(cVar, runnable, j12), j11, j12, timeUnit), null);
    }

    public void e() {
        ct.o.u(Thread.currentThread() == this.f12203c.get(), "Not called from the SynchronizationContext");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable);
        a();
    }
}
