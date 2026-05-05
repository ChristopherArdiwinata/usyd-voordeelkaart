package jq;

import android.app.Activity;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class i1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1 f42582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j1 f42583b;

    i1(j1 j1Var, g1 g1Var) {
        Objects.requireNonNull(j1Var);
        this.f42583b = j1Var;
        this.f42582a = g1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f42583b;
        if (j1Var.f42589b) {
            g1 g1Var = this.f42582a;
            ConnectionResult connectionResultB = g1Var.b();
            if (connectionResultB.y()) {
                j1Var.f42577a.startActivityForResult(GoogleApiActivity.a(j1Var.b(), (PendingIntent) kq.q.l(connectionResultB.w()), g1Var.a(), false), 1);
                return;
            }
            Activity activityB = j1Var.b();
            int iG = connectionResultB.g();
            com.google.android.gms.common.a aVar = j1Var.f42592e;
            if (aVar.b(activityB, iG, null) != null) {
                aVar.r(j1Var.b(), j1Var.f42577a, connectionResultB.g(), 2, j1Var);
            } else if (connectionResultB.g() != 18) {
                j1Var.s(connectionResultB, g1Var.a());
            } else {
                aVar.w(j1Var.b().getApplicationContext(), new h1(this, aVar.v(j1Var.b(), j1Var)));
            }
        }
    }
}
