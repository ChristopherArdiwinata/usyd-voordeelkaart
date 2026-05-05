package j60;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f41427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z30.l<InterruptedException, j0> f41428d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(Lock lock, Runnable checkCancelled, z30.l<? super InterruptedException, j0> interruptedExceptionHandler) {
        super(lock);
        s.i(lock, "lock");
        s.i(checkCancelled, "checkCancelled");
        s.i(interruptedExceptionHandler, "interruptedExceptionHandler");
        this.f41427c = checkCancelled;
        this.f41428d = interruptedExceptionHandler;
    }

    @Override // j60.d, j60.k
    public void lock() {
        while (!a().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.f41427c.run();
            } catch (InterruptedException e11) {
                this.f41428d.invoke(e11);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Runnable checkCancelled, z30.l<? super InterruptedException, j0> interruptedExceptionHandler) {
        this(new ReentrantLock(), checkCancelled, interruptedExceptionHandler);
        s.i(checkCancelled, "checkCancelled");
        s.i(interruptedExceptionHandler, "interruptedExceptionHandler");
    }
}
