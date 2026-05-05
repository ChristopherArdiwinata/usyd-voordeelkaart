package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import ra.w;
import sa.a1;
import sa.c1;
import sa.e;
import sa.e1;
import sa.s;
import sa.x;
import sa.y;
import za.WorkGenerationalId;

/* JADX INFO: loaded from: classes3.dex */
public class SystemJobService extends JobService implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8720e = w.i("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e1 f8721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<WorkGenerationalId, JobParameters> f8722b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f8723c = y.c(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a1 f8724d;

    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    static class c {
        static int a(JobParameters jobParameters) {
            return SystemJobService.b(jobParameters.getStopReason());
        }
    }

    private static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    static int b(int i11) {
        switch (i11) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i11;
            default:
                return -512;
        }
    }

    private static WorkGenerationalId c(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // sa.e
    public void e(WorkGenerationalId workGenerationalId, boolean z11) {
        a("onExecuted");
        w.e().a(f8720e, workGenerationalId.getWorkSpecId() + " executed on JobScheduler");
        JobParameters jobParametersRemove = this.f8722b.remove(workGenerationalId);
        this.f8723c.b(workGenerationalId);
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z11);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            e1 e1VarP = e1.p(getApplicationContext());
            this.f8721a = e1VarP;
            s sVarR = e1VarP.r();
            this.f8724d = new c1(sVarR, this.f8721a.v());
            sVarR.e(this);
        } catch (IllegalStateException e11) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e11);
            }
            w.e().k(f8720e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        e1 e1Var = this.f8721a;
        if (e1Var != null) {
            e1Var.r().m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        if (this.f8721a == null) {
            w.e().a(f8720e, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        WorkGenerationalId workGenerationalIdC = c(jobParameters);
        if (workGenerationalIdC == null) {
            w.e().c(f8720e, "WorkSpec id not found!");
            return false;
        }
        if (this.f8722b.containsKey(workGenerationalIdC)) {
            w.e().a(f8720e, "Job is already being executed by SystemJobService: " + workGenerationalIdC);
            return false;
        }
        w.e().a(f8720e, "onStartJob for " + workGenerationalIdC);
        this.f8722b.put(workGenerationalIdC, jobParameters);
        int i11 = Build.VERSION.SDK_INT;
        WorkerParameters.a aVar = new WorkerParameters.a();
        if (a.b(jobParameters) != null) {
            aVar.f8652b = Arrays.asList(a.b(jobParameters));
        }
        if (a.a(jobParameters) != null) {
            aVar.f8651a = Arrays.asList(a.a(jobParameters));
        }
        if (i11 >= 28) {
            aVar.f8653c = b.a(jobParameters);
        }
        this.f8724d.a(this.f8723c.f(workGenerationalIdC), aVar);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        a("onStopJob");
        if (this.f8721a == null) {
            w.e().a(f8720e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        WorkGenerationalId workGenerationalIdC = c(jobParameters);
        if (workGenerationalIdC == null) {
            w.e().c(f8720e, "WorkSpec id not found!");
            return false;
        }
        w.e().a(f8720e, "onStopJob for " + workGenerationalIdC);
        this.f8722b.remove(workGenerationalIdC);
        x xVarB = this.f8723c.b(workGenerationalIdC);
        if (xVarB != null) {
            this.f8724d.b(xVarB, Build.VERSION.SDK_INT >= 31 ? c.a(jobParameters) : -512);
        }
        return !this.f8721a.r().j(workGenerationalIdC.getWorkSpecId());
    }
}
