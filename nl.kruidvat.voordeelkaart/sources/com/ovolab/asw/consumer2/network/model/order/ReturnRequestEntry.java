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

/* JADX INFO: compiled from: ReturnRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0017¨\u0006)"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/ReturnRequestEntry;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "orderEntry", "", "expectedQuantity", "Lcom/ovolab/asw/consumer2/network/model/Price;", "refundAmount", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "component2", "()Ljava/lang/Integer;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/order/ReturnRequestEntry;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "getOrderEntry", "Ljava/lang/Integer;", "getExpectedQuantity", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getRefundAmount", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ReturnRequestEntry implements Parcelable {
    public static final Parcelable.Creator<ReturnRequestEntry> CREATOR = new Creator();

    @SerializedName("expectedQuantity")
    private final Integer expectedQuantity;

    @SerializedName("orderEntry")
    private final OrderEntry orderEntry;

    @SerializedName("refundAmount")
    private final Price refundAmount;

    /* JADX INFO: compiled from: ReturnRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ReturnRequestEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReturnRequestEntry createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ReturnRequestEntry(parcel.readInt() == 0 ? null : OrderEntry.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReturnRequestEntry[] newArray(int i11) {
            return new ReturnRequestEntry[i11];
        }
    }

    public ReturnRequestEntry() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ReturnRequestEntry copy$default(ReturnRequestEntry returnRequestEntry, OrderEntry orderEntry, Integer num, Price price, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            orderEntry = returnRequestEntry.orderEntry;
        }
        if ((i11 & 2) != 0) {
            num = returnRequestEntry.expectedQuantity;
        }
        if ((i11 & 4) != 0) {
            price = returnRequestEntry.refundAmount;
        }
        return returnRequestEntry.copy(orderEntry, num, price);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderEntry getOrderEntry() {
        return this.orderEntry;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getExpectedQuantity() {
        return this.expectedQuantity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Price getRefundAmount() {
        return this.refundAmount;
    }

    public final ReturnRequestEntry copy(OrderEntry orderEntry, Integer expectedQuantity, Price refundAmount) {
        return new ReturnRequestEntry(orderEntry, expectedQuantity, refundAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnRequestEntry)) {
            return false;
        }
        ReturnRequestEntry returnRequestEntry = (ReturnRequestEntry) other;
        return s.e(this.orderEntry, returnRequestEntry.orderEntry) && s.e(this.expectedQuantity, returnRequestEntry.expectedQuantity) && s.e(this.refundAmount, returnRequestEntry.refundAmount);
    }

    public final Integer getExpectedQuantity() {
        return this.expectedQuantity;
    }

    public final OrderEntry getOrderEntry() {
        return this.orderEntry;
    }

    public final Price getRefundAmount() {
        return this.refundAmount;
    }

    public int hashCode() {
        OrderEntry orderEntry = this.orderEntry;
        int iHashCode = (orderEntry == null ? 0 : orderEntry.hashCode()) * 31;
        Integer num = this.expectedQuantity;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Price price = this.refundAmount;
        return iHashCode2 + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "ReturnRequestEntry(orderEntry=" + this.orderEntry + ", expectedQuantity=" + this.expectedQuantity + ", refundAmount=" + this.refundAmount + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        OrderEntry orderEntry = this.orderEntry;
        if (orderEntry == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orderEntry.writeToParcel(dest, flags);
        }
        Integer num = this.expectedQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Price price = this.refundAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
    }

    public ReturnRequestEntry(OrderEntry orderEntry, Integer num, Price price) {
        this.orderEntry = orderEntry;
        this.expectedQuantity = num;
        this.refundAmount = price;
    }

    public /* synthetic */ ReturnRequestEntry(OrderEntry orderEntry, Integer num, Price price, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : orderEntry, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : price);
    }
}
