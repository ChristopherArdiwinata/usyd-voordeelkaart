package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.pf;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class fe extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w6 f16194a;

    public fe(w6 w6Var) {
        this.f16194a = w6Var;
    }

    final /* synthetic */ void a() {
        this.f16194a.N().o(((Long) c5.D.b(null)).longValue());
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            this.f16194a.a().r().a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.f16194a.a().r().a("App receiver called with null action");
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -1928239649) {
            if (iHashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                w6 w6Var = this.f16194a;
                w6Var.a().w().a("[sgtm] App Receiver notified batches are available");
                w6Var.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.ce
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f16053a.a();
                    }
                });
                return;
            }
        } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            final w6 w6Var2 = this.f16194a;
            pf.a();
            if (w6Var2.w().H(null, c5.R0)) {
                w6Var2.a().w().a("App receiver notified triggers are available");
                w6Var2.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.de
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        w6 w6Var3 = w6Var2;
                        if (!w6Var3.C().G()) {
                            w6Var3.a().r().a("registerTrigger called but app not eligible");
                            return;
                        }
                        w6Var3.B().t0();
                        final w9 w9VarB = w6Var3.B();
                        Objects.requireNonNull(w9VarB);
                        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.ee
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                w9VarB.u0();
                            }
                        }).start();
                    }
                });
                return;
            }
            return;
        }
        this.f16194a.a().r().a("App receiver called with unknown action");
    }
}
