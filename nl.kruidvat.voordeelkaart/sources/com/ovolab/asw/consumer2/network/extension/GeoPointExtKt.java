package com.ovolab.asw.consumer2.network.extension;

import android.location.Location;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.GeoPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GeoPointExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getLocation", "Landroid/location/Location;", "Lcom/ovolab/asw/consumer2/network/model/GeoPoint;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GeoPointExtKt {
    public static final Location getLocation(GeoPoint geoPoint) {
        s.i(geoPoint, "<this>");
        if (geoPoint.getLatitude() == null || geoPoint.getLongitude() == null) {
            return null;
        }
        Location location = new Location("");
        location.setLatitude(geoPoint.getLatitude().doubleValue());
        location.setLongitude(geoPoint.getLongitude().doubleValue());
        return location;
    }
}
