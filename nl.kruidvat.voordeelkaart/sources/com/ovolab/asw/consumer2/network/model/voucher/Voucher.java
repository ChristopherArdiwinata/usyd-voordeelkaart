package com.ovolab.asw.consumer2.network.model.voucher;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Currency;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Voucher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ|\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010\u001eJ\u0010\u0010,\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b,\u0010\u001aJ\u001a\u0010/\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b6\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b9\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010%R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b<\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b=\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00103\u001a\u0004\b>\u0010\u001e¨\u0006?"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/voucher/Voucher;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "appliedValue", "", "code", "Lcom/ovolab/asw/consumer2/network/model/Currency;", "currency", "", "freeShipping", "name", "", "value", "valueFormatted", "valueString", "voucherCode", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Currency;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/Currency;", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "()Ljava/lang/Double;", "component7", "component8", "component9", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Currency;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/voucher/Voucher;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getAppliedValue", "Ljava/lang/String;", "getCode", "Lcom/ovolab/asw/consumer2/network/model/Currency;", "getCurrency", "Ljava/lang/Boolean;", "getFreeShipping", "getName", "Ljava/lang/Double;", "getValue", "getValueFormatted", "getValueString", "getVoucherCode", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Voucher implements Parcelable {
    public static final Parcelable.Creator<Voucher> CREATOR = new Creator();

    @SerializedName("appliedValue")
    private final Price appliedValue;

    @SerializedName("code")
    private final String code;

    @SerializedName("currency")
    private final Currency currency;

    @SerializedName("freeShipping")
    private final Boolean freeShipping;

    @SerializedName("name")
    private final String name;

    @SerializedName("value")
    private final Double value;

    @SerializedName("valueFormatted")
    private final String valueFormatted;

    @SerializedName("valueString")
    private final String valueString;

    @SerializedName("voucherCode")
    private final String voucherCode;

    /* JADX INFO: compiled from: Voucher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Voucher> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Voucher createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            Currency currencyCreateFromParcel = parcel.readInt() == 0 ? null : Currency.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Voucher(priceCreateFromParcel, string, currencyCreateFromParcel, boolValueOf, parcel.readString(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Voucher[] newArray(int i11) {
            return new Voucher[i11];
        }
    }

    public Voucher() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ Voucher copy$default(Voucher voucher, Price price, String str, Currency currency, Boolean bool, String str2, Double d11, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            price = voucher.appliedValue;
        }
        if ((i11 & 2) != 0) {
            str = voucher.code;
        }
        if ((i11 & 4) != 0) {
            currency = voucher.currency;
        }
        if ((i11 & 8) != 0) {
            bool = voucher.freeShipping;
        }
        if ((i11 & 16) != 0) {
            str2 = voucher.name;
        }
        if ((i11 & 32) != 0) {
            d11 = voucher.value;
        }
        if ((i11 & 64) != 0) {
            str3 = voucher.valueFormatted;
        }
        if ((i11 & 128) != 0) {
            str4 = voucher.valueString;
        }
        if ((i11 & 256) != 0) {
            str5 = voucher.voucherCode;
        }
        String str6 = str4;
        String str7 = str5;
        Double d12 = d11;
        String str8 = str3;
        String str9 = str2;
        Currency currency2 = currency;
        return voucher.copy(price, str, currency2, bool, str9, d12, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Price getAppliedValue() {
        return this.appliedValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getFreeShipping() {
        return this.freeShipping;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getValueFormatted() {
        return this.valueFormatted;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getValueString() {
        return this.valueString;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVoucherCode() {
        return this.voucherCode;
    }

    public final Voucher copy(Price appliedValue, String code, Currency currency, Boolean freeShipping, String name, Double value, String valueFormatted, String valueString, String voucherCode) {
        return new Voucher(appliedValue, code, currency, freeShipping, name, value, valueFormatted, valueString, voucherCode);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Voucher)) {
            return false;
        }
        Voucher voucher = (Voucher) other;
        return s.e(this.appliedValue, voucher.appliedValue) && s.e(this.code, voucher.code) && s.e(this.currency, voucher.currency) && s.e(this.freeShipping, voucher.freeShipping) && s.e(this.name, voucher.name) && s.e(this.value, voucher.value) && s.e(this.valueFormatted, voucher.valueFormatted) && s.e(this.valueString, voucher.valueString) && s.e(this.voucherCode, voucher.voucherCode);
    }

    public final Price getAppliedValue() {
        return this.appliedValue;
    }

    public final String getCode() {
        return this.code;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final Boolean getFreeShipping() {
        return this.freeShipping;
    }

    public final String getName() {
        return this.name;
    }

    public final Double getValue() {
        return this.value;
    }

    public final String getValueFormatted() {
        return this.valueFormatted;
    }

    public final String getValueString() {
        return this.valueString;
    }

    public final String getVoucherCode() {
        return this.voucherCode;
    }

    public int hashCode() {
        Price price = this.appliedValue;
        int iHashCode = (price == null ? 0 : price.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Currency currency = this.currency;
        int iHashCode3 = (iHashCode2 + (currency == null ? 0 : currency.hashCode())) * 31;
        Boolean bool = this.freeShipping;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d11 = this.value;
        int iHashCode6 = (iHashCode5 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str3 = this.valueFormatted;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.valueString;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.voucherCode;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "Voucher(appliedValue=" + this.appliedValue + ", code=" + this.code + ", currency=" + this.currency + ", freeShipping=" + this.freeShipping + ", name=" + this.name + ", value=" + this.value + ", valueFormatted=" + this.valueFormatted + ", valueString=" + this.valueString + ", voucherCode=" + this.voucherCode + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Price price = this.appliedValue;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        dest.writeString(this.code);
        Currency currency = this.currency;
        if (currency == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            currency.writeToParcel(dest, flags);
        }
        Boolean bool = this.freeShipping;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.name);
        Double d11 = this.value;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.valueFormatted);
        dest.writeString(this.valueString);
        dest.writeString(this.voucherCode);
    }

    public Voucher(Price price, String str, Currency currency, Boolean bool, String str2, Double d11, String str3, String str4, String str5) {
        this.appliedValue = price;
        this.code = str;
        this.currency = currency;
        this.freeShipping = bool;
        this.name = str2;
        this.value = d11;
        this.valueFormatted = str3;
        this.valueString = str4;
        this.voucherCode = str5;
    }

    public /* synthetic */ Voucher(Price price, String str, Currency currency, Boolean bool, String str2, Double d11, String str3, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : price, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : currency, (i11 & 8) != 0 ? null : bool, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : d11, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : str5);
    }
}
