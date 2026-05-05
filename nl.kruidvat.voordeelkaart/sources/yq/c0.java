package yq;

import android.location.Location;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c0 extends hr.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f91091a;

    c0(z zVar) {
        this.f91091a = zVar;
    }

    final c0 C(jq.j jVar) {
        this.f91091a.a(jVar);
        return this;
    }

    @Override // hr.z
    public final void K(Location location) {
        this.f91091a.zza().c(new a0(this, location));
    }

    @Override // hr.z
    public final void f() {
        this.f91091a.zza().c(new b0(this));
    }

    final void t3() {
        this.f91091a.zza().a();
    }

    final /* synthetic */ z u3() {
        return this.f91091a;
    }
}
