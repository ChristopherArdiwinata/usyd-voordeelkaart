package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f16766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16767b;

    v8(w9 w9Var, Bundle bundle) {
        this.f16766a = bundle;
        Objects.requireNonNull(w9Var);
        this.f16767b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9 w9Var = this.f16767b;
        w9Var.h();
        w9Var.j();
        Bundle bundle = this.f16766a;
        kq.q.l(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        kq.q.f(string);
        kq.q.f(string2);
        kq.q.l(bundle.get("value"));
        if (!w9Var.f16952a.g()) {
            w9Var.f16952a.a().w().a("Conditional property not set since app measurement is disabled");
            return;
        }
        ud udVar = new ud(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            w6 w6Var = w9Var.f16952a;
            g0 g0VarR = w6Var.C().R(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            w9Var.f16952a.J().d0(new i(bundle.getString("app_id"), string2, udVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), w6Var.C().R(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), g0VarR, bundle.getLong("time_to_live"), w6Var.C().R(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
