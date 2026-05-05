package com.ovolab.asw.consumer2.network.model.order.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PaymentDetails.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001fJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001fJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001fJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001fJ\u0012\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b+\u0010&J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001fJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001fJ\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001fJ¬\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u001fJ\u0010\u00102\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b2\u0010\u001dJ\u001a\u00105\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00107\u001a\u0004\b;\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010<\u001a\u0004\b=\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010>\u001a\u0004\b?\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b@\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\bA\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\bB\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\bC\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\bD\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00107\u001a\u0004\bE\u0010\u001fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\bF\u0010\u001fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00107\u001a\u0004\bG\u0010\u001f¨\u0006H"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentDetails;", "Landroid/os/Parcelable;", "", "accountHolderName", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "billingAddress", "cardNumber", "Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;", "cardType", "", "defaultPayment", "expiryMonth", "expiryYear", "id", "issueNumber", "saved", "startMonth", "startYear", "subscriptionId", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentDetails;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccountHolderName", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getBillingAddress", "getCardNumber", "Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;", "getCardType", "Ljava/lang/Boolean;", "getDefaultPayment", "getExpiryMonth", "getExpiryYear", "getId", "getIssueNumber", "getSaved", "getStartMonth", "getStartYear", "getSubscriptionId", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentDetails implements Parcelable {
    public static final Parcelable.Creator<PaymentDetails> CREATOR = new Creator();

    @SerializedName("accountHolderName")
    private final String accountHolderName;

    @SerializedName("billingAddress")
    private final Address billingAddress;

    @SerializedName("cardNumber")
    private final String cardNumber;

    @SerializedName("cardType")
    private final CardType cardType;

    @SerializedName("defaultPayment")
    private final Boolean defaultPayment;

    @SerializedName("expiryMonth")
    private final String expiryMonth;

    @SerializedName("expiryYear")
    private final String expiryYear;

    @SerializedName("id")
    private final String id;

    @SerializedName("issueNumber")
    private final String issueNumber;

    @SerializedName("saved")
    private final Boolean saved;

    @SerializedName("startMonth")
    private final String startMonth;

    @SerializedName("startYear")
    private final String startYear;

    @SerializedName("subscriptionId")
    private final String subscriptionId;

    /* JADX INFO: compiled from: PaymentDetails.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PaymentDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentDetails createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            Boolean boolValueOf2 = null;
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            CardType cardTypeCreateFromParcel = parcel.readInt() == 0 ? null : CardType.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            boolean z11 = false;
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z11 = true;
                }
                boolValueOf2 = Boolean.valueOf(z11);
            }
            return new PaymentDetails(string, addressCreateFromParcel, string2, cardTypeCreateFromParcel, boolValueOf, string3, string4, string5, string6, boolValueOf2, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentDetails[] newArray(int i11) {
            return new PaymentDetails[i11];
        }
    }

    public PaymentDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ PaymentDetails copy$default(PaymentDetails paymentDetails, String str, Address address, String str2, CardType cardType, Boolean bool, String str3, String str4, String str5, String str6, Boolean bool2, String str7, String str8, String str9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = paymentDetails.accountHolderName;
        }
        return paymentDetails.copy(str, (i11 & 2) != 0 ? paymentDetails.billingAddress : address, (i11 & 4) != 0 ? paymentDetails.cardNumber : str2, (i11 & 8) != 0 ? paymentDetails.cardType : cardType, (i11 & 16) != 0 ? paymentDetails.defaultPayment : bool, (i11 & 32) != 0 ? paymentDetails.expiryMonth : str3, (i11 & 64) != 0 ? paymentDetails.expiryYear : str4, (i11 & 128) != 0 ? paymentDetails.id : str5, (i11 & 256) != 0 ? paymentDetails.issueNumber : str6, (i11 & 512) != 0 ? paymentDetails.saved : bool2, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? paymentDetails.startMonth : str7, (i11 & 2048) != 0 ? paymentDetails.startYear : str8, (i11 & 4096) != 0 ? paymentDetails.subscriptionId : str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountHolderName() {
        return this.accountHolderName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getSaved() {
        return this.saved;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getStartMonth() {
        return this.startMonth;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStartYear() {
        return this.startYear;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getBillingAddress() {
        return this.billingAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CardType getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getDefaultPayment() {
        return this.defaultPayment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExpiryMonth() {
        return this.expiryMonth;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExpiryYear() {
        return this.expiryYear;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIssueNumber() {
        return this.issueNumber;
    }

    public final PaymentDetails copy(String accountHolderName, Address billingAddress, String cardNumber, CardType cardType, Boolean defaultPayment, String expiryMonth, String expiryYear, String id2, String issueNumber, Boolean saved, String startMonth, String startYear, String subscriptionId) {
        return new PaymentDetails(accountHolderName, billingAddress, cardNumber, cardType, defaultPayment, expiryMonth, expiryYear, id2, issueNumber, saved, startMonth, startYear, subscriptionId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentDetails)) {
            return false;
        }
        PaymentDetails paymentDetails = (PaymentDetails) other;
        return s.e(this.accountHolderName, paymentDetails.accountHolderName) && s.e(this.billingAddress, paymentDetails.billingAddress) && s.e(this.cardNumber, paymentDetails.cardNumber) && s.e(this.cardType, paymentDetails.cardType) && s.e(this.defaultPayment, paymentDetails.defaultPayment) && s.e(this.expiryMonth, paymentDetails.expiryMonth) && s.e(this.expiryYear, paymentDetails.expiryYear) && s.e(this.id, paymentDetails.id) && s.e(this.issueNumber, paymentDetails.issueNumber) && s.e(this.saved, paymentDetails.saved) && s.e(this.startMonth, paymentDetails.startMonth) && s.e(this.startYear, paymentDetails.startYear) && s.e(this.subscriptionId, paymentDetails.subscriptionId);
    }

    public final String getAccountHolderName() {
        return this.accountHolderName;
    }

    public final Address getBillingAddress() {
        return this.billingAddress;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final CardType getCardType() {
        return this.cardType;
    }

    public final Boolean getDefaultPayment() {
        return this.defaultPayment;
    }

    public final String getExpiryMonth() {
        return this.expiryMonth;
    }

    public final String getExpiryYear() {
        return this.expiryYear;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIssueNumber() {
        return this.issueNumber;
    }

    public final Boolean getSaved() {
        return this.saved;
    }

    public final String getStartMonth() {
        return this.startMonth;
    }

    public final String getStartYear() {
        return this.startYear;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public int hashCode() {
        String str = this.accountHolderName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Address address = this.billingAddress;
        int iHashCode2 = (iHashCode + (address == null ? 0 : address.hashCode())) * 31;
        String str2 = this.cardNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CardType cardType = this.cardType;
        int iHashCode4 = (iHashCode3 + (cardType == null ? 0 : cardType.hashCode())) * 31;
        Boolean bool = this.defaultPayment;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.expiryMonth;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.expiryYear;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.id;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.issueNumber;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.saved;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.startMonth;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.startYear;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.subscriptionId;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "PaymentDetails(accountHolderName=" + this.accountHolderName + ", billingAddress=" + this.billingAddress + ", cardNumber=" + this.cardNumber + ", cardType=" + this.cardType + ", defaultPayment=" + this.defaultPayment + ", expiryMonth=" + this.expiryMonth + ", expiryYear=" + this.expiryYear + ", id=" + this.id + ", issueNumber=" + this.issueNumber + ", saved=" + this.saved + ", startMonth=" + this.startMonth + ", startYear=" + this.startYear + ", subscriptionId=" + this.subscriptionId + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.accountHolderName);
        Address address = this.billingAddress;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        dest.writeString(this.cardNumber);
        CardType cardType = this.cardType;
        if (cardType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cardType.writeToParcel(dest, flags);
        }
        Boolean bool = this.defaultPayment;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.expiryMonth);
        dest.writeString(this.expiryYear);
        dest.writeString(this.id);
        dest.writeString(this.issueNumber);
        Boolean bool2 = this.saved;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.startMonth);
        dest.writeString(this.startYear);
        dest.writeString(this.subscriptionId);
    }

    public PaymentDetails(String str, Address address, String str2, CardType cardType, Boolean bool, String str3, String str4, String str5, String str6, Boolean bool2, String str7, String str8, String str9) {
        this.accountHolderName = str;
        this.billingAddress = address;
        this.cardNumber = str2;
        this.cardType = cardType;
        this.defaultPayment = bool;
        this.expiryMonth = str3;
        this.expiryYear = str4;
        this.id = str5;
        this.issueNumber = str6;
        this.saved = bool2;
        this.startMonth = str7;
        this.startYear = str8;
        this.subscriptionId = str9;
    }

    public /* synthetic */ PaymentDetails(String str, Address address, String str2, CardType cardType, Boolean bool, String str3, String str4, String str5, String str6, Boolean bool2, String str7, String str8, String str9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : address, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : cardType, (i11 & 16) != 0 ? null : bool, (i11 & 32) != 0 ? null : str3, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : str6, (i11 & 512) != 0 ? null : bool2, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str7, (i11 & 2048) != 0 ? null : str8, (i11 & 4096) != 0 ? null : str9);
    }
}
