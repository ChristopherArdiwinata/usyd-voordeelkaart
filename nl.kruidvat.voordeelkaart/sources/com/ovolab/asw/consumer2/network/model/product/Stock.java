package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Stock.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J4\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "Landroid/os/Parcelable;", "", "stockLevel", "", "stockLevelMessage", "Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;", "stockLevelStatus", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;", "copy", "(Ljava/lang/Long;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;)Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getStockLevel", "Ljava/lang/String;", "getStockLevelMessage", "Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;", "getStockLevelStatus", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Stock implements Parcelable {
    public static final Parcelable.Creator<Stock> CREATOR = new Creator();

    @SerializedName("stockLevel")
    private final Long stockLevel;

    @SerializedName("stockLevelMessage")
    private final String stockLevelMessage;

    @SerializedName("stockLevelStatus")
    private final StockLevelStatus stockLevelStatus;

    /* JADX INFO: compiled from: Stock.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Stock> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Stock createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new Stock(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readInt() != 0 ? StockLevelStatus.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Stock[] newArray(int i11) {
            return new Stock[i11];
        }
    }

    public Stock() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Stock copy$default(Stock stock, Long l11, String str, StockLevelStatus stockLevelStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            l11 = stock.stockLevel;
        }
        if ((i11 & 2) != 0) {
            str = stock.stockLevelMessage;
        }
        if ((i11 & 4) != 0) {
            stockLevelStatus = stock.stockLevelStatus;
        }
        return stock.copy(l11, str, stockLevelStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getStockLevel() {
        return this.stockLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStockLevelMessage() {
        return this.stockLevelMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StockLevelStatus getStockLevelStatus() {
        return this.stockLevelStatus;
    }

    public final Stock copy(Long stockLevel, String stockLevelMessage, StockLevelStatus stockLevelStatus) {
        return new Stock(stockLevel, stockLevelMessage, stockLevelStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Stock)) {
            return false;
        }
        Stock stock = (Stock) other;
        return s.e(this.stockLevel, stock.stockLevel) && s.e(this.stockLevelMessage, stock.stockLevelMessage) && this.stockLevelStatus == stock.stockLevelStatus;
    }

    public final Long getStockLevel() {
        return this.stockLevel;
    }

    public final String getStockLevelMessage() {
        return this.stockLevelMessage;
    }

    public final StockLevelStatus getStockLevelStatus() {
        return this.stockLevelStatus;
    }

    public int hashCode() {
        Long l11 = this.stockLevel;
        int iHashCode = (l11 == null ? 0 : l11.hashCode()) * 31;
        String str = this.stockLevelMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        StockLevelStatus stockLevelStatus = this.stockLevelStatus;
        return iHashCode2 + (stockLevelStatus != null ? stockLevelStatus.hashCode() : 0);
    }

    public String toString() {
        return "Stock(stockLevel=" + this.stockLevel + ", stockLevelMessage=" + this.stockLevelMessage + ", stockLevelStatus=" + this.stockLevelStatus + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Long l11 = this.stockLevel;
        if (l11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l11.longValue());
        }
        dest.writeString(this.stockLevelMessage);
        StockLevelStatus stockLevelStatus = this.stockLevelStatus;
        if (stockLevelStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stockLevelStatus.writeToParcel(dest, flags);
        }
    }

    public Stock(Long l11, String str, StockLevelStatus stockLevelStatus) {
        this.stockLevel = l11;
        this.stockLevelMessage = str;
        this.stockLevelStatus = stockLevelStatus;
    }

    public /* synthetic */ Stock(Long l11, String str, StockLevelStatus stockLevelStatus, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : l11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : stockLevelStatus);
    }
}
