package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class lc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ mc f16377a;

    lc(mc mcVar) {
        Objects.requireNonNull(mcVar);
        this.f16377a = mcVar;
    }

    final void a() {
        mc mcVar = this.f16377a;
        mcVar.h();
        w6 w6Var = mcVar.f16952a;
        if (w6Var.x().A(w6Var.e().a())) {
            w6Var.x().f16071m.b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                w6Var.a().w().a("Detected application was in foreground");
                c(w6Var.e().a(), false);
            }
        }
    }

    final void b(long j11, boolean z11) {
        mc mcVar = this.f16377a;
        mcVar.h();
        mcVar.q();
        w6 w6Var = mcVar.f16952a;
        if (w6Var.x().A(j11)) {
            w6Var.x().f16071m.b(true);
            mcVar.f16952a.L().p();
        }
        w6Var.x().f16075q.b(j11);
        if (w6Var.x().f16071m.a()) {
            c(j11, z11);
        }
    }

    final void c(long j11, boolean z11) {
        mc mcVar = this.f16377a;
        mcVar.h();
        if (mcVar.f16952a.g()) {
            w6 w6Var = mcVar.f16952a;
            w6Var.x().f16075q.b(j11);
            w6Var.a().w().b("Session started, time", Long.valueOf(w6Var.e().c()));
            long j12 = j11 / 1000;
            w6 w6Var2 = mcVar.f16952a;
            w6Var2.B().B("auto", "_sid", Long.valueOf(j12), j11);
            w6Var.x().f16076r.b(j12);
            w6Var.x().f16071m.b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j12);
            w6Var2.B().u("auto", "_s", j11, bundle);
            String strA = w6Var.x().f16081w.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strA);
            w6Var2.B().u("auto", "_ssr", j11, bundle2);
        }
    }
}
