package com.ovolab.asw.consumer2.network.model.order.delivery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PickupOrderEntryGroup.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JR\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b&\u0010\u0016J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001aR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010 ¨\u00066"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/delivery/PickupOrderEntryGroup;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "deliveryPointOfService", "", "distance", "", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entries", "", "quantity", "Lcom/ovolab/asw/consumer2/network/model/Price;", "totalPriceWithTax", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Ljava/lang/Double;Ljava/util/List;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "component2", "()Ljava/lang/Double;", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/Integer;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Ljava/lang/Double;Ljava/util/List;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/order/delivery/PickupOrderEntryGroup;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getDeliveryPointOfService", "Ljava/lang/Double;", "getDistance", "Ljava/util/List;", "getEntries", "Ljava/lang/Integer;", "getQuantity", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getTotalPriceWithTax", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PickupOrderEntryGroup implements Parcelable {
    public static final Parcelable.Creator<PickupOrderEntryGroup> CREATOR = new Creator();

    @SerializedName("deliveryPointOfService")
    private final StoreStock deliveryPointOfService;

    @SerializedName("distance")
    private final Double distance;

    @SerializedName("entries")
    private final List<OrderEntry> entries;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("totalPriceWithTax")
    private final Price totalPriceWithTax;

    /* JADX INFO: compiled from: PickupOrderEntryGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PickupOrderEntryGroup> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PickupOrderEntryGroup createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            StoreStock storeStockCreateFromParcel = parcel.readInt() == 0 ? null : StoreStock.CREATOR.createFromParcel(parcel);
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(OrderEntry.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new PickupOrderEntryGroup(storeStockCreateFromParcel, dValueOf, arrayList, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PickupOrderEntryGroup[] newArray(int i11) {
            return new PickupOrderEntryGroup[i11];
        }
    }

    public PickupOrderEntryGroup(StoreStock storeStock, Double d11, List<OrderEntry> list, Integer num, Price price) {
        this.deliveryPointOfService = storeStock;
        this.distance = d11;
        this.entries = list;
        this.quantity = num;
        this.totalPriceWithTax = price;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupOrderEntryGroup copy$default(PickupOrderEntryGroup pickupOrderEntryGroup, StoreStock storeStock, Double d11, List list, Integer num, Price price, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            storeStock = pickupOrderEntryGroup.deliveryPointOfService;
        }
        if ((i11 & 2) != 0) {
            d11 = pickupOrderEntryGroup.distance;
        }
        if ((i11 & 4) != 0) {
            list = pickupOrderEntryGroup.entries;
        }
        if ((i11 & 8) != 0) {
            num = pickupOrderEntryGroup.quantity;
        }
        if ((i11 & 16) != 0) {
            price = pickupOrderEntryGroup.totalPriceWithTax;
        }
        Price price2 = price;
        List list2 = list;
        return pickupOrderEntryGroup.copy(storeStock, d11, list2, num, price2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StoreStock getDeliveryPointOfService() {
        return this.deliveryPointOfService;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getDistance() {
        return this.distance;
    }

    public final List<OrderEntry> component3() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Price getTotalPriceWithTax() {
        return this.totalPriceWithTax;
    }

    public final PickupOrderEntryGroup copy(StoreStock deliveryPointOfService, Double distance, List<OrderEntry> entries, Integer quantity, Price totalPriceWithTax) {
        return new PickupOrderEntryGroup(deliveryPointOfService, distance, entries, quantity, totalPriceWithTax);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupOrderEntryGroup)) {
            return false;
        }
        PickupOrderEntryGroup pickupOrderEntryGroup = (PickupOrderEntryGroup) other;
        return s.e(this.deliveryPointOfService, pickupOrderEntryGroup.deliveryPointOfService) && s.e(this.distance, pickupOrderEntryGroup.distance) && s.e(this.entries, pickupOrderEntryGroup.entries) && s.e(this.quantity, pickupOrderEntryGroup.quantity) && s.e(this.totalPriceWithTax, pickupOrderEntryGroup.totalPriceWithTax);
    }

    public final StoreStock getDeliveryPointOfService() {
        return this.deliveryPointOfService;
    }

    public final Double getDistance() {
        return this.distance;
    }

    public final List<OrderEntry> getEntries() {
        return this.entries;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final Price getTotalPriceWithTax() {
        return this.totalPriceWithTax;
    }

    public int hashCode() {
        StoreStock storeStock = this.deliveryPointOfService;
        int iHashCode = (storeStock == null ? 0 : storeStock.hashCode()) * 31;
        Double d11 = this.distance;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        List<OrderEntry> list = this.entries;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Price price = this.totalPriceWithTax;
        return iHashCode4 + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "PickupOrderEntryGroup(deliveryPointOfService=" + this.deliveryPointOfService + ", distance=" + this.distance + ", entries=" + this.entries + ", quantity=" + this.quantity + ", totalPriceWithTax=" + this.totalPriceWithTax + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        StoreStock storeStock = this.deliveryPointOfService;
        if (storeStock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeStock.writeToParcel(dest, flags);
        }
        Double d11 = this.distance;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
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
        Price price = this.totalPriceWithTax;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
    }
}
