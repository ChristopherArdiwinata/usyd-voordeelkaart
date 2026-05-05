package dx;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: SphericalUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {
    static double a(LatLng latLng, LatLng latLng2) {
        return c(Math.toRadians(latLng.f15847a), Math.toRadians(latLng.f15848b), Math.toRadians(latLng2.f15847a), Math.toRadians(latLng2.f15848b));
    }

    public static double b(LatLng latLng, LatLng latLng2) {
        return a(latLng, latLng2) * 6371009.0d;
    }

    private static double c(double d11, double d12, double d13, double d14) {
        return a.a(a.c(d11, d13, d12 - d14));
    }
}
