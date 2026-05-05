package sr;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f69328a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f69329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69330c;

    h0() {
    }

    public final void a(@NonNull g0 g0Var) {
        synchronized (this.f69328a) {
            try {
                if (this.f69329b == null) {
                    this.f69329b = new ArrayDeque();
                }
                this.f69329b.add(g0Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(@NonNull j jVar) {
        g0 g0Var;
        synchronized (this.f69328a) {
            if (this.f69329b != null && !this.f69330c) {
                this.f69330c = true;
                while (true) {
                    synchronized (this.f69328a) {
                        try {
                            g0Var = (g0) this.f69329b.poll();
                            if (g0Var == null) {
                                this.f69330c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    g0Var.c(jVar);
                }
            }
        }
    }
}
