package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static l f15019e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f15021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f15022c = new g(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15023d = 1;

    l(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f15021b = scheduledExecutorService;
        this.f15020a = context.getApplicationContext();
    }

    public static synchronized l b(Context context) {
        try {
            if (f15019e == null) {
                wq.e.a();
                f15019e = new l(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new qq.b("MessengerIpcClient"))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15019e;
    }

    private final synchronized int f() {
        int i11;
        i11 = this.f15023d;
        this.f15023d = i11 + 1;
        return i11;
    }

    private final synchronized sr.j g(j jVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(jVar.toString()));
            }
            if (!this.f15022c.g(jVar)) {
                g gVar = new g(this, null);
                this.f15022c = gVar;
                gVar.g(jVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jVar.f15016b.a();
    }

    public final sr.j c(int i11, Bundle bundle) {
        return g(new i(f(), i11, bundle));
    }

    public final sr.j d(int i11, Bundle bundle) {
        return g(new k(f(), i11, bundle));
    }
}
