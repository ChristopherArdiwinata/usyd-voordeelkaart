package com.ovolab.asw.consumer2.network.model.cart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CartPromotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0012\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b(\u0010#J\u0012\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b+\u0010!J\u0088\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b.\u0010!J\u0010\u0010/\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b/\u0010\u001bJ\u001a\u00102\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b<\u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b=\u0010!R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010'R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b@\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010*R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\bC\u0010!¨\u0006D"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "amount", "", "approvable", "", "approvablePromoType", "", "approvedQuantity", "longMessage", "message", "", "pointsPrice", "promoNumber", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotionType;", "promotionType", "triggerCouponCode", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotionType;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component2", "()Ljava/lang/Boolean;", "component3", "()Ljava/lang/String;", "component4", "()Ljava/lang/Integer;", "component5", "component6", "component7", "()Ljava/lang/Double;", "component8", "component9", "()Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotionType;", "component10", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotionType;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getAmount", "Ljava/lang/Boolean;", "getApprovable", "Ljava/lang/String;", "getApprovablePromoType", "Ljava/lang/Integer;", "getApprovedQuantity", "getLongMessage", "getMessage", "Ljava/lang/Double;", "getPointsPrice", "getPromoNumber", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotionType;", "getPromotionType", "getTriggerCouponCode", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CartPromotion implements Parcelable {
    public static final Parcelable.Creator<CartPromotion> CREATOR = new Creator();

    @SerializedName("amount")
    private final Price amount;

    @SerializedName("approvable")
    private final Boolean approvable;

    @SerializedName("approvablePromoType")
    private final String approvablePromoType;

    @SerializedName("approvedQuantity")
    private final Integer approvedQuantity;

    @SerializedName("longMessage")
    private final String longMessage;

    @SerializedName("message")
    private final String message;

    @SerializedName("pointsPrice")
    private final Double pointsPrice;

    @SerializedName("promoNumber")
    private final Integer promoNumber;

    @SerializedName("promotionType")
    private final CartPromotionType promotionType;

    @SerializedName("triggerCouponCode")
    private final String triggerCouponCode;

    /* JADX INFO: compiled from: CartPromotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<CartPromotion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartPromotion createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new CartPromotion(priceCreateFromParcel, boolValueOf, parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? CartPromotionType.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartPromotion[] newArray(int i11) {
            return new CartPromotion[i11];
        }
    }

    public CartPromotion() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ CartPromotion copy$default(CartPromotion cartPromotion, Price price, Boolean bool, String str, Integer num, String str2, String str3, Double d11, Integer num2, CartPromotionType cartPromotionType, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            price = cartPromotion.amount;
        }
        if ((i11 & 2) != 0) {
            bool = cartPromotion.approvable;
        }
        if ((i11 & 4) != 0) {
            str = cartPromotion.approvablePromoType;
        }
        if ((i11 & 8) != 0) {
            num = cartPromotion.approvedQuantity;
        }
        if ((i11 & 16) != 0) {
            str2 = cartPromotion.longMessage;
        }
        if ((i11 & 32) != 0) {
            str3 = cartPromotion.message;
        }
        if ((i11 & 64) != 0) {
            d11 = cartPromotion.pointsPrice;
        }
        if ((i11 & 128) != 0) {
            num2 = cartPromotion.promoNumber;
        }
        if ((i11 & 256) != 0) {
            cartPromotionType = cartPromotion.promotionType;
        }
        if ((i11 & 512) != 0) {
            str4 = cartPromotion.triggerCouponCode;
        }
        CartPromotionType cartPromotionType2 = cartPromotionType;
        String str5 = str4;
        Double d12 = d11;
        Integer num3 = num2;
        String str6 = str2;
        String str7 = str3;
        return cartPromotion.copy(price, bool, str, num, str6, str7, d12, num3, cartPromotionType2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Price getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTriggerCouponCode() {
        return this.triggerCouponCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getApprovable() {
        return this.approvable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApprovablePromoType() {
        return this.approvablePromoType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getApprovedQuantity() {
        return this.approvedQuantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLongMessage() {
        return this.longMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getPointsPrice() {
        return this.pointsPrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getPromoNumber() {
        return this.promoNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CartPromotionType getPromotionType() {
        return this.promotionType;
    }

    public final CartPromotion copy(Price amount, Boolean approvable, String approvablePromoType, Integer approvedQuantity, String longMessage, String message, Double pointsPrice, Integer promoNumber, CartPromotionType promotionType, String triggerCouponCode) {
        return new CartPromotion(amount, approvable, approvablePromoType, approvedQuantity, longMessage, message, pointsPrice, promoNumber, promotionType, triggerCouponCode);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartPromotion)) {
            return false;
        }
        CartPromotion cartPromotion = (CartPromotion) other;
        return s.e(this.amount, cartPromotion.amount) && s.e(this.approvable, cartPromotion.approvable) && s.e(this.approvablePromoType, cartPromotion.approvablePromoType) && s.e(this.approvedQuantity, cartPromotion.approvedQuantity) && s.e(this.longMessage, cartPromotion.longMessage) && s.e(this.message, cartPromotion.message) && s.e(this.pointsPrice, cartPromotion.pointsPrice) && s.e(this.promoNumber, cartPromotion.promoNumber) && this.promotionType == cartPromotion.promotionType && s.e(this.triggerCouponCode, cartPromotion.triggerCouponCode);
    }

    public final Price getAmount() {
        return this.amount;
    }

    public final Boolean getApprovable() {
        return this.approvable;
    }

    public final String getApprovablePromoType() {
        return this.approvablePromoType;
    }

    public final Integer getApprovedQuantity() {
        return this.approvedQuantity;
    }

    public final String getLongMessage() {
        return this.longMessage;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Double getPointsPrice() {
        return this.pointsPrice;
    }

    public final Integer getPromoNumber() {
        return this.promoNumber;
    }

    public final CartPromotionType getPromotionType() {
        return this.promotionType;
    }

    public final String getTriggerCouponCode() {
        return this.triggerCouponCode;
    }

    public int hashCode() {
        Price price = this.amount;
        int iHashCode = (price == null ? 0 : price.hashCode()) * 31;
        Boolean bool = this.approvable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.approvablePromoType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.approvedQuantity;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.longMessage;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d11 = this.pointsPrice;
        int iHashCode7 = (iHashCode6 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num2 = this.promoNumber;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        CartPromotionType cartPromotionType = this.promotionType;
        int iHashCode9 = (iHashCode8 + (cartPromotionType == null ? 0 : cartPromotionType.hashCode())) * 31;
        String str4 = this.triggerCouponCode;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CartPromotion(amount=" + this.amount + ", approvable=" + this.approvable + ", approvablePromoType=" + this.approvablePromoType + ", approvedQuantity=" + this.approvedQuantity + ", longMessage=" + this.longMessage + ", message=" + this.message + ", pointsPrice=" + this.pointsPrice + ", promoNumber=" + this.promoNumber + ", promotionType=" + this.promotionType + ", triggerCouponCode=" + this.triggerCouponCode + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Price price = this.amount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Boolean bool = this.approvable;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.approvablePromoType);
        Integer num = this.approvedQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.longMessage);
        dest.writeString(this.message);
        Double d11 = this.pointsPrice;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Integer num2 = this.promoNumber;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        CartPromotionType cartPromotionType = this.promotionType;
        if (cartPromotionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cartPromotionType.writeToParcel(dest, flags);
        }
        dest.writeString(this.triggerCouponCode);
    }

    public CartPromotion(Price price, Boolean bool, String str, Integer num, String str2, String str3, Double d11, Integer num2, CartPromotionType cartPromotionType, String str4) {
        this.amount = price;
        this.approvable = bool;
        this.approvablePromoType = str;
        this.approvedQuantity = num;
        this.longMessage = str2;
        this.message = str3;
        this.pointsPrice = d11;
        this.promoNumber = num2;
        this.promotionType = cartPromotionType;
        this.triggerCouponCode = str4;
    }

    public /* synthetic */ CartPromotion(Price price, Boolean bool, String str, Integer num, String str2, String str3, Double d11, Integer num2, CartPromotionType cartPromotionType, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : price, (i11 & 2) != 0 ? null : bool, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : str3, (i11 & 64) != 0 ? null : d11, (i11 & 128) != 0 ? null : num2, (i11 & 256) != 0 ? null : cartPromotionType, (i11 & 512) != 0 ? null : str4);
    }
}
