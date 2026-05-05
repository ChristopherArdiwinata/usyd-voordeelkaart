package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f15486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Activity f15487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ t3 f15488g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l3(t3 t3Var, Bundle bundle, Activity activity) {
        super(t3Var.f15668a, true);
        this.f15486e = bundle;
        this.f15487f = activity;
        Objects.requireNonNull(t3Var);
        this.f15488g = t3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        Bundle bundle;
        Bundle bundle2 = this.f15486e;
        if (bundle2 != null) {
            bundle = new Bundle();
            if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = bundle2.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        t1 t1Var = (t1) kq.q.l(this.f15488g.f15668a.k());
        Activity activity = this.f15487f;
        t1Var.onActivityCreatedByScionActivityInfo(h2.f(activity), bundle, this.f15447b);
    }
}
