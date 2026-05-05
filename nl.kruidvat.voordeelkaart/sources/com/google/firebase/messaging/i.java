package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.firebase.messaging.g1;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: EnhancedIntentService.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Binder f19752b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19754d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ExecutorService f19751a = o.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f19753c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19755e = 0;

    /* JADX INFO: compiled from: EnhancedIntentService.java */
    class a implements g1.a {
        a() {
        }

        @Override // com.google.firebase.messaging.g1.a
        public sr.j<Void> a(Intent intent) {
            return i.this.h(intent);
        }
    }

    public static /* synthetic */ void a(i iVar, Intent intent, sr.k kVar) {
        iVar.getClass();
        try {
            iVar.f(intent);
        } finally {
            kVar.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Intent intent) {
        if (intent != null) {
            e1.c(intent);
        }
        synchronized (this.f19753c) {
            try {
                int i11 = this.f19755e - 1;
                this.f19755e = i11;
                if (i11 == 0) {
                    i(this.f19754d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public sr.j<Void> h(final Intent intent) {
        if (g(intent)) {
            return sr.m.f(null);
        }
        final sr.k kVar = new sr.k();
        this.f19751a.execute(new Runnable() { // from class: com.google.firebase.messaging.h
            @Override // java.lang.Runnable
            public final void run() {
                i.a(this.f19747a, intent, kVar);
            }
        });
        return kVar.a();
    }

    public abstract void f(Intent intent);

    public boolean g(Intent intent) {
        return false;
    }

    boolean i(int i11) {
        return stopSelfResult(i11);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.f19752b == null) {
                this.f19752b = new g1(new a());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f19752b;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f19751a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i11, int i12) {
        synchronized (this.f19753c) {
            this.f19754d = i12;
            this.f19755e++;
        }
        Intent intentE = e(intent);
        if (intentE == null) {
            d(intent);
            return 2;
        }
        sr.j<Void> jVarH = h(intentE);
        if (jVarH.o()) {
            d(intent);
            return 2;
        }
        jVarH.c(new androidx.privacysandbox.ads.adservices.measurement.g(), new sr.e() { // from class: com.google.firebase.messaging.g
            @Override // sr.e
            public final void a(sr.j jVar) {
                this.f19744a.d(intent);
            }
        });
        return 3;
    }

    protected Intent e(Intent intent) {
        return intent;
    }
}
