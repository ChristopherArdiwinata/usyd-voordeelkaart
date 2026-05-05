package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BuyBoxOffer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018Jd\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0018J\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b.\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b1\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b2\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b3\u0010\u0018¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/ShippingMethod;", "Landroid/os/Parcelable;", "", "code", "Lcom/ovolab/asw/consumer2/network/model/user/DeliveryTime;", "deliveryTime", "label", "Lcom/ovolab/asw/consumer2/network/model/Price;", "shippingFreeAmount", "shippingPriceUnit", "shippingZoneCode", "shippingZoneLabel", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/DeliveryTime;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/user/DeliveryTime;", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/DeliveryTime;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/ShippingMethod;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "Lcom/ovolab/asw/consumer2/network/model/user/DeliveryTime;", "getDeliveryTime", "getLabel", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getShippingFreeAmount", "getShippingPriceUnit", "getShippingZoneCode", "getShippingZoneLabel", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ShippingMethod implements Parcelable {
    public static final Parcelable.Creator<ShippingMethod> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName("deliveryTime")
    private final DeliveryTime deliveryTime;

    @SerializedName("label")
    private final String label;

    @SerializedName("shippingFreeAmount")
    private final Price shippingFreeAmount;

    @SerializedName("shippingPriceUnit")
    private final Price shippingPriceUnit;

    @SerializedName("shippingZoneCode")
    private final String shippingZoneCode;

    @SerializedName("shippingZoneLabel")
    private final String shippingZoneLabel;

    /* JADX INFO: compiled from: BuyBoxOffer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ShippingMethod> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShippingMethod createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ShippingMethod(parcel.readString(), parcel.readInt() == 0 ? null : DeliveryTime.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShippingMethod[] newArray(int i11) {
            return new ShippingMethod[i11];
        }
    }

    public ShippingMethod(String str, DeliveryTime deliveryTime, String str2, Price price, Price price2, String str3, String str4) {
        this.code = str;
        this.deliveryTime = deliveryTime;
        this.label = str2;
        this.shippingFreeAmount = price;
        this.shippingPriceUnit = price2;
        this.shippingZoneCode = str3;
        this.shippingZoneLabel = str4;
    }

    public static /* synthetic */ ShippingMethod copy$default(ShippingMethod shippingMethod, String str, DeliveryTime deliveryTime, String str2, Price price, Price price2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = shippingMethod.code;
        }
        if ((i11 & 2) != 0) {
            deliveryTime = shippingMethod.deliveryTime;
        }
        if ((i11 & 4) != 0) {
            str2 = shippingMethod.label;
        }
        if ((i11 & 8) != 0) {
            price = shippingMethod.shippingFreeAmount;
        }
        if ((i11 & 16) != 0) {
            price2 = shippingMethod.shippingPriceUnit;
        }
        if ((i11 & 32) != 0) {
            str3 = shippingMethod.shippingZoneCode;
        }
        if ((i11 & 64) != 0) {
            str4 = shippingMethod.shippingZoneLabel;
        }
        String str5 = str3;
        String str6 = str4;
        Price price3 = price2;
        String str7 = str2;
        return shippingMethod.copy(str, deliveryTime, str7, price, price3, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeliveryTime getDeliveryTime() {
        return this.deliveryTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Price getShippingFreeAmount() {
        return this.shippingFreeAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Price getShippingPriceUnit() {
        return this.shippingPriceUnit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShippingZoneCode() {
        return this.shippingZoneCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShippingZoneLabel() {
        return this.shippingZoneLabel;
    }

    public final ShippingMethod copy(String code, DeliveryTime deliveryTime, String label, Price shippingFreeAmount, Price shippingPriceUnit, String shippingZoneCode, String shippingZoneLabel) {
        return new ShippingMethod(code, deliveryTime, label, shippingFreeAmount, shippingPriceUnit, shippingZoneCode, shippingZoneLabel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShippingMethod)) {
            return false;
        }
        ShippingMethod shippingMethod = (ShippingMethod) other;
        return s.e(this.code, shippingMethod.code) && s.e(this.deliveryTime, shippingMethod.deliveryTime) && s.e(this.label, shippingMethod.label) && s.e(this.shippingFreeAmount, shippingMethod.shippingFreeAmount) && s.e(this.shippingPriceUnit, shippingMethod.shippingPriceUnit) && s.e(this.shippingZoneCode, shippingMethod.shippingZoneCode) && s.e(this.shippingZoneLabel, shippingMethod.shippingZoneLabel);
    }

    public final String getCode() {
        return this.code;
    }

    public final DeliveryTime getDeliveryTime() {
        return this.deliveryTime;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Price getShippingFreeAmount() {
        return this.shippingFreeAmount;
    }

    public final Price getShippingPriceUnit() {
        return this.shippingPriceUnit;
    }

    public final String getShippingZoneCode() {
        return this.shippingZoneCode;
    }

    public final String getShippingZoneLabel() {
        return this.shippingZoneLabel;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DeliveryTime deliveryTime = this.deliveryTime;
        int iHashCode2 = (iHashCode + (deliveryTime == null ? 0 : deliveryTime.hashCode())) * 31;
        String str2 = this.label;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Price price = this.shippingFreeAmount;
        int iHashCode4 = (iHashCode3 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.shippingPriceUnit;
        int iHashCode5 = (iHashCode4 + (price2 == null ? 0 : price2.hashCode())) * 31;
        String str3 = this.shippingZoneCode;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shippingZoneLabel;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ShippingMethod(code=" + this.code + ", deliveryTime=" + this.deliveryTime + ", label=" + this.label + ", shippingFreeAmount=" + this.shippingFreeAmount + ", shippingPriceUnit=" + this.shippingPriceUnit + ", shippingZoneCode=" + this.shippingZoneCode + ", shippingZoneLabel=" + this.shippingZoneLabel + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        DeliveryTime deliveryTime = this.deliveryTime;
        if (deliveryTime == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deliveryTime.writeToParcel(dest, flags);
        }
        dest.writeString(this.label);
        Price price = this.shippingFreeAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Price price2 = this.shippingPriceUnit;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        dest.writeString(this.shippingZoneCode);
        dest.writeString(this.shippingZoneLabel);
    }
}
