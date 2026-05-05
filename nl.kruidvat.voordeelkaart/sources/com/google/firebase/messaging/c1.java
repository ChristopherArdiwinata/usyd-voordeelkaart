package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: TopicsSyncTask.java */
/* JADX INFO: loaded from: classes4.dex */
class c1 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f19710f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Boolean f19711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Boolean f19712h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f19714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PowerManager.WakeLock f19715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b1 f19716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f19717e;

    /* JADX INFO: compiled from: TopicsSyncTask.java */
    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c1 f19718a;

        public a(c1 c1Var) {
            this.f19718a = c1Var;
        }

        public void a() {
            if (c1.j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            c1.this.f19713a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                c1 c1Var = this.f19718a;
                if (c1Var == null) {
                    return;
                }
                if (c1Var.i()) {
                    if (c1.j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f19718a.f19716d.k(this.f19718a, 0L);
                    context.unregisterReceiver(this);
                    this.f19718a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    c1(b1 b1Var, Context context, i0 i0Var, long j11) {
        this.f19716d = b1Var;
        this.f19713a = context;
        this.f19717e = j11;
        this.f19714b = i0Var;
        this.f19715c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static String e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (f19710f) {
            try {
                Boolean bool = f19712h;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f19712h = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z11 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z11 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", e(str));
        }
        return z11;
    }

    private static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (f19710f) {
            try {
                Boolean bool = f19711g;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f19711g = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean i() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.content.Context r0 = r2.f19713a     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> L12
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L12
            goto L15
        L12:
            r0 = move-exception
            goto L22
        L14:
            r0 = 0
        L15:
            if (r0 == 0) goto L1f
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            monitor-exit(r2)
            return r0
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.c1.i():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (h(this.f19713a)) {
            this.f19715c.acquire(e.f19731a);
        }
        try {
            try {
                try {
                    this.f19716d.l(true);
                    if (!this.f19714b.g()) {
                        this.f19716d.l(false);
                        if (h(this.f19713a)) {
                            try {
                                this.f19715c.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (!f(this.f19713a) || i()) {
                        if (this.f19716d.o()) {
                            this.f19716d.l(false);
                        } else {
                            this.f19716d.p(this.f19717e);
                        }
                        if (h(this.f19713a)) {
                            this.f19715c.release();
                            return;
                        }
                        return;
                    }
                    new a(this).a();
                    if (h(this.f19713a)) {
                        try {
                            this.f19715c.release();
                        } catch (RuntimeException unused2) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                } catch (Throwable th2) {
                    if (h(this.f19713a)) {
                        try {
                            this.f19715c.release();
                        } catch (RuntimeException unused3) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                    throw th2;
                }
            } catch (IOException e11) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e11.getMessage());
                this.f19716d.l(false);
                if (h(this.f19713a)) {
                    this.f19715c.release();
                }
            }
        } catch (RuntimeException unused4) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
