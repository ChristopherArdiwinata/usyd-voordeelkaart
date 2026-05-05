package com.google.android.gms.measurement.internal;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ca extends e5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JobScheduler f16047c;

    public ca(w6 w6Var) {
        super(w6Var);
    }

    @Override // com.google.android.gms.measurement.internal.e5
    protected final boolean m() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.e5
    protected final void n() {
        this.f16047c = (JobScheduler) this.f16952a.d().getSystemService("jobscheduler");
    }

    public final void o(long j11) {
        j();
        h();
        JobScheduler jobScheduler = this.f16047c;
        if (jobScheduler != null && jobScheduler.getPendingJob(p()) != null) {
            this.f16952a.a().w().a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        com.google.android.gms.internal.measurement.j7 j7VarQ = q();
        if (j7VarQ != com.google.android.gms.internal.measurement.j7.CLIENT_UPLOAD_ELIGIBLE) {
            this.f16952a.a().w().b("[sgtm] Not eligible for Scion upload", j7VarQ.name());
            return;
        }
        w6 w6Var = this.f16952a;
        w6Var.a().w().b("[sgtm] Scheduling Scion upload, millis", Long.valueOf(j11));
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        w6Var.a().w().b("[sgtm] Scion upload job scheduled with result", ((JobScheduler) kq.q.l(this.f16047c)).schedule(new JobInfo.Builder(p(), new ComponentName(w6Var.d(), "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j11).setOverrideDeadline(j11 + j11).setExtras(persistableBundle).build()) == 1 ? "SUCCESS" : "FAILURE");
    }

    final int p() {
        return "measurement-client".concat(String.valueOf(this.f16952a.d().getPackageName())).hashCode();
    }

    final com.google.android.gms.internal.measurement.j7 q() {
        j();
        h();
        if (this.f16047c == null) {
            return com.google.android.gms.internal.measurement.j7.MISSING_JOB_SCHEDULER;
        }
        w6 w6Var = this.f16952a;
        if (!w6Var.w().P()) {
            return com.google.android.gms.internal.measurement.j7.NOT_ENABLED_IN_MANIFEST;
        }
        w6 w6Var2 = this.f16952a;
        return w6Var2.L().u() >= 119000 ? !yd.F(w6Var.d(), "com.google.android.gms.measurement.AppMeasurementJobService") ? com.google.android.gms.internal.measurement.j7.MEASUREMENT_SERVICE_NOT_ENABLED : !w6Var2.J().y() ? com.google.android.gms.internal.measurement.j7.NON_PLAY_MODE : com.google.android.gms.internal.measurement.j7.CLIENT_UPLOAD_ELIGIBLE : com.google.android.gms.internal.measurement.j7.SDK_TOO_OLD;
    }
}
