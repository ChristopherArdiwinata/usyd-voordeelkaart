package com.modiface.mfecommon.camera;

import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f20673c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AtomicReference<d> f20671a = new AtomicReference<>(d.stop);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LinkedList<b> f20672b = new LinkedList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f20674d = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20675e = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c();
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d f20677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Runnable f20678b;

        public b() {
        }

        public b(d dVar) {
            this.f20677a = dVar;
        }

        public b(d dVar, Runnable runnable) {
            this.f20677a = dVar;
            this.f20678b = runnable;
        }
    }

    public interface c {
        void a();

        void b();
    }

    public enum d {
        start,
        stop
    }

    h(c cVar) {
        this.f20673c = cVar;
    }

    private synchronized void b() {
        if (this.f20675e) {
            return;
        }
        this.f20675e = true;
        this.f20674d.execute(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        boolean z11;
        b first = null;
        while (true) {
            synchronized (this) {
                if (first != null) {
                    try {
                        this.f20672b.pop();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (this.f20672b.size() == 0) {
                    this.f20675e = false;
                    return;
                } else {
                    first = this.f20672b.getFirst();
                    z11 = this.f20672b.size() == 1;
                }
            }
            if (first.f20677a == d.stop) {
                a(first);
            }
            if (z11) {
                a(first);
            }
        }
    }

    public void d() {
        this.f20674d.shutdown();
    }

    public synchronized void e() {
        this.f20672b.add(new b(d.start));
        b();
    }

    public void f() {
        b(null);
    }

    public void g() {
        com.modiface.mfecommon.utils.h.a(this.f20674d.submit(com.modiface.mfecommon.utils.h.f20776b));
    }

    private void a(b bVar) {
        int iOrdinal = bVar.f20677a.ordinal();
        if (iOrdinal == 0) {
            d dVar = this.f20671a.get();
            d dVar2 = d.start;
            if (dVar != dVar2) {
                this.f20673c.b();
                this.f20671a.set(dVar2);
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        d dVar3 = this.f20671a.get();
        d dVar4 = d.stop;
        if (dVar3 != dVar4) {
            this.f20673c.a();
        }
        Runnable runnable = bVar.f20678b;
        if (runnable != null) {
            runnable.run();
        }
        this.f20671a.set(dVar4);
    }

    public synchronized void b(Runnable runnable) {
        this.f20672b.add(new b(d.stop, runnable));
        b();
    }

    public void a(Runnable runnable) {
        this.f20674d.execute(runnable);
    }

    public void a(long j11, TimeUnit timeUnit) throws InterruptedException {
        this.f20674d.awaitTermination(j11, timeUnit);
    }

    public synchronized d a() {
        if (this.f20672b.size() > 0) {
            return this.f20672b.getLast().f20677a;
        }
        return this.f20671a.get();
    }
}
