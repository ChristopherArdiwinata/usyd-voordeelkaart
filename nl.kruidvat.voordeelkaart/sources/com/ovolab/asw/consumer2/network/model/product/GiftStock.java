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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0017¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/GiftStock;", "Landroid/os/Parcelable;", "", "productCode", "", "stockLevel", "Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;", "stockLevelStatus", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;)Lcom/ovolab/asw/consumer2/network/model/product/GiftStock;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductCode", "Ljava/lang/Integer;", "getStockLevel", "Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;", "getStockLevelStatus", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftStock implements Parcelable {
    public static final Parcelable.Creator<GiftStock> CREATOR = new Creator();

    @SerializedName("productCode")
    private final String productCode;

    @SerializedName("stockLevel")
    private final Integer stockLevel;

    @SerializedName("stockLevelStatus")
    private final StockLevelStatus stockLevelStatus;

    /* JADX INFO: compiled from: Stock.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GiftStock> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftStock createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GiftStock(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? StockLevelStatus.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftStock[] newArray(int i11) {
            return new GiftStock[i11];
        }
    }

    public GiftStock() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GiftStock copy$default(GiftStock giftStock, String str, Integer num, StockLevelStatus stockLevelStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = giftStock.productCode;
        }
        if ((i11 & 2) != 0) {
            num = giftStock.stockLevel;
        }
        if ((i11 & 4) != 0) {
            stockLevelStatus = giftStock.stockLevelStatus;
        }
        return giftStock.copy(str, num, stockLevelStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStockLevel() {
        return this.stockLevel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StockLevelStatus getStockLevelStatus() {
        return this.stockLevelStatus;
    }

    public final GiftStock copy(String productCode, Integer stockLevel, StockLevelStatus stockLevelStatus) {
        return new GiftStock(productCode, stockLevel, stockLevelStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftStock)) {
            return false;
        }
        GiftStock giftStock = (GiftStock) other;
        return s.e(this.productCode, giftStock.productCode) && s.e(this.stockLevel, giftStock.stockLevel) && this.stockLevelStatus == giftStock.stockLevelStatus;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final Integer getStockLevel() {
        return this.stockLevel;
    }

    public final StockLevelStatus getStockLevelStatus() {
        return this.stockLevelStatus;
    }

    public int hashCode() {
        String str = this.productCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.stockLevel;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        StockLevelStatus stockLevelStatus = this.stockLevelStatus;
        return iHashCode2 + (stockLevelStatus != null ? stockLevelStatus.hashCode() : 0);
    }

    public String toString() {
        return "GiftStock(productCode=" + this.productCode + ", stockLevel=" + this.stockLevel + ", stockLevelStatus=" + this.stockLevelStatus + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.productCode);
        Integer num = this.stockLevel;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        StockLevelStatus stockLevelStatus = this.stockLevelStatus;
        if (stockLevelStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stockLevelStatus.writeToParcel(dest, flags);
        }
    }

    public GiftStock(String str, Integer num, StockLevelStatus stockLevelStatus) {
        this.productCode = str;
        this.stockLevel = num;
        this.stockLevelStatus = stockLevelStatus;
    }

    public /* synthetic */ GiftStock(String str, Integer num, StockLevelStatus stockLevelStatus, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : stockLevelStatus);
    }
}
