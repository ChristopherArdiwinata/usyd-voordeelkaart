package ir;

import com.google.android.gms.maps.model.LatLng;
import ir.c;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n extends jr.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.o f40031a;

    n(c cVar, c.o oVar) {
        this.f40031a = oVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.w
    public final void q(LatLng latLng) {
        this.f40031a.a(latLng);
    }
}
