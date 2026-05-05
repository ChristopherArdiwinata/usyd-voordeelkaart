package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Order.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J:\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0019¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummary;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryDetails;", "details", "Lcom/ovolab/asw/consumer2/network/model/Price;", "totalAmount", "", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryEntry;", "entries", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryDetails;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryDetails;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component3", "()Ljava/util/List;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryDetails;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummary;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryDetails;", "getDetails", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getTotalAmount", "Ljava/util/List;", "getEntries", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentSummary implements Parcelable {
    public static final Parcelable.Creator<PaymentSummary> CREATOR = new Creator();

    @SerializedName("details")
    private final PaymentSummaryDetails details;

    @SerializedName("entries")
    private final List<PaymentSummaryEntry> entries;

    @SerializedName("totalAmount")
    private final Price totalAmount;

    /* JADX INFO: compiled from: Order.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PaymentSummary> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSummary createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            ArrayList arrayList = null;
            PaymentSummaryDetails paymentSummaryDetailsCreateFromParcel = parcel.readInt() == 0 ? null : PaymentSummaryDetails.CREATOR.createFromParcel(parcel);
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(PaymentSummaryEntry.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new PaymentSummary(paymentSummaryDetailsCreateFromParcel, priceCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSummary[] newArray(int i11) {
            return new PaymentSummary[i11];
        }
    }

    public PaymentSummary() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentSummary copy$default(PaymentSummary paymentSummary, PaymentSummaryDetails paymentSummaryDetails, Price price, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            paymentSummaryDetails = paymentSummary.details;
        }
        if ((i11 & 2) != 0) {
            price = paymentSummary.totalAmount;
        }
        if ((i11 & 4) != 0) {
            list = paymentSummary.entries;
        }
        return paymentSummary.copy(paymentSummaryDetails, price, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentSummaryDetails getDetails() {
        return this.details;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Price getTotalAmount() {
        return this.totalAmount;
    }

    public final List<PaymentSummaryEntry> component3() {
        return this.entries;
    }

    public final PaymentSummary copy(PaymentSummaryDetails details, Price totalAmount, List<PaymentSummaryEntry> entries) {
        return new PaymentSummary(details, totalAmount, entries);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSummary)) {
            return false;
        }
        PaymentSummary paymentSummary = (PaymentSummary) other;
        return s.e(this.details, paymentSummary.details) && s.e(this.totalAmount, paymentSummary.totalAmount) && s.e(this.entries, paymentSummary.entries);
    }

    public final PaymentSummaryDetails getDetails() {
        return this.details;
    }

    public final List<PaymentSummaryEntry> getEntries() {
        return this.entries;
    }

    public final Price getTotalAmount() {
        return this.totalAmount;
    }

    public int hashCode() {
        PaymentSummaryDetails paymentSummaryDetails = this.details;
        int iHashCode = (paymentSummaryDetails == null ? 0 : paymentSummaryDetails.hashCode()) * 31;
        Price price = this.totalAmount;
        int iHashCode2 = (iHashCode + (price == null ? 0 : price.hashCode())) * 31;
        List<PaymentSummaryEntry> list = this.entries;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "PaymentSummary(details=" + this.details + ", totalAmount=" + this.totalAmount + ", entries=" + this.entries + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        PaymentSummaryDetails paymentSummaryDetails = this.details;
        if (paymentSummaryDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            paymentSummaryDetails.writeToParcel(dest, flags);
        }
        Price price = this.totalAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        List<PaymentSummaryEntry> list = this.entries;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<PaymentSummaryEntry> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public PaymentSummary(PaymentSummaryDetails paymentSummaryDetails, Price price, List<PaymentSummaryEntry> list) {
        this.details = paymentSummaryDetails;
        this.totalAmount = price;
        this.entries = list;
    }

    public /* synthetic */ PaymentSummary(PaymentSummaryDetails paymentSummaryDetails, Price price, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : paymentSummaryDetails, (i11 & 2) != 0 ? null : price, (i11 & 4) != 0 ? null : list);
    }
}
