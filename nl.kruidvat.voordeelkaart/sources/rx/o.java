package rx;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f66412b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f66411a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue f66413c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f66414d = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        synchronized (this.f66411a) {
            try {
                if (this.f66413c.isEmpty()) {
                    this.f66412b = false;
                } else {
                    i0 i0Var = (i0) this.f66413c.remove();
                    e(i0Var.f66375a, i0Var.f66376b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void e(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable() { // from class: rx.g0
                @Override // java.lang.Runnable
                public final void run() {
                    k0 k0Var = new k0(this.f66370a, null);
                    try {
                        runnable.run();
                        k0Var.close();
                    } catch (Throwable th2) {
                        try {
                            k0Var.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            d();
        }
    }

    public void a(@NonNull Executor executor, @NonNull Runnable runnable) {
        synchronized (this.f66411a) {
            try {
                if (this.f66412b) {
                    this.f66413c.add(new i0(executor, runnable, null));
                } else {
                    this.f66412b = true;
                    e(executor, runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
