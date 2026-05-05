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

/* JADX INFO: compiled from: LoyaltyPointsResponseList.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J@\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0019¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/loyalty/AccountLoyaltyPoints;", "Landroid/os/Parcelable;", "", "accountId", "crmCardScanStatus", "", "pointsBalance", "Lcom/ovolab/asw/consumer2/network/model/Price;", "pointsAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/loyalty/AccountLoyaltyPoints;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccountId", "getCrmCardScanStatus", "Ljava/lang/Integer;", "getPointsBalance", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getPointsAmount", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AccountLoyaltyPoints implements Parcelable {
    public static final Parcelable.Creator<AccountLoyaltyPoints> CREATOR = new Creator();

    @SerializedName("accountId")
    private final String accountId;

    @SerializedName("crmCardScanStatus")
    private final String crmCardScanStatus;

    @SerializedName("pointsBalanceAmount")
    private final Price pointsAmount;

    @SerializedName("pointsBalance")
    private final Integer pointsBalance;

    /* JADX INFO: compiled from: LoyaltyPointsResponseList.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<AccountLoyaltyPoints> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AccountLoyaltyPoints createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new AccountLoyaltyPoints(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AccountLoyaltyPoints[] newArray(int i11) {
            return new AccountLoyaltyPoints[i11];
        }
    }

    public AccountLoyaltyPoints() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AccountLoyaltyPoints copy$default(AccountLoyaltyPoints accountLoyaltyPoints, String str, String str2, Integer num, Price price, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = accountLoyaltyPoints.accountId;
        }
        if ((i11 & 2) != 0) {
            str2 = accountLoyaltyPoints.crmCardScanStatus;
        }
        if ((i11 & 4) != 0) {
            num = accountLoyaltyPoints.pointsBalance;
        }
        if ((i11 & 8) != 0) {
            price = accountLoyaltyPoints.pointsAmount;
        }
        return accountLoyaltyPoints.copy(str, str2, num, price);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCrmCardScanStatus() {
        return this.crmCardScanStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPointsBalance() {
        return this.pointsBalance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Price getPointsAmount() {
        return this.pointsAmount;
    }

    public final AccountLoyaltyPoints copy(String accountId, String crmCardScanStatus, Integer pointsBalance, Price pointsAmount) {
        return new AccountLoyaltyPoints(accountId, crmCardScanStatus, pointsBalance, pointsAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountLoyaltyPoints)) {
            return false;
        }
        AccountLoyaltyPoints accountLoyaltyPoints = (AccountLoyaltyPoints) other;
        return s.e(this.accountId, accountLoyaltyPoints.accountId) && s.e(this.crmCardScanStatus, accountLoyaltyPoints.crmCardScanStatus) && s.e(this.pointsBalance, accountLoyaltyPoints.pointsBalance) && s.e(this.pointsAmount, accountLoyaltyPoints.pointsAmount);
    }

    public final String getAccountId() {
        return this.accountId;
    }

    public final String getCrmCardScanStatus() {
        return this.crmCardScanStatus;
    }

    public final Price getPointsAmount() {
        return this.pointsAmount;
    }

    public final Integer getPointsBalance() {
        return this.pointsBalance;
    }

    public int hashCode() {
        String str = this.accountId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.crmCardScanStatus;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.pointsBalance;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Price price = this.pointsAmount;
        return iHashCode3 + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "AccountLoyaltyPoints(accountId=" + this.accountId + ", crmCardScanStatus=" + this.crmCardScanStatus + ", pointsBalance=" + this.pointsBalance + ", pointsAmount=" + this.pointsAmount + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.accountId);
        dest.writeString(this.crmCardScanStatus);
        Integer num = this.pointsBalance;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Price price = this.pointsAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
    }

    public AccountLoyaltyPoints(String str, String str2, Integer num, Price price) {
        this.accountId = str;
        this.crmCardScanStatus = str2;
        this.pointsBalance = num;
        this.pointsAmount = price;
    }

    public /* synthetic */ AccountLoyaltyPoints(String str, String str2, Integer num, Price price, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : price);
    }
}
