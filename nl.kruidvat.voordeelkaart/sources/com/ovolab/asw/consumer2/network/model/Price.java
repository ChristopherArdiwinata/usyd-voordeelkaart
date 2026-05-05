package com.ovolab.asw.consumer2.network.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Price.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\"J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\"J\u0012\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\"J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\"J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\"J\u0012\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b1\u0010+J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010\"J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010\"J\u0012\u00104\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b4\u00105JÐ\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b8\u0010\"J\u0010\u00109\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b9\u0010 J\u001a\u0010<\u001a\u00020\u00152\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010>\u001a\u0004\b?\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010>\u001a\u0004\b@\u0010\"R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010>\u001a\u0004\bA\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010>\u001a\u0004\bB\u0010\"R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010>\u001a\u0004\bC\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010D\u001a\u0004\bE\u0010(R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010D\u001a\u0004\bF\u0010(R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010G\u001a\u0004\bH\u0010+R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\bI\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010>\u001a\u0004\bJ\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\bK\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010L\u001a\u0004\bM\u00100R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010G\u001a\u0004\bN\u0010+R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010>\u001a\u0004\bO\u0010\"R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010>\u001a\u0004\bP\u0010\"R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010Q\u001a\u0004\b\u0016\u00105¨\u0006R"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/Price;", "Landroid/os/Parcelable;", "", "currencyIso", "decimalPart", "formattedOldValue", "formattedValue", "fractionalPart", "", "maxQuantity", "minQuantity", "", "oldValue", "priceLabel", "oldValueLabel", "priceSource", "Lcom/ovolab/asw/consumer2/network/model/PriceType;", "priceType", "value", "wasWasPrice", "savePrice", "", "isTpr", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/PriceType;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "component8", "()Ljava/lang/Double;", "component9", "component10", "component11", "component12", "()Lcom/ovolab/asw/consumer2/network/model/PriceType;", "component13", "component14", "component15", "component16", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/PriceType;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/Price;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCurrencyIso", "getDecimalPart", "getFormattedOldValue", "getFormattedValue", "getFractionalPart", "Ljava/lang/Integer;", "getMaxQuantity", "getMinQuantity", "Ljava/lang/Double;", "getOldValue", "getPriceLabel", "getOldValueLabel", "getPriceSource", "Lcom/ovolab/asw/consumer2/network/model/PriceType;", "getPriceType", "getValue", "getWasWasPrice", "getSavePrice", "Ljava/lang/Boolean;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Price implements Parcelable {
    public static final Parcelable.Creator<Price> CREATOR = new Creator();

    @SerializedName("currencyIso")
    private final String currencyIso;

    @SerializedName("decimalPart")
    private final String decimalPart;

    @SerializedName("formattedOldValue")
    private final String formattedOldValue;

    @SerializedName("formattedValue")
    private final String formattedValue;

    @SerializedName("fractionalPart")
    private final String fractionalPart;

    @SerializedName("isTpr")
    private final Boolean isTpr;

    @SerializedName("maxQuantity")
    private final Integer maxQuantity;

    @SerializedName("minQuantity")
    private final Integer minQuantity;

    @SerializedName("oldValue")
    private final Double oldValue;

    @SerializedName("oldValueLabel")
    private final String oldValueLabel;

    @SerializedName("priceLabel")
    private final String priceLabel;

    @SerializedName("priceSource")
    private final String priceSource;

    @SerializedName("priceType")
    private final PriceType priceType;

    @SerializedName("savePrice")
    private final String savePrice;

    @SerializedName("value")
    private final Double value;

    @SerializedName("wasWasPrice")
    private final String wasWasPrice;

    /* JADX INFO: compiled from: Price.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Price> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Price createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            Boolean boolValueOf = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            PriceType priceTypeCreateFromParcel = parcel.readInt() == 0 ? null : PriceType.CREATOR.createFromParcel(parcel);
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Price(string, string2, string3, string4, string5, numValueOf, numValueOf2, dValueOf, string6, string7, string8, priceTypeCreateFromParcel, dValueOf2, string9, string10, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Price[] newArray(int i11) {
            return new Price[i11];
        }
    }

    public Price() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrencyIso() {
        return this.currencyIso;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOldValueLabel() {
        return this.oldValueLabel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPriceSource() {
        return this.priceSource;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PriceType getPriceType() {
        return this.priceType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getWasWasPrice() {
        return this.wasWasPrice;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSavePrice() {
        return this.savePrice;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIsTpr() {
        return this.isTpr;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDecimalPart() {
        return this.decimalPart;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormattedOldValue() {
        return this.formattedOldValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormattedValue() {
        return this.formattedValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFractionalPart() {
        return this.fractionalPart;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMinQuantity() {
        return this.minQuantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getOldValue() {
        return this.oldValue;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPriceLabel() {
        return this.priceLabel;
    }

    public final Price copy(String currencyIso, String decimalPart, String formattedOldValue, String formattedValue, String fractionalPart, Integer maxQuantity, Integer minQuantity, Double oldValue, String priceLabel, String oldValueLabel, String priceSource, PriceType priceType, Double value, String wasWasPrice, String savePrice, Boolean isTpr) {
        return new Price(currencyIso, decimalPart, formattedOldValue, formattedValue, fractionalPart, maxQuantity, minQuantity, oldValue, priceLabel, oldValueLabel, priceSource, priceType, value, wasWasPrice, savePrice, isTpr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Price)) {
            return false;
        }
        Price price = (Price) other;
        return s.e(this.currencyIso, price.currencyIso) && s.e(this.decimalPart, price.decimalPart) && s.e(this.formattedOldValue, price.formattedOldValue) && s.e(this.formattedValue, price.formattedValue) && s.e(this.fractionalPart, price.fractionalPart) && s.e(this.maxQuantity, price.maxQuantity) && s.e(this.minQuantity, price.minQuantity) && s.e(this.oldValue, price.oldValue) && s.e(this.priceLabel, price.priceLabel) && s.e(this.oldValueLabel, price.oldValueLabel) && s.e(this.priceSource, price.priceSource) && this.priceType == price.priceType && s.e(this.value, price.value) && s.e(this.wasWasPrice, price.wasWasPrice) && s.e(this.savePrice, price.savePrice) && s.e(this.isTpr, price.isTpr);
    }

    public final String getCurrencyIso() {
        return this.currencyIso;
    }

    public final String getDecimalPart() {
        return this.decimalPart;
    }

    public final String getFormattedOldValue() {
        return this.formattedOldValue;
    }

    public final String getFormattedValue() {
        return this.formattedValue;
    }

    public final String getFractionalPart() {
        return this.fractionalPart;
    }

    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    public final Integer getMinQuantity() {
        return this.minQuantity;
    }

    public final Double getOldValue() {
        return this.oldValue;
    }

    public final String getOldValueLabel() {
        return this.oldValueLabel;
    }

    public final String getPriceLabel() {
        return this.priceLabel;
    }

    public final String getPriceSource() {
        return this.priceSource;
    }

    public final PriceType getPriceType() {
        return this.priceType;
    }

    public final String getSavePrice() {
        return this.savePrice;
    }

    public final Double getValue() {
        return this.value;
    }

    public final String getWasWasPrice() {
        return this.wasWasPrice;
    }

    public int hashCode() {
        String str = this.currencyIso;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.decimalPart;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formattedOldValue;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.formattedValue;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fractionalPart;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.maxQuantity;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.minQuantity;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d11 = this.oldValue;
        int iHashCode8 = (iHashCode7 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str6 = this.priceLabel;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.oldValueLabel;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.priceSource;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PriceType priceType = this.priceType;
        int iHashCode12 = (iHashCode11 + (priceType == null ? 0 : priceType.hashCode())) * 31;
        Double d12 = this.value;
        int iHashCode13 = (iHashCode12 + (d12 == null ? 0 : d12.hashCode())) * 31;
        String str9 = this.wasWasPrice;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.savePrice;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool = this.isTpr;
        return iHashCode15 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isTpr() {
        return this.isTpr;
    }

    public String toString() {
        return "Price(currencyIso=" + this.currencyIso + ", decimalPart=" + this.decimalPart + ", formattedOldValue=" + this.formattedOldValue + ", formattedValue=" + this.formattedValue + ", fractionalPart=" + this.fractionalPart + ", maxQuantity=" + this.maxQuantity + ", minQuantity=" + this.minQuantity + ", oldValue=" + this.oldValue + ", priceLabel=" + this.priceLabel + ", oldValueLabel=" + this.oldValueLabel + ", priceSource=" + this.priceSource + ", priceType=" + this.priceType + ", value=" + this.value + ", wasWasPrice=" + this.wasWasPrice + ", savePrice=" + this.savePrice + ", isTpr=" + this.isTpr + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.currencyIso);
        dest.writeString(this.decimalPart);
        dest.writeString(this.formattedOldValue);
        dest.writeString(this.formattedValue);
        dest.writeString(this.fractionalPart);
        Integer num = this.maxQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.minQuantity;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Double d11 = this.oldValue;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.priceLabel);
        dest.writeString(this.oldValueLabel);
        dest.writeString(this.priceSource);
        PriceType priceType = this.priceType;
        if (priceType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            priceType.writeToParcel(dest, flags);
        }
        Double d12 = this.value;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        dest.writeString(this.wasWasPrice);
        dest.writeString(this.savePrice);
        Boolean bool = this.isTpr;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public Price(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Double d11, String str6, String str7, String str8, PriceType priceType, Double d12, String str9, String str10, Boolean bool) {
        this.currencyIso = str;
        this.decimalPart = str2;
        this.formattedOldValue = str3;
        this.formattedValue = str4;
        this.fractionalPart = str5;
        this.maxQuantity = num;
        this.minQuantity = num2;
        this.oldValue = d11;
        this.priceLabel = str6;
        this.oldValueLabel = str7;
        this.priceSource = str8;
        this.priceType = priceType;
        this.value = d12;
        this.wasWasPrice = str9;
        this.savePrice = str10;
        this.isTpr = bool;
    }

    public /* synthetic */ Price(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Double d11, String str6, String str7, String str8, PriceType priceType, Double d12, String str9, String str10, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : num, (i11 & 64) != 0 ? null : num2, (i11 & 128) != 0 ? null : d11, (i11 & 256) != 0 ? null : str6, (i11 & 512) != 0 ? null : str7, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str8, (i11 & 2048) != 0 ? null : priceType, (i11 & 4096) != 0 ? null : d12, (i11 & 8192) != 0 ? null : str9, (i11 & 16384) != 0 ? null : str10, (i11 & 32768) != 0 ? null : bool);
    }
}
