package com.google.android.gms.measurement;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.internal.cc;
import mr.d0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementJobService extends JobService implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cc f15857a;

    private final cc d() {
        if (this.f15857a == null) {
            this.f15857a = new cc(this);
        }
        return this.f15857a;
    }

    @Override // mr.d0
    public final boolean a(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // mr.d0
    public final void c(@NonNull JobParameters jobParameters, boolean z11) {
        jobFinished(jobParameters, false);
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

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull JobParameters jobParameters) {
        d().e(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(@NonNull Intent intent) {
        d();
        cc.j(intent);
        return true;
    }

    @Override // mr.d0
    public final void b(@NonNull Intent intent) {
    }
}
