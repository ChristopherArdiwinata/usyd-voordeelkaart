package jq;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectionResult f42576b;

    g1(ConnectionResult connectionResult, int i11) {
        kq.q.l(connectionResult);
        this.f42576b = connectionResult;
        this.f42575a = i11;
    }

    final int a() {
        return this.f42575a;
    }

    final ConnectionResult b() {
        return this.f42576b;
    }
}
