package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PickupLocation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ@\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u001a¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/PickupLocation;", "Landroid/os/Parcelable;", "", "distance", "", "locationCode", "locationType", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "storeMasterData", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;)Lcom/ovolab/asw/consumer2/network/model/store/PickupLocation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getDistance", "Ljava/lang/String;", "getLocationCode", "getLocationType", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "getStoreMasterData", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PickupLocation implements Parcelable {
    public static final Parcelable.Creator<PickupLocation> CREATOR = new Creator();

    @SerializedName("distance")
    private final Double distance;

    @SerializedName("locationCode")
    private final String locationCode;

    @SerializedName("locationType")
    private final String locationType;

    @SerializedName("storeMasterData")
    private final StoreMasterData storeMasterData;

    /* JADX INFO: compiled from: PickupLocation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PickupLocation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PickupLocation createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PickupLocation(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? StoreMasterData.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PickupLocation[] newArray(int i11) {
            return new PickupLocation[i11];
        }
    }

    public PickupLocation() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PickupLocation copy$default(PickupLocation pickupLocation, Double d11, String str, String str2, StoreMasterData storeMasterData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = pickupLocation.distance;
        }
        if ((i11 & 2) != 0) {
            str = pickupLocation.locationCode;
        }
        if ((i11 & 4) != 0) {
            str2 = pickupLocation.locationType;
        }
        if ((i11 & 8) != 0) {
            storeMasterData = pickupLocation.storeMasterData;
        }
        return pickupLocation.copy(d11, str, str2, storeMasterData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocationCode() {
        return this.locationCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocationType() {
        return this.locationType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StoreMasterData getStoreMasterData() {
        return this.storeMasterData;
    }

    public final PickupLocation copy(Double distance, String locationCode, String locationType, StoreMasterData storeMasterData) {
        return new PickupLocation(distance, locationCode, locationType, storeMasterData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupLocation)) {
            return false;
        }
        PickupLocation pickupLocation = (PickupLocation) other;
        return s.e(this.distance, pickupLocation.distance) && s.e(this.locationCode, pickupLocation.locationCode) && s.e(this.locationType, pickupLocation.locationType) && s.e(this.storeMasterData, pickupLocation.storeMasterData);
    }

    public final Double getDistance() {
        return this.distance;
    }

    public final String getLocationCode() {
        return this.locationCode;
    }

    public final String getLocationType() {
        return this.locationType;
    }

    public final StoreMasterData getStoreMasterData() {
        return this.storeMasterData;
    }

    public int hashCode() {
        Double d11 = this.distance;
        int iHashCode = (d11 == null ? 0 : d11.hashCode()) * 31;
        String str = this.locationCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.locationType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        StoreMasterData storeMasterData = this.storeMasterData;
        return iHashCode3 + (storeMasterData != null ? storeMasterData.hashCode() : 0);
    }

    public String toString() {
        return "PickupLocation(distance=" + this.distance + ", locationCode=" + this.locationCode + ", locationType=" + this.locationType + ", storeMasterData=" + this.storeMasterData + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Double d11 = this.distance;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.locationCode);
        dest.writeString(this.locationType);
        StoreMasterData storeMasterData = this.storeMasterData;
        if (storeMasterData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeMasterData.writeToParcel(dest, flags);
        }
    }

    public PickupLocation(Double d11, String str, String str2, StoreMasterData storeMasterData) {
        this.distance = d11;
        this.locationCode = str;
        this.locationType = str2;
        this.storeMasterData = storeMasterData;
    }

    public /* synthetic */ PickupLocation(Double d11, String str, String str2, StoreMasterData storeMasterData, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : d11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : storeMasterData);
    }
}
