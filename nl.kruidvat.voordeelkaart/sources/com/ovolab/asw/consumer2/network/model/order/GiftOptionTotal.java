package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GiftOptions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJX\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b-\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u001d¨\u00060"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/GiftOptionTotal;", "Landroid/os/Parcelable;", "", "code", "giftOptionType", "type", "Lcom/ovolab/asw/consumer2/network/model/Price;", "optionTotalPrice", "basePrice", "", "quantity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component5", "component6", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/order/GiftOptionTotal;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getGiftOptionType", "getType", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getOptionTotalPrice", "getBasePrice", "Ljava/lang/Integer;", "getQuantity", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftOptionTotal implements Parcelable {
    public static final Parcelable.Creator<GiftOptionTotal> CREATOR = new Creator();

    @SerializedName("basePrice")
    private final Price basePrice;

    @SerializedName("code")
    private final String code;

    @SerializedName("giftOptionType")
    private final String giftOptionType;

    @SerializedName("optionTotalPrice")
    private final Price optionTotalPrice;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: GiftOptions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GiftOptionTotal> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftOptionTotal createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GiftOptionTotal(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftOptionTotal[] newArray(int i11) {
            return new GiftOptionTotal[i11];
        }
    }

    public GiftOptionTotal(String str, String str2, String str3, Price price, Price price2, Integer num) {
        this.code = str;
        this.giftOptionType = str2;
        this.type = str3;
        this.optionTotalPrice = price;
        this.basePrice = price2;
        this.quantity = num;
    }

    public static /* synthetic */ GiftOptionTotal copy$default(GiftOptionTotal giftOptionTotal, String str, String str2, String str3, Price price, Price price2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = giftOptionTotal.code;
        }
        if ((i11 & 2) != 0) {
            str2 = giftOptionTotal.giftOptionType;
        }
        if ((i11 & 4) != 0) {
            str3 = giftOptionTotal.type;
        }
        if ((i11 & 8) != 0) {
            price = giftOptionTotal.optionTotalPrice;
        }
        if ((i11 & 16) != 0) {
            price2 = giftOptionTotal.basePrice;
        }
        if ((i11 & 32) != 0) {
            num = giftOptionTotal.quantity;
        }
        Price price3 = price2;
        Integer num2 = num;
        return giftOptionTotal.copy(str, str2, str3, price, price3, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGiftOptionType() {
        return this.giftOptionType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Price getOptionTotalPrice() {
        return this.optionTotalPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Price getBasePrice() {
        return this.basePrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    public final GiftOptionTotal copy(String code, String giftOptionType, String type, Price optionTotalPrice, Price basePrice, Integer quantity) {
        return new GiftOptionTotal(code, giftOptionType, type, optionTotalPrice, basePrice, quantity);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftOptionTotal)) {
            return false;
        }
        GiftOptionTotal giftOptionTotal = (GiftOptionTotal) other;
        return s.e(this.code, giftOptionTotal.code) && s.e(this.giftOptionType, giftOptionTotal.giftOptionType) && s.e(this.type, giftOptionTotal.type) && s.e(this.optionTotalPrice, giftOptionTotal.optionTotalPrice) && s.e(this.basePrice, giftOptionTotal.basePrice) && s.e(this.quantity, giftOptionTotal.quantity);
    }

    public final Price getBasePrice() {
        return this.basePrice;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getGiftOptionType() {
        return this.giftOptionType;
    }

    public final Price getOptionTotalPrice() {
        return this.optionTotalPrice;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.giftOptionType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Price price = this.optionTotalPrice;
        int iHashCode4 = (iHashCode3 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.basePrice;
        int iHashCode5 = (iHashCode4 + (price2 == null ? 0 : price2.hashCode())) * 31;
        Integer num = this.quantity;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "GiftOptionTotal(code=" + this.code + ", giftOptionType=" + this.giftOptionType + ", type=" + this.type + ", optionTotalPrice=" + this.optionTotalPrice + ", basePrice=" + this.basePrice + ", quantity=" + this.quantity + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.giftOptionType);
        dest.writeString(this.type);
        Price price = this.optionTotalPrice;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Price price2 = this.basePrice;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        Integer num = this.quantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }
}
