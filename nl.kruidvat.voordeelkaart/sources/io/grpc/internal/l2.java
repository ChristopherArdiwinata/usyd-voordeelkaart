package io.grpc.internal;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SharedResourceHolder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l2 f39297d = new l2(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IdentityHashMap<d<?>, c> f39298a = new IdentityHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f39299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScheduledExecutorService f39300c;

    /* JADX INFO: compiled from: SharedResourceHolder.java */
    class a implements e {
        a() {
        }

        @Override // io.grpc.internal.l2.e
        public ScheduledExecutorService a() {
            return Executors.newSingleThreadScheduledExecutor(r0.j("grpc-shared-destroyer-%d", true));
        }
    }

    /* JADX INFO: compiled from: SharedResourceHolder.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f39301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f39302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f39303c;

        b(c cVar, d dVar, Object obj) {
            this.f39301a = cVar;
            this.f39302b = dVar;
            this.f39303c = obj;
        }

        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public void run() {
            synchronized (l2.this) {
                try {
                    if (this.f39301a.f39306b == 0) {
                        try {
                            this.f39302b.b(this.f39303c);
                            l2.this.f39298a.remove(this.f39302b);
                            if (l2.this.f39298a.isEmpty()) {
                                l2.this.f39300c.shutdown();
                                l2.this.f39300c = null;
                            }
                        } catch (Throwable th2) {
                            l2.this.f39298a.remove(this.f39302b);
                            if (l2.this.f39298a.isEmpty()) {
                                l2.this.f39300c.shutdown();
                                l2.this.f39300c = null;
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: SharedResourceHolder.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f39305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f39306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ScheduledFuture<?> f39307c;

        c(Object obj) {
            this.f39305a = obj;
        }
    }

    /* JADX INFO: compiled from: SharedResourceHolder.java */
    public interface d<T> {
        T a();

        void b(T t11);
    }

    /* JADX INFO: compiled from: SharedResourceHolder.java */
    interface e {
        ScheduledExecutorService a();
    }

    l2(e eVar) {
        this.f39299b = eVar;
    }

    public static <T> T d(d<T> dVar) {
        return (T) f39297d.e(dVar);
    }

    public static <T> T f(d<T> dVar, T t11) {
        return (T) f39297d.g(dVar, t11);
    }

    synchronized <T> T e(d<T> dVar) {
        c cVar;
        try {
            cVar = this.f39298a.get(dVar);
            if (cVar == null) {
                cVar = new c(dVar.a());
                this.f39298a.put(dVar, cVar);
            }
            ScheduledFuture<?> scheduledFuture = cVar.f39307c;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                cVar.f39307c = null;
            }
            cVar.f39306b++;
        } catch (Throwable th2) {
            throw th2;
        }
        return (T) cVar.f39305a;
    }

    synchronized <T> T g(d<T> dVar, T t11) {
        try {
            c cVar = this.f39298a.get(dVar);
            if (cVar == null) {
                throw new IllegalArgumentException("No cached instance found for " + dVar);
            }
            ct.o.e(t11 == cVar.f39305a, "Releasing the wrong instance");
            ct.o.u(cVar.f39306b > 0, "Refcount has already reached zero");
            int i11 = cVar.f39306b - 1;
            cVar.f39306b = i11;
            if (i11 == 0) {
                ct.o.u(cVar.f39307c == null, "Destroy task already scheduled");
                if (this.f39300c == null) {
                    this.f39300c = this.f39299b.a();
                }
                cVar.f39307c = this.f39300c.schedule(new d1(new b(cVar, dVar, t11)), 1L, TimeUnit.SECONDS);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return null;
    }
}
