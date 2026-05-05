package com.ovolab.asw.consumer2.network.model.order.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PaymentMode.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentModeList;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMode;", "paymentModes", "", "tokenizationAllowed", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Boolean;", "copy", "(Ljava/util/List;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentModeList;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getPaymentModes", "Ljava/lang/Boolean;", "getTokenizationAllowed", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentModeList implements Parcelable {
    public static final Parcelable.Creator<PaymentModeList> CREATOR = new Creator();

    @SerializedName("paymentModes")
    private final List<PaymentMode> paymentModes;

    @SerializedName("tokenizationAllowed")
    private final Boolean tokenizationAllowed;

    /* JADX INFO: compiled from: PaymentMode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PaymentModeList> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentModeList createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(PaymentMode.CREATOR.createFromParcel(parcel));
                }
            }
            return new PaymentModeList(arrayList, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentModeList[] newArray(int i11) {
            return new PaymentModeList[i11];
        }
    }

    public PaymentModeList(List<PaymentMode> list, Boolean bool) {
        this.paymentModes = list;
        this.tokenizationAllowed = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentModeList copy$default(PaymentModeList paymentModeList, List list, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = paymentModeList.paymentModes;
        }
        if ((i11 & 2) != 0) {
            bool = paymentModeList.tokenizationAllowed;
        }
        return paymentModeList.copy(list, bool);
    }

    public final List<PaymentMode> component1() {
        return this.paymentModes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getTokenizationAllowed() {
        return this.tokenizationAllowed;
    }

    public final PaymentModeList copy(List<PaymentMode> paymentModes, Boolean tokenizationAllowed) {
        return new PaymentModeList(paymentModes, tokenizationAllowed);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentModeList)) {
            return false;
        }
        PaymentModeList paymentModeList = (PaymentModeList) other;
        return s.e(this.paymentModes, paymentModeList.paymentModes) && s.e(this.tokenizationAllowed, paymentModeList.tokenizationAllowed);
    }

    public final List<PaymentMode> getPaymentModes() {
        return this.paymentModes;
    }

    public final Boolean getTokenizationAllowed() {
        return this.tokenizationAllowed;
    }

    public int hashCode() {
        List<PaymentMode> list = this.paymentModes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.tokenizationAllowed;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "PaymentModeList(paymentModes=" + this.paymentModes + ", tokenizationAllowed=" + this.tokenizationAllowed + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<PaymentMode> list = this.paymentModes;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PaymentMode> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool = this.tokenizationAllowed;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
