package lx;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: SphericalMercatorProjection.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final double f48879a;

    public b(double d11) {
        this.f48879a = d11;
    }

    public LatLng a(kx.b bVar) {
        double d11 = bVar.f45638a;
        double d12 = this.f48879a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (bVar.f45639b / d12))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d11 / d12) - 0.5d) * 360.0d);
    }

    public a b(LatLng latLng) {
        double d11 = (latLng.f15848b / 360.0d) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.f15847a));
        double dLog = ((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d12 = this.f48879a;
        return new a(d11 * d12, dLog * d12);
    }
}
