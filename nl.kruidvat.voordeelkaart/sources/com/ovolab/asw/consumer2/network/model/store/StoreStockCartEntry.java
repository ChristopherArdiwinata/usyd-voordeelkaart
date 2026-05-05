package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Stock;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoreStockCart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0014¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreStockCartEntry;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entry", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "stock", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Lcom/ovolab/asw/consumer2/network/model/product/Stock;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Lcom/ovolab/asw/consumer2/network/model/product/Stock;)Lcom/ovolab/asw/consumer2/network/model/store/StoreStockCartEntry;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "getEntry", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "getStock", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreStockCartEntry implements Parcelable {
    public static final Parcelable.Creator<StoreStockCartEntry> CREATOR = new Creator();

    @SerializedName("entry")
    private final OrderEntry entry;

    @SerializedName("stock")
    private final Stock stock;

    /* JADX INFO: compiled from: StoreStockCart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<StoreStockCartEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockCartEntry createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new StoreStockCartEntry(parcel.readInt() == 0 ? null : OrderEntry.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Stock.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockCartEntry[] newArray(int i11) {
            return new StoreStockCartEntry[i11];
        }
    }

    public StoreStockCartEntry(OrderEntry orderEntry, Stock stock) {
        this.entry = orderEntry;
        this.stock = stock;
    }

    public static /* synthetic */ StoreStockCartEntry copy$default(StoreStockCartEntry storeStockCartEntry, OrderEntry orderEntry, Stock stock, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            orderEntry = storeStockCartEntry.entry;
        }
        if ((i11 & 2) != 0) {
            stock = storeStockCartEntry.stock;
        }
        return storeStockCartEntry.copy(orderEntry, stock);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderEntry getEntry() {
        return this.entry;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Stock getStock() {
        return this.stock;
    }

    public final StoreStockCartEntry copy(OrderEntry entry, Stock stock) {
        return new StoreStockCartEntry(entry, stock);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreStockCartEntry)) {
            return false;
        }
        StoreStockCartEntry storeStockCartEntry = (StoreStockCartEntry) other;
        return s.e(this.entry, storeStockCartEntry.entry) && s.e(this.stock, storeStockCartEntry.stock);
    }

    public final OrderEntry getEntry() {
        return this.entry;
    }

    public final Stock getStock() {
        return this.stock;
    }

    public int hashCode() {
        OrderEntry orderEntry = this.entry;
        int iHashCode = (orderEntry == null ? 0 : orderEntry.hashCode()) * 31;
        Stock stock = this.stock;
        return iHashCode + (stock != null ? stock.hashCode() : 0);
    }

    public String toString() {
        return "StoreStockCartEntry(entry=" + this.entry + ", stock=" + this.stock + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        OrderEntry orderEntry = this.entry;
        if (orderEntry == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orderEntry.writeToParcel(dest, flags);
        }
        Stock stock = this.stock;
        if (stock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stock.writeToParcel(dest, flags);
        }
    }
}
