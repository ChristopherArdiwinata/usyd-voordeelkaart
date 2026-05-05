package com.adyen.checkout.googlepay.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TransactionInfoModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0081\b\u0018\u0000 52\u00020\u0001:\u00016B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJd\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b#\u0010$R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b-\u0010\r\"\u0004\b.\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b1\u0010\r\"\u0004\b2\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b3\u0010\r\"\u0004\b4\u0010(¨\u00067"}, d2 = {"Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", TransactionInfoModel.CURRENCY_CODE, TransactionInfoModel.COUNTRY_CODE, TransactionInfoModel.TRANSACTION_ID, TransactionInfoModel.TOTAL_PRICE_STATUS, TransactionInfoModel.TOTAL_PRICE, TransactionInfoModel.TOTAL_PRICE_LABEL, TransactionInfoModel.CHECKOUT_OPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCurrencyCode", "setCurrencyCode", "(Ljava/lang/String;)V", "getCountryCode", "setCountryCode", "getTransactionId", "setTransactionId", "getTotalPriceStatus", "setTotalPriceStatus", "getTotalPrice", "setTotalPrice", "getTotalPriceLabel", "setTotalPriceLabel", "getCheckoutOption", "setCheckoutOption", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TransactionInfoModel extends b {
    private static final String CHECKOUT_OPTION = "checkoutOption";
    private static final String COUNTRY_CODE = "countryCode";
    private static final String CURRENCY_CODE = "currencyCode";
    private static final String TOTAL_PRICE = "totalPrice";
    private static final String TOTAL_PRICE_LABEL = "totalPriceLabel";
    private static final String TOTAL_PRICE_STATUS = "totalPriceStatus";
    private static final String TRANSACTION_ID = "transactionId";
    private String checkoutOption;
    private String countryCode;
    private String currencyCode;
    private String totalPrice;
    private String totalPriceLabel;
    private String totalPriceStatus;
    private String transactionId;
    public static final Parcelable.Creator<TransactionInfoModel> CREATOR = new c();
    public static final b.a<TransactionInfoModel> SERIALIZER = new a();

    /* JADX INFO: compiled from: TransactionInfoModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<TransactionInfoModel> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public TransactionInfoModel b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            return new TransactionInfoModel(com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TransactionInfoModel.CURRENCY_CODE), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TransactionInfoModel.COUNTRY_CODE), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TransactionInfoModel.TRANSACTION_ID), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TransactionInfoModel.TOTAL_PRICE_STATUS), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TransactionInfoModel.TOTAL_PRICE), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TransactionInfoModel.TOTAL_PRICE_LABEL), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TransactionInfoModel.CHECKOUT_OPTION));
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(TransactionInfoModel modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(TransactionInfoModel.CURRENCY_CODE, modelObject.getCurrencyCode());
                jSONObject.putOpt(TransactionInfoModel.COUNTRY_CODE, modelObject.getCountryCode());
                jSONObject.putOpt(TransactionInfoModel.TRANSACTION_ID, modelObject.getTransactionId());
                jSONObject.putOpt(TransactionInfoModel.TOTAL_PRICE_STATUS, modelObject.getTotalPriceStatus());
                jSONObject.putOpt(TransactionInfoModel.TOTAL_PRICE, modelObject.getTotalPrice());
                jSONObject.putOpt(TransactionInfoModel.TOTAL_PRICE_LABEL, modelObject.getTotalPriceLabel());
                jSONObject.putOpt(TransactionInfoModel.CHECKOUT_OPTION, modelObject.getCheckoutOption());
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(TransactionInfoModel.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: TransactionInfoModel.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<TransactionInfoModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TransactionInfoModel createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new TransactionInfoModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TransactionInfoModel[] newArray(int i11) {
            return new TransactionInfoModel[i11];
        }
    }

    public TransactionInfoModel() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ TransactionInfoModel copy$default(TransactionInfoModel transactionInfoModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = transactionInfoModel.currencyCode;
        }
        if ((i11 & 2) != 0) {
            str2 = transactionInfoModel.countryCode;
        }
        if ((i11 & 4) != 0) {
            str3 = transactionInfoModel.transactionId;
        }
        if ((i11 & 8) != 0) {
            str4 = transactionInfoModel.totalPriceStatus;
        }
        if ((i11 & 16) != 0) {
            str5 = transactionInfoModel.totalPrice;
        }
        if ((i11 & 32) != 0) {
            str6 = transactionInfoModel.totalPriceLabel;
        }
        if ((i11 & 64) != 0) {
            str7 = transactionInfoModel.checkoutOption;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return transactionInfoModel.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalPriceStatus() {
        return this.totalPriceStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTotalPriceLabel() {
        return this.totalPriceLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCheckoutOption() {
        return this.checkoutOption;
    }

    public final TransactionInfoModel copy(String currencyCode, String countryCode, String transactionId, String totalPriceStatus, String totalPrice, String totalPriceLabel, String checkoutOption) {
        return new TransactionInfoModel(currencyCode, countryCode, transactionId, totalPriceStatus, totalPrice, totalPriceLabel, checkoutOption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionInfoModel)) {
            return false;
        }
        TransactionInfoModel transactionInfoModel = (TransactionInfoModel) other;
        return s.e(this.currencyCode, transactionInfoModel.currencyCode) && s.e(this.countryCode, transactionInfoModel.countryCode) && s.e(this.transactionId, transactionInfoModel.transactionId) && s.e(this.totalPriceStatus, transactionInfoModel.totalPriceStatus) && s.e(this.totalPrice, transactionInfoModel.totalPrice) && s.e(this.totalPriceLabel, transactionInfoModel.totalPriceLabel) && s.e(this.checkoutOption, transactionInfoModel.checkoutOption);
    }

    public final String getCheckoutOption() {
        return this.checkoutOption;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public final String getTotalPriceLabel() {
        return this.totalPriceLabel;
    }

    public final String getTotalPriceStatus() {
        return this.totalPriceStatus;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public int hashCode() {
        String str = this.currencyCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.countryCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.transactionId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.totalPriceStatus;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.totalPrice;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.totalPriceLabel;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.checkoutOption;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setCheckoutOption(String str) {
        this.checkoutOption = str;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final void setCurrencyCode(String str) {
        this.currencyCode = str;
    }

    public final void setTotalPrice(String str) {
        this.totalPrice = str;
    }

    public final void setTotalPriceLabel(String str) {
        this.totalPriceLabel = str;
    }

    public final void setTotalPriceStatus(String str) {
        this.totalPriceStatus = str;
    }

    public final void setTransactionId(String str) {
        this.transactionId = str;
    }

    public String toString() {
        return "TransactionInfoModel(currencyCode=" + this.currencyCode + ", countryCode=" + this.countryCode + ", transactionId=" + this.transactionId + ", totalPriceStatus=" + this.totalPriceStatus + ", totalPrice=" + this.totalPrice + ", totalPriceLabel=" + this.totalPriceLabel + ", checkoutOption=" + this.checkoutOption + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.currencyCode);
        parcel.writeString(this.countryCode);
        parcel.writeString(this.transactionId);
        parcel.writeString(this.totalPriceStatus);
        parcel.writeString(this.totalPrice);
        parcel.writeString(this.totalPriceLabel);
        parcel.writeString(this.checkoutOption);
    }

    public /* synthetic */ TransactionInfoModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7);
    }

    public TransactionInfoModel(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.currencyCode = str;
        this.countryCode = str2;
        this.transactionId = str3;
        this.totalPriceStatus = str4;
        this.totalPrice = str5;
        this.totalPriceLabel = str6;
        this.checkoutOption = str7;
    }
}
