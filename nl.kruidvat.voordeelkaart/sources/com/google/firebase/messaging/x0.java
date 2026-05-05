package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SyncTask.java */
/* JADX INFO: loaded from: classes4.dex */
class x0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f19822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FirebaseMessaging f19823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ExecutorService f19824d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new qq.b("firebase-iid-executor"));

    /* JADX INFO: compiled from: SyncTask.java */
    static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private x0 f19825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f19826b;

        public a(x0 x0Var) {
            this.f19825a = x0Var;
        }

        public void a() {
            if (x0.c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            x0 x0Var = this.f19825a;
            if (x0Var != null) {
                Context contextB = x0Var.b();
                this.f19826b = contextB;
                contextB.registerReceiver(this, intentFilter);
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            x0 x0Var = this.f19825a;
            if (x0Var != null && x0Var.d()) {
                if (x0.c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f19825a.f19823c.l(this.f19825a, 0L);
                Context context2 = this.f19826b;
                if (context2 != null) {
                    context2.unregisterReceiver(this);
                }
                this.f19825a = null;
            }
        }
    }

    public x0(FirebaseMessaging firebaseMessaging, long j11) {
        this.f19823c = firebaseMessaging;
        this.f19821a = j11;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f19822b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    Context b() {
        return this.f19823c.m();
    }

    boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    boolean e() throws IOException {
        try {
            if (this.f19823c.k() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e11) {
            if (!d0.h(e11.getMessage())) {
                if (e11.getMessage() != null) {
                    throw e11;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e11.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (t0.b().e(b())) {
            this.f19822b.acquire();
        }
        try {
            try {
                this.f19823c.y(true);
                if (!this.f19823c.x()) {
                    this.f19823c.y(false);
                    if (!t0.b().e(b())) {
                        return;
                    }
                } else if (!t0.b().d(b()) || d()) {
                    if (e()) {
                        this.f19823c.y(false);
                    } else {
                        this.f19823c.C(this.f19821a);
                    }
                    if (!t0.b().e(b())) {
                        return;
                    }
                } else {
                    new a(this).a();
                    if (!t0.b().e(b())) {
                        return;
                    }
                }
                this.f19822b.release();
            } catch (IOException e11) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e11.getMessage() + ". Won't retry the operation.");
                this.f19823c.y(false);
                if (t0.b().e(b())) {
                    this.f19822b.release();
                }
            }
        } catch (Throwable th2) {
            if (t0.b().e(b())) {
                this.f19822b.release();
            }
            throw th2;
        }
    }
}
