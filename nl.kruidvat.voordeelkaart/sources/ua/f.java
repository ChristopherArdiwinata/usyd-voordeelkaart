package ua;

import ab.k;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.core.util.Consumer;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ra.f0;
import ra.o0;
import ra.w;
import sa.u;
import za.SystemIdInfo;
import za.WorkGenerationalId;
import za.i0;
import za.j0;
import za.p1;
import za.v;

/* JADX INFO: compiled from: SystemJobScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f75592f = w.i("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f75593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JobScheduler f75594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f75595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WorkDatabase f75596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.work.a f75597e;

    public f(Context context, WorkDatabase workDatabase, androidx.work.a aVar) {
        this(context, workDatabase, aVar, c.c(context), new d(context, aVar.getClock(), aVar.getIsMarkingJobsAsImportantWhileForeground()));
    }

    public static void b(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.c(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listG.iterator();
        while (it.hasNext()) {
            e(jobScheduler, it.next().getId());
        }
    }

    private static void e(JobScheduler jobScheduler, int i11) {
        try {
            jobScheduler.cancel(i11);
        } catch (Throwable th2) {
            w.e().d(f75592f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i11)), th2);
        }
    }

    private static List<Integer> f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            WorkGenerationalId workGenerationalIdH = h(jobInfo);
            if (workGenerationalIdH != null && str.equals(workGenerationalIdH.getWorkSpecId())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    static List<JobInfo> g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listB = c.b(jobScheduler);
        if (listB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listB.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listB) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static WorkGenerationalId h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, WorkDatabase workDatabase) {
        JobScheduler jobSchedulerC = c.c(context);
        List<JobInfo> listG = g(context, jobSchedulerC);
        List<String> listB = workDatabase.T().b();
        boolean z11 = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                WorkGenerationalId workGenerationalIdH = h(jobInfo);
                if (workGenerationalIdH != null) {
                    hashSet.add(workGenerationalIdH.getWorkSpecId());
                } else {
                    e(jobSchedulerC, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains(it.next())) {
                w.e().a(f75592f, "Reconciling jobs");
                z11 = true;
                break;
            }
        }
        if (!z11) {
            return z11;
        }
        workDatabase.h();
        try {
            j0 j0VarW = workDatabase.W();
            Iterator<String> it2 = listB.iterator();
            while (it2.hasNext()) {
                j0VarW.q(it2.next(), -1L);
            }
            workDatabase.P();
            workDatabase.p();
            return z11;
        } catch (Throwable th2) {
            workDatabase.p();
            throw th2;
        }
    }

    @Override // sa.u
    public void a(String str) {
        List<Integer> listF = f(this.f75593a, this.f75594b, str);
        if (listF == null || listF.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listF.iterator();
        while (it.hasNext()) {
            e(this.f75594b, it.next().intValue());
        }
        this.f75596d.T().e(str);
    }

    @Override // sa.u
    public boolean c() {
        return true;
    }

    @Override // sa.u
    public void d(i0... i0VarArr) {
        k kVar = new k(this.f75596d);
        for (i0 i0Var : i0VarArr) {
            this.f75596d.h();
            try {
                i0 i0VarI = this.f75596d.W().i(i0Var.id);
                if (i0VarI == null) {
                    w.e().k(f75592f, "Skipping scheduling " + i0Var.id + " because it's no longer in the DB");
                    this.f75596d.P();
                } else if (i0VarI.state != o0.c.ENQUEUED) {
                    w.e().k(f75592f, "Skipping scheduling " + i0Var.id + " because it is no longer enqueued");
                    this.f75596d.P();
                } else {
                    WorkGenerationalId workGenerationalIdA = p1.a(i0Var);
                    SystemIdInfo systemIdInfoC = this.f75596d.T().c(workGenerationalIdA);
                    int iB = systemIdInfoC != null ? systemIdInfoC.systemId : kVar.b(this.f75597e.getMinJobSchedulerId(), this.f75597e.getMaxJobSchedulerId());
                    if (systemIdInfoC == null) {
                        this.f75596d.T().d(v.a(workGenerationalIdA, iB));
                    }
                    j(i0Var, iB);
                    this.f75596d.P();
                }
            } finally {
                this.f75596d.p();
            }
        }
    }

    public void j(i0 i0Var, int i11) {
        JobInfo jobInfoA = this.f75595c.a(i0Var, i11);
        w wVarE = w.e();
        String str = f75592f;
        wVarE.a(str, "Scheduling work ID " + i0Var.id + "Job ID " + i11);
        try {
            if (this.f75594b.schedule(jobInfoA) == 0) {
                w.e().k(str, "Unable to schedule work ID " + i0Var.id);
                if (i0Var.expedited && i0Var.outOfQuotaPolicy == f0.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    i0Var.expedited = false;
                    w.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", i0Var.id));
                    j(i0Var, i11);
                }
            }
        } catch (IllegalStateException e11) {
            String strA = c.a(this.f75593a, this.f75596d, this.f75597e);
            w.e().c(f75592f, strA);
            IllegalStateException illegalStateException = new IllegalStateException(strA, e11);
            Consumer<Throwable> consumerL = this.f75597e.l();
            if (consumerL == null) {
                throw illegalStateException;
            }
            consumerL.accept(illegalStateException);
        } catch (Throwable th2) {
            w.e().d(f75592f, "Unable to schedule " + i0Var, th2);
        }
    }

    public f(Context context, WorkDatabase workDatabase, androidx.work.a aVar, JobScheduler jobScheduler, d dVar) {
        this.f75593a = context;
        this.f75594b = jobScheduler;
        this.f75595c = dVar;
        this.f75596d = workDatabase;
        this.f75597e = aVar;
    }
}
