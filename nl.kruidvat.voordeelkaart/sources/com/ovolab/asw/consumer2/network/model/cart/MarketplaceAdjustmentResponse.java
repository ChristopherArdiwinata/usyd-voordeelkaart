package com.ovolab.asw.consumer2.network.model.cart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MarketplaceAdjustmentResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJL\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u001d¨\u00060"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/MarketplaceAdjustmentResponse;", "Landroid/os/Parcelable;", "", "messageCode", "Lcom/ovolab/asw/consumer2/network/model/Price;", "wasPrice", "nowPrice", "", "newStock", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entry", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component3", "component4", "()Ljava/lang/Integer;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;)Lcom/ovolab/asw/consumer2/network/model/cart/MarketplaceAdjustmentResponse;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessageCode", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getWasPrice", "getNowPrice", "Ljava/lang/Integer;", "getNewStock", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "getEntry", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MarketplaceAdjustmentResponse implements Parcelable {
    public static final Parcelable.Creator<MarketplaceAdjustmentResponse> CREATOR = new Creator();

    @SerializedName("entry")
    private final OrderEntry entry;

    @SerializedName("messageCode")
    private final String messageCode;

    @SerializedName("newStock")
    private final Integer newStock;

    @SerializedName("nowPrice")
    private final Price nowPrice;

    @SerializedName("wasPrice")
    private final Price wasPrice;

    /* JADX INFO: compiled from: MarketplaceAdjustmentResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<MarketplaceAdjustmentResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MarketplaceAdjustmentResponse createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new MarketplaceAdjustmentResponse(parcel.readString(), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? OrderEntry.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MarketplaceAdjustmentResponse[] newArray(int i11) {
            return new MarketplaceAdjustmentResponse[i11];
        }
    }

    public MarketplaceAdjustmentResponse(String str, Price price, Price price2, Integer num, OrderEntry orderEntry) {
        this.messageCode = str;
        this.wasPrice = price;
        this.nowPrice = price2;
        this.newStock = num;
        this.entry = orderEntry;
    }

    public static /* synthetic */ MarketplaceAdjustmentResponse copy$default(MarketplaceAdjustmentResponse marketplaceAdjustmentResponse, String str, Price price, Price price2, Integer num, OrderEntry orderEntry, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = marketplaceAdjustmentResponse.messageCode;
        }
        if ((i11 & 2) != 0) {
            price = marketplaceAdjustmentResponse.wasPrice;
        }
        if ((i11 & 4) != 0) {
            price2 = marketplaceAdjustmentResponse.nowPrice;
        }
        if ((i11 & 8) != 0) {
            num = marketplaceAdjustmentResponse.newStock;
        }
        if ((i11 & 16) != 0) {
            orderEntry = marketplaceAdjustmentResponse.entry;
        }
        OrderEntry orderEntry2 = orderEntry;
        Price price3 = price2;
        return marketplaceAdjustmentResponse.copy(str, price, price3, num, orderEntry2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageCode() {
        return this.messageCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Price getWasPrice() {
        return this.wasPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Price getNowPrice() {
        return this.nowPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getNewStock() {
        return this.newStock;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrderEntry getEntry() {
        return this.entry;
    }

    public final MarketplaceAdjustmentResponse copy(String messageCode, Price wasPrice, Price nowPrice, Integer newStock, OrderEntry entry) {
        return new MarketplaceAdjustmentResponse(messageCode, wasPrice, nowPrice, newStock, entry);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketplaceAdjustmentResponse)) {
            return false;
        }
        MarketplaceAdjustmentResponse marketplaceAdjustmentResponse = (MarketplaceAdjustmentResponse) other;
        return s.e(this.messageCode, marketplaceAdjustmentResponse.messageCode) && s.e(this.wasPrice, marketplaceAdjustmentResponse.wasPrice) && s.e(this.nowPrice, marketplaceAdjustmentResponse.nowPrice) && s.e(this.newStock, marketplaceAdjustmentResponse.newStock) && s.e(this.entry, marketplaceAdjustmentResponse.entry);
    }

    public final OrderEntry getEntry() {
        return this.entry;
    }

    public final String getMessageCode() {
        return this.messageCode;
    }

    public final Integer getNewStock() {
        return this.newStock;
    }

    public final Price getNowPrice() {
        return this.nowPrice;
    }

    public final Price getWasPrice() {
        return this.wasPrice;
    }

    public int hashCode() {
        String str = this.messageCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Price price = this.wasPrice;
        int iHashCode2 = (iHashCode + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.nowPrice;
        int iHashCode3 = (iHashCode2 + (price2 == null ? 0 : price2.hashCode())) * 31;
        Integer num = this.newStock;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        OrderEntry orderEntry = this.entry;
        return iHashCode4 + (orderEntry != null ? orderEntry.hashCode() : 0);
    }

    public String toString() {
        return "MarketplaceAdjustmentResponse(messageCode=" + this.messageCode + ", wasPrice=" + this.wasPrice + ", nowPrice=" + this.nowPrice + ", newStock=" + this.newStock + ", entry=" + this.entry + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.messageCode);
        Price price = this.wasPrice;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Price price2 = this.nowPrice;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        Integer num = this.newStock;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        OrderEntry orderEntry = this.entry;
        if (orderEntry == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orderEntry.writeToParcel(dest, flags);
        }
    }
}
