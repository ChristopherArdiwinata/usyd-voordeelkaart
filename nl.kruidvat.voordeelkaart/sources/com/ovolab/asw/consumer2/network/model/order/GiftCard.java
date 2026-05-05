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

/* JADX INFO: compiled from: GiftCard.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJp\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b/\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b0\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b1\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b2\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b3\u0010\u001a¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "balance", "", "blockedDate", "cardNumber", "expirationIntervalMessage", "expiryDate", "initialBalance", "status", "type", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getBalance", "Ljava/lang/String;", "getBlockedDate", "getCardNumber", "getExpirationIntervalMessage", "getExpiryDate", "getInitialBalance", "getStatus", "getType", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftCard implements Parcelable {
    public static final Parcelable.Creator<GiftCard> CREATOR = new Creator();

    @SerializedName("balance")
    private final Price balance;

    @SerializedName("blockedDate")
    private final String blockedDate;

    @SerializedName("cardNumber")
    private final String cardNumber;

    @SerializedName("expirationIntervalMessage")
    private final String expirationIntervalMessage;

    @SerializedName("expiryDate")
    private final String expiryDate;

    @SerializedName("initialBalance")
    private final Price initialBalance;

    @SerializedName("status")
    private final String status;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: GiftCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GiftCard> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftCard createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GiftCard(parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftCard[] newArray(int i11) {
            return new GiftCard[i11];
        }
    }

    public GiftCard() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ GiftCard copy$default(GiftCard giftCard, Price price, String str, String str2, String str3, String str4, Price price2, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            price = giftCard.balance;
        }
        if ((i11 & 2) != 0) {
            str = giftCard.blockedDate;
        }
        if ((i11 & 4) != 0) {
            str2 = giftCard.cardNumber;
        }
        if ((i11 & 8) != 0) {
            str3 = giftCard.expirationIntervalMessage;
        }
        if ((i11 & 16) != 0) {
            str4 = giftCard.expiryDate;
        }
        if ((i11 & 32) != 0) {
            price2 = giftCard.initialBalance;
        }
        if ((i11 & 64) != 0) {
            str5 = giftCard.status;
        }
        if ((i11 & 128) != 0) {
            str6 = giftCard.type;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        Price price3 = price2;
        return giftCard.copy(price, str, str2, str3, str9, price3, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Price getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBlockedDate() {
        return this.blockedDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExpirationIntervalMessage() {
        return this.expirationIntervalMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExpiryDate() {
        return this.expiryDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Price getInitialBalance() {
        return this.initialBalance;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final GiftCard copy(Price balance, String blockedDate, String cardNumber, String expirationIntervalMessage, String expiryDate, Price initialBalance, String status, String type) {
        return new GiftCard(balance, blockedDate, cardNumber, expirationIntervalMessage, expiryDate, initialBalance, status, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCard)) {
            return false;
        }
        GiftCard giftCard = (GiftCard) other;
        return s.e(this.balance, giftCard.balance) && s.e(this.blockedDate, giftCard.blockedDate) && s.e(this.cardNumber, giftCard.cardNumber) && s.e(this.expirationIntervalMessage, giftCard.expirationIntervalMessage) && s.e(this.expiryDate, giftCard.expiryDate) && s.e(this.initialBalance, giftCard.initialBalance) && s.e(this.status, giftCard.status) && s.e(this.type, giftCard.type);
    }

    public final Price getBalance() {
        return this.balance;
    }

    public final String getBlockedDate() {
        return this.blockedDate;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final String getExpirationIntervalMessage() {
        return this.expirationIntervalMessage;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final Price getInitialBalance() {
        return this.initialBalance;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Price price = this.balance;
        int iHashCode = (price == null ? 0 : price.hashCode()) * 31;
        String str = this.blockedDate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.expirationIntervalMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.expiryDate;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Price price2 = this.initialBalance;
        int iHashCode6 = (iHashCode5 + (price2 == null ? 0 : price2.hashCode())) * 31;
        String str5 = this.status;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.type;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "GiftCard(balance=" + this.balance + ", blockedDate=" + this.blockedDate + ", cardNumber=" + this.cardNumber + ", expirationIntervalMessage=" + this.expirationIntervalMessage + ", expiryDate=" + this.expiryDate + ", initialBalance=" + this.initialBalance + ", status=" + this.status + ", type=" + this.type + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Price price = this.balance;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        dest.writeString(this.blockedDate);
        dest.writeString(this.cardNumber);
        dest.writeString(this.expirationIntervalMessage);
        dest.writeString(this.expiryDate);
        Price price2 = this.initialBalance;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        dest.writeString(this.status);
        dest.writeString(this.type);
    }

    public GiftCard(Price price, String str, String str2, String str3, String str4, Price price2, String str5, String str6) {
        this.balance = price;
        this.blockedDate = str;
        this.cardNumber = str2;
        this.expirationIntervalMessage = str3;
        this.expiryDate = str4;
        this.initialBalance = price2;
        this.status = str5;
        this.type = str6;
    }

    public /* synthetic */ GiftCard(Price price, String str, String str2, String str3, String str4, Price price2, String str5, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : price, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : price2, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6);
    }
}
