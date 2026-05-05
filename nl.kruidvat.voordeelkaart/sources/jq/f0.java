package jq;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f42561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g0 f42562b;

    f0(g0 g0Var, ConnectionResult connectionResult) {
        this.f42561a = connectionResult;
        Objects.requireNonNull(g0Var);
        this.f42562b = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = this.f42562b;
        d0 d0Var = (d0) g0Var.f42574f.c().get(g0Var.g());
        if (d0Var == null) {
            return;
        }
        if (!this.f42561a.A()) {
            d0Var.q(this.f42561a, null);
            return;
        }
        g0Var.h(true);
        if (g0Var.f().g()) {
            g0Var.e();
            return;
        }
        try {
            g0Var.f().d(null, g0Var.f().j());
        } catch (SecurityException e11) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e11);
            this.f42562b.f().a("Failed to get service from broker.");
            d0Var.q(new ConnectionResult(10), null);
        }
    }
}
