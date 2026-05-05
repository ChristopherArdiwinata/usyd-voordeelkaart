package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: TopicsSubscriber.java */
/* JADX INFO: loaded from: classes4.dex */
class b1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f19700i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f19702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f19703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f19704d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f19706f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final z0 f19708h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, ArrayDeque<sr.k<Void>>> f19705e = new f2.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19707g = false;

    private b1(FirebaseMessaging firebaseMessaging, i0 i0Var, z0 z0Var, d0 d0Var, Context context, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f19704d = firebaseMessaging;
        this.f19702b = i0Var;
        this.f19708h = z0Var;
        this.f19703c = d0Var;
        this.f19701a = context;
        this.f19706f = scheduledExecutorService;
    }

    public static /* synthetic */ b1 a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, i0 i0Var, d0 d0Var) {
        return new b1(firebaseMessaging, i0Var, z0.a(context, scheduledExecutorService), d0Var, context, scheduledExecutorService);
    }

    private static <T> void b(sr.j<T> jVar) throws IOException {
        try {
            sr.m.b(jVar, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e11) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e11);
        } catch (ExecutionException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e12);
            }
            throw ((RuntimeException) cause);
        }
    }

    private void c(String str) throws IOException {
        b(this.f19703c.l(this.f19704d.k(), str));
    }

    private void d(String str) throws IOException {
        b(this.f19703c.m(this.f19704d.k(), str));
    }

    static sr.j<b1> e(final FirebaseMessaging firebaseMessaging, final i0 i0Var, final d0 d0Var, final Context context, @NonNull final ScheduledExecutorService scheduledExecutorService) {
        return sr.m.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.a1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return b1.a(context, scheduledExecutorService, firebaseMessaging, i0Var, d0Var);
            }
        });
    }

    static boolean g() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    private void i(y0 y0Var) {
        synchronized (this.f19705e) {
            try {
                String strE = y0Var.e();
                if (this.f19705e.containsKey(strE)) {
                    ArrayDeque<sr.k<Void>> arrayDeque = this.f19705e.get(strE);
                    sr.k<Void> kVarPoll = arrayDeque.poll();
                    if (kVarPoll != null) {
                        kVarPoll.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f19705e.remove(strE);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void m() {
        if (h()) {
            return;
        }
        p(0L);
    }

    boolean f() {
        return this.f19708h.b() != null;
    }

    synchronized boolean h() {
        return this.f19707g;
    }

    boolean j(y0 y0Var) throws IOException {
        try {
            String strB = y0Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    d(y0Var.c());
                    if (!g()) {
                        return true;
                    }
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + y0Var.c() + " succeeded.");
                    return true;
                }
            } else if (strB.equals(m20.a.f49005b)) {
                c(y0Var.c());
                if (!g()) {
                    return true;
                }
                Log.d("FirebaseMessaging", "Subscribe to topic: " + y0Var.c() + " succeeded.");
                return true;
            }
            if (!g()) {
                return true;
            }
            Log.d("FirebaseMessaging", "Unknown topic operation" + y0Var + ".");
            return true;
        } catch (IOException e11) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e11.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e11.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e11.getMessage())) {
                if (e11.getMessage() != null) {
                    throw e11;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e11.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void k(Runnable runnable, long j11) {
        this.f19706f.schedule(runnable, j11, TimeUnit.SECONDS);
    }

    synchronized void l(boolean z11) {
        this.f19707g = z11;
    }

    void n() {
        if (f()) {
            m();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (g() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean o() throws java.io.IOException {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.z0 r0 = r2.f19708h     // Catch: java.lang.Throwable -> L17
            com.google.firebase.messaging.y0 r0 = r0.b()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L1c
            boolean r0 = g()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L19
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "topic sync succeeded"
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L2e
        L19:
            r0 = 1
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return r0
        L1c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            boolean r1 = r2.j(r0)
            if (r1 != 0) goto L25
            r0 = 0
            return r0
        L25:
            com.google.firebase.messaging.z0 r1 = r2.f19708h
            r1.d(r0)
            r2.i(r0)
            goto L0
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.b1.o():boolean");
    }

    void p(long j11) {
        k(new c1(this, this.f19701a, this.f19702b, Math.min(Math.max(30L, 2 * j11), f19700i)), j11);
        l(true);
    }
}
