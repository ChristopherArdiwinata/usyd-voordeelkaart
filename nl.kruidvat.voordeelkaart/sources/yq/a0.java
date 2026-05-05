package yq;

import android.location.Location;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a0 implements j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Location f91089a;

    a0(c0 c0Var, Location location) {
        this.f91089a = location;
    }

    @Override // jq.j.b
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        ((hr.e) obj).onLocationChanged(this.f91089a);
    }

    @Override // jq.j.b
    public final void b() {
    }
}
