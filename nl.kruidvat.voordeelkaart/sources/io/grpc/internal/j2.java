package io.grpc.internal;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: SerializingExecutor.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j2 implements Executor, Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f39254d = Logger.getLogger(j2.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f39255e = c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Executor f39256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue<Runnable> f39257b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f39258c = 0;

    /* JADX INFO: compiled from: SerializingExecutor.java */
    private static abstract class b {
        private b() {
        }

        public abstract boolean a(j2 j2Var, int i11, int i12);

        public abstract void b(j2 j2Var, int i11);
    }

    /* JADX INFO: compiled from: SerializingExecutor.java */
    private static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicIntegerFieldUpdater<j2> f39259a;

        @Override // io.grpc.internal.j2.b
        public boolean a(j2 j2Var, int i11, int i12) {
            return this.f39259a.compareAndSet(j2Var, i11, i12);
        }

        @Override // io.grpc.internal.j2.b
        public void b(j2 j2Var, int i11) {
            this.f39259a.set(j2Var, i11);
        }

        private c(AtomicIntegerFieldUpdater<j2> atomicIntegerFieldUpdater) {
            super();
            this.f39259a = atomicIntegerFieldUpdater;
        }
    }

    /* JADX INFO: compiled from: SerializingExecutor.java */
    private static final class d extends b {
        private d() {
            super();
        }

        @Override // io.grpc.internal.j2.b
        public boolean a(j2 j2Var, int i11, int i12) {
            synchronized (j2Var) {
                try {
                    if (j2Var.f39258c != i11) {
                        return false;
                    }
                    j2Var.f39258c = i12;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.grpc.internal.j2.b
        public void b(j2 j2Var, int i11) {
            synchronized (j2Var) {
                j2Var.f39258c = i11;
            }
        }
    }

    public j2(Executor executor) {
        ct.o.o(executor, "'executor' must not be null.");
        this.f39256a = executor;
    }

    private static b c() {
        try {
            return new c(AtomicIntegerFieldUpdater.newUpdater(j2.class, "c"));
        } catch (Throwable th2) {
            f39254d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th2);
            return new d();
        }
    }

    private void d(Runnable runnable) {
        if (f39255e.a(this, 0, -1)) {
            try {
                this.f39256a.execute(this);
            } catch (Throwable th2) {
                if (runnable != null) {
                    this.f39257b.remove(runnable);
                }
                f39255e.b(this, 0);
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f39257b.add((Runnable) ct.o.o(runnable, "'r' must not be null."));
        d(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnablePoll;
        try {
            Executor executor = this.f39256a;
            while (executor == this.f39256a && (runnablePoll = this.f39257b.poll()) != null) {
                try {
                    runnablePoll.run();
                } catch (RuntimeException e11) {
                    f39254d.log(Level.SEVERE, "Exception while executing runnable " + runnablePoll, (Throwable) e11);
                }
            }
            f39255e.b(this, 0);
            if (this.f39257b.isEmpty()) {
                return;
            }
            d(null);
        } catch (Throwable th2) {
            f39255e.b(this, 0);
            throw th2;
        }
    }
}
