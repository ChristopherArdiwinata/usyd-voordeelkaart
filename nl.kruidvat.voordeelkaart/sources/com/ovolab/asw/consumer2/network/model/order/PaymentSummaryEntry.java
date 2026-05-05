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

/* JADX INFO: compiled from: Order.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ@\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0019J\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u001b¨\u0006-"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryEntry;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "amount", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "giftCardDetails", "", "paymentModeCode", "", "pointsValue", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "component3", "()Ljava/lang/String;", "component4", "()Ljava/lang/Integer;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryEntry;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getAmount", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "getGiftCardDetails", "Ljava/lang/String;", "getPaymentModeCode", "Ljava/lang/Integer;", "getPointsValue", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentSummaryEntry implements Parcelable {
    public static final Parcelable.Creator<PaymentSummaryEntry> CREATOR = new Creator();

    @SerializedName("amount")
    private final Price amount;

    @SerializedName("giftCardDetails")
    private final GiftCard giftCardDetails;

    @SerializedName("paymentModeCode")
    private final String paymentModeCode;

    @SerializedName("pointsValue")
    private final Integer pointsValue;

    /* JADX INFO: compiled from: Order.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PaymentSummaryEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSummaryEntry createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PaymentSummaryEntry(parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : GiftCard.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSummaryEntry[] newArray(int i11) {
            return new PaymentSummaryEntry[i11];
        }
    }

    public PaymentSummaryEntry() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PaymentSummaryEntry copy$default(PaymentSummaryEntry paymentSummaryEntry, Price price, GiftCard giftCard, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            price = paymentSummaryEntry.amount;
        }
        if ((i11 & 2) != 0) {
            giftCard = paymentSummaryEntry.giftCardDetails;
        }
        if ((i11 & 4) != 0) {
            str = paymentSummaryEntry.paymentModeCode;
        }
        if ((i11 & 8) != 0) {
            num = paymentSummaryEntry.pointsValue;
        }
        return paymentSummaryEntry.copy(price, giftCard, str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Price getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GiftCard getGiftCardDetails() {
        return this.giftCardDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentModeCode() {
        return this.paymentModeCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPointsValue() {
        return this.pointsValue;
    }

    public final PaymentSummaryEntry copy(Price amount, GiftCard giftCardDetails, String paymentModeCode, Integer pointsValue) {
        return new PaymentSummaryEntry(amount, giftCardDetails, paymentModeCode, pointsValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSummaryEntry)) {
            return false;
        }
        PaymentSummaryEntry paymentSummaryEntry = (PaymentSummaryEntry) other;
        return s.e(this.amount, paymentSummaryEntry.amount) && s.e(this.giftCardDetails, paymentSummaryEntry.giftCardDetails) && s.e(this.paymentModeCode, paymentSummaryEntry.paymentModeCode) && s.e(this.pointsValue, paymentSummaryEntry.pointsValue);
    }

    public final Price getAmount() {
        return this.amount;
    }

    public final GiftCard getGiftCardDetails() {
        return this.giftCardDetails;
    }

    public final String getPaymentModeCode() {
        return this.paymentModeCode;
    }

    public final Integer getPointsValue() {
        return this.pointsValue;
    }

    public int hashCode() {
        Price price = this.amount;
        int iHashCode = (price == null ? 0 : price.hashCode()) * 31;
        GiftCard giftCard = this.giftCardDetails;
        int iHashCode2 = (iHashCode + (giftCard == null ? 0 : giftCard.hashCode())) * 31;
        String str = this.paymentModeCode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.pointsValue;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PaymentSummaryEntry(amount=" + this.amount + ", giftCardDetails=" + this.giftCardDetails + ", paymentModeCode=" + this.paymentModeCode + ", pointsValue=" + this.pointsValue + ')';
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
        GiftCard giftCard = this.giftCardDetails;
        if (giftCard == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            giftCard.writeToParcel(dest, flags);
        }
        dest.writeString(this.paymentModeCode);
        Integer num = this.pointsValue;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public PaymentSummaryEntry(Price price, GiftCard giftCard, String str, Integer num) {
        this.amount = price;
        this.giftCardDetails = giftCard;
        this.paymentModeCode = str;
        this.pointsValue = num;
    }

    public /* synthetic */ PaymentSummaryEntry(Price price, GiftCard giftCard, String str, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : price, (i11 & 2) != 0 ? null : giftCard, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : num);
    }
}
