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

/* JADX INFO: compiled from: GooglePayPaymentMethodModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0081\b\u0018\u0000 -2\u00020\u0001:\u0001.B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", "type", "Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", GooglePayPaymentMethodModel.PARAMETERS, "Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", GooglePayPaymentMethodModel.TOKENIZATION_SPECIFICATION, "<init>", "(Ljava/lang/String;Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", "component3", "()Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", "copy", "(Ljava/lang/String;Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;)Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getType", "setType", "(Ljava/lang/String;)V", "Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;", "getParameters", "setParameters", "(Lcom/adyen/checkout/googlepay/internal/data/model/CardParameters;)V", "Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", "getTokenizationSpecification", "setTokenizationSpecification", "(Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;)V", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GooglePayPaymentMethodModel extends b {
    private static final String PARAMETERS = "parameters";
    private static final String TOKENIZATION_SPECIFICATION = "tokenizationSpecification";
    private static final String TYPE = "type";
    private CardParameters parameters;
    private PaymentMethodTokenizationSpecification tokenizationSpecification;
    private String type;
    public static final Parcelable.Creator<GooglePayPaymentMethodModel> CREATOR = new c();
    public static final b.a<GooglePayPaymentMethodModel> SERIALIZER = new a();

    /* JADX INFO: compiled from: GooglePayPaymentMethodModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<GooglePayPaymentMethodModel> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public GooglePayPaymentMethodModel b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            GooglePayPaymentMethodModel googlePayPaymentMethodModel = new GooglePayPaymentMethodModel(null, null, null, 7, null);
            googlePayPaymentMethodModel.setType(com.adyen.checkout.core.internal.data.model.a.e(jsonObject, "type"));
            googlePayPaymentMethodModel.setParameters((CardParameters) com.adyen.checkout.core.internal.data.model.c.a(jsonObject.optJSONObject(GooglePayPaymentMethodModel.PARAMETERS), CardParameters.SERIALIZER));
            googlePayPaymentMethodModel.setTokenizationSpecification((PaymentMethodTokenizationSpecification) com.adyen.checkout.core.internal.data.model.c.a(jsonObject.optJSONObject(GooglePayPaymentMethodModel.TOKENIZATION_SPECIFICATION), PaymentMethodTokenizationSpecification.SERIALIZER));
            return googlePayPaymentMethodModel;
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(GooglePayPaymentMethodModel modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", modelObject.getType());
                jSONObject.putOpt(GooglePayPaymentMethodModel.PARAMETERS, com.adyen.checkout.core.internal.data.model.c.c(modelObject.getParameters(), CardParameters.SERIALIZER));
                jSONObject.putOpt(GooglePayPaymentMethodModel.TOKENIZATION_SPECIFICATION, com.adyen.checkout.core.internal.data.model.c.c(modelObject.getTokenizationSpecification(), PaymentMethodTokenizationSpecification.SERIALIZER));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(GooglePayPaymentMethodModel.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: GooglePayPaymentMethodModel.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<GooglePayPaymentMethodModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GooglePayPaymentMethodModel createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GooglePayPaymentMethodModel(parcel.readString(), parcel.readInt() == 0 ? null : CardParameters.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? PaymentMethodTokenizationSpecification.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final GooglePayPaymentMethodModel[] newArray(int i11) {
            return new GooglePayPaymentMethodModel[i11];
        }
    }

    public GooglePayPaymentMethodModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GooglePayPaymentMethodModel copy$default(GooglePayPaymentMethodModel googlePayPaymentMethodModel, String str, CardParameters cardParameters, PaymentMethodTokenizationSpecification paymentMethodTokenizationSpecification, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = googlePayPaymentMethodModel.type;
        }
        if ((i11 & 2) != 0) {
            cardParameters = googlePayPaymentMethodModel.parameters;
        }
        if ((i11 & 4) != 0) {
            paymentMethodTokenizationSpecification = googlePayPaymentMethodModel.tokenizationSpecification;
        }
        return googlePayPaymentMethodModel.copy(str, cardParameters, paymentMethodTokenizationSpecification);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CardParameters getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaymentMethodTokenizationSpecification getTokenizationSpecification() {
        return this.tokenizationSpecification;
    }

    public final GooglePayPaymentMethodModel copy(String type, CardParameters parameters, PaymentMethodTokenizationSpecification tokenizationSpecification) {
        return new GooglePayPaymentMethodModel(type, parameters, tokenizationSpecification);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePayPaymentMethodModel)) {
            return false;
        }
        GooglePayPaymentMethodModel googlePayPaymentMethodModel = (GooglePayPaymentMethodModel) other;
        return s.e(this.type, googlePayPaymentMethodModel.type) && s.e(this.parameters, googlePayPaymentMethodModel.parameters) && s.e(this.tokenizationSpecification, googlePayPaymentMethodModel.tokenizationSpecification);
    }

    public final CardParameters getParameters() {
        return this.parameters;
    }

    public final PaymentMethodTokenizationSpecification getTokenizationSpecification() {
        return this.tokenizationSpecification;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CardParameters cardParameters = this.parameters;
        int iHashCode2 = (iHashCode + (cardParameters == null ? 0 : cardParameters.hashCode())) * 31;
        PaymentMethodTokenizationSpecification paymentMethodTokenizationSpecification = this.tokenizationSpecification;
        return iHashCode2 + (paymentMethodTokenizationSpecification != null ? paymentMethodTokenizationSpecification.hashCode() : 0);
    }

    public final void setParameters(CardParameters cardParameters) {
        this.parameters = cardParameters;
    }

    public final void setTokenizationSpecification(PaymentMethodTokenizationSpecification paymentMethodTokenizationSpecification) {
        this.tokenizationSpecification = paymentMethodTokenizationSpecification;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "GooglePayPaymentMethodModel(type=" + this.type + ", parameters=" + this.parameters + ", tokenizationSpecification=" + this.tokenizationSpecification + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.type);
        CardParameters cardParameters = this.parameters;
        if (cardParameters == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cardParameters.writeToParcel(parcel, flags);
        }
        PaymentMethodTokenizationSpecification paymentMethodTokenizationSpecification = this.tokenizationSpecification;
        if (paymentMethodTokenizationSpecification == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentMethodTokenizationSpecification.writeToParcel(parcel, flags);
        }
    }

    public /* synthetic */ GooglePayPaymentMethodModel(String str, CardParameters cardParameters, PaymentMethodTokenizationSpecification paymentMethodTokenizationSpecification, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : cardParameters, (i11 & 4) != 0 ? null : paymentMethodTokenizationSpecification);
    }

    public GooglePayPaymentMethodModel(String str, CardParameters cardParameters, PaymentMethodTokenizationSpecification paymentMethodTokenizationSpecification) {
        this.type = str;
        this.parameters = cardParameters;
        this.tokenizationSpecification = paymentMethodTokenizationSpecification;
    }
}
