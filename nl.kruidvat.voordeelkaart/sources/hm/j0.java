package hm;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: classes3.dex */
public class j0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f35474e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<e0<T>> f35475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<e0<Throwable>> f35476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f35477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile h0<T> f35478d;

    /* JADX INFO: compiled from: LottieTask.java */
    private static class a<T> extends FutureTask<h0<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private j0<T> f35479a;

        a(j0<T> j0Var, Callable<h0<T>> callable) {
            super(callable);
            this.f35479a = j0Var;
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.f35479a.i(get());
                } catch (InterruptedException | ExecutionException e11) {
                    this.f35479a.i(new h0(e11));
                }
            } finally {
                this.f35479a = null;
            }
        }
    }

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f35474e = new androidx.privacysandbox.ads.adservices.measurement.g();
        } else {
            f35474e = Executors.newCachedThreadPool(new vm.f());
        }
    }

    public j0(Callable<h0<T>> callable) {
        this(callable, false);
    }

    private synchronized void e(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.f35476b);
        if (arrayList.isEmpty()) {
            vm.e.d("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).onResult(th2);
        }
    }

    private void f() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            g();
        } else {
            this.f35477c.post(new Runnable() { // from class: hm.i0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35471a.g();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        h0<T> h0Var = this.f35478d;
        if (h0Var == null) {
            return;
        }
        if (h0Var.b() != null) {
            h(h0Var.b());
        } else {
            e(h0Var.a());
        }
    }

    private synchronized void h(T t11) {
        Iterator it = new ArrayList(this.f35475a).iterator();
        while (it.hasNext()) {
            ((e0) it.next()).onResult(t11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(h0<T> h0Var) {
        if (this.f35478d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f35478d = h0Var;
        f();
    }

    public synchronized j0<T> c(e0<Throwable> e0Var) {
        try {
            h0<T> h0Var = this.f35478d;
            if (h0Var != null && h0Var.a() != null) {
                e0Var.onResult(h0Var.a());
            }
            this.f35476b.add(e0Var);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public synchronized j0<T> d(e0<T> e0Var) {
        try {
            h0<T> h0Var = this.f35478d;
            if (h0Var != null && h0Var.b() != null) {
                e0Var.onResult(h0Var.b());
            }
            this.f35475a.add(e0Var);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public j0(T t11) {
        this.f35475a = new LinkedHashSet(1);
        this.f35476b = new LinkedHashSet(1);
        this.f35477c = new Handler(Looper.getMainLooper());
        this.f35478d = null;
        i(new h0<>(t11));
    }

    j0(Callable<h0<T>> callable, boolean z11) {
        this.f35475a = new LinkedHashSet(1);
        this.f35476b = new LinkedHashSet(1);
        this.f35477c = new Handler(Looper.getMainLooper());
        this.f35478d = null;
        if (z11) {
            try {
                i(callable.call());
                return;
            } catch (Throwable th2) {
                i(new h0<>(th2));
                return;
            }
        }
        f35474e.execute(new a(this, callable));
    }
}
