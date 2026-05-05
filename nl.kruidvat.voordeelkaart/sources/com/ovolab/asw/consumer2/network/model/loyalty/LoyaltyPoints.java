package com.ovolab.asw.consumer2.network.model.loyalty;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LoyaltyInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "Landroid/os/Parcelable;", "", "pointsBalance", "Lcom/ovolab/asw/consumer2/network/model/Price;", "pointsBalanceAmount", "<init>", "(Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "copy", "(Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getPointsBalance", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getPointsBalanceAmount", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LoyaltyPoints implements Parcelable {
    public static final Parcelable.Creator<LoyaltyPoints> CREATOR = new Creator();

    @SerializedName("pointsBalance")
    private final Integer pointsBalance;

    @SerializedName("pointsBalanceAmount")
    private final Price pointsBalanceAmount;

    /* JADX INFO: compiled from: LoyaltyInformation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<LoyaltyPoints> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyPoints createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new LoyaltyPoints(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyPoints[] newArray(int i11) {
            return new LoyaltyPoints[i11];
        }
    }

    public LoyaltyPoints(Integer num, Price price) {
        this.pointsBalance = num;
        this.pointsBalanceAmount = price;
    }

    public static /* synthetic */ LoyaltyPoints copy$default(LoyaltyPoints loyaltyPoints, Integer num, Price price, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = loyaltyPoints.pointsBalance;
        }
        if ((i11 & 2) != 0) {
            price = loyaltyPoints.pointsBalanceAmount;
        }
        return loyaltyPoints.copy(num, price);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPointsBalance() {
        return this.pointsBalance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Price getPointsBalanceAmount() {
        return this.pointsBalanceAmount;
    }

    public final LoyaltyPoints copy(Integer pointsBalance, Price pointsBalanceAmount) {
        return new LoyaltyPoints(pointsBalance, pointsBalanceAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyPoints)) {
            return false;
        }
        LoyaltyPoints loyaltyPoints = (LoyaltyPoints) other;
        return s.e(this.pointsBalance, loyaltyPoints.pointsBalance) && s.e(this.pointsBalanceAmount, loyaltyPoints.pointsBalanceAmount);
    }

    public final Integer getPointsBalance() {
        return this.pointsBalance;
    }

    public final Price getPointsBalanceAmount() {
        return this.pointsBalanceAmount;
    }

    public int hashCode() {
        Integer num = this.pointsBalance;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Price price = this.pointsBalanceAmount;
        return iHashCode + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "LoyaltyPoints(pointsBalance=" + this.pointsBalance + ", pointsBalanceAmount=" + this.pointsBalanceAmount + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Integer num = this.pointsBalance;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Price price = this.pointsBalanceAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ LoyaltyPoints(Integer num, Price price, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, (i11 & 2) != 0 ? null : price);
    }
}
