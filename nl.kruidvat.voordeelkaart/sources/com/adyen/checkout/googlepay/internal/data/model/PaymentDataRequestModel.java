package com.adyen.checkout.googlepay.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.checkout.googlepay.MerchantInfo;
import com.adyen.checkout.googlepay.ShippingAddressParameters;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PaymentDataRequestModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0081\b\u0018\u0000 K2\u00020\u0001:\u0001LBe\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 Jn\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0014J\u001a\u0010)\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*J \u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b/\u00100R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0014\"\u0004\b3\u00104R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u00101\u001a\u0004\b5\u0010\u0014\"\u0004\b6\u00104R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00107\u001a\u0004\b8\u0010\u0017\"\u0004\b9\u0010:R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010;\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010>R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010?\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010BR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010C\u001a\u0004\b\r\u0010\u001d\"\u0004\bD\u0010ER\"\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010C\u001a\u0004\b\u000e\u0010\u001d\"\u0004\bF\u0010ER$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010G\u001a\u0004\bH\u0010 \"\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/adyen/checkout/googlepay/internal/data/model/PaymentDataRequestModel;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", PaymentDataRequestModel.API_VERSION, PaymentDataRequestModel.API_VERSION_MINOR, "Lcom/adyen/checkout/googlepay/MerchantInfo;", PaymentDataRequestModel.MERCHANT_INFO, "", "Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;", PaymentDataRequestModel.ALLOWED_PAYMENT_METHODS, "Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", PaymentDataRequestModel.TRANSACTION_INFO, "", "isEmailRequired", "isShippingAddressRequired", "Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", PaymentDataRequestModel.SHIPPING_ADDRESS_PARAMETERS, "<init>", "(IILcom/adyen/checkout/googlepay/MerchantInfo;Ljava/util/List;Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;ZZLcom/adyen/checkout/googlepay/ShippingAddressParameters;)V", "component1", "()I", "component2", "component3", "()Lcom/adyen/checkout/googlepay/MerchantInfo;", "component4", "()Ljava/util/List;", "component5", "()Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", "component6", "()Z", "component7", "component8", "()Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "copy", "(IILcom/adyen/checkout/googlepay/MerchantInfo;Ljava/util/List;Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;ZZLcom/adyen/checkout/googlepay/ShippingAddressParameters;)Lcom/adyen/checkout/googlepay/internal/data/model/PaymentDataRequestModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getApiVersion", "setApiVersion", "(I)V", "getApiVersionMinor", "setApiVersionMinor", "Lcom/adyen/checkout/googlepay/MerchantInfo;", "getMerchantInfo", "setMerchantInfo", "(Lcom/adyen/checkout/googlepay/MerchantInfo;)V", "Ljava/util/List;", "getAllowedPaymentMethods", "setAllowedPaymentMethods", "(Ljava/util/List;)V", "Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;", "getTransactionInfo", "setTransactionInfo", "(Lcom/adyen/checkout/googlepay/internal/data/model/TransactionInfoModel;)V", "Z", "setEmailRequired", "(Z)V", "setShippingAddressRequired", "Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "getShippingAddressParameters", "setShippingAddressParameters", "(Lcom/adyen/checkout/googlepay/ShippingAddressParameters;)V", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentDataRequestModel extends b {
    private static final String ALLOWED_PAYMENT_METHODS = "allowedPaymentMethods";
    private static final String API_VERSION = "apiVersion";
    private static final String API_VERSION_MINOR = "apiVersionMinor";
    private static final String EMAIL_REQUIRED = "emailRequired";
    private static final String MERCHANT_INFO = "merchantInfo";
    private static final String SHIPPING_ADDRESS_PARAMETERS = "shippingAddressParameters";
    private static final String SHIPPING_ADDRESS_REQUIRED = "shippingAddressRequired";
    private static final String TRANSACTION_INFO = "transactionInfo";
    private List<GooglePayPaymentMethodModel> allowedPaymentMethods;
    private int apiVersion;
    private int apiVersionMinor;
    private boolean isEmailRequired;
    private boolean isShippingAddressRequired;
    private MerchantInfo merchantInfo;
    private ShippingAddressParameters shippingAddressParameters;
    private TransactionInfoModel transactionInfo;
    public static final Parcelable.Creator<PaymentDataRequestModel> CREATOR = new c();
    public static final b.a<PaymentDataRequestModel> SERIALIZER = new a();

    /* JADX INFO: compiled from: PaymentDataRequestModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/internal/data/model/PaymentDataRequestModel$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/internal/data/model/PaymentDataRequestModel;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/internal/data/model/PaymentDataRequestModel;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/internal/data/model/PaymentDataRequestModel;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<PaymentDataRequestModel> {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public PaymentDataRequestModel b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            PaymentDataRequestModel paymentDataRequestModel = new PaymentDataRequestModel(0 == true ? 1 : 0, 0, null, null, null, false, false, null, 255, null);
            Integer numB = com.adyen.checkout.core.internal.data.model.a.b(jsonObject, PaymentDataRequestModel.API_VERSION);
            paymentDataRequestModel.setApiVersion(numB != null ? numB.intValue() : 0);
            Integer numB2 = com.adyen.checkout.core.internal.data.model.a.b(jsonObject, PaymentDataRequestModel.API_VERSION_MINOR);
            paymentDataRequestModel.setApiVersionMinor(numB2 != null ? numB2.intValue() : 0);
            paymentDataRequestModel.setMerchantInfo((MerchantInfo) com.adyen.checkout.core.internal.data.model.c.a(jsonObject.optJSONObject(PaymentDataRequestModel.MERCHANT_INFO), MerchantInfo.SERIALIZER));
            paymentDataRequestModel.setAllowedPaymentMethods(com.adyen.checkout.core.internal.data.model.c.b(jsonObject.optJSONArray(PaymentDataRequestModel.ALLOWED_PAYMENT_METHODS), GooglePayPaymentMethodModel.SERIALIZER));
            paymentDataRequestModel.setTransactionInfo((TransactionInfoModel) com.adyen.checkout.core.internal.data.model.c.a(jsonObject.optJSONObject(PaymentDataRequestModel.TRANSACTION_INFO), TransactionInfoModel.SERIALIZER));
            Boolean boolA = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, PaymentDataRequestModel.EMAIL_REQUIRED);
            paymentDataRequestModel.setEmailRequired(boolA != null ? boolA.booleanValue() : false);
            Boolean boolA2 = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, PaymentDataRequestModel.SHIPPING_ADDRESS_REQUIRED);
            paymentDataRequestModel.setShippingAddressRequired(boolA2 != null ? boolA2.booleanValue() : false);
            paymentDataRequestModel.setShippingAddressParameters((ShippingAddressParameters) com.adyen.checkout.core.internal.data.model.c.a(jsonObject.optJSONObject(PaymentDataRequestModel.SHIPPING_ADDRESS_PARAMETERS), ShippingAddressParameters.SERIALIZER));
            return paymentDataRequestModel;
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(PaymentDataRequestModel modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(PaymentDataRequestModel.API_VERSION, Integer.valueOf(modelObject.getApiVersion()));
                jSONObject.putOpt(PaymentDataRequestModel.API_VERSION_MINOR, Integer.valueOf(modelObject.getApiVersionMinor()));
                jSONObject.putOpt(PaymentDataRequestModel.MERCHANT_INFO, com.adyen.checkout.core.internal.data.model.c.c(modelObject.getMerchantInfo(), MerchantInfo.SERIALIZER));
                jSONObject.putOpt(PaymentDataRequestModel.ALLOWED_PAYMENT_METHODS, com.adyen.checkout.core.internal.data.model.c.d(modelObject.getAllowedPaymentMethods(), GooglePayPaymentMethodModel.SERIALIZER));
                jSONObject.putOpt(PaymentDataRequestModel.TRANSACTION_INFO, com.adyen.checkout.core.internal.data.model.c.c(modelObject.getTransactionInfo(), TransactionInfoModel.SERIALIZER));
                jSONObject.putOpt(PaymentDataRequestModel.EMAIL_REQUIRED, Boolean.valueOf(modelObject.isEmailRequired()));
                jSONObject.putOpt(PaymentDataRequestModel.SHIPPING_ADDRESS_REQUIRED, Boolean.valueOf(modelObject.isShippingAddressRequired()));
                jSONObject.putOpt(PaymentDataRequestModel.SHIPPING_ADDRESS_PARAMETERS, com.adyen.checkout.core.internal.data.model.c.c(modelObject.getShippingAddressParameters(), ShippingAddressParameters.SERIALIZER));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(PaymentDataRequestModel.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: PaymentDataRequestModel.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<PaymentDataRequestModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PaymentDataRequestModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            MerchantInfo merchantInfoCreateFromParcel = parcel.readInt() == 0 ? null : MerchantInfo.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i13 = parcel.readInt();
                arrayList = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList.add(GooglePayPaymentMethodModel.CREATOR.createFromParcel(parcel));
                }
            }
            return new PaymentDataRequestModel(i11, i12, merchantInfoCreateFromParcel, arrayList, parcel.readInt() == 0 ? null : TransactionInfoModel.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0 ? ShippingAddressParameters.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PaymentDataRequestModel[] newArray(int i11) {
            return new PaymentDataRequestModel[i11];
        }
    }

    public PaymentDataRequestModel() {
        this(0, 0, null, null, null, false, false, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentDataRequestModel copy$default(PaymentDataRequestModel paymentDataRequestModel, int i11, int i12, MerchantInfo merchantInfo, List list, TransactionInfoModel transactionInfoModel, boolean z11, boolean z12, ShippingAddressParameters shippingAddressParameters, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = paymentDataRequestModel.apiVersion;
        }
        if ((i13 & 2) != 0) {
            i12 = paymentDataRequestModel.apiVersionMinor;
        }
        if ((i13 & 4) != 0) {
            merchantInfo = paymentDataRequestModel.merchantInfo;
        }
        if ((i13 & 8) != 0) {
            list = paymentDataRequestModel.allowedPaymentMethods;
        }
        if ((i13 & 16) != 0) {
            transactionInfoModel = paymentDataRequestModel.transactionInfo;
        }
        if ((i13 & 32) != 0) {
            z11 = paymentDataRequestModel.isEmailRequired;
        }
        if ((i13 & 64) != 0) {
            z12 = paymentDataRequestModel.isShippingAddressRequired;
        }
        if ((i13 & 128) != 0) {
            shippingAddressParameters = paymentDataRequestModel.shippingAddressParameters;
        }
        boolean z13 = z12;
        ShippingAddressParameters shippingAddressParameters2 = shippingAddressParameters;
        TransactionInfoModel transactionInfoModel2 = transactionInfoModel;
        boolean z14 = z11;
        return paymentDataRequestModel.copy(i11, i12, merchantInfo, list, transactionInfoModel2, z14, z13, shippingAddressParameters2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getApiVersion() {
        return this.apiVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getApiVersionMinor() {
        return this.apiVersionMinor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MerchantInfo getMerchantInfo() {
        return this.merchantInfo;
    }

    public final List<GooglePayPaymentMethodModel> component4() {
        return this.allowedPaymentMethods;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TransactionInfoModel getTransactionInfo() {
        return this.transactionInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsEmailRequired() {
        return this.isEmailRequired;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsShippingAddressRequired() {
        return this.isShippingAddressRequired;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ShippingAddressParameters getShippingAddressParameters() {
        return this.shippingAddressParameters;
    }

    public final PaymentDataRequestModel copy(int apiVersion, int apiVersionMinor, MerchantInfo merchantInfo, List<GooglePayPaymentMethodModel> allowedPaymentMethods, TransactionInfoModel transactionInfo, boolean isEmailRequired, boolean isShippingAddressRequired, ShippingAddressParameters shippingAddressParameters) {
        return new PaymentDataRequestModel(apiVersion, apiVersionMinor, merchantInfo, allowedPaymentMethods, transactionInfo, isEmailRequired, isShippingAddressRequired, shippingAddressParameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentDataRequestModel)) {
            return false;
        }
        PaymentDataRequestModel paymentDataRequestModel = (PaymentDataRequestModel) other;
        return this.apiVersion == paymentDataRequestModel.apiVersion && this.apiVersionMinor == paymentDataRequestModel.apiVersionMinor && s.e(this.merchantInfo, paymentDataRequestModel.merchantInfo) && s.e(this.allowedPaymentMethods, paymentDataRequestModel.allowedPaymentMethods) && s.e(this.transactionInfo, paymentDataRequestModel.transactionInfo) && this.isEmailRequired == paymentDataRequestModel.isEmailRequired && this.isShippingAddressRequired == paymentDataRequestModel.isShippingAddressRequired && s.e(this.shippingAddressParameters, paymentDataRequestModel.shippingAddressParameters);
    }

    public final List<GooglePayPaymentMethodModel> getAllowedPaymentMethods() {
        return this.allowedPaymentMethods;
    }

    public final int getApiVersion() {
        return this.apiVersion;
    }

    public final int getApiVersionMinor() {
        return this.apiVersionMinor;
    }

    public final MerchantInfo getMerchantInfo() {
        return this.merchantInfo;
    }

    public final ShippingAddressParameters getShippingAddressParameters() {
        return this.shippingAddressParameters;
    }

    public final TransactionInfoModel getTransactionInfo() {
        return this.transactionInfo;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.apiVersion) * 31) + Integer.hashCode(this.apiVersionMinor)) * 31;
        MerchantInfo merchantInfo = this.merchantInfo;
        int iHashCode2 = (iHashCode + (merchantInfo == null ? 0 : merchantInfo.hashCode())) * 31;
        List<GooglePayPaymentMethodModel> list = this.allowedPaymentMethods;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        TransactionInfoModel transactionInfoModel = this.transactionInfo;
        int iHashCode4 = (((((iHashCode3 + (transactionInfoModel == null ? 0 : transactionInfoModel.hashCode())) * 31) + Boolean.hashCode(this.isEmailRequired)) * 31) + Boolean.hashCode(this.isShippingAddressRequired)) * 31;
        ShippingAddressParameters shippingAddressParameters = this.shippingAddressParameters;
        return iHashCode4 + (shippingAddressParameters != null ? shippingAddressParameters.hashCode() : 0);
    }

    public final boolean isEmailRequired() {
        return this.isEmailRequired;
    }

    public final boolean isShippingAddressRequired() {
        return this.isShippingAddressRequired;
    }

    public final void setAllowedPaymentMethods(List<GooglePayPaymentMethodModel> list) {
        this.allowedPaymentMethods = list;
    }

    public final void setApiVersion(int i11) {
        this.apiVersion = i11;
    }

    public final void setApiVersionMinor(int i11) {
        this.apiVersionMinor = i11;
    }

    public final void setEmailRequired(boolean z11) {
        this.isEmailRequired = z11;
    }

    public final void setMerchantInfo(MerchantInfo merchantInfo) {
        this.merchantInfo = merchantInfo;
    }

    public final void setShippingAddressParameters(ShippingAddressParameters shippingAddressParameters) {
        this.shippingAddressParameters = shippingAddressParameters;
    }

    public final void setShippingAddressRequired(boolean z11) {
        this.isShippingAddressRequired = z11;
    }

    public final void setTransactionInfo(TransactionInfoModel transactionInfoModel) {
        this.transactionInfo = transactionInfoModel;
    }

    public String toString() {
        return "PaymentDataRequestModel(apiVersion=" + this.apiVersion + ", apiVersionMinor=" + this.apiVersionMinor + ", merchantInfo=" + this.merchantInfo + ", allowedPaymentMethods=" + this.allowedPaymentMethods + ", transactionInfo=" + this.transactionInfo + ", isEmailRequired=" + this.isEmailRequired + ", isShippingAddressRequired=" + this.isShippingAddressRequired + ", shippingAddressParameters=" + this.shippingAddressParameters + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeInt(this.apiVersion);
        parcel.writeInt(this.apiVersionMinor);
        MerchantInfo merchantInfo = this.merchantInfo;
        if (merchantInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            merchantInfo.writeToParcel(parcel, flags);
        }
        List<GooglePayPaymentMethodModel> list = this.allowedPaymentMethods;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<GooglePayPaymentMethodModel> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
        }
        TransactionInfoModel transactionInfoModel = this.transactionInfo;
        if (transactionInfoModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            transactionInfoModel.writeToParcel(parcel, flags);
        }
        parcel.writeInt(this.isEmailRequired ? 1 : 0);
        parcel.writeInt(this.isShippingAddressRequired ? 1 : 0);
        ShippingAddressParameters shippingAddressParameters = this.shippingAddressParameters;
        if (shippingAddressParameters == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            shippingAddressParameters.writeToParcel(parcel, flags);
        }
    }

    public /* synthetic */ PaymentDataRequestModel(int i11, int i12, MerchantInfo merchantInfo, List list, TransactionInfoModel transactionInfoModel, boolean z11, boolean z12, ShippingAddressParameters shippingAddressParameters, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12, (i13 & 4) != 0 ? null : merchantInfo, (i13 & 8) != 0 ? null : list, (i13 & 16) != 0 ? null : transactionInfoModel, (i13 & 32) != 0 ? false : z11, (i13 & 64) != 0 ? false : z12, (i13 & 128) != 0 ? null : shippingAddressParameters);
    }

    public PaymentDataRequestModel(int i11, int i12, MerchantInfo merchantInfo, List<GooglePayPaymentMethodModel> list, TransactionInfoModel transactionInfoModel, boolean z11, boolean z12, ShippingAddressParameters shippingAddressParameters) {
        this.apiVersion = i11;
        this.apiVersionMinor = i12;
        this.merchantInfo = merchantInfo;
        this.allowedPaymentMethods = list;
        this.transactionInfo = transactionInfoModel;
        this.isEmailRequired = z11;
        this.isShippingAddressRequired = z12;
        this.shippingAddressParameters = shippingAddressParameters;
    }
}
