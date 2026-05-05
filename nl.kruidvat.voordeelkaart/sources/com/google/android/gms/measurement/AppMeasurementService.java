package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.internal.cc;
import mr.d0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementService extends Service implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cc f15859a;

    private final cc d() {
        if (this.f15859a == null) {
            this.f15859a = new cc(this);
        }
        return this.f15859a;
    }

    @Override // mr.d0
    public final boolean a(int i11) {
        return stopSelfResult(i11);
    }

    @Override // mr.d0
    public final void b(@NonNull Intent intent) {
        u8.a.b(intent);
    }

    @Override // mr.d0
    public final void c(@NonNull JobParameters jobParameters, boolean z11) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        return d().d(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        d().a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        d().b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(@NonNull Intent intent) {
        d();
        cc.i(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(@NonNull Intent intent, int i11, int i12) {
        d().c(intent, i11, i12);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(@NonNull Intent intent) {
        d();
        cc.j(intent);
        return true;
    }
}
