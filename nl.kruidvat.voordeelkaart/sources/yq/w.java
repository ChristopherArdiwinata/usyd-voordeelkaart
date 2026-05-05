package yq;

import android.location.Location;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class w extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ sr.k f91146a;

    w(sr.k kVar) {
        this.f91146a = kVar;
    }

    @Override // yq.h1
    public final void T(Status status, Location location) {
        jq.s.a(status, location, this.f91146a);
    }
}
