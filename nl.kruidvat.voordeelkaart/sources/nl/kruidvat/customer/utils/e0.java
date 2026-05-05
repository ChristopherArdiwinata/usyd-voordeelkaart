package nl.kruidvat.customer.utils;

import android.app.Application;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import i70.r0;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KVLocationUpdateReceiver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lnl/kruidvat/customer/utils/e0;", "Landroid/location/LocationListener;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Landroid/location/Location;", "location", "Ll30/j0;", "onLocationChanged", "(Landroid/location/Location;)V", "", "d", "()Z", "f", "()V", "b", "a", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "Li70/b0;", "", "", "Lcom/google/android/gms/maps/model/LatLng;", "Li70/b0;", "c", "()Li70/b0;", "userLocationFlow", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 implements LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<Map<String, LatLng>> userLocationFlow;

    public e0(Application app2) {
        kotlin.jvm.internal.s.i(app2, "app");
        this.app = app2;
        this.userLocationFlow = r0.a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(e0 e0Var, LocationManager locationManager, Location location, List addresses) {
        String addressLine;
        kotlin.jvm.internal.s.i(addresses, "addresses");
        Address address = (Address) kotlin.collections.u.u0(addresses);
        if (address == null || (addressLine = address.getAddressLine(0)) == null) {
            return;
        }
        i70.b0<Map<String, LatLng>> b0Var = e0Var.userLocationFlow;
        while (!b0Var.d(b0Var.getValue(), kotlin.collections.r0.f(l30.z.a(addressLine, new LatLng(location.getLatitude(), location.getLongitude()))))) {
        }
        locationManager.removeUpdates(e0Var);
    }

    public final void b() {
        i70.b0<Map<String, LatLng>> b0Var = this.userLocationFlow;
        while (!b0Var.d(b0Var.getValue(), null)) {
        }
    }

    public final i70.b0<Map<String, LatLng>> c() {
        return this.userLocationFlow;
    }

    public final boolean d() {
        Object systemService = this.app.getSystemService("location");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled("gps") && (b7.a.a(this.app, "android.permission.ACCESS_FINE_LOCATION") == 0);
    }

    public final void f() {
        Object systemService = this.app.getSystemService("location");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        if (d()) {
            locationManager.requestLocationUpdates("gps", 0L, 0.0f, this);
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(final Location location) throws IOException {
        Address address;
        String addressLine;
        kotlin.jvm.internal.s.i(location, "location");
        Object systemService = this.app.getSystemService("location");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        final LocationManager locationManager = (LocationManager) systemService;
        Geocoder geocoder = new Geocoder(this.app, Locale.getDefault());
        if (Build.VERSION.SDK_INT >= 33) {
            geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1, new Geocoder.GeocodeListener() { // from class: nl.kruidvat.customer.utils.d0
                @Override // android.location.Geocoder.GeocodeListener
                public final void onGeocode(List list) {
                    e0.e(this.f54839a, locationManager, location, list);
                }
            });
            return;
        }
        List<Address> fromLocation = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
        if (fromLocation == null || (address = (Address) kotlin.collections.u.u0(fromLocation)) == null || (addressLine = address.getAddressLine(0)) == null) {
            return;
        }
        i70.b0<Map<String, LatLng>> b0Var = this.userLocationFlow;
        while (!b0Var.d(b0Var.getValue(), kotlin.collections.r0.f(l30.z.a(addressLine, new LatLng(location.getLatitude(), location.getLongitude()))))) {
        }
        locationManager.removeUpdates(this);
    }
}
