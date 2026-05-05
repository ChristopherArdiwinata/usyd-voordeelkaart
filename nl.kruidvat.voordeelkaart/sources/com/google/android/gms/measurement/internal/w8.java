package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class w8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f16819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16820b;

    w8(w9 w9Var, Bundle bundle) {
        this.f16819a = bundle;
        Objects.requireNonNull(w9Var);
        this.f16820b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9 w9Var = this.f16820b;
        w9Var.h();
        w9Var.j();
        Bundle bundle = this.f16819a;
        kq.q.l(bundle);
        String strF = kq.q.f(bundle.getString("name"));
        if (!w9Var.f16952a.g()) {
            w9Var.f16952a.a().w().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            w9Var.f16952a.J().d0(new i(bundle.getString("app_id"), "", new ud(strF, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), w9Var.f16952a.C().R(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
