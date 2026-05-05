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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J4\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0011J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u0013¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/GiftCardTransaction;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "appliedAmount", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "giftCard", "remainingAmount", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "component3", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/order/GiftCardTransaction;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getAppliedAmount", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "getGiftCard", "getRemainingAmount", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftCardTransaction implements Parcelable {
    public static final Parcelable.Creator<GiftCardTransaction> CREATOR = new Creator();

    @SerializedName("appliedAmount")
    private final Price appliedAmount;

    @SerializedName("giftCard")
    private final GiftCard giftCard;

    @SerializedName("remainingAmount")
    private final Price remainingAmount;

    /* JADX INFO: compiled from: GiftCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GiftCardTransaction> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftCardTransaction createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GiftCardTransaction(parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : GiftCard.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftCardTransaction[] newArray(int i11) {
            return new GiftCardTransaction[i11];
        }
    }

    public GiftCardTransaction() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GiftCardTransaction copy$default(GiftCardTransaction giftCardTransaction, Price price, GiftCard giftCard, Price price2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            price = giftCardTransaction.appliedAmount;
        }
        if ((i11 & 2) != 0) {
            giftCard = giftCardTransaction.giftCard;
        }
        if ((i11 & 4) != 0) {
            price2 = giftCardTransaction.remainingAmount;
        }
        return giftCardTransaction.copy(price, giftCard, price2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Price getAppliedAmount() {
        return this.appliedAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GiftCard getGiftCard() {
        return this.giftCard;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Price getRemainingAmount() {
        return this.remainingAmount;
    }

    public final GiftCardTransaction copy(Price appliedAmount, GiftCard giftCard, Price remainingAmount) {
        return new GiftCardTransaction(appliedAmount, giftCard, remainingAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardTransaction)) {
            return false;
        }
        GiftCardTransaction giftCardTransaction = (GiftCardTransaction) other;
        return s.e(this.appliedAmount, giftCardTransaction.appliedAmount) && s.e(this.giftCard, giftCardTransaction.giftCard) && s.e(this.remainingAmount, giftCardTransaction.remainingAmount);
    }

    public final Price getAppliedAmount() {
        return this.appliedAmount;
    }

    public final GiftCard getGiftCard() {
        return this.giftCard;
    }

    public final Price getRemainingAmount() {
        return this.remainingAmount;
    }

    public int hashCode() {
        Price price = this.appliedAmount;
        int iHashCode = (price == null ? 0 : price.hashCode()) * 31;
        GiftCard giftCard = this.giftCard;
        int iHashCode2 = (iHashCode + (giftCard == null ? 0 : giftCard.hashCode())) * 31;
        Price price2 = this.remainingAmount;
        return iHashCode2 + (price2 != null ? price2.hashCode() : 0);
    }

    public String toString() {
        return "GiftCardTransaction(appliedAmount=" + this.appliedAmount + ", giftCard=" + this.giftCard + ", remainingAmount=" + this.remainingAmount + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Price price = this.appliedAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        GiftCard giftCard = this.giftCard;
        if (giftCard == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            giftCard.writeToParcel(dest, flags);
        }
        Price price2 = this.remainingAmount;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
    }

    public GiftCardTransaction(Price price, GiftCard giftCard, Price price2) {
        this.appliedAmount = price;
        this.giftCard = giftCard;
        this.remainingAmount = price2;
    }

    public /* synthetic */ GiftCardTransaction(Price price, GiftCard giftCard, Price price2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : price, (i11 & 2) != 0 ? null : giftCard, (i11 & 4) != 0 ? null : price2);
    }
}
