package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Calendar;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static w f2865d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f2867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f2868c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f2869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f2870b;

        a() {
        }
    }

    w(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f2866a = context;
        this.f2867b = locationManager;
    }

    static w a(@NonNull Context context) {
        if (f2865d == null) {
            Context applicationContext = context.getApplicationContext();
            f2865d = new w(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f2865d;
    }

    private Location b() {
        Location locationC = b7.d.b(this.f2866a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = b7.d.b(this.f2866a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (locationC2 == null || locationC == null) ? locationC2 != null ? locationC2 : locationC : locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f2867b.isProviderEnabled(str)) {
                return this.f2867b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e11) {
            Log.d("TwilightManager", "Failed to get last known location", e11);
            return null;
        }
    }

    private boolean e() {
        return this.f2868c.f2870b > System.currentTimeMillis();
    }

    private void f(@NonNull Location location) {
        long j11;
        a aVar = this.f2868c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        v vVarB = v.b();
        vVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        vVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z11 = vVarB.f2864c == 1;
        long j12 = vVarB.f2863b;
        long j13 = vVarB.f2862a;
        vVarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j14 = vVarB.f2863b;
        if (j12 == -1 || j13 == -1) {
            j11 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j13) {
                j12 = j14;
            } else if (jCurrentTimeMillis > j12) {
                j12 = j13;
            }
            j11 = j12 + 60000;
        }
        aVar.f2869a = z11;
        aVar.f2870b = j11;
    }

    boolean d() {
        a aVar = this.f2868c;
        if (e()) {
            return aVar.f2869a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f2869a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i11 = Calendar.getInstance().get(11);
        return i11 < 6 || i11 >= 22;
    }
}
