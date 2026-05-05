package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16052a;

    public cc(Context context) {
        kq.q.l(context);
        this.f16052a = context;
    }

    public static final void i(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    public static final boolean j(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    private final void k(pd pdVar, Runnable runnable) {
        pdVar.b().t(new yb(this, pdVar, runnable));
    }

    public final void a() {
        Log.v("FA", this.f16052a.getClass().getSimpleName().concat(" is starting up."));
    }

    public final void b() {
        Log.v("FA", this.f16052a.getClass().getSimpleName().concat(" is shutting down."));
    }

    public final int c(final Intent intent, int i11, final int i12) {
        if (intent == null) {
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Context context = this.f16052a;
        w6 w6VarO = w6.O(context, null, null);
        final p5 p5VarA = w6VarO.a();
        String action = intent.getAction();
        w6VarO.c();
        p5VarA.w().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i12), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            k(pd.F(context), new Runnable() { // from class: com.google.android.gms.measurement.internal.bc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f15946a.f(i12, p5VarA, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder d(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new y7(pd.F(this.f16052a), null);
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    public final boolean e(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) kq.q.l(string);
            pd pdVarF = pd.F(this.f16052a);
            final p5 p5VarA = pdVarF.a();
            pdVarF.c();
            p5VarA.w().b("Local AppMeasurementJobService called. action", str);
            k(pdVarF, new Runnable() { // from class: com.google.android.gms.measurement.internal.zb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f16962a.g(p5VarA, jobParameters);
                }
            });
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        com.google.android.gms.internal.measurement.u3.p(this.f16052a, null).F(new Runnable() { // from class: com.google.android.gms.measurement.internal.ac
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f15890a.h(jobParameters);
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void f(int i11, p5 p5Var, Intent intent) {
        Context context = this.f16052a;
        mr.d0 d0Var = (mr.d0) context;
        if (d0Var.a(i11)) {
            p5Var.w().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i11));
            w6.O(context, null, null).a().w().a("Completed wakeful intent.");
            d0Var.b(intent);
        }
    }

    final /* synthetic */ void g(p5 p5Var, JobParameters jobParameters) {
        p5Var.w().a("AppMeasurementJobService processed last upload request.");
        ((mr.d0) this.f16052a).c(jobParameters, false);
    }

    final /* synthetic */ void h(JobParameters jobParameters) {
        Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((mr.d0) this.f16052a).c(jobParameters, false);
    }
}
