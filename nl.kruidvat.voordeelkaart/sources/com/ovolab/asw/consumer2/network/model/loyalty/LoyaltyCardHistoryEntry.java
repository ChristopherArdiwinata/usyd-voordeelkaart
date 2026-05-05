package com.ovolab.asw.consumer2.network.model.loyalty;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.order.OfflineOrderDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LoyaltyCardHistory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001cJ\u0088\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001cJ\u0010\u0010-\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b-\u0010\u001aJ\u001a\u00100\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b\b\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b9\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b:\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010&R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\b=\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b>\u0010\u001eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b?\u0010\u001c¨\u0006@"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyCardHistoryEntry;", "Landroid/os/Parcelable;", "", "date", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "deliveryAddress", "formattedPrice", "", "isOnlineOrder", "Lcom/ovolab/asw/consumer2/network/model/order/OfflineOrderDetails;", "offlineOrderDetails", "orderCode", "", "pointsEarned", "pointsRedeemed", "storeAddress", "storeName", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/order/OfflineOrderDetails;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component3", "component4", "()Ljava/lang/Boolean;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/order/OfflineOrderDetails;", "component6", "component7", "()Ljava/lang/Integer;", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/order/OfflineOrderDetails;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyCardHistoryEntry;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDate", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getDeliveryAddress", "getFormattedPrice", "Ljava/lang/Boolean;", "Lcom/ovolab/asw/consumer2/network/model/order/OfflineOrderDetails;", "getOfflineOrderDetails", "getOrderCode", "Ljava/lang/Integer;", "getPointsEarned", "getPointsRedeemed", "getStoreAddress", "getStoreName", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LoyaltyCardHistoryEntry implements Parcelable {
    public static final Parcelable.Creator<LoyaltyCardHistoryEntry> CREATOR = new Creator();

    @SerializedName("date")
    private final String date;

    @SerializedName("deliveryAddress")
    private final Address deliveryAddress;

    @SerializedName("formattedPrice")
    private final String formattedPrice;

    @SerializedName("isOnlineOrder")
    private final Boolean isOnlineOrder;

    @SerializedName("offlineOrderDetails")
    private final OfflineOrderDetails offlineOrderDetails;

    @SerializedName("orderCode")
    private final String orderCode;

    @SerializedName("pointsEarned")
    private final Integer pointsEarned;

    @SerializedName("pointsRedeemed")
    private final Integer pointsRedeemed;

    @SerializedName("storeAddress")
    private final Address storeAddress;

    @SerializedName("storeName")
    private final String storeName;

    /* JADX INFO: compiled from: LoyaltyCardHistory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<LoyaltyCardHistoryEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyCardHistoryEntry createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new LoyaltyCardHistoryEntry(string, addressCreateFromParcel, string2, boolValueOf, parcel.readInt() == 0 ? null : OfflineOrderDetails.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Address.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyCardHistoryEntry[] newArray(int i11) {
            return new LoyaltyCardHistoryEntry[i11];
        }
    }

    public LoyaltyCardHistoryEntry(String str, Address address, String str2, Boolean bool, OfflineOrderDetails offlineOrderDetails, String str3, Integer num, Integer num2, Address address2, String str4) {
        this.date = str;
        this.deliveryAddress = address;
        this.formattedPrice = str2;
        this.isOnlineOrder = bool;
        this.offlineOrderDetails = offlineOrderDetails;
        this.orderCode = str3;
        this.pointsEarned = num;
        this.pointsRedeemed = num2;
        this.storeAddress = address2;
        this.storeName = str4;
    }

    public static /* synthetic */ LoyaltyCardHistoryEntry copy$default(LoyaltyCardHistoryEntry loyaltyCardHistoryEntry, String str, Address address, String str2, Boolean bool, OfflineOrderDetails offlineOrderDetails, String str3, Integer num, Integer num2, Address address2, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = loyaltyCardHistoryEntry.date;
        }
        if ((i11 & 2) != 0) {
            address = loyaltyCardHistoryEntry.deliveryAddress;
        }
        if ((i11 & 4) != 0) {
            str2 = loyaltyCardHistoryEntry.formattedPrice;
        }
        if ((i11 & 8) != 0) {
            bool = loyaltyCardHistoryEntry.isOnlineOrder;
        }
        if ((i11 & 16) != 0) {
            offlineOrderDetails = loyaltyCardHistoryEntry.offlineOrderDetails;
        }
        if ((i11 & 32) != 0) {
            str3 = loyaltyCardHistoryEntry.orderCode;
        }
        if ((i11 & 64) != 0) {
            num = loyaltyCardHistoryEntry.pointsEarned;
        }
        if ((i11 & 128) != 0) {
            num2 = loyaltyCardHistoryEntry.pointsRedeemed;
        }
        if ((i11 & 256) != 0) {
            address2 = loyaltyCardHistoryEntry.storeAddress;
        }
        if ((i11 & 512) != 0) {
            str4 = loyaltyCardHistoryEntry.storeName;
        }
        Address address3 = address2;
        String str5 = str4;
        Integer num3 = num;
        Integer num4 = num2;
        OfflineOrderDetails offlineOrderDetails2 = offlineOrderDetails;
        String str6 = str3;
        return loyaltyCardHistoryEntry.copy(str, address, str2, bool, offlineOrderDetails2, str6, num3, num4, address3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStoreName() {
        return this.storeName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getDeliveryAddress() {
        return this.deliveryAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsOnlineOrder() {
        return this.isOnlineOrder;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OfflineOrderDetails getOfflineOrderDetails() {
        return this.offlineOrderDetails;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOrderCode() {
        return this.orderCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPointsEarned() {
        return this.pointsEarned;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getPointsRedeemed() {
        return this.pointsRedeemed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Address getStoreAddress() {
        return this.storeAddress;
    }

    public final LoyaltyCardHistoryEntry copy(String date, Address deliveryAddress, String formattedPrice, Boolean isOnlineOrder, OfflineOrderDetails offlineOrderDetails, String orderCode, Integer pointsEarned, Integer pointsRedeemed, Address storeAddress, String storeName) {
        return new LoyaltyCardHistoryEntry(date, deliveryAddress, formattedPrice, isOnlineOrder, offlineOrderDetails, orderCode, pointsEarned, pointsRedeemed, storeAddress, storeName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyCardHistoryEntry)) {
            return false;
        }
        LoyaltyCardHistoryEntry loyaltyCardHistoryEntry = (LoyaltyCardHistoryEntry) other;
        return s.e(this.date, loyaltyCardHistoryEntry.date) && s.e(this.deliveryAddress, loyaltyCardHistoryEntry.deliveryAddress) && s.e(this.formattedPrice, loyaltyCardHistoryEntry.formattedPrice) && s.e(this.isOnlineOrder, loyaltyCardHistoryEntry.isOnlineOrder) && s.e(this.offlineOrderDetails, loyaltyCardHistoryEntry.offlineOrderDetails) && s.e(this.orderCode, loyaltyCardHistoryEntry.orderCode) && s.e(this.pointsEarned, loyaltyCardHistoryEntry.pointsEarned) && s.e(this.pointsRedeemed, loyaltyCardHistoryEntry.pointsRedeemed) && s.e(this.storeAddress, loyaltyCardHistoryEntry.storeAddress) && s.e(this.storeName, loyaltyCardHistoryEntry.storeName);
    }

    public final String getDate() {
        return this.date;
    }

    public final Address getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    public final OfflineOrderDetails getOfflineOrderDetails() {
        return this.offlineOrderDetails;
    }

    public final String getOrderCode() {
        return this.orderCode;
    }

    public final Integer getPointsEarned() {
        return this.pointsEarned;
    }

    public final Integer getPointsRedeemed() {
        return this.pointsRedeemed;
    }

    public final Address getStoreAddress() {
        return this.storeAddress;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public int hashCode() {
        String str = this.date;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Address address = this.deliveryAddress;
        int iHashCode2 = (iHashCode + (address == null ? 0 : address.hashCode())) * 31;
        String str2 = this.formattedPrice;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isOnlineOrder;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        OfflineOrderDetails offlineOrderDetails = this.offlineOrderDetails;
        int iHashCode5 = (iHashCode4 + (offlineOrderDetails == null ? 0 : offlineOrderDetails.hashCode())) * 31;
        String str3 = this.orderCode;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.pointsEarned;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pointsRedeemed;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Address address2 = this.storeAddress;
        int iHashCode9 = (iHashCode8 + (address2 == null ? 0 : address2.hashCode())) * 31;
        String str4 = this.storeName;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Boolean isOnlineOrder() {
        return this.isOnlineOrder;
    }

    public String toString() {
        return "LoyaltyCardHistoryEntry(date=" + this.date + ", deliveryAddress=" + this.deliveryAddress + ", formattedPrice=" + this.formattedPrice + ", isOnlineOrder=" + this.isOnlineOrder + ", offlineOrderDetails=" + this.offlineOrderDetails + ", orderCode=" + this.orderCode + ", pointsEarned=" + this.pointsEarned + ", pointsRedeemed=" + this.pointsRedeemed + ", storeAddress=" + this.storeAddress + ", storeName=" + this.storeName + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.date);
        Address address = this.deliveryAddress;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        dest.writeString(this.formattedPrice);
        Boolean bool = this.isOnlineOrder;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        OfflineOrderDetails offlineOrderDetails = this.offlineOrderDetails;
        if (offlineOrderDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            offlineOrderDetails.writeToParcel(dest, flags);
        }
        dest.writeString(this.orderCode);
        Integer num = this.pointsEarned;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.pointsRedeemed;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Address address2 = this.storeAddress;
        if (address2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address2.writeToParcel(dest, flags);
        }
        dest.writeString(this.storeName);
    }
}
