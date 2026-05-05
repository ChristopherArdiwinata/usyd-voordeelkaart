package com.ovolab.asw.consumer2.network.model.order.delivery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeliveryOrderEntryGroup.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0012\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010%J\u0012\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b.\u0010'J\u0012\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b/\u0010'J\u0012\u00100\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b2\u00101J¬\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b5\u0010'J\u0010\u00106\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b6\u0010\u001fJ\u001a\u00109\u001a\u00020\u00132\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010!R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\b>\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\b@\u0010%R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bB\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010C\u001a\u0004\bD\u0010)R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\bE\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010F\u001a\u0004\bG\u0010,R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\bH\u0010%R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010A\u001a\u0004\bI\u0010'R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010A\u001a\u0004\bJ\u0010'R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010K\u001a\u0004\bL\u00101R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010K\u001a\u0004\bM\u00101¨\u0006N"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "deliveryAddress", "", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entries", "", "quantity", "", "consignmentCode", "Lcom/ovolab/asw/consumer2/network/model/Price;", "totalPriceWithTax", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "availableShippingOptions", "selectedShippingOption", "leadTimeToShip", "shopId", "shopName", "", "digital", "marketplace", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/lang/String;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component6", "component7", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "component8", "component9", "component10", "component11", "()Ljava/lang/Boolean;", "component12", "copy", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getDeliveryAddress", "Ljava/util/List;", "getEntries", "Ljava/lang/Integer;", "getQuantity", "Ljava/lang/String;", "getConsignmentCode", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getTotalPriceWithTax", "getAvailableShippingOptions", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "getSelectedShippingOption", "getLeadTimeToShip", "getShopId", "getShopName", "Ljava/lang/Boolean;", "getDigital", "getMarketplace", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryOrderEntryGroup implements Parcelable {
    public static final Parcelable.Creator<DeliveryOrderEntryGroup> CREATOR = new Creator();

    @SerializedName("availableShippingOptions")
    private final List<DeliveryMode> availableShippingOptions;

    @SerializedName("consignmentCode")
    private final String consignmentCode;

    @SerializedName("deliveryAddress")
    private final Address deliveryAddress;

    @SerializedName("digital")
    private final Boolean digital;

    @SerializedName("entries")
    private final List<OrderEntry> entries;

    @SerializedName("leadTimeToShip")
    private final Integer leadTimeToShip;

    @SerializedName("marketplace")
    private final Boolean marketplace;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("selectedShippingOption")
    private final DeliveryMode selectedShippingOption;

    @SerializedName("shopId")
    private final String shopId;

    @SerializedName("shopName")
    private final String shopName;

    @SerializedName("totalPriceWithTax")
    private final Price totalPriceWithTax;

    /* JADX INFO: compiled from: DeliveryOrderEntryGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliveryOrderEntryGroup> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryOrderEntryGroup createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(OrderEntry.CREATOR.createFromParcel(parcel));
                }
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string = parcel.readString();
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(DeliveryMode.CREATOR.createFromParcel(parcel));
                }
            }
            return new DeliveryOrderEntryGroup(addressCreateFromParcel, arrayList, numValueOf, string, priceCreateFromParcel, arrayList2, parcel.readInt() == 0 ? null : DeliveryMode.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryOrderEntryGroup[] newArray(int i11) {
            return new DeliveryOrderEntryGroup[i11];
        }
    }

    public DeliveryOrderEntryGroup(Address address, List<OrderEntry> list, Integer num, String str, Price price, List<DeliveryMode> list2, DeliveryMode deliveryMode, Integer num2, String str2, String str3, Boolean bool, Boolean bool2) {
        this.deliveryAddress = address;
        this.entries = list;
        this.quantity = num;
        this.consignmentCode = str;
        this.totalPriceWithTax = price;
        this.availableShippingOptions = list2;
        this.selectedShippingOption = deliveryMode;
        this.leadTimeToShip = num2;
        this.shopId = str2;
        this.shopName = str3;
        this.digital = bool;
        this.marketplace = bool2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryOrderEntryGroup copy$default(DeliveryOrderEntryGroup deliveryOrderEntryGroup, Address address, List list, Integer num, String str, Price price, List list2, DeliveryMode deliveryMode, Integer num2, String str2, String str3, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            address = deliveryOrderEntryGroup.deliveryAddress;
        }
        if ((i11 & 2) != 0) {
            list = deliveryOrderEntryGroup.entries;
        }
        if ((i11 & 4) != 0) {
            num = deliveryOrderEntryGroup.quantity;
        }
        if ((i11 & 8) != 0) {
            str = deliveryOrderEntryGroup.consignmentCode;
        }
        if ((i11 & 16) != 0) {
            price = deliveryOrderEntryGroup.totalPriceWithTax;
        }
        if ((i11 & 32) != 0) {
            list2 = deliveryOrderEntryGroup.availableShippingOptions;
        }
        if ((i11 & 64) != 0) {
            deliveryMode = deliveryOrderEntryGroup.selectedShippingOption;
        }
        if ((i11 & 128) != 0) {
            num2 = deliveryOrderEntryGroup.leadTimeToShip;
        }
        if ((i11 & 256) != 0) {
            str2 = deliveryOrderEntryGroup.shopId;
        }
        if ((i11 & 512) != 0) {
            str3 = deliveryOrderEntryGroup.shopName;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            bool = deliveryOrderEntryGroup.digital;
        }
        if ((i11 & 2048) != 0) {
            bool2 = deliveryOrderEntryGroup.marketplace;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        String str4 = str2;
        String str5 = str3;
        DeliveryMode deliveryMode2 = deliveryMode;
        Integer num3 = num2;
        Price price2 = price;
        List list3 = list2;
        return deliveryOrderEntryGroup.copy(address, list, num, str, price2, list3, deliveryMode2, num3, str4, str5, bool3, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Address getDeliveryAddress() {
        return this.deliveryAddress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getShopName() {
        return this.shopName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getDigital() {
        return this.digital;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getMarketplace() {
        return this.marketplace;
    }

    public final List<OrderEntry> component2() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConsignmentCode() {
        return this.consignmentCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Price getTotalPriceWithTax() {
        return this.totalPriceWithTax;
    }

    public final List<DeliveryMode> component6() {
        return this.availableShippingOptions;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DeliveryMode getSelectedShippingOption() {
        return this.selectedShippingOption;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getLeadTimeToShip() {
        return this.leadTimeToShip;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getShopId() {
        return this.shopId;
    }

    public final DeliveryOrderEntryGroup copy(Address deliveryAddress, List<OrderEntry> entries, Integer quantity, String consignmentCode, Price totalPriceWithTax, List<DeliveryMode> availableShippingOptions, DeliveryMode selectedShippingOption, Integer leadTimeToShip, String shopId, String shopName, Boolean digital, Boolean marketplace) {
        return new DeliveryOrderEntryGroup(deliveryAddress, entries, quantity, consignmentCode, totalPriceWithTax, availableShippingOptions, selectedShippingOption, leadTimeToShip, shopId, shopName, digital, marketplace);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryOrderEntryGroup)) {
            return false;
        }
        DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) other;
        return s.e(this.deliveryAddress, deliveryOrderEntryGroup.deliveryAddress) && s.e(this.entries, deliveryOrderEntryGroup.entries) && s.e(this.quantity, deliveryOrderEntryGroup.quantity) && s.e(this.consignmentCode, deliveryOrderEntryGroup.consignmentCode) && s.e(this.totalPriceWithTax, deliveryOrderEntryGroup.totalPriceWithTax) && s.e(this.availableShippingOptions, deliveryOrderEntryGroup.availableShippingOptions) && s.e(this.selectedShippingOption, deliveryOrderEntryGroup.selectedShippingOption) && s.e(this.leadTimeToShip, deliveryOrderEntryGroup.leadTimeToShip) && s.e(this.shopId, deliveryOrderEntryGroup.shopId) && s.e(this.shopName, deliveryOrderEntryGroup.shopName) && s.e(this.digital, deliveryOrderEntryGroup.digital) && s.e(this.marketplace, deliveryOrderEntryGroup.marketplace);
    }

    public final List<DeliveryMode> getAvailableShippingOptions() {
        return this.availableShippingOptions;
    }

    public final String getConsignmentCode() {
        return this.consignmentCode;
    }

    public final Address getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public final Boolean getDigital() {
        return this.digital;
    }

    public final List<OrderEntry> getEntries() {
        return this.entries;
    }

    public final Integer getLeadTimeToShip() {
        return this.leadTimeToShip;
    }

    public final Boolean getMarketplace() {
        return this.marketplace;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final DeliveryMode getSelectedShippingOption() {
        return this.selectedShippingOption;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final Price getTotalPriceWithTax() {
        return this.totalPriceWithTax;
    }

    public int hashCode() {
        Address address = this.deliveryAddress;
        int iHashCode = (address == null ? 0 : address.hashCode()) * 31;
        List<OrderEntry> list = this.entries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.consignmentCode;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Price price = this.totalPriceWithTax;
        int iHashCode5 = (iHashCode4 + (price == null ? 0 : price.hashCode())) * 31;
        List<DeliveryMode> list2 = this.availableShippingOptions;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        DeliveryMode deliveryMode = this.selectedShippingOption;
        int iHashCode7 = (iHashCode6 + (deliveryMode == null ? 0 : deliveryMode.hashCode())) * 31;
        Integer num2 = this.leadTimeToShip;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.shopId;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shopName;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.digital;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.marketplace;
        return iHashCode11 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "DeliveryOrderEntryGroup(deliveryAddress=" + this.deliveryAddress + ", entries=" + this.entries + ", quantity=" + this.quantity + ", consignmentCode=" + this.consignmentCode + ", totalPriceWithTax=" + this.totalPriceWithTax + ", availableShippingOptions=" + this.availableShippingOptions + ", selectedShippingOption=" + this.selectedShippingOption + ", leadTimeToShip=" + this.leadTimeToShip + ", shopId=" + this.shopId + ", shopName=" + this.shopName + ", digital=" + this.digital + ", marketplace=" + this.marketplace + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Address address = this.deliveryAddress;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        List<OrderEntry> list = this.entries;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<OrderEntry> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Integer num = this.quantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.consignmentCode);
        Price price = this.totalPriceWithTax;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        List<DeliveryMode> list2 = this.availableShippingOptions;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<DeliveryMode> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        DeliveryMode deliveryMode = this.selectedShippingOption;
        if (deliveryMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deliveryMode.writeToParcel(dest, flags);
        }
        Integer num2 = this.leadTimeToShip;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.shopId);
        dest.writeString(this.shopName);
        Boolean bool = this.digital;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.marketplace;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ DeliveryOrderEntryGroup(Address address, List list, Integer num, String str, Price price, List list2, DeliveryMode deliveryMode, Integer num2, String str2, String str3, Boolean bool, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(address, list, num, str, price, (i11 & 32) != 0 ? null : list2, (i11 & 64) != 0 ? null : deliveryMode, (i11 & 128) != 0 ? null : num2, (i11 & 256) != 0 ? null : str2, (i11 & 512) != 0 ? null : str3, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : bool, (i11 & 2048) != 0 ? null : bool2);
    }
}
