package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PayWithGiftCardRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J@\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0017¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/PayWithGiftCardRequest;", "Landroid/os/Parcelable;", "", "cardType", "cvv", "giftCardNumber", "", "amountToPay", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/order/PayWithGiftCardRequest;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCardType", "getCvv", "getGiftCardNumber", "Ljava/lang/Integer;", "getAmountToPay", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PayWithGiftCardRequest implements Parcelable {
    public static final Parcelable.Creator<PayWithGiftCardRequest> CREATOR = new Creator();

    @SerializedName("amountToPay")
    private final Integer amountToPay;

    @SerializedName("cardType")
    private final String cardType;

    @SerializedName("cvv")
    private final String cvv;

    @SerializedName("giftCardNumber")
    private final String giftCardNumber;

    /* JADX INFO: compiled from: PayWithGiftCardRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PayWithGiftCardRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PayWithGiftCardRequest createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PayWithGiftCardRequest(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PayWithGiftCardRequest[] newArray(int i11) {
            return new PayWithGiftCardRequest[i11];
        }
    }

    public PayWithGiftCardRequest(String str, String str2, String str3, Integer num) {
        this.cardType = str;
        this.cvv = str2;
        this.giftCardNumber = str3;
        this.amountToPay = num;
    }

    public static /* synthetic */ PayWithGiftCardRequest copy$default(PayWithGiftCardRequest payWithGiftCardRequest, String str, String str2, String str3, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = payWithGiftCardRequest.cardType;
        }
        if ((i11 & 2) != 0) {
            str2 = payWithGiftCardRequest.cvv;
        }
        if ((i11 & 4) != 0) {
            str3 = payWithGiftCardRequest.giftCardNumber;
        }
        if ((i11 & 8) != 0) {
            num = payWithGiftCardRequest.amountToPay;
        }
        return payWithGiftCardRequest.copy(str, str2, str3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCvv() {
        return this.cvv;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGiftCardNumber() {
        return this.giftCardNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAmountToPay() {
        return this.amountToPay;
    }

    public final PayWithGiftCardRequest copy(String cardType, String cvv, String giftCardNumber, Integer amountToPay) {
        return new PayWithGiftCardRequest(cardType, cvv, giftCardNumber, amountToPay);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayWithGiftCardRequest)) {
            return false;
        }
        PayWithGiftCardRequest payWithGiftCardRequest = (PayWithGiftCardRequest) other;
        return s.e(this.cardType, payWithGiftCardRequest.cardType) && s.e(this.cvv, payWithGiftCardRequest.cvv) && s.e(this.giftCardNumber, payWithGiftCardRequest.giftCardNumber) && s.e(this.amountToPay, payWithGiftCardRequest.amountToPay);
    }

    public final Integer getAmountToPay() {
        return this.amountToPay;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getCvv() {
        return this.cvv;
    }

    public final String getGiftCardNumber() {
        return this.giftCardNumber;
    }

    public int hashCode() {
        String str = this.cardType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cvv;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.giftCardNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.amountToPay;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PayWithGiftCardRequest(cardType=" + this.cardType + ", cvv=" + this.cvv + ", giftCardNumber=" + this.giftCardNumber + ", amountToPay=" + this.amountToPay + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.cardType);
        dest.writeString(this.cvv);
        dest.writeString(this.giftCardNumber);
        Integer num = this.amountToPay;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public /* synthetic */ PayWithGiftCardRequest(String str, String str2, String str3, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, str3, (i11 & 8) != 0 ? null : num);
    }
}
