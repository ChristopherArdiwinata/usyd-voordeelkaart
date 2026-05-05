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

/* JADX INFO: compiled from: PaymentMethodTokenizationSpecification.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0081\b\u0018\u0000 %2\u00020\u0001:\u0001&B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", "type", "Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", PaymentMethodTokenizationSpecification.PARAMETERS, "<init>", "(Ljava/lang/String;Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", "copy", "(Ljava/lang/String;Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;)Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getType", "setType", "(Ljava/lang/String;)V", "Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", "getParameters", "setParameters", "(Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;)V", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentMethodTokenizationSpecification extends b {
    private static final String PARAMETERS = "parameters";
    private static final String TYPE = "type";
    private TokenizationParameters parameters;
    private String type;
    public static final Parcelable.Creator<PaymentMethodTokenizationSpecification> CREATOR = new c();
    public static final b.a<PaymentMethodTokenizationSpecification> SERIALIZER = new a();

    /* JADX INFO: compiled from: PaymentMethodTokenizationSpecification.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/internal/data/model/PaymentMethodTokenizationSpecification;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<PaymentMethodTokenizationSpecification> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public PaymentMethodTokenizationSpecification b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            return new PaymentMethodTokenizationSpecification(jsonObject.getString("type"), (TokenizationParameters) com.adyen.checkout.core.internal.data.model.c.a(jsonObject.optJSONObject(PaymentMethodTokenizationSpecification.PARAMETERS), TokenizationParameters.SERIALIZER));
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(PaymentMethodTokenizationSpecification modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", modelObject.getType());
                jSONObject.putOpt(PaymentMethodTokenizationSpecification.PARAMETERS, com.adyen.checkout.core.internal.data.model.c.c(modelObject.getParameters(), TokenizationParameters.SERIALIZER));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(PaymentMethodTokenizationSpecification.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: PaymentMethodTokenizationSpecification.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<PaymentMethodTokenizationSpecification> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PaymentMethodTokenizationSpecification createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PaymentMethodTokenizationSpecification(parcel.readString(), parcel.readInt() == 0 ? null : TokenizationParameters.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PaymentMethodTokenizationSpecification[] newArray(int i11) {
            return new PaymentMethodTokenizationSpecification[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentMethodTokenizationSpecification() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PaymentMethodTokenizationSpecification copy$default(PaymentMethodTokenizationSpecification paymentMethodTokenizationSpecification, String str, TokenizationParameters tokenizationParameters, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = paymentMethodTokenizationSpecification.type;
        }
        if ((i11 & 2) != 0) {
            tokenizationParameters = paymentMethodTokenizationSpecification.parameters;
        }
        return paymentMethodTokenizationSpecification.copy(str, tokenizationParameters);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TokenizationParameters getParameters() {
        return this.parameters;
    }

    public final PaymentMethodTokenizationSpecification copy(String type, TokenizationParameters parameters) {
        return new PaymentMethodTokenizationSpecification(type, parameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodTokenizationSpecification)) {
            return false;
        }
        PaymentMethodTokenizationSpecification paymentMethodTokenizationSpecification = (PaymentMethodTokenizationSpecification) other;
        return s.e(this.type, paymentMethodTokenizationSpecification.type) && s.e(this.parameters, paymentMethodTokenizationSpecification.parameters);
    }

    public final TokenizationParameters getParameters() {
        return this.parameters;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TokenizationParameters tokenizationParameters = this.parameters;
        return iHashCode + (tokenizationParameters != null ? tokenizationParameters.hashCode() : 0);
    }

    public final void setParameters(TokenizationParameters tokenizationParameters) {
        this.parameters = tokenizationParameters;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "PaymentMethodTokenizationSpecification(type=" + this.type + ", parameters=" + this.parameters + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.type);
        TokenizationParameters tokenizationParameters = this.parameters;
        if (tokenizationParameters == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            tokenizationParameters.writeToParcel(parcel, flags);
        }
    }

    public /* synthetic */ PaymentMethodTokenizationSpecification(String str, TokenizationParameters tokenizationParameters, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : tokenizationParameters);
    }

    public PaymentMethodTokenizationSpecification(String str, TokenizationParameters tokenizationParameters) {
        this.type = str;
        this.parameters = tokenizationParameters;
    }
}
