package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Order.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryDetails;", "Landroid/os/Parcelable;", "", "code", "Lcom/ovolab/asw/consumer2/network/model/order/ReasonStatus;", "reasonStatus", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/ReasonStatus;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/ReasonStatus;", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/ReasonStatus;)Lcom/ovolab/asw/consumer2/network/model/order/PaymentSummaryDetails;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "Lcom/ovolab/asw/consumer2/network/model/order/ReasonStatus;", "getReasonStatus", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentSummaryDetails implements Parcelable {
    public static final Parcelable.Creator<PaymentSummaryDetails> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName("reason")
    private final ReasonStatus reasonStatus;

    /* JADX INFO: compiled from: Order.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PaymentSummaryDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSummaryDetails createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PaymentSummaryDetails(parcel.readString(), parcel.readInt() == 0 ? null : ReasonStatus.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSummaryDetails[] newArray(int i11) {
            return new PaymentSummaryDetails[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentSummaryDetails() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PaymentSummaryDetails copy$default(PaymentSummaryDetails paymentSummaryDetails, String str, ReasonStatus reasonStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = paymentSummaryDetails.code;
        }
        if ((i11 & 2) != 0) {
            reasonStatus = paymentSummaryDetails.reasonStatus;
        }
        return paymentSummaryDetails.copy(str, reasonStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReasonStatus getReasonStatus() {
        return this.reasonStatus;
    }

    public final PaymentSummaryDetails copy(String code, ReasonStatus reasonStatus) {
        return new PaymentSummaryDetails(code, reasonStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSummaryDetails)) {
            return false;
        }
        PaymentSummaryDetails paymentSummaryDetails = (PaymentSummaryDetails) other;
        return s.e(this.code, paymentSummaryDetails.code) && this.reasonStatus == paymentSummaryDetails.reasonStatus;
    }

    public final String getCode() {
        return this.code;
    }

    public final ReasonStatus getReasonStatus() {
        return this.reasonStatus;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ReasonStatus reasonStatus = this.reasonStatus;
        return iHashCode + (reasonStatus != null ? reasonStatus.hashCode() : 0);
    }

    public String toString() {
        return "PaymentSummaryDetails(code=" + this.code + ", reasonStatus=" + this.reasonStatus + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        ReasonStatus reasonStatus = this.reasonStatus;
        if (reasonStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            reasonStatus.writeToParcel(dest, flags);
        }
    }

    public PaymentSummaryDetails(String str, ReasonStatus reasonStatus) {
        this.code = str;
        this.reasonStatus = reasonStatus;
    }

    public /* synthetic */ PaymentSummaryDetails(String str, ReasonStatus reasonStatus, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : reasonStatus);
    }
}
