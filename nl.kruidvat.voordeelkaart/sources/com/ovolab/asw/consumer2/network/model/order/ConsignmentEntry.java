package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OrderEntry.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0088\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b.\u0010\u001fJ\u0010\u0010/\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b/\u0010\u001bJ\u001a\u00102\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b8\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b9\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b:\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010$R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b?\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bA\u0010)R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\bC\u0010+¨\u0006D"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/ConsignmentEntry;", "Landroid/os/Parcelable;", "", "canOpenIncident", "", "consignmentCode", "miraklOrderLineId", "miraklOrderLineStatus", "miraklOrderLineStatusLabel", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "orderEntry", "", "quantity", "shippedQuantity", "", "totalPrice", "Lcom/ovolab/asw/consumer2/network/model/Price;", "totalPriceWithoutPromotionsWithoutGiftOptions", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "component7", "()Ljava/lang/Integer;", "component8", "component9", "()Ljava/lang/Double;", "component10", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/order/ConsignmentEntry;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getCanOpenIncident", "Ljava/lang/String;", "getConsignmentCode", "getMiraklOrderLineId", "getMiraklOrderLineStatus", "getMiraklOrderLineStatusLabel", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "getOrderEntry", "Ljava/lang/Integer;", "getQuantity", "getShippedQuantity", "Ljava/lang/Double;", "getTotalPrice", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getTotalPriceWithoutPromotionsWithoutGiftOptions", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ConsignmentEntry implements Parcelable {
    public static final Parcelable.Creator<ConsignmentEntry> CREATOR = new Creator();

    @SerializedName("canOpenIncident")
    private final Boolean canOpenIncident;

    @SerializedName("consignmentCode")
    private final String consignmentCode;

    @SerializedName("miraklOrderLineId")
    private final String miraklOrderLineId;

    @SerializedName("miraklOrderLineStatus")
    private final String miraklOrderLineStatus;

    @SerializedName("miraklOrderLineStatusLabel")
    private final String miraklOrderLineStatusLabel;

    @SerializedName("orderEntry")
    private final OrderEntry orderEntry;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("shippedQuantity")
    private final Integer shippedQuantity;

    @SerializedName("totalPrice")
    private final Double totalPrice;

    @SerializedName("totalPriceWithoutPromotionsWithoutGiftOptions")
    private final Price totalPriceWithoutPromotionsWithoutGiftOptions;

    /* JADX INFO: compiled from: OrderEntry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ConsignmentEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConsignmentEntry createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ConsignmentEntry(boolValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : OrderEntry.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConsignmentEntry[] newArray(int i11) {
            return new ConsignmentEntry[i11];
        }
    }

    public ConsignmentEntry(Boolean bool, String str, String str2, String str3, String str4, OrderEntry orderEntry, Integer num, Integer num2, Double d11, Price price) {
        this.canOpenIncident = bool;
        this.consignmentCode = str;
        this.miraklOrderLineId = str2;
        this.miraklOrderLineStatus = str3;
        this.miraklOrderLineStatusLabel = str4;
        this.orderEntry = orderEntry;
        this.quantity = num;
        this.shippedQuantity = num2;
        this.totalPrice = d11;
        this.totalPriceWithoutPromotionsWithoutGiftOptions = price;
    }

    public static /* synthetic */ ConsignmentEntry copy$default(ConsignmentEntry consignmentEntry, Boolean bool, String str, String str2, String str3, String str4, OrderEntry orderEntry, Integer num, Integer num2, Double d11, Price price, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = consignmentEntry.canOpenIncident;
        }
        if ((i11 & 2) != 0) {
            str = consignmentEntry.consignmentCode;
        }
        if ((i11 & 4) != 0) {
            str2 = consignmentEntry.miraklOrderLineId;
        }
        if ((i11 & 8) != 0) {
            str3 = consignmentEntry.miraklOrderLineStatus;
        }
        if ((i11 & 16) != 0) {
            str4 = consignmentEntry.miraklOrderLineStatusLabel;
        }
        if ((i11 & 32) != 0) {
            orderEntry = consignmentEntry.orderEntry;
        }
        if ((i11 & 64) != 0) {
            num = consignmentEntry.quantity;
        }
        if ((i11 & 128) != 0) {
            num2 = consignmentEntry.shippedQuantity;
        }
        if ((i11 & 256) != 0) {
            d11 = consignmentEntry.totalPrice;
        }
        if ((i11 & 512) != 0) {
            price = consignmentEntry.totalPriceWithoutPromotionsWithoutGiftOptions;
        }
        Double d12 = d11;
        Price price2 = price;
        Integer num3 = num;
        Integer num4 = num2;
        String str5 = str4;
        OrderEntry orderEntry2 = orderEntry;
        return consignmentEntry.copy(bool, str, str2, str3, str5, orderEntry2, num3, num4, d12, price2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getCanOpenIncident() {
        return this.canOpenIncident;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Price getTotalPriceWithoutPromotionsWithoutGiftOptions() {
        return this.totalPriceWithoutPromotionsWithoutGiftOptions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConsignmentCode() {
        return this.consignmentCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMiraklOrderLineId() {
        return this.miraklOrderLineId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMiraklOrderLineStatus() {
        return this.miraklOrderLineStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMiraklOrderLineStatusLabel() {
        return this.miraklOrderLineStatusLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrderEntry getOrderEntry() {
        return this.orderEntry;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getShippedQuantity() {
        return this.shippedQuantity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    public final ConsignmentEntry copy(Boolean canOpenIncident, String consignmentCode, String miraklOrderLineId, String miraklOrderLineStatus, String miraklOrderLineStatusLabel, OrderEntry orderEntry, Integer quantity, Integer shippedQuantity, Double totalPrice, Price totalPriceWithoutPromotionsWithoutGiftOptions) {
        return new ConsignmentEntry(canOpenIncident, consignmentCode, miraklOrderLineId, miraklOrderLineStatus, miraklOrderLineStatusLabel, orderEntry, quantity, shippedQuantity, totalPrice, totalPriceWithoutPromotionsWithoutGiftOptions);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsignmentEntry)) {
            return false;
        }
        ConsignmentEntry consignmentEntry = (ConsignmentEntry) other;
        return s.e(this.canOpenIncident, consignmentEntry.canOpenIncident) && s.e(this.consignmentCode, consignmentEntry.consignmentCode) && s.e(this.miraklOrderLineId, consignmentEntry.miraklOrderLineId) && s.e(this.miraklOrderLineStatus, consignmentEntry.miraklOrderLineStatus) && s.e(this.miraklOrderLineStatusLabel, consignmentEntry.miraklOrderLineStatusLabel) && s.e(this.orderEntry, consignmentEntry.orderEntry) && s.e(this.quantity, consignmentEntry.quantity) && s.e(this.shippedQuantity, consignmentEntry.shippedQuantity) && s.e(this.totalPrice, consignmentEntry.totalPrice) && s.e(this.totalPriceWithoutPromotionsWithoutGiftOptions, consignmentEntry.totalPriceWithoutPromotionsWithoutGiftOptions);
    }

    public final Boolean getCanOpenIncident() {
        return this.canOpenIncident;
    }

    public final String getConsignmentCode() {
        return this.consignmentCode;
    }

    public final String getMiraklOrderLineId() {
        return this.miraklOrderLineId;
    }

    public final String getMiraklOrderLineStatus() {
        return this.miraklOrderLineStatus;
    }

    public final String getMiraklOrderLineStatusLabel() {
        return this.miraklOrderLineStatusLabel;
    }

    public final OrderEntry getOrderEntry() {
        return this.orderEntry;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final Integer getShippedQuantity() {
        return this.shippedQuantity;
    }

    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    public final Price getTotalPriceWithoutPromotionsWithoutGiftOptions() {
        return this.totalPriceWithoutPromotionsWithoutGiftOptions;
    }

    public int hashCode() {
        Boolean bool = this.canOpenIncident;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.consignmentCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.miraklOrderLineId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.miraklOrderLineStatus;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.miraklOrderLineStatusLabel;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        OrderEntry orderEntry = this.orderEntry;
        int iHashCode6 = (iHashCode5 + (orderEntry == null ? 0 : orderEntry.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.shippedQuantity;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d11 = this.totalPrice;
        int iHashCode9 = (iHashCode8 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Price price = this.totalPriceWithoutPromotionsWithoutGiftOptions;
        return iHashCode9 + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "ConsignmentEntry(canOpenIncident=" + this.canOpenIncident + ", consignmentCode=" + this.consignmentCode + ", miraklOrderLineId=" + this.miraklOrderLineId + ", miraklOrderLineStatus=" + this.miraklOrderLineStatus + ", miraklOrderLineStatusLabel=" + this.miraklOrderLineStatusLabel + ", orderEntry=" + this.orderEntry + ", quantity=" + this.quantity + ", shippedQuantity=" + this.shippedQuantity + ", totalPrice=" + this.totalPrice + ", totalPriceWithoutPromotionsWithoutGiftOptions=" + this.totalPriceWithoutPromotionsWithoutGiftOptions + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.canOpenIncident;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.consignmentCode);
        dest.writeString(this.miraklOrderLineId);
        dest.writeString(this.miraklOrderLineStatus);
        dest.writeString(this.miraklOrderLineStatusLabel);
        OrderEntry orderEntry = this.orderEntry;
        if (orderEntry == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orderEntry.writeToParcel(dest, flags);
        }
        Integer num = this.quantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.shippedQuantity;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Double d11 = this.totalPrice;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Price price = this.totalPriceWithoutPromotionsWithoutGiftOptions;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ ConsignmentEntry(Boolean bool, String str, String str2, String str3, String str4, OrderEntry orderEntry, Integer num, Integer num2, Double d11, Price price, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, orderEntry, (i11 & 64) != 0 ? null : num, (i11 & 128) != 0 ? null : num2, (i11 & 256) != 0 ? null : d11, (i11 & 512) != 0 ? null : price);
    }
}
