package io.grpc.internal;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: SerializeReentrantCallsDirectExecutor.java */
/* JADX INFO: loaded from: classes5.dex */
class i2 implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f39237c = Logger.getLogger(i2.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f39238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayDeque<Runnable> f39239b;

    i2() {
    }

    private void a() {
        while (true) {
            Runnable runnablePoll = this.f39239b.poll();
            if (runnablePoll == null) {
                return;
            }
            try {
                runnablePoll.run();
            } catch (Throwable th2) {
                f39237c.log(Level.SEVERE, "Exception while executing runnable " + runnablePoll, th2);
            }
        }
    }

    private void b(Runnable runnable) {
        if (this.f39239b == null) {
            this.f39239b = new ArrayDeque<>(4);
        }
        this.f39239b.add(runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        ct.o.o(runnable, "'task' must not be null.");
        if (this.f39238a) {
            b(runnable);
            return;
        }
        this.f39238a = true;
        try {
            runnable.run();
        } catch (Throwable th2) {
            try {
                f39237c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
                if (this.f39239b != null) {
                }
            } finally {
                if (this.f39239b != null) {
                    a();
                }
                this.f39238a = false;
            }
        }
    }
}
