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

/* JADX INFO: compiled from: TokenizationParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0081\b\u0018\u0000 !2\u00020\u0001:\u0001\"B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\u001e¨\u0006#"}, d2 = {"Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", TokenizationParameters.GATEWAY, TokenizationParameters.GATEWAY_MERCHANT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getGateway", "setGateway", "(Ljava/lang/String;)V", "getGatewayMerchantId", "setGatewayMerchantId", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TokenizationParameters extends b {
    private static final String GATEWAY = "gateway";
    private static final String GATEWAY_MERCHANT_ID = "gatewayMerchantId";
    private String gateway;
    private String gatewayMerchantId;
    public static final Parcelable.Creator<TokenizationParameters> CREATOR = new c();
    public static final b.a<TokenizationParameters> SERIALIZER = new a();

    /* JADX INFO: compiled from: TokenizationParameters.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/internal/data/model/TokenizationParameters$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/internal/data/model/TokenizationParameters;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<TokenizationParameters> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public TokenizationParameters b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            return new TokenizationParameters(com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TokenizationParameters.GATEWAY), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, TokenizationParameters.GATEWAY_MERCHANT_ID));
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(TokenizationParameters modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(TokenizationParameters.GATEWAY, modelObject.getGateway());
                jSONObject.putOpt(TokenizationParameters.GATEWAY_MERCHANT_ID, modelObject.getGatewayMerchantId());
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(TokenizationParameters.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: TokenizationParameters.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<TokenizationParameters> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TokenizationParameters createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new TokenizationParameters(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TokenizationParameters[] newArray(int i11) {
            return new TokenizationParameters[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TokenizationParameters() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TokenizationParameters copy$default(TokenizationParameters tokenizationParameters, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tokenizationParameters.gateway;
        }
        if ((i11 & 2) != 0) {
            str2 = tokenizationParameters.gatewayMerchantId;
        }
        return tokenizationParameters.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGateway() {
        return this.gateway;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGatewayMerchantId() {
        return this.gatewayMerchantId;
    }

    public final TokenizationParameters copy(String gateway, String gatewayMerchantId) {
        return new TokenizationParameters(gateway, gatewayMerchantId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenizationParameters)) {
            return false;
        }
        TokenizationParameters tokenizationParameters = (TokenizationParameters) other;
        return s.e(this.gateway, tokenizationParameters.gateway) && s.e(this.gatewayMerchantId, tokenizationParameters.gatewayMerchantId);
    }

    public final String getGateway() {
        return this.gateway;
    }

    public final String getGatewayMerchantId() {
        return this.gatewayMerchantId;
    }

    public int hashCode() {
        String str = this.gateway;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.gatewayMerchantId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setGateway(String str) {
        this.gateway = str;
    }

    public final void setGatewayMerchantId(String str) {
        this.gatewayMerchantId = str;
    }

    public String toString() {
        return "TokenizationParameters(gateway=" + this.gateway + ", gatewayMerchantId=" + this.gatewayMerchantId + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.gateway);
        parcel.writeString(this.gatewayMerchantId);
    }

    public /* synthetic */ TokenizationParameters(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2);
    }

    public TokenizationParameters(String str, String str2) {
        this.gateway = str;
        this.gatewayMerchantId = str2;
    }
}
