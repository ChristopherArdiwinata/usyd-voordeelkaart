package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.o;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: ActiveResources.java */
/* JADX INFO: loaded from: classes3.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f14100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<jn.e, c> f14101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<o<?>> f14102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o.a f14103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f14104f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActiveResources.java */
    class ThreadFactoryC0230a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActiveResources.java */
        class RunnableC0231a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f14105a;

            RunnableC0231a(Runnable runnable) {
                this.f14105a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f14105a.run();
            }
        }

        ThreadFactoryC0230a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0231a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    static final class c extends WeakReference<o<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final jn.e f14108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f14109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ln.c<?> f14110c;

        c(@NonNull jn.e eVar, @NonNull o<?> oVar, @NonNull ReferenceQueue<? super o<?>> referenceQueue, boolean z11) {
            super(oVar, referenceQueue);
            this.f14108a = (jn.e) fo.k.e(eVar);
            this.f14110c = (oVar.f() && z11) ? (ln.c) fo.k.e(oVar.e()) : null;
            this.f14109b = oVar.f();
        }

        void a() {
            this.f14110c = null;
            clear();
        }
    }

    a(boolean z11) {
        this(z11, Executors.newSingleThreadExecutor(new ThreadFactoryC0230a()));
    }

    synchronized void a(jn.e eVar, o<?> oVar) {
        c cVarPut = this.f14101c.put(eVar, new c(eVar, oVar, this.f14102d, this.f14099a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    void b() {
        while (!this.f14104f) {
            try {
                c((c) this.f14102d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(@NonNull c cVar) {
        ln.c<?> cVar2;
        synchronized (this) {
            this.f14101c.remove(cVar.f14108a);
            if (cVar.f14109b && (cVar2 = cVar.f14110c) != null) {
                this.f14103e.b(cVar.f14108a, new o<>(cVar2, true, false, cVar.f14108a, this.f14103e));
            }
        }
    }

    synchronized void d(jn.e eVar) {
        c cVarRemove = this.f14101c.remove(eVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    synchronized o<?> e(jn.e eVar) {
        c cVar = this.f14101c.get(eVar);
        if (cVar == null) {
            return null;
        }
        o<?> oVar = cVar.get();
        if (oVar == null) {
            c(cVar);
        }
        return oVar;
    }

    void f(o.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f14103e = aVar;
            }
        }
    }

    a(boolean z11, Executor executor) {
        this.f14101c = new HashMap();
        this.f14102d = new ReferenceQueue<>();
        this.f14099a = z11;
        this.f14100b = executor;
        executor.execute(new b());
    }
}
