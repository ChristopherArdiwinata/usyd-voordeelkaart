package com.ovolab.asw.consumer2.network.model.order.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PaymentMode.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsEntry;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "discount", "", "points", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component2", "()Ljava/lang/Integer;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsEntry;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getDiscount", "Ljava/lang/Integer;", "getPoints", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PayWithPointsEntry implements Parcelable {
    public static final Parcelable.Creator<PayWithPointsEntry> CREATOR = new Creator();

    @SerializedName("discount")
    private final Price discount;

    @SerializedName("points")
    private final Integer points;

    /* JADX INFO: compiled from: PaymentMode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PayWithPointsEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PayWithPointsEntry createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PayWithPointsEntry(parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PayWithPointsEntry[] newArray(int i11) {
            return new PayWithPointsEntry[i11];
        }
    }

    public PayWithPointsEntry(Price price, Integer num) {
        this.discount = price;
        this.points = num;
    }

    public static /* synthetic */ PayWithPointsEntry copy$default(PayWithPointsEntry payWithPointsEntry, Price price, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            price = payWithPointsEntry.discount;
        }
        if ((i11 & 2) != 0) {
            num = payWithPointsEntry.points;
        }
        return payWithPointsEntry.copy(price, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Price getDiscount() {
        return this.discount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPoints() {
        return this.points;
    }

    public final PayWithPointsEntry copy(Price discount, Integer points) {
        return new PayWithPointsEntry(discount, points);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayWithPointsEntry)) {
            return false;
        }
        PayWithPointsEntry payWithPointsEntry = (PayWithPointsEntry) other;
        return s.e(this.discount, payWithPointsEntry.discount) && s.e(this.points, payWithPointsEntry.points);
    }

    public final Price getDiscount() {
        return this.discount;
    }

    public final Integer getPoints() {
        return this.points;
    }

    public int hashCode() {
        Price price = this.discount;
        int iHashCode = (price == null ? 0 : price.hashCode()) * 31;
        Integer num = this.points;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PayWithPointsEntry(discount=" + this.discount + ", points=" + this.points + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Price price = this.discount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Integer num = this.points;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }
}
