package com.ovolab.asw.consumer2.network.model.cart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Cart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJX\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\"\u0010\u001eJ\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u0015J\u001a\u0010&\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b.\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b1\u0010\u001e¨\u00062"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/CartModification;", "Landroid/os/Parcelable;", "", "deliveryModeChanged", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entry", "", "quantity", "quantityAdded", "", "statusCode", "statusMessage", "<init>", "(Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "component3", "()Ljava/lang/Integer;", "component4", "component5", "()Ljava/lang/String;", "component6", "copy", "(Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/cart/CartModification;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getDeliveryModeChanged", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "getEntry", "Ljava/lang/Integer;", "getQuantity", "getQuantityAdded", "Ljava/lang/String;", "getStatusCode", "getStatusMessage", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CartModification implements Parcelable {
    public static final Parcelable.Creator<CartModification> CREATOR = new Creator();

    @SerializedName("deliveryModeChanged")
    private final Boolean deliveryModeChanged;

    @SerializedName("entry")
    private final OrderEntry entry;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("quantityAdded")
    private final Integer quantityAdded;

    @SerializedName("statusCode")
    private final String statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    /* JADX INFO: compiled from: Cart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<CartModification> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartModification createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new CartModification(boolValueOf, parcel.readInt() == 0 ? null : OrderEntry.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartModification[] newArray(int i11) {
            return new CartModification[i11];
        }
    }

    public CartModification() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CartModification copy$default(CartModification cartModification, Boolean bool, OrderEntry orderEntry, Integer num, Integer num2, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = cartModification.deliveryModeChanged;
        }
        if ((i11 & 2) != 0) {
            orderEntry = cartModification.entry;
        }
        if ((i11 & 4) != 0) {
            num = cartModification.quantity;
        }
        if ((i11 & 8) != 0) {
            num2 = cartModification.quantityAdded;
        }
        if ((i11 & 16) != 0) {
            str = cartModification.statusCode;
        }
        if ((i11 & 32) != 0) {
            str2 = cartModification.statusMessage;
        }
        String str3 = str;
        String str4 = str2;
        return cartModification.copy(bool, orderEntry, num, num2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getDeliveryModeChanged() {
        return this.deliveryModeChanged;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderEntry getEntry() {
        return this.entry;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getQuantityAdded() {
        return this.quantityAdded;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final CartModification copy(Boolean deliveryModeChanged, OrderEntry entry, Integer quantity, Integer quantityAdded, String statusCode, String statusMessage) {
        return new CartModification(deliveryModeChanged, entry, quantity, quantityAdded, statusCode, statusMessage);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartModification)) {
            return false;
        }
        CartModification cartModification = (CartModification) other;
        return s.e(this.deliveryModeChanged, cartModification.deliveryModeChanged) && s.e(this.entry, cartModification.entry) && s.e(this.quantity, cartModification.quantity) && s.e(this.quantityAdded, cartModification.quantityAdded) && s.e(this.statusCode, cartModification.statusCode) && s.e(this.statusMessage, cartModification.statusMessage);
    }

    public final Boolean getDeliveryModeChanged() {
        return this.deliveryModeChanged;
    }

    public final OrderEntry getEntry() {
        return this.entry;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final Integer getQuantityAdded() {
        return this.quantityAdded;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public int hashCode() {
        Boolean bool = this.deliveryModeChanged;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        OrderEntry orderEntry = this.entry;
        int iHashCode2 = (iHashCode + (orderEntry == null ? 0 : orderEntry.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.quantityAdded;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.statusCode;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.statusMessage;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CartModification(deliveryModeChanged=" + this.deliveryModeChanged + ", entry=" + this.entry + ", quantity=" + this.quantity + ", quantityAdded=" + this.quantityAdded + ", statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.deliveryModeChanged;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        OrderEntry orderEntry = this.entry;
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
        Integer num2 = this.quantityAdded;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.statusCode);
        dest.writeString(this.statusMessage);
    }

    public CartModification(Boolean bool, OrderEntry orderEntry, Integer num, Integer num2, String str, String str2) {
        this.deliveryModeChanged = bool;
        this.entry = orderEntry;
        this.quantity = num;
        this.quantityAdded = num2;
        this.statusCode = str;
        this.statusMessage = str2;
    }

    public /* synthetic */ CartModification(Boolean bool, OrderEntry orderEntry, Integer num, Integer num2, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : orderEntry, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : num2, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? null : str2);
    }
}
