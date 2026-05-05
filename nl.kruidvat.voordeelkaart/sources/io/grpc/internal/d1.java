package io.grpc.internal;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: LogExceptionRunnable.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f38998b = Logger.getLogger(d1.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f38999a;

    public d1(Runnable runnable) {
        this.f38999a = (Runnable) ct.o.o(runnable, "task");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f38999a.run();
        } catch (Throwable th2) {
            f38998b.log(Level.SEVERE, "Exception while executing runnable " + this.f38999a, th2);
            ct.x.f(th2);
            throw new AssertionError(th2);
        }
    }

    public String toString() {
        return "LogExceptionRunnable(" + this.f38999a + ")";
    }
}
