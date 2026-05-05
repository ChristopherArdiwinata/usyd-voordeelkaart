package androidx.work.impl.utils;

import ab.i;
import ab.s;
import ab.t;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a;
import j7.k;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ra.o0;
import ra.w;
import sa.e1;
import sa.h0;
import ua.f;
import za.d0;
import za.i0;
import za.j0;

/* JADX INFO: loaded from: classes3.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8744e = w.i("ForceStopRunnable");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f8745f = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f8747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f8748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8749d = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f8750a = w.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            w.e().j(f8750a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, e1 e1Var) {
        this.f8746a = context.getApplicationContext();
        this.f8747b = e1Var;
        this.f8748c = e1Var.q();
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i11) {
        return PendingIntent.getBroadcast(context, -1, c(context), i11);
    }

    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f8745f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = f.i(this.f8746a, this.f8747b.u());
        WorkDatabase workDatabaseU = this.f8747b.u();
        j0 j0VarW = workDatabaseU.W();
        d0 d0VarV = workDatabaseU.V();
        workDatabaseU.h();
        try {
            List<i0> listW = j0VarW.w();
            boolean z11 = (listW == null || listW.isEmpty()) ? false : true;
            if (z11) {
                for (i0 i0Var : listW) {
                    j0VarW.h(o0.c.ENQUEUED, i0Var.id);
                    j0VarW.d(i0Var.id, -512);
                    j0VarW.q(i0Var.id, -1L);
                }
            }
            d0VarV.b();
            workDatabaseU.P();
            workDatabaseU.p();
            return z11 || zI;
        } catch (Throwable th2) {
            workDatabaseU.p();
            throw th2;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            w.e().a(f8744e, "Rescheduling Workers.");
            this.f8747b.x();
            this.f8747b.q().e(false);
        } else if (e()) {
            w.e().a(f8744e, "Application was force-stopped, rescheduling.");
            this.f8747b.x();
            this.f8748c.d(this.f8747b.n().getClock().a());
        } else if (zA) {
            w.e().a(f8744e, "Found unfinished work, scheduling it.");
            a.f(this.f8747b.n(), this.f8747b.u(), this.f8747b.s());
        }
    }

    public boolean e() {
        try {
            int i11 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentD = d(this.f8746a, i11 >= 31 ? 570425344 : 536870912);
            if (i11 >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f8746a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jA = this.f8748c.a();
                    for (int i12 = 0; i12 < historicalProcessExitReasons.size(); i12++) {
                        ApplicationExitInfo applicationExitInfoA = i.a(historicalProcessExitReasons.get(i12));
                        if (applicationExitInfoA.getReason() == 10 && applicationExitInfoA.getTimestamp() >= jA) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.f8746a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e11) {
            e = e11;
            w.e().l(f8744e, "Ignoring exception", e);
            return true;
        } catch (SecurityException e12) {
            e = e12;
            w.e().l(f8744e, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        androidx.work.a aVarN = this.f8747b.n();
        if (TextUtils.isEmpty(aVarN.getDefaultProcessName())) {
            w.e().a(f8744e, "The default process name was not specified.");
            return true;
        }
        boolean zB = t.b(this.f8746a, aVarN);
        w.e().a(f8744e, "Is default app process = " + zB);
        return zB;
    }

    public boolean h() {
        return this.f8747b.q().b();
    }

    public void i(long j11) {
        try {
            Thread.sleep(j11);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i11;
        try {
            if (f()) {
                while (true) {
                    try {
                        h0.c(this.f8746a);
                        w.e().a(f8744e, "Performing cleanup operations.");
                        try {
                            b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e11) {
                            i11 = this.f8749d + 1;
                            this.f8749d = i11;
                            if (i11 >= 3) {
                                String str = k.a(this.f8746a) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                w wVarE = w.e();
                                String str2 = f8744e;
                                wVarE.d(str2, str, e11);
                                IllegalStateException illegalStateException = new IllegalStateException(str, e11);
                                Consumer<Throwable> consumerE = this.f8747b.n().e();
                                if (consumerE == null) {
                                    throw illegalStateException;
                                }
                                w.e().b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                consumerE.accept(illegalStateException);
                            } else {
                                w.e().b(f8744e, "Retrying after " + (((long) i11) * 300), e11);
                                i(((long) this.f8749d) * 300);
                            }
                        }
                        w.e().b(f8744e, "Retrying after " + (((long) i11) * 300), e11);
                        i(((long) this.f8749d) * 300);
                    } catch (SQLiteException e12) {
                        w.e().c(f8744e, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e12);
                        Consumer<Throwable> consumerE2 = this.f8747b.n().e();
                        if (consumerE2 == null) {
                            throw illegalStateException2;
                        }
                        consumerE2.accept(illegalStateException2);
                    }
                }
            }
        } finally {
            this.f8747b.w();
        }
    }
}
