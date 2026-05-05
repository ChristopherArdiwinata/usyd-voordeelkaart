package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.order.payment.CardType;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PaymentsDetailsResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse$Payment;", "payments", "", "savedSubscriptionsAvailable", "<init>", "(Ljava/util/List;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Z", "copy", "(Ljava/util/List;Z)Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getPayments", "Z", "getSavedSubscriptionsAvailable", "Payment", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentsDetailsResponse implements Parcelable {
    public static final Parcelable.Creator<PaymentsDetailsResponse> CREATOR = new Creator();

    @SerializedName("payments")
    private final List<Payment> payments;

    @SerializedName("savedSubscriptionsAvailable")
    private final boolean savedSubscriptionsAvailable;

    /* JADX INFO: compiled from: PaymentsDetailsResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PaymentsDetailsResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentsDetailsResponse createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(Payment.CREATOR.createFromParcel(parcel));
            }
            return new PaymentsDetailsResponse(arrayList, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentsDetailsResponse[] newArray(int i11) {
            return new PaymentsDetailsResponse[i11];
        }
    }

    public PaymentsDetailsResponse(List<Payment> payments, boolean z11) {
        s.i(payments, "payments");
        this.payments = payments;
        this.savedSubscriptionsAvailable = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentsDetailsResponse copy$default(PaymentsDetailsResponse paymentsDetailsResponse, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = paymentsDetailsResponse.payments;
        }
        if ((i11 & 2) != 0) {
            z11 = paymentsDetailsResponse.savedSubscriptionsAvailable;
        }
        return paymentsDetailsResponse.copy(list, z11);
    }

    public final List<Payment> component1() {
        return this.payments;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSavedSubscriptionsAvailable() {
        return this.savedSubscriptionsAvailable;
    }

    public final PaymentsDetailsResponse copy(List<Payment> payments, boolean savedSubscriptionsAvailable) {
        s.i(payments, "payments");
        return new PaymentsDetailsResponse(payments, savedSubscriptionsAvailable);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentsDetailsResponse)) {
            return false;
        }
        PaymentsDetailsResponse paymentsDetailsResponse = (PaymentsDetailsResponse) other;
        return s.e(this.payments, paymentsDetailsResponse.payments) && this.savedSubscriptionsAvailable == paymentsDetailsResponse.savedSubscriptionsAvailable;
    }

    public final List<Payment> getPayments() {
        return this.payments;
    }

    public final boolean getSavedSubscriptionsAvailable() {
        return this.savedSubscriptionsAvailable;
    }

    public int hashCode() {
        return (this.payments.hashCode() * 31) + Boolean.hashCode(this.savedSubscriptionsAvailable);
    }

    public String toString() {
        return "PaymentsDetailsResponse(payments=" + this.payments + ", savedSubscriptionsAvailable=" + this.savedSubscriptionsAvailable + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Payment> list = this.payments;
        dest.writeInt(list.size());
        Iterator<Payment> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.savedSubscriptionsAvailable ? 1 : 0);
    }

    /* JADX INFO: compiled from: PaymentsDetailsResponse.kt */
    @Keep
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010 J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010 J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010 J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0010\u0010-\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b-\u0010'J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010 J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010 J°\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010 J\u0010\u00104\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b4\u0010\u001eJ\u001a\u00107\u001a\u00020\t2\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b7\u00108R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b=\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010>\u001a\u0004\b?\u0010%R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010@\u001a\u0004\bA\u0010'R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bB\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\bC\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\bD\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\bE\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00109\u001a\u0004\bF\u0010 R\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010@\u001a\u0004\bG\u0010'R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00109\u001a\u0004\bH\u0010 R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00109\u001a\u0004\bI\u0010 R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00109\u001a\u0004\bJ\u0010 ¨\u0006K"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse$Payment;", "Landroid/os/Parcelable;", "", "accountHolderName", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "billingAddress", "cardNumber", "Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;", "cardType", "", "defaultPayment", "expired", "expiryMonth", "expiryYear", "id", "issueNumber", "saved", "startMonth", "startYear", "subscriptionId", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;", "component5", "()Z", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse$Payment;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccountHolderName", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getBillingAddress", "getCardNumber", "Lcom/ovolab/asw/consumer2/network/model/order/payment/CardType;", "getCardType", "Z", "getDefaultPayment", "getExpired", "getExpiryMonth", "getExpiryYear", "getId", "getIssueNumber", "getSaved", "getStartMonth", "getStartYear", "getSubscriptionId", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Payment implements Parcelable {
        public static final Parcelable.Creator<Payment> CREATOR = new Creator();

        @SerializedName("accountHolderName")
        private final String accountHolderName;

        @SerializedName("billingAddress")
        private final Address billingAddress;

        @SerializedName("cardNumber")
        private final String cardNumber;

        @SerializedName("cardType")
        private final CardType cardType;

        @SerializedName("defaultPayment")
        private final boolean defaultPayment;

        @SerializedName("expired")
        private final boolean expired;

        @SerializedName("expiryMonth")
        private final String expiryMonth;

        @SerializedName("expiryYear")
        private final String expiryYear;

        @SerializedName("id")
        private final String id;

        @SerializedName("issueNumber")
        private final String issueNumber;

        @SerializedName("saved")
        private final boolean saved;

        @SerializedName("startMonth")
        private final String startMonth;

        @SerializedName("startYear")
        private final String startYear;

        @SerializedName("subscriptionId")
        private final String subscriptionId;

        /* JADX INFO: compiled from: PaymentsDetailsResponse.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<Payment> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Payment createFromParcel(Parcel parcel) {
                boolean z11;
                boolean z12;
                s.i(parcel, "parcel");
                String string = parcel.readString();
                Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
                String string2 = parcel.readString();
                CardType cardTypeCreateFromParcel = parcel.readInt() != 0 ? CardType.CREATOR.createFromParcel(parcel) : null;
                boolean z13 = false;
                boolean z14 = true;
                if (parcel.readInt() != 0) {
                    z11 = false;
                    z13 = true;
                } else {
                    z11 = false;
                }
                if (parcel.readInt() != 0) {
                    z12 = true;
                } else {
                    z12 = true;
                    z14 = z11;
                }
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                boolean z15 = z12;
                String string6 = parcel.readString();
                if (parcel.readInt() == 0) {
                    z15 = z11;
                }
                return new Payment(string, addressCreateFromParcel, string2, cardTypeCreateFromParcel, z13, z14, string3, string4, string5, string6, z15, parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Payment[] newArray(int i11) {
                return new Payment[i11];
            }
        }

        public Payment(String str, Address address, String cardNumber, CardType cardType, boolean z11, boolean z12, String str2, String str3, String str4, String str5, boolean z13, String str6, String str7, String str8) {
            s.i(cardNumber, "cardNumber");
            this.accountHolderName = str;
            this.billingAddress = address;
            this.cardNumber = cardNumber;
            this.cardType = cardType;
            this.defaultPayment = z11;
            this.expired = z12;
            this.expiryMonth = str2;
            this.expiryYear = str3;
            this.id = str4;
            this.issueNumber = str5;
            this.saved = z13;
            this.startMonth = str6;
            this.startYear = str7;
            this.subscriptionId = str8;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccountHolderName() {
            return this.accountHolderName;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getIssueNumber() {
            return this.issueNumber;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getSaved() {
            return this.saved;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getStartMonth() {
            return this.startMonth;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getStartYear() {
            return this.startYear;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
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
        public final boolean getDefaultPayment() {
            return this.defaultPayment;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getExpired() {
            return this.expired;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getExpiryMonth() {
            return this.expiryMonth;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getExpiryYear() {
            return this.expiryYear;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Payment copy(String accountHolderName, Address billingAddress, String cardNumber, CardType cardType, boolean defaultPayment, boolean expired, String expiryMonth, String expiryYear, String id2, String issueNumber, boolean saved, String startMonth, String startYear, String subscriptionId) {
            s.i(cardNumber, "cardNumber");
            return new Payment(accountHolderName, billingAddress, cardNumber, cardType, defaultPayment, expired, expiryMonth, expiryYear, id2, issueNumber, saved, startMonth, startYear, subscriptionId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payment)) {
                return false;
            }
            Payment payment = (Payment) other;
            return s.e(this.accountHolderName, payment.accountHolderName) && s.e(this.billingAddress, payment.billingAddress) && s.e(this.cardNumber, payment.cardNumber) && s.e(this.cardType, payment.cardType) && this.defaultPayment == payment.defaultPayment && this.expired == payment.expired && s.e(this.expiryMonth, payment.expiryMonth) && s.e(this.expiryYear, payment.expiryYear) && s.e(this.id, payment.id) && s.e(this.issueNumber, payment.issueNumber) && this.saved == payment.saved && s.e(this.startMonth, payment.startMonth) && s.e(this.startYear, payment.startYear) && s.e(this.subscriptionId, payment.subscriptionId);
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

        public final boolean getDefaultPayment() {
            return this.defaultPayment;
        }

        public final boolean getExpired() {
            return this.expired;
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

        public final boolean getSaved() {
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
            int iHashCode2 = (((iHashCode + (address == null ? 0 : address.hashCode())) * 31) + this.cardNumber.hashCode()) * 31;
            CardType cardType = this.cardType;
            int iHashCode3 = (((((iHashCode2 + (cardType == null ? 0 : cardType.hashCode())) * 31) + Boolean.hashCode(this.defaultPayment)) * 31) + Boolean.hashCode(this.expired)) * 31;
            String str2 = this.expiryMonth;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.expiryYear;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.id;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.issueNumber;
            int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.saved)) * 31;
            String str6 = this.startMonth;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.startYear;
            int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.subscriptionId;
            return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
        }

        public String toString() {
            return "Payment(accountHolderName=" + this.accountHolderName + ", billingAddress=" + this.billingAddress + ", cardNumber=" + this.cardNumber + ", cardType=" + this.cardType + ", defaultPayment=" + this.defaultPayment + ", expired=" + this.expired + ", expiryMonth=" + this.expiryMonth + ", expiryYear=" + this.expiryYear + ", id=" + this.id + ", issueNumber=" + this.issueNumber + ", saved=" + this.saved + ", startMonth=" + this.startMonth + ", startYear=" + this.startYear + ", subscriptionId=" + this.subscriptionId + ')';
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
            dest.writeInt(this.defaultPayment ? 1 : 0);
            dest.writeInt(this.expired ? 1 : 0);
            dest.writeString(this.expiryMonth);
            dest.writeString(this.expiryYear);
            dest.writeString(this.id);
            dest.writeString(this.issueNumber);
            dest.writeInt(this.saved ? 1 : 0);
            dest.writeString(this.startMonth);
            dest.writeString(this.startYear);
            dest.writeString(this.subscriptionId);
        }

        public /* synthetic */ Payment(String str, Address address, String str2, CardType cardType, boolean z11, boolean z12, String str3, String str4, String str5, String str6, boolean z13, String str7, String str8, String str9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : address, str2, cardType, (i11 & 16) != 0 ? false : z11, (i11 & 32) != 0 ? false : z12, str3, str4, (i11 & 256) != 0 ? null : str5, (i11 & 512) != 0 ? null : str6, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? false : z13, (i11 & 2048) != 0 ? null : str7, (i11 & 4096) != 0 ? null : str8, (i11 & 8192) != 0 ? null : str9);
        }
    }
}
