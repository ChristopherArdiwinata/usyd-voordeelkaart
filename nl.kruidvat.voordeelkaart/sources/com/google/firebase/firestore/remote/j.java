package com.google.firebase.firestore.remote;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.firebase.firestore.remote.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AndroidConnectivityMonitor.java */
/* JADX INFO: loaded from: classes4.dex */
final class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f19498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f19499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<vv.k<m.a>> f19500d = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidConnectivityMonitor.java */
    class c extends ConnectivityManager.NetworkCallback {
        private c() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            j.this.i(true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            j.this.i(false);
        }

        /* synthetic */ c(j jVar, a aVar) {
            this();
        }
    }

    j(Context context) {
        vv.b.c(context != null, "Context must be non-null", new Object[0]);
        this.f19497a = context;
        this.f19498b = (ConnectivityManager) context.getSystemService("connectivity");
        f();
        g();
    }

    private void f() {
        Application application = (Application) this.f19497a.getApplicationContext();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        application.registerActivityLifecycleCallbacks(new a(atomicBoolean));
        application.registerComponentCallbacks(new b(atomicBoolean));
    }

    private void g() {
        a aVar = null;
        if (this.f19498b != null) {
            final c cVar = new c(this, aVar);
            this.f19498b.registerDefaultNetworkCallback(cVar);
            this.f19499c = new Runnable() { // from class: com.google.firebase.firestore.remote.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19493a.f19498b.unregisterNetworkCallback(cVar);
                }
            };
        } else {
            final d dVar = new d(this, aVar);
            this.f19497a.registerReceiver(dVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f19499c = new Runnable() { // from class: com.google.firebase.firestore.remote.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19495a.f19497a.unregisterReceiver(dVar);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f19497a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(boolean z11) {
        synchronized (this.f19500d) {
            try {
                Iterator<vv.k<m.a>> it = this.f19500d.iterator();
                while (it.hasNext()) {
                    it.next().accept(z11 ? m.a.REACHABLE : m.a.UNREACHABLE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.firebase.firestore.remote.m
    public void a(vv.k<m.a> kVar) {
        synchronized (this.f19500d) {
            this.f19500d.add(kVar);
        }
    }

    public void j() {
        vv.r.a("AndroidConnectivityMonitor", "App has entered the foreground.", new Object[0]);
        if (h()) {
            i(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidConnectivityMonitor.java */
    class d extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f19506a;

        private d() {
            this.f19506a = false;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zH = j.this.h();
            if (j.this.h() && !this.f19506a) {
                j.this.i(true);
            } else if (!zH && this.f19506a) {
                j.this.i(false);
            }
            this.f19506a = zH;
        }

        /* synthetic */ d(j jVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: AndroidConnectivityMonitor.java */
    class b implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f19503a;

        b(AtomicBoolean atomicBoolean) {
            this.f19503a = atomicBoolean;
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i11) {
            if (i11 == 20) {
                this.f19503a.set(true);
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NonNull Configuration configuration) {
        }
    }

    /* JADX INFO: compiled from: AndroidConnectivityMonitor.java */
    class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f19501a;

        a(AtomicBoolean atomicBoolean) {
            this.f19501a = atomicBoolean;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
            if (this.f19501a.compareAndSet(true, false)) {
                j.this.j();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
            if (this.f19501a.compareAndSet(true, false)) {
                j.this.j();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            if (this.f19501a.compareAndSet(true, false)) {
                j.this.j();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }
    }
}
