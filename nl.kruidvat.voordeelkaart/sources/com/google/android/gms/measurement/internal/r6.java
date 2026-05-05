package com.google.android.gms.measurement.internal;

import android.os.Process;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class r6 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f16585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue f16586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ s6 f16588d;

    public r6(s6 s6Var, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(s6Var);
        this.f16588d = s6Var;
        this.f16587c = false;
        kq.q.l(str);
        kq.q.l(blockingQueue);
        this.f16585a = new Object();
        this.f16586b = blockingQueue;
        setName(str);
    }

    private final void b() {
        s6 s6Var = this.f16588d;
        synchronized (s6Var.B()) {
            try {
                if (!this.f16587c) {
                    s6Var.C().release();
                    s6Var.B().notifyAll();
                    if (this == s6Var.x()) {
                        s6Var.y(null);
                    } else if (this == s6Var.z()) {
                        s6Var.A(null);
                    } else {
                        s6Var.f16952a.a().o().a("Current scheduler thread is neither worker nor network");
                    }
                    this.f16587c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.f16588d.f16952a.a().r().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        Object obj = this.f16585a;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z11 = false;
        while (!z11) {
            try {
                this.f16588d.C().acquire();
                z11 = true;
            } catch (InterruptedException e11) {
                c(e11);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f16586b;
                q6 q6Var = (q6) blockingQueue.poll();
                if (q6Var != null) {
                    Process.setThreadPriority(true != q6Var.f16554b ? 10 : threadPriority);
                    q6Var.run();
                } else {
                    Object obj = this.f16585a;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f16588d.D();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e12) {
                                c(e12);
                            }
                        }
                    }
                    synchronized (this.f16588d.B()) {
                        if (this.f16586b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            b();
            throw th2;
        }
    }
}
