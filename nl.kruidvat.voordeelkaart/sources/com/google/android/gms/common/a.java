package com.google.android.gms.common;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.app.m;
import com.google.android.gms.common.api.GoogleApiActivity;
import jq.k0;
import jq.l0;
import kq.c0;
import kq.e0;
import kq.h0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c0 f15038d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f15035f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f15036g = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15034e = b.f15098a;

    @NonNull
    public static a n() {
        return f15036g;
    }

    @Override // com.google.android.gms.common.b
    public Intent b(Context context, int i11, String str) {
        return super.b(context, i11, str);
    }

    @Override // com.google.android.gms.common.b
    public PendingIntent c(@NonNull Context context, int i11, int i12) {
        return super.c(context, i11, i12);
    }

    @Override // com.google.android.gms.common.b
    @NonNull
    public final String e(int i11) {
        return super.e(i11);
    }

    @Override // com.google.android.gms.common.b
    public int g(@NonNull Context context) {
        return super.g(context);
    }

    @Override // com.google.android.gms.common.b
    public int h(@NonNull Context context, int i11) {
        return super.h(context, i11);
    }

    @Override // com.google.android.gms.common.b
    public final boolean j(int i11) {
        return super.j(i11);
    }

    public Dialog l(@NonNull Activity activity, int i11, int i12, DialogInterface.OnCancelListener onCancelListener) {
        return q(activity, i11, h0.b(activity, b(activity, i11, "d"), i12), onCancelListener, null);
    }

    public PendingIntent m(@NonNull Context context, @NonNull ConnectionResult connectionResult) {
        return connectionResult.y() ? connectionResult.w() : c(context, connectionResult.g(), 0);
    }

    public boolean o(@NonNull Activity activity, int i11, int i12, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogL = l(activity, i11, i12, onCancelListener);
        if (dialogL == null) {
            return false;
        }
        x(activity, dialogL, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void p(@NonNull Context context, int i11) {
        s(context, i11, null, d(context, i11, 0, "n"));
    }

    final Dialog q(@NonNull Context context, int i11, h0 h0Var, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i11 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(e0.c(context, i11));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strE = e0.e(context, i11);
        DialogInterface.OnClickListener onClickListener2 = h0Var;
        if (strE != null) {
            if (h0Var == null) {
                onClickListener2 = onClickListener;
            }
            builder.setPositiveButton(strE, onClickListener2);
        }
        String strA = e0.a(context, i11);
        if (strA != null) {
            builder.setTitle(strA);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i11)), new IllegalArgumentException());
        return builder.create();
    }

    public final boolean r(@NonNull Activity activity, @NonNull jq.i iVar, int i11, int i12, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogQ = q(activity, i11, h0.c(iVar, b(activity, i11, "d"), 2), onCancelListener, null);
        if (dialogQ == null) {
            return false;
        }
        x(activity, dialogQ, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    final void s(Context context, int i11, String str, PendingIntent pendingIntent) {
        int i12;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i11), null), new IllegalArgumentException());
        if (i11 == 18) {
            y(context);
            return;
        }
        if (pendingIntent == null) {
            if (i11 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strB = e0.b(context, i11);
        String strD = e0.d(context, i11);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) kq.q.l(context.getSystemService("notification"));
        m.e eVarV = new m.e(context).p(true).e(true).j(strB).v(new m.c().h(strD));
        boolean zC = com.google.android.gms.common.util.i.c(context);
        int i13 = R.drawable.stat_sys_warning;
        if (zC) {
            int i14 = context.getApplicationInfo().icon;
            if (i14 != 0) {
                i13 = i14;
            }
            eVarV.t(i13).r(2);
            if (com.google.android.gms.common.util.i.d(context)) {
                eVarV.a(fq.a.f30623a, resources.getString(fq.b.f30638o), pendingIntent);
            } else {
                eVarV.h(pendingIntent);
            }
        } else {
            eVarV.t(R.drawable.stat_sys_warning).w(resources.getString(fq.b.f30631h)).z(System.currentTimeMillis()).h(pendingIntent).i(strD);
        }
        if (com.google.android.gms.common.util.l.d()) {
            kq.q.p(com.google.android.gms.common.util.l.d());
            synchronized (f15035f) {
                str2 = this.f15037c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(fq.b.f30630g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(hq.d.a("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVarV.f(str2);
        }
        Notification notificationB = eVarV.b();
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            d.f15102b.set(false);
            i12 = 10436;
        } else {
            i12 = 39789;
        }
        notificationManager.notify(i12, notificationB);
    }

    public final boolean t(@NonNull Context context, @NonNull ConnectionResult connectionResult, int i11) {
        PendingIntent pendingIntentM;
        if (rq.b.a(context) || (pendingIntentM = m(context, connectionResult)) == null) {
            return false;
        }
        s(context, connectionResult.g(), null, vq.e.a(context, 0, GoogleApiActivity.a(context, pendingIntentM, i11, true), vq.e.f81528a | 134217728));
        u(context, connectionResult, false);
        return true;
    }

    public final void u(@NonNull Context context, @NonNull ConnectionResult connectionResult, boolean z11) {
        Integer numF = connectionResult.f();
        kq.a0 a0Var = new kq.a0(numF == null ? -1 : numF.intValue(), context.getPackageName(), System.currentTimeMillis(), connectionResult.g(), z11);
        if (this.f15038d == null) {
            this.f15038d = new mq.f(context);
        }
        this.f15038d.e(a0Var);
    }

    @NonNull
    public final Dialog v(@NonNull Activity activity, @NonNull DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(e0.c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        x(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final l0 w(Context context, k0 k0Var) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        l0 l0Var = new l0(k0Var);
        b7.a.m(context, l0Var, intentFilter, 2);
        l0Var.a(context);
        if (i(context, "com.google.android.gms")) {
            return l0Var;
        }
        k0Var.a();
        l0Var.b();
        return null;
    }

    final void x(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof androidx.fragment.app.u) {
                hq.f.t(dialog, onCancelListener).show(((androidx.fragment.app.u) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        hq.b.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    final void y(Context context) {
        new f(this, context).sendEmptyMessageDelayed(1, 120000L);
    }
}
