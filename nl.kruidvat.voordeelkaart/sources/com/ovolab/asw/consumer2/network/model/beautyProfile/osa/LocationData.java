package com.ovolab.asw.consumer2.network.model.beautyProfile.osa;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LocationData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/LocationData;", "", "location", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/Location;", "status", "", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/Location;Ljava/lang/String;)V", "getLocation", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/Location;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LocationData {
    private final Location location;
    private final String status;

    public LocationData(Location location, String str) {
        this.location = location;
        this.status = str;
    }

    public static /* synthetic */ LocationData copy$default(LocationData locationData, Location location, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            location = locationData.location;
        }
        if ((i11 & 2) != 0) {
            str = locationData.status;
        }
        return locationData.copy(location, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final LocationData copy(Location location, String status) {
        return new LocationData(location, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationData)) {
            return false;
        }
        LocationData locationData = (LocationData) other;
        return s.e(this.location, locationData.location) && s.e(this.status, locationData.status);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        Location location = this.location;
        int iHashCode = (location == null ? 0 : location.hashCode()) * 31;
        String str = this.status;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "LocationData(location=" + this.location + ", status=" + this.status + ')';
    }
}
