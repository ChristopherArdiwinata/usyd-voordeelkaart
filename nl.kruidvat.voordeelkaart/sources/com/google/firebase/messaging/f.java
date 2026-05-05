package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.m;
import com.google.firebase.messaging.d;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DisplayNotification.java */
/* JADX INFO: loaded from: classes4.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f19737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f19738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j0 f19739c;

    public f(Context context, j0 j0Var, ExecutorService executorService) {
        this.f19737a = executorService;
        this.f19738b = context;
        this.f19739c = j0Var;
    }

    private boolean b() {
        if (((KeyguardManager) this.f19738b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!com.google.android.gms.common.util.l.b()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f19738b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    if (next.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void c(d.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f19738b.getSystemService("notification")).notify(aVar.f19722b, aVar.f19723c, aVar.f19721a.b());
    }

    private f0 d() {
        f0 f0VarK = f0.k(this.f19739c.p("gcm.n.image"));
        if (f0VarK != null) {
            f0VarK.u(this.f19737a);
        }
        return f0VarK;
    }

    private void e(m.e eVar, f0 f0Var) {
        if (f0Var == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) sr.m.b(f0Var.s(), 5L, TimeUnit.SECONDS);
            eVar.n(bitmap);
            eVar.v(new m.b().i(bitmap).h(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            f0Var.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e11) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e11.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            f0Var.close();
        }
    }

    boolean a() {
        if (this.f19739c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        f0 f0VarD = d();
        d.a aVarE = d.e(this.f19738b, this.f19739c);
        e(aVarE.f19721a, f0VarD);
        c(aVarE);
        return true;
    }
}
