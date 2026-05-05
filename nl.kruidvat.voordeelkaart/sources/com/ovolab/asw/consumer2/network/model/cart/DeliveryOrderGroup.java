package com.ovolab.asw.consumer2.network.model.cart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeliveryOrderGroup.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#Jj\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0019J\u0010\u0010'\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b'\u0010\u0017J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b1\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b2\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u001fR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010!R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b8\u0010#¨\u00069"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/DeliveryOrderGroup;", "Landroid/os/Parcelable;", "", "quantity", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entry", "shopName", "shopId", "", "leadTimeToShip", "", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "availableShippingOptions", "selectedShippingOption", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "()Ljava/util/List;", "component7", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;)Lcom/ovolab/asw/consumer2/network/model/cart/DeliveryOrderGroup;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getQuantity", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "getEntry", "getShopName", "getShopId", "Ljava/lang/Integer;", "getLeadTimeToShip", "Ljava/util/List;", "getAvailableShippingOptions", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "getSelectedShippingOption", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryOrderGroup implements Parcelable {
    public static final Parcelable.Creator<DeliveryOrderGroup> CREATOR = new Creator();

    @SerializedName("availableShippingOptions")
    private final List<DeliveryMode> availableShippingOptions;

    @SerializedName("entry")
    private final OrderEntry entry;

    @SerializedName("leadTimeToShip")
    private final Integer leadTimeToShip;

    @SerializedName("quantity")
    private final String quantity;

    @SerializedName("selectedShippingOption")
    private final DeliveryMode selectedShippingOption;

    @SerializedName("shopId")
    private final String shopId;

    @SerializedName("shopName")
    private final String shopName;

    /* JADX INFO: compiled from: DeliveryOrderGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliveryOrderGroup> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryOrderGroup createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            OrderEntry orderEntryCreateFromParcel = parcel.readInt() == 0 ? null : OrderEntry.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(DeliveryMode.CREATOR.createFromParcel(parcel));
                }
            }
            return new DeliveryOrderGroup(string, orderEntryCreateFromParcel, string2, string3, numValueOf, arrayList, parcel.readInt() != 0 ? DeliveryMode.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryOrderGroup[] newArray(int i11) {
            return new DeliveryOrderGroup[i11];
        }
    }

    public DeliveryOrderGroup() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryOrderGroup copy$default(DeliveryOrderGroup deliveryOrderGroup, String str, OrderEntry orderEntry, String str2, String str3, Integer num, List list, DeliveryMode deliveryMode, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = deliveryOrderGroup.quantity;
        }
        if ((i11 & 2) != 0) {
            orderEntry = deliveryOrderGroup.entry;
        }
        if ((i11 & 4) != 0) {
            str2 = deliveryOrderGroup.shopName;
        }
        if ((i11 & 8) != 0) {
            str3 = deliveryOrderGroup.shopId;
        }
        if ((i11 & 16) != 0) {
            num = deliveryOrderGroup.leadTimeToShip;
        }
        if ((i11 & 32) != 0) {
            list = deliveryOrderGroup.availableShippingOptions;
        }
        if ((i11 & 64) != 0) {
            deliveryMode = deliveryOrderGroup.selectedShippingOption;
        }
        List list2 = list;
        DeliveryMode deliveryMode2 = deliveryMode;
        Integer num2 = num;
        String str4 = str2;
        return deliveryOrderGroup.copy(str, orderEntry, str4, str3, num2, list2, deliveryMode2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderEntry getEntry() {
        return this.entry;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShopName() {
        return this.shopName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShopId() {
        return this.shopId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getLeadTimeToShip() {
        return this.leadTimeToShip;
    }

    public final List<DeliveryMode> component6() {
        return this.availableShippingOptions;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DeliveryMode getSelectedShippingOption() {
        return this.selectedShippingOption;
    }

    public final DeliveryOrderGroup copy(String quantity, OrderEntry entry, String shopName, String shopId, Integer leadTimeToShip, List<DeliveryMode> availableShippingOptions, DeliveryMode selectedShippingOption) {
        return new DeliveryOrderGroup(quantity, entry, shopName, shopId, leadTimeToShip, availableShippingOptions, selectedShippingOption);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryOrderGroup)) {
            return false;
        }
        DeliveryOrderGroup deliveryOrderGroup = (DeliveryOrderGroup) other;
        return s.e(this.quantity, deliveryOrderGroup.quantity) && s.e(this.entry, deliveryOrderGroup.entry) && s.e(this.shopName, deliveryOrderGroup.shopName) && s.e(this.shopId, deliveryOrderGroup.shopId) && s.e(this.leadTimeToShip, deliveryOrderGroup.leadTimeToShip) && s.e(this.availableShippingOptions, deliveryOrderGroup.availableShippingOptions) && s.e(this.selectedShippingOption, deliveryOrderGroup.selectedShippingOption);
    }

    public final List<DeliveryMode> getAvailableShippingOptions() {
        return this.availableShippingOptions;
    }

    public final OrderEntry getEntry() {
        return this.entry;
    }

    public final Integer getLeadTimeToShip() {
        return this.leadTimeToShip;
    }

    public final String getQuantity() {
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

    public int hashCode() {
        String str = this.quantity;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        OrderEntry orderEntry = this.entry;
        int iHashCode2 = (iHashCode + (orderEntry == null ? 0 : orderEntry.hashCode())) * 31;
        String str2 = this.shopName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shopId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.leadTimeToShip;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        List<DeliveryMode> list = this.availableShippingOptions;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        DeliveryMode deliveryMode = this.selectedShippingOption;
        return iHashCode6 + (deliveryMode != null ? deliveryMode.hashCode() : 0);
    }

    public String toString() {
        return "DeliveryOrderGroup(quantity=" + this.quantity + ", entry=" + this.entry + ", shopName=" + this.shopName + ", shopId=" + this.shopId + ", leadTimeToShip=" + this.leadTimeToShip + ", availableShippingOptions=" + this.availableShippingOptions + ", selectedShippingOption=" + this.selectedShippingOption + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.quantity);
        OrderEntry orderEntry = this.entry;
        if (orderEntry == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orderEntry.writeToParcel(dest, flags);
        }
        dest.writeString(this.shopName);
        dest.writeString(this.shopId);
        Integer num = this.leadTimeToShip;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        List<DeliveryMode> list = this.availableShippingOptions;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<DeliveryMode> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        DeliveryMode deliveryMode = this.selectedShippingOption;
        if (deliveryMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deliveryMode.writeToParcel(dest, flags);
        }
    }

    public DeliveryOrderGroup(String str, OrderEntry orderEntry, String str2, String str3, Integer num, List<DeliveryMode> list, DeliveryMode deliveryMode) {
        this.quantity = str;
        this.entry = orderEntry;
        this.shopName = str2;
        this.shopId = str3;
        this.leadTimeToShip = num;
        this.availableShippingOptions = list;
        this.selectedShippingOption = deliveryMode;
    }

    public /* synthetic */ DeliveryOrderGroup(String str, OrderEntry orderEntry, String str2, String str3, Integer num, List list, DeliveryMode deliveryMode, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : orderEntry, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : list, (i11 & 64) != 0 ? null : deliveryMode);
    }
}
