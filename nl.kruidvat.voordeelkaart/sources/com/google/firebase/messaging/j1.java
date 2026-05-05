package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.firebase.messaging.j1;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WithinAppServiceConnection.java */
/* JADX INFO: loaded from: classes4.dex */
class j1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f19767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f19768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue<a> f19769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g1 f19770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19771f;

    /* JADX INFO: compiled from: WithinAppServiceConnection.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f19772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final sr.k<Void> f19773b = new sr.k<>();

        a(Intent intent) {
            this.f19772a = intent;
        }

        public static /* synthetic */ void b(a aVar) {
            aVar.getClass();
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + aVar.f19772a.getAction() + " finishing.");
            aVar.d();
        }

        void c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.h1
                @Override // java.lang.Runnable
                public final void run() {
                    j1.a.b(this.f19750a);
                }
            }, 20L, TimeUnit.SECONDS);
            e().c(scheduledExecutorService, new sr.e() { // from class: com.google.firebase.messaging.i1
                @Override // sr.e
                public final void a(sr.j jVar) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f19773b.e(null);
        }

        sr.j<Void> e() {
            return this.f19773b.a();
        }
    }

    j1(Context context, String str) {
        this(context, str, a());
    }

    private static ScheduledThreadPoolExecutor a() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new qq.b("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    private void b() {
        while (!this.f19769d.isEmpty()) {
            this.f19769d.poll().d();
        }
    }

    private synchronized void c() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f19769d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                g1 g1Var = this.f19770e;
                if (g1Var == null || !g1Var.isBinderAlive()) {
                    e();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f19770e.b(this.f19769d.poll());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void e() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("binder is dead. start connection? ");
            sb2.append(!this.f19771f);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f19771f) {
            return;
        }
        this.f19771f = true;
        try {
            if (pq.a.b().a(this.f19766a, this.f19767b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e11) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e11);
        }
        this.f19771f = false;
        b();
    }

    synchronized sr.j<Void> d(Intent intent) {
        a aVar;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new a(intent);
            aVar.c(this.f19768c);
            this.f19769d.add(aVar);
            c();
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar.e();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f19771f = false;
            if (iBinder instanceof g1) {
                this.f19770e = (g1) iBinder;
                c();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        c();
    }

    j1(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f19769d = new ArrayDeque();
        this.f19771f = false;
        Context applicationContext = context.getApplicationContext();
        this.f19766a = applicationContext;
        this.f19767b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f19768c = scheduledExecutorService;
    }
}
