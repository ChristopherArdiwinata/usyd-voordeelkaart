package ir;

import com.google.android.gms.maps.model.LatLng;
import ir.c;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n0 extends jr.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.m f40032a;

    n0(c cVar, c.m mVar) {
        this.f40032a = mVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.s
    public final void q(LatLng latLng) {
        this.f40032a.a(latLng);
    }
}
