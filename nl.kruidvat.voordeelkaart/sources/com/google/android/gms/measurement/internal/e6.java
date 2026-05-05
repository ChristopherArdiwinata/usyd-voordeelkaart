package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.s0 f16120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ServiceConnection f16121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f6 f16122c;

    e6(f6 f6Var, com.google.android.gms.internal.measurement.s0 s0Var, ServiceConnection serviceConnection) {
        this.f16120a = s0Var;
        this.f16121b = serviceConnection;
        Objects.requireNonNull(f6Var);
        this.f16122c = f6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleG2;
        f6 f6Var = this.f16122c;
        g6 g6Var = f6Var.f16166b;
        w6 w6Var = g6Var.f16207a;
        w6Var.b().h();
        Bundle bundle = new Bundle();
        String strA = f6Var.a();
        bundle.putString("package_name", strA);
        try {
            bundleG2 = this.f16120a.g2(bundle);
        } catch (Exception e11) {
            g6Var.f16207a.a().o().b("Exception occurred while retrieving the Install Referrer", e11.getMessage());
        }
        if (bundleG2 == null) {
            w6Var.a().o().a("Install Referrer Service returned a null response");
            bundleG2 = null;
        }
        w6 w6Var2 = g6Var.f16207a;
        w6Var2.b().h();
        w6.q();
        if (bundleG2 != null) {
            long j11 = bundleG2.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j11 == 0) {
                w6Var2.a().r().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleG2.getString(Constants.INSTALL_REFERRER);
                if (string == null || string.isEmpty()) {
                    w6Var2.a().o().a("No referrer defined in Install Referrer response");
                } else {
                    w6Var2.a().w().b("InstallReferrer API result", string);
                    Bundle bundleS0 = w6Var2.C().s0(Uri.parse("?".concat(string)));
                    if (bundleS0 == null) {
                        w6Var2.a().o().a("No campaign params defined in Install Referrer result");
                    } else {
                        List listAsList = Arrays.asList(((String) c5.f15998h1.b(null)).split(","));
                        Iterator<String> it = bundleS0.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (listAsList.contains(it.next())) {
                                long j12 = bundleG2.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                                if (j12 > 0) {
                                    bundleS0.putLong("click_timestamp", j12);
                                }
                            }
                        }
                        if (j11 == w6Var2.x().f16065g.a()) {
                            w6Var2.a().w().a("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (w6Var2.g()) {
                            w6Var2.x().f16065g.b(j11);
                            w6Var2.a().w().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            bundleS0.putString("_cis", "referrer API v2");
                            w6Var2.B().w("auto", "_cmp", bundleS0, strA);
                        }
                    }
                }
            }
        }
        pq.a.b().c(w6Var2.d(), this.f16121b);
    }
}
