package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J@\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b)\u0010\u0018¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/PromotionOrderEntryConsumed;", "Landroid/os/Parcelable;", "", "adjustedUnitPrice", "", "code", "", "orderEntryNumber", "quantity", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Integer;", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/product/PromotionOrderEntryConsumed;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getAdjustedUnitPrice", "Ljava/lang/String;", "getCode", "Ljava/lang/Integer;", "getOrderEntryNumber", "getQuantity", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PromotionOrderEntryConsumed implements Parcelable {
    public static final Parcelable.Creator<PromotionOrderEntryConsumed> CREATOR = new Creator();

    @SerializedName("adjustedUnitPrice")
    private final Double adjustedUnitPrice;

    @SerializedName("code")
    private final String code;

    @SerializedName("orderEntryNumber")
    private final Integer orderEntryNumber;

    @SerializedName("quantity")
    private final Integer quantity;

    /* JADX INFO: compiled from: Promotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PromotionOrderEntryConsumed> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PromotionOrderEntryConsumed createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PromotionOrderEntryConsumed(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PromotionOrderEntryConsumed[] newArray(int i11) {
            return new PromotionOrderEntryConsumed[i11];
        }
    }

    public PromotionOrderEntryConsumed(Double d11, String str, Integer num, Integer num2) {
        this.adjustedUnitPrice = d11;
        this.code = str;
        this.orderEntryNumber = num;
        this.quantity = num2;
    }

    public static /* synthetic */ PromotionOrderEntryConsumed copy$default(PromotionOrderEntryConsumed promotionOrderEntryConsumed, Double d11, String str, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = promotionOrderEntryConsumed.adjustedUnitPrice;
        }
        if ((i11 & 2) != 0) {
            str = promotionOrderEntryConsumed.code;
        }
        if ((i11 & 4) != 0) {
            num = promotionOrderEntryConsumed.orderEntryNumber;
        }
        if ((i11 & 8) != 0) {
            num2 = promotionOrderEntryConsumed.quantity;
        }
        return promotionOrderEntryConsumed.copy(d11, str, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAdjustedUnitPrice() {
        return this.adjustedUnitPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getOrderEntryNumber() {
        return this.orderEntryNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    public final PromotionOrderEntryConsumed copy(Double adjustedUnitPrice, String code, Integer orderEntryNumber, Integer quantity) {
        return new PromotionOrderEntryConsumed(adjustedUnitPrice, code, orderEntryNumber, quantity);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromotionOrderEntryConsumed)) {
            return false;
        }
        PromotionOrderEntryConsumed promotionOrderEntryConsumed = (PromotionOrderEntryConsumed) other;
        return s.e(this.adjustedUnitPrice, promotionOrderEntryConsumed.adjustedUnitPrice) && s.e(this.code, promotionOrderEntryConsumed.code) && s.e(this.orderEntryNumber, promotionOrderEntryConsumed.orderEntryNumber) && s.e(this.quantity, promotionOrderEntryConsumed.quantity);
    }

    public final Double getAdjustedUnitPrice() {
        return this.adjustedUnitPrice;
    }

    public final String getCode() {
        return this.code;
    }

    public final Integer getOrderEntryNumber() {
        return this.orderEntryNumber;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        Double d11 = this.adjustedUnitPrice;
        int iHashCode = (d11 == null ? 0 : d11.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.orderEntryNumber;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.quantity;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PromotionOrderEntryConsumed(adjustedUnitPrice=" + this.adjustedUnitPrice + ", code=" + this.code + ", orderEntryNumber=" + this.orderEntryNumber + ", quantity=" + this.quantity + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Double d11 = this.adjustedUnitPrice;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.code);
        Integer num = this.orderEntryNumber;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.quantity;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }
}
