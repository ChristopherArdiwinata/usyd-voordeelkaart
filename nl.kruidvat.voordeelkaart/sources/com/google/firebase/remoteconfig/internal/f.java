package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ConfigCacheClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, f> f20084d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f20085e = new androidx.privacysandbox.ads.adservices.measurement.g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f20086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f20087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private sr.j<g> f20088c = null;

    /* JADX INFO: compiled from: ConfigCacheClient.java */
    private static class b<TResult> implements sr.g<TResult>, sr.f, sr.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f20089a;

        private b() {
            this.f20089a = new CountDownLatch(1);
        }

        @Override // sr.g
        public void a(TResult tresult) {
            this.f20089a.countDown();
        }

        @Override // sr.d
        public void b() {
            this.f20089a.countDown();
        }

        public boolean c(long j11, TimeUnit timeUnit) throws InterruptedException {
            return this.f20089a.await(j11, timeUnit);
        }

        @Override // sr.f
        public void d(@NonNull Exception exc) {
            this.f20089a.countDown();
        }
    }

    private f(Executor executor, u uVar) {
        this.f20086a = executor;
        this.f20087b = uVar;
    }

    public static /* synthetic */ sr.j a(f fVar, boolean z11, g gVar, Void r32) {
        if (z11) {
            fVar.k(gVar);
        } else {
            fVar.getClass();
        }
        return sr.m.f(gVar);
    }

    private static <TResult> TResult c(sr.j<TResult> jVar, long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        b bVar = new b();
        Executor executor = f20085e;
        jVar.g(executor, bVar);
        jVar.e(executor, bVar);
        jVar.a(executor, bVar);
        if (!bVar.c(j11, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (jVar.p()) {
            return jVar.l();
        }
        throw new ExecutionException(jVar.k());
    }

    public static synchronized f h(Executor executor, u uVar) {
        String strB;
        Map<String, f> map;
        try {
            strB = uVar.b();
            map = f20084d;
            if (!map.containsKey(strB)) {
                map.put(strB, new f(executor, uVar));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return map.get(strB);
    }

    private synchronized void k(g gVar) {
        this.f20088c = sr.m.f(gVar);
    }

    public void d() {
        synchronized (this) {
            this.f20088c = sr.m.f(null);
        }
        this.f20087b.a();
    }

    public synchronized sr.j<g> e() {
        try {
            sr.j<g> jVar = this.f20088c;
            if (jVar == null || (jVar.o() && !this.f20088c.p())) {
                Executor executor = this.f20086a;
                final u uVar = this.f20087b;
                Objects.requireNonNull(uVar);
                this.f20088c = sr.m.c(executor, new Callable() { // from class: com.google.firebase.remoteconfig.internal.c
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return uVar.d();
                    }
                });
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f20088c;
    }

    public g f() {
        return g(5L);
    }

    g g(long j11) {
        synchronized (this) {
            try {
                sr.j<g> jVar = this.f20088c;
                if (jVar != null && jVar.p()) {
                    return this.f20088c.l();
                }
                try {
                    return (g) c(e(), j11, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e11) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e11);
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public sr.j<g> i(g gVar) {
        return j(gVar, true);
    }

    public sr.j<g> j(final g gVar, final boolean z11) {
        return sr.m.c(this.f20086a, new Callable() { // from class: com.google.firebase.remoteconfig.internal.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f20079a.f20087b.e(gVar);
            }
        }).q(this.f20086a, new sr.i() { // from class: com.google.firebase.remoteconfig.internal.e
            @Override // sr.i
            public final sr.j a(Object obj) {
                return f.a(this.f20081a, z11, gVar, (Void) obj);
            }
        });
    }
}
