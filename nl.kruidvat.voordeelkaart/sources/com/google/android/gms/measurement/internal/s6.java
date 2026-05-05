package com.google.android.gms.measurement.internal;

import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s6 extends a8 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicLong f16630k = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r6 f16631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r6 f16632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f16633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue f16634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f16635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f16636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f16637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Semaphore f16638j;

    s6(w6 w6Var) {
        super(w6Var);
        this.f16637i = new Object();
        this.f16638j = new Semaphore(2);
        this.f16633e = new PriorityBlockingQueue();
        this.f16634f = new LinkedBlockingQueue();
        this.f16635g = new p6(this, "Thread death: Uncaught exception on worker thread");
        this.f16636h = new p6(this, "Thread death: Uncaught exception on network thread");
    }

    private final void F(q6 q6Var) {
        synchronized (this.f16637i) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f16633e;
                priorityBlockingQueue.add(q6Var);
                r6 r6Var = this.f16631c;
                if (r6Var == null) {
                    r6 r6Var2 = new r6(this, "Measurement Worker", priorityBlockingQueue);
                    this.f16631c = r6Var2;
                    r6Var2.setUncaughtExceptionHandler(this.f16635g);
                    this.f16631c.start();
                } else {
                    r6Var.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final /* synthetic */ void A(r6 r6Var) {
        this.f16632d = null;
    }

    final /* synthetic */ Object B() {
        return this.f16637i;
    }

    final /* synthetic */ Semaphore C() {
        return this.f16638j;
    }

    final /* synthetic */ boolean D() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.z7
    public final void g() {
        if (Thread.currentThread() != this.f16632d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.z7
    public final void h() {
        if (Thread.currentThread() != this.f16631c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.a8
    protected final boolean i() {
        return false;
    }

    public final void o() {
        if (Thread.currentThread() == this.f16631c) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean p() {
        return Thread.currentThread() == this.f16631c;
    }

    public final boolean q() {
        return Thread.currentThread() == this.f16632d;
    }

    public final Future r(Callable callable) throws IllegalStateException {
        l();
        kq.q.l(callable);
        q6 q6Var = new q6(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.f16631c) {
            F(q6Var);
            return q6Var;
        }
        if (!this.f16633e.isEmpty()) {
            this.f16952a.a().r().a("Callable skipped the worker queue.");
        }
        q6Var.run();
        return q6Var;
    }

    public final Future s(Callable callable) throws IllegalStateException {
        l();
        kq.q.l(callable);
        q6 q6Var = new q6(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f16631c) {
            q6Var.run();
            return q6Var;
        }
        F(q6Var);
        return q6Var;
    }

    public final void t(Runnable runnable) throws IllegalStateException {
        l();
        kq.q.l(runnable);
        F(new q6(this, runnable, false, "Task exception on worker thread"));
    }

    final Object u(AtomicReference atomicReference, long j11, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f16952a.b().t(runnable);
            try {
                atomicReference.wait(j11);
            } catch (InterruptedException unused) {
                n5 n5VarR = this.f16952a.a().r();
                StringBuilder sb2 = new StringBuilder(str.length() + 24);
                sb2.append("Interrupted waiting for ");
                sb2.append(str);
                n5VarR.a(sb2.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f16952a.a().r().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void v(Runnable runnable) throws IllegalStateException {
        l();
        kq.q.l(runnable);
        F(new q6(this, runnable, true, "Task exception on worker thread"));
    }

    public final void w(Runnable runnable) throws IllegalStateException {
        l();
        kq.q.l(runnable);
        q6 q6Var = new q6(this, runnable, false, "Task exception on network thread");
        synchronized (this.f16637i) {
            try {
                BlockingQueue blockingQueue = this.f16634f;
                blockingQueue.add(q6Var);
                r6 r6Var = this.f16632d;
                if (r6Var == null) {
                    r6 r6Var2 = new r6(this, "Measurement Network", blockingQueue);
                    this.f16632d = r6Var2;
                    r6Var2.setUncaughtExceptionHandler(this.f16636h);
                    this.f16632d.start();
                } else {
                    r6Var.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final /* synthetic */ r6 x() {
        return this.f16631c;
    }

    final /* synthetic */ void y(r6 r6Var) {
        this.f16631c = null;
    }

    final /* synthetic */ r6 z() {
        return this.f16632d;
    }
}
