package ua;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import ra.d;
import ra.w;
import ra.x;
import za.i0;

/* JADX INFO: compiled from: SystemJobInfoConverter.java */
/* JADX INFO: loaded from: classes3.dex */
class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75587d = w.i("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ComponentName f75588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ra.b f75589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f75590c;

    /* JADX INFO: compiled from: SystemJobInfoConverter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75591a;

        static {
            int[] iArr = new int[x.values().length];
            f75591a = iArr;
            try {
                iArr[x.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75591a[x.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75591a[x.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f75591a[x.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f75591a[x.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    d(Context context, ra.b bVar, boolean z11) {
        this.f75589b = bVar;
        this.f75588a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f75590c = z11;
    }

    private static JobInfo.TriggerContentUri b(d.c cVar) {
        return new JobInfo.TriggerContentUri(cVar.getUri(), cVar.getIsTriggeredForDescendants() ? 1 : 0);
    }

    static int c(x xVar) {
        int i11 = a.f75591a[xVar.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 == 4) {
            return 3;
        }
        if (i11 == 5 && Build.VERSION.SDK_INT >= 26) {
            return 4;
        }
        w.e().a(f75587d, "API version too low. Cannot convert network type value " + xVar);
        return 1;
    }

    static void d(JobInfo.Builder builder, x xVar) {
        if (Build.VERSION.SDK_INT < 30 || xVar != x.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(xVar));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    JobInfo a(i0 i0Var, int i11) {
        String traceTag;
        ra.d dVar = i0Var.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", i0Var.id);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", i0Var.getGeneration());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", i0Var.o());
        JobInfo.Builder extras = new JobInfo.Builder(i11, this.f75588a).setRequiresCharging(dVar.getRequiresCharging()).setRequiresDeviceIdle(dVar.getRequiresDeviceIdle()).setExtras(persistableBundle);
        NetworkRequest networkRequestD = dVar.d();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 28 || networkRequestD == null) {
            d(extras, dVar.getRequiredNetworkType());
        } else {
            e.a(extras, networkRequestD);
        }
        if (!dVar.getRequiresDeviceIdle()) {
            extras.setBackoffCriteria(i0Var.backoffDelayDuration, i0Var.backoffPolicy == ra.a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(i0Var.c() - this.f75589b.a(), 0L);
        if (i12 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!i0Var.expedited && this.f75590c) {
            extras.setImportantWhileForeground(true);
        }
        if (dVar.g()) {
            Iterator<d.c> it = dVar.c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b(it.next()));
            }
            extras.setTriggerContentUpdateDelay(dVar.getContentTriggerUpdateDelayMillis());
            extras.setTriggerContentMaxDelay(dVar.getContentTriggerMaxDelayMillis());
        }
        extras.setPersisted(false);
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 26) {
            extras.setRequiresBatteryNotLow(dVar.getRequiresBatteryNotLow());
            extras.setRequiresStorageNotLow(dVar.getRequiresStorageNotLow());
        }
        boolean z11 = i0Var.runAttemptCount > 0;
        boolean z12 = jMax > 0;
        if (i13 >= 31 && i0Var.expedited && !z11 && !z12) {
            extras.setExpedited(true);
        }
        if (i13 >= 35 && (traceTag = i0Var.getTraceTag()) != null) {
            extras.setTraceTag(traceTag);
        }
        return extras.build();
    }
}
