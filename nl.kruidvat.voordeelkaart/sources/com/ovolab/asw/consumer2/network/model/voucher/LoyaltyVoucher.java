package com.ovolab.asw.consumer2.network.model.voucher;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LoyaltyVoucher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJX\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\"\u0010\u0015J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b,\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b-\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b.\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001e¨\u00061"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/voucher/LoyaltyVoucher;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Currency;", "currency", "", "expirationDate", "loyaltyNumber", "startDate", "status", "", "value", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Currency;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Currency;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Ljava/lang/Double;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Currency;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/ovolab/asw/consumer2/network/model/voucher/LoyaltyVoucher;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Currency;", "getCurrency", "Ljava/lang/String;", "getExpirationDate", "getLoyaltyNumber", "getStartDate", "getStatus", "Ljava/lang/Double;", "getValue", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LoyaltyVoucher implements Parcelable {
    public static final Parcelable.Creator<LoyaltyVoucher> CREATOR = new Creator();

    @SerializedName("currency")
    private final Currency currency;

    @SerializedName("expirationDate")
    private final String expirationDate;

    @SerializedName("loyaltyNumber")
    private final String loyaltyNumber;

    @SerializedName("startDate")
    private final String startDate;

    @SerializedName("status")
    private final String status;

    @SerializedName("value")
    private final Double value;

    /* JADX INFO: compiled from: LoyaltyVoucher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<LoyaltyVoucher> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyVoucher createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new LoyaltyVoucher(parcel.readInt() == 0 ? null : Currency.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyVoucher[] newArray(int i11) {
            return new LoyaltyVoucher[i11];
        }
    }

    public LoyaltyVoucher(Currency currency, String str, String str2, String str3, String str4, Double d11) {
        this.currency = currency;
        this.expirationDate = str;
        this.loyaltyNumber = str2;
        this.startDate = str3;
        this.status = str4;
        this.value = d11;
    }

    public static /* synthetic */ LoyaltyVoucher copy$default(LoyaltyVoucher loyaltyVoucher, Currency currency, String str, String str2, String str3, String str4, Double d11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            currency = loyaltyVoucher.currency;
        }
        if ((i11 & 2) != 0) {
            str = loyaltyVoucher.expirationDate;
        }
        if ((i11 & 4) != 0) {
            str2 = loyaltyVoucher.loyaltyNumber;
        }
        if ((i11 & 8) != 0) {
            str3 = loyaltyVoucher.startDate;
        }
        if ((i11 & 16) != 0) {
            str4 = loyaltyVoucher.status;
        }
        if ((i11 & 32) != 0) {
            d11 = loyaltyVoucher.value;
        }
        String str5 = str4;
        Double d12 = d11;
        return loyaltyVoucher.copy(currency, str, str2, str3, str5, d12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoyaltyNumber() {
        return this.loyaltyNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    public final LoyaltyVoucher copy(Currency currency, String expirationDate, String loyaltyNumber, String startDate, String status, Double value) {
        return new LoyaltyVoucher(currency, expirationDate, loyaltyNumber, startDate, status, value);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyVoucher)) {
            return false;
        }
        LoyaltyVoucher loyaltyVoucher = (LoyaltyVoucher) other;
        return s.e(this.currency, loyaltyVoucher.currency) && s.e(this.expirationDate, loyaltyVoucher.expirationDate) && s.e(this.loyaltyNumber, loyaltyVoucher.loyaltyNumber) && s.e(this.startDate, loyaltyVoucher.startDate) && s.e(this.status, loyaltyVoucher.status) && s.e(this.value, loyaltyVoucher.value);
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final String getLoyaltyNumber() {
        return this.loyaltyNumber;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        Currency currency = this.currency;
        int iHashCode = (currency == null ? 0 : currency.hashCode()) * 31;
        String str = this.expirationDate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.loyaltyNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.startDate;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d11 = this.value;
        return iHashCode5 + (d11 != null ? d11.hashCode() : 0);
    }

    public String toString() {
        return "LoyaltyVoucher(currency=" + this.currency + ", expirationDate=" + this.expirationDate + ", loyaltyNumber=" + this.loyaltyNumber + ", startDate=" + this.startDate + ", status=" + this.status + ", value=" + this.value + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Currency currency = this.currency;
        if (currency == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            currency.writeToParcel(dest, flags);
        }
        dest.writeString(this.expirationDate);
        dest.writeString(this.loyaltyNumber);
        dest.writeString(this.startDate);
        dest.writeString(this.status);
        Double d11 = this.value;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
    }
}
