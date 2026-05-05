package wp;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.adjust.sdk.Constants;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: JobInfoScheduler.java */
/* JADX INFO: loaded from: classes4.dex */
public class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f84563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xp.d f84564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f84565c;

    public d(Context context, xp.d dVar, f fVar) {
        this.f84563a = context;
        this.f84564b = dVar;
        this.f84565c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i11, int i12) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i13 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i11) {
                if (i13 >= i12) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // wp.x
    public void a(pp.p pVar, int i11, boolean z11) {
        ComponentName componentName = new ComponentName(this.f84563a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f84563a.getSystemService("jobscheduler");
        int iC = c(pVar);
        if (!z11 && d(jobScheduler, iC, i11)) {
            tp.a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
            return;
        }
        long jJ1 = this.f84564b.J1(pVar);
        JobInfo.Builder builderC = this.f84565c.c(new JobInfo.Builder(iC, componentName), pVar.d(), jJ1, i11);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i11);
        persistableBundle.putString("backendName", pVar.b());
        persistableBundle.putInt("priority", aq.a.a(pVar.d()));
        if (pVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(pVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        tp.a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", pVar, Integer.valueOf(iC), Long.valueOf(this.f84565c.g(pVar.d(), jJ1, i11)), Long.valueOf(jJ1), Integer.valueOf(i11));
        jobScheduler.schedule(builderC.build());
    }

    @Override // wp.x
    public void b(pp.p pVar, int i11) {
        a(pVar, i11, false);
    }

    int c(pp.p pVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f84563a.getPackageName().getBytes(Charset.forName(Constants.ENCODING)));
        adler32.update(pVar.b().getBytes(Charset.forName(Constants.ENCODING)));
        adler32.update(ByteBuffer.allocate(4).putInt(aq.a.a(pVar.d())).array());
        if (pVar.c() != null) {
            adler32.update(pVar.c());
        }
        return (int) adler32.getValue();
    }
}
