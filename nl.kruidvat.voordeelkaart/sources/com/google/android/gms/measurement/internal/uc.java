package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class uc extends ad {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AlarmManager f16721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x f16722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f16723f;

    protected uc(pd pdVar) {
        super(pdVar);
        this.f16721d = (AlarmManager) this.f16952a.d().getSystemService("alarm");
    }

    private final x o() {
        if (this.f16722e == null) {
            this.f16722e = new tc(this, this.f16779b.g0());
        }
        return this.f16722e;
    }

    private final void p() {
        JobScheduler jobScheduler = (JobScheduler) this.f16952a.d().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(q());
        }
    }

    private final int q() {
        if (this.f16723f == null) {
            this.f16723f = Integer.valueOf("measurement".concat(String.valueOf(this.f16952a.d().getPackageName())).hashCode());
        }
        return this.f16723f.intValue();
    }

    private final PendingIntent r() {
        Context contextD = this.f16952a.d();
        return PendingIntent.getBroadcast(contextD, 0, new Intent().setClassName(contextD, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.j1.f15440a);
    }

    @Override // com.google.android.gms.measurement.internal.ad
    protected final boolean l() {
        AlarmManager alarmManager = this.f16721d;
        if (alarmManager != null) {
            alarmManager.cancel(r());
        }
        p();
        return false;
    }

    public final void m(long j11) {
        j();
        w6 w6Var = this.f16952a;
        w6Var.c();
        Context contextD = w6Var.d();
        if (!yd.j0(contextD)) {
            w6Var.a().v().a("Receiver not registered/enabled");
        }
        if (!yd.E(contextD, false)) {
            w6Var.a().v().a("Service not registered/enabled");
        }
        n();
        w6Var.a().w().b("Scheduling upload, millis", Long.valueOf(j11));
        w6Var.e().c();
        w6Var.w();
        if (j11 < Math.max(0L, ((Long) c5.M.b(null)).longValue()) && !o().c()) {
            o().b(j11);
        }
        w6Var.c();
        Context contextD2 = w6Var.d();
        ComponentName componentName = new ComponentName(contextD2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iQ = q();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.internal.measurement.k1.a(contextD2, new JobInfo.Builder(iQ, componentName).setMinimumLatency(j11).setOverrideDeadline(j11 + j11).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    public final void n() {
        j();
        this.f16952a.a().w().a("Unscheduling upload");
        AlarmManager alarmManager = this.f16721d;
        if (alarmManager != null) {
            alarmManager.cancel(r());
        }
        o().d();
        p();
    }
}
