package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoreMasterData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJd\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b/\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b0\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b1\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b2\u0010\u001a¨\u00063"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreAddress;", "address", "", "businessUnit", "", "clickAndCollectExpressEnabled", "code", "name", "pickInStoreEnabled", "type", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreAddress;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreAddress;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "component7", "copy", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreAddress;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/store/StoreAddress;", "getAddress", "Ljava/lang/String;", "getBusinessUnit", "Ljava/lang/Boolean;", "getClickAndCollectExpressEnabled", "getCode", "getName", "getPickInStoreEnabled", "getType", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreMasterData implements Parcelable {
    public static final Parcelable.Creator<StoreMasterData> CREATOR = new Creator();

    @SerializedName("address")
    private final StoreAddress address;

    @SerializedName("businessUnit")
    private final String businessUnit;

    @SerializedName("clickAndCollectExpressEnabled")
    private final Boolean clickAndCollectExpressEnabled;

    @SerializedName("code")
    private final String code;

    @SerializedName("name")
    private final String name;

    @SerializedName("pickInStoreEnabled")
    private final Boolean pickInStoreEnabled;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: StoreMasterData.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<StoreMasterData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreMasterData createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            Boolean boolValueOf2 = null;
            StoreAddress storeAddressCreateFromParcel = parcel.readInt() == 0 ? null : StoreAddress.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            boolean z11 = false;
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z11 = true;
                }
                boolValueOf2 = Boolean.valueOf(z11);
            }
            return new StoreMasterData(storeAddressCreateFromParcel, string, boolValueOf, string2, string3, boolValueOf2, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreMasterData[] newArray(int i11) {
            return new StoreMasterData[i11];
        }
    }

    public StoreMasterData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ StoreMasterData copy$default(StoreMasterData storeMasterData, StoreAddress storeAddress, String str, Boolean bool, String str2, String str3, Boolean bool2, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            storeAddress = storeMasterData.address;
        }
        if ((i11 & 2) != 0) {
            str = storeMasterData.businessUnit;
        }
        if ((i11 & 4) != 0) {
            bool = storeMasterData.clickAndCollectExpressEnabled;
        }
        if ((i11 & 8) != 0) {
            str2 = storeMasterData.code;
        }
        if ((i11 & 16) != 0) {
            str3 = storeMasterData.name;
        }
        if ((i11 & 32) != 0) {
            bool2 = storeMasterData.pickInStoreEnabled;
        }
        if ((i11 & 64) != 0) {
            str4 = storeMasterData.type;
        }
        Boolean bool3 = bool2;
        String str5 = str4;
        String str6 = str3;
        Boolean bool4 = bool;
        return storeMasterData.copy(storeAddress, str, bool4, str2, str6, bool3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StoreAddress getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBusinessUnit() {
        return this.businessUnit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getClickAndCollectExpressEnabled() {
        return this.clickAndCollectExpressEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getPickInStoreEnabled() {
        return this.pickInStoreEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final StoreMasterData copy(StoreAddress address, String businessUnit, Boolean clickAndCollectExpressEnabled, String code, String name, Boolean pickInStoreEnabled, String type) {
        return new StoreMasterData(address, businessUnit, clickAndCollectExpressEnabled, code, name, pickInStoreEnabled, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreMasterData)) {
            return false;
        }
        StoreMasterData storeMasterData = (StoreMasterData) other;
        return s.e(this.address, storeMasterData.address) && s.e(this.businessUnit, storeMasterData.businessUnit) && s.e(this.clickAndCollectExpressEnabled, storeMasterData.clickAndCollectExpressEnabled) && s.e(this.code, storeMasterData.code) && s.e(this.name, storeMasterData.name) && s.e(this.pickInStoreEnabled, storeMasterData.pickInStoreEnabled) && s.e(this.type, storeMasterData.type);
    }

    public final StoreAddress getAddress() {
        return this.address;
    }

    public final String getBusinessUnit() {
        return this.businessUnit;
    }

    public final Boolean getClickAndCollectExpressEnabled() {
        return this.clickAndCollectExpressEnabled;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getPickInStoreEnabled() {
        return this.pickInStoreEnabled;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        StoreAddress storeAddress = this.address;
        int iHashCode = (storeAddress == null ? 0 : storeAddress.hashCode()) * 31;
        String str = this.businessUnit;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.clickAndCollectExpressEnabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.code;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.pickInStoreEnabled;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.type;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "StoreMasterData(address=" + this.address + ", businessUnit=" + this.businessUnit + ", clickAndCollectExpressEnabled=" + this.clickAndCollectExpressEnabled + ", code=" + this.code + ", name=" + this.name + ", pickInStoreEnabled=" + this.pickInStoreEnabled + ", type=" + this.type + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        StoreAddress storeAddress = this.address;
        if (storeAddress == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeAddress.writeToParcel(dest, flags);
        }
        dest.writeString(this.businessUnit);
        Boolean bool = this.clickAndCollectExpressEnabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.code);
        dest.writeString(this.name);
        Boolean bool2 = this.pickInStoreEnabled;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.type);
    }

    public StoreMasterData(StoreAddress storeAddress, String str, Boolean bool, String str2, String str3, Boolean bool2, String str4) {
        this.address = storeAddress;
        this.businessUnit = str;
        this.clickAndCollectExpressEnabled = bool;
        this.code = str2;
        this.name = str3;
        this.pickInStoreEnabled = bool2;
        this.type = str4;
    }

    public /* synthetic */ StoreMasterData(StoreAddress storeAddress, String str, Boolean bool, String str2, String str3, Boolean bool2, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : storeAddress, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : bool, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : bool2, (i11 & 64) != 0 ? null : str4);
    }
}
