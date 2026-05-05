package com.adyen.checkout.googlepay;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShippingAddressParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001&B%\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR,\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b\u0006\u0010\f\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", "", ShippingAddressParameters.ALLOWED_COUNTRY_CODES, "", "isPhoneNumberRequired", "<init>", "(Ljava/util/List;Z)V", "component1", "()Ljava/util/List;", "component2", "()Z", "copy", "(Ljava/util/List;Z)Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getAllowedCountryCodes", "setAllowedCountryCodes", "(Ljava/util/List;)V", "Z", "setPhoneNumberRequired", "(Z)V", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ShippingAddressParameters extends b {
    private static final String ALLOWED_COUNTRY_CODES = "allowedCountryCodes";
    private static final String PHONE_NUMBER_REQUIRED = "phoneNumberRequired";
    private List<String> allowedCountryCodes;
    private boolean isPhoneNumberRequired;
    public static final Parcelable.Creator<ShippingAddressParameters> CREATOR = new c();
    public static final b.a<ShippingAddressParameters> SERIALIZER = new a();

    /* JADX INFO: compiled from: ShippingAddressParameters.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/ShippingAddressParameters$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/ShippingAddressParameters;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/ShippingAddressParameters;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<ShippingAddressParameters> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ShippingAddressParameters b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            List<String> listB = uf.a.b(jsonObject.optJSONArray(ShippingAddressParameters.ALLOWED_COUNTRY_CODES));
            Boolean boolA = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, ShippingAddressParameters.PHONE_NUMBER_REQUIRED);
            return new ShippingAddressParameters(listB, boolA != null ? boolA.booleanValue() : false);
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(ShippingAddressParameters modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(ShippingAddressParameters.ALLOWED_COUNTRY_CODES, uf.a.d(modelObject.getAllowedCountryCodes()));
                jSONObject.putOpt(ShippingAddressParameters.PHONE_NUMBER_REQUIRED, Boolean.valueOf(modelObject.isPhoneNumberRequired()));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(ShippingAddressParameters.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: ShippingAddressParameters.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<ShippingAddressParameters> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShippingAddressParameters createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ShippingAddressParameters(parcel.createStringArrayList(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShippingAddressParameters[] newArray(int i11) {
            return new ShippingAddressParameters[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShippingAddressParameters() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShippingAddressParameters copy$default(ShippingAddressParameters shippingAddressParameters, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = shippingAddressParameters.allowedCountryCodes;
        }
        if ((i11 & 2) != 0) {
            z11 = shippingAddressParameters.isPhoneNumberRequired;
        }
        return shippingAddressParameters.copy(list, z11);
    }

    public final List<String> component1() {
        return this.allowedCountryCodes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPhoneNumberRequired() {
        return this.isPhoneNumberRequired;
    }

    public final ShippingAddressParameters copy(List<String> allowedCountryCodes, boolean isPhoneNumberRequired) {
        return new ShippingAddressParameters(allowedCountryCodes, isPhoneNumberRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShippingAddressParameters)) {
            return false;
        }
        ShippingAddressParameters shippingAddressParameters = (ShippingAddressParameters) other;
        return s.e(this.allowedCountryCodes, shippingAddressParameters.allowedCountryCodes) && this.isPhoneNumberRequired == shippingAddressParameters.isPhoneNumberRequired;
    }

    public final List<String> getAllowedCountryCodes() {
        return this.allowedCountryCodes;
    }

    public int hashCode() {
        List<String> list = this.allowedCountryCodes;
        return ((list == null ? 0 : list.hashCode()) * 31) + Boolean.hashCode(this.isPhoneNumberRequired);
    }

    public final boolean isPhoneNumberRequired() {
        return this.isPhoneNumberRequired;
    }

    public final void setAllowedCountryCodes(List<String> list) {
        this.allowedCountryCodes = list;
    }

    public final void setPhoneNumberRequired(boolean z11) {
        this.isPhoneNumberRequired = z11;
    }

    public String toString() {
        return "ShippingAddressParameters(allowedCountryCodes=" + this.allowedCountryCodes + ", isPhoneNumberRequired=" + this.isPhoneNumberRequired + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeStringList(this.allowedCountryCodes);
        parcel.writeInt(this.isPhoneNumberRequired ? 1 : 0);
    }

    public /* synthetic */ ShippingAddressParameters(List list, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? false : z11);
    }

    public ShippingAddressParameters(List<String> list, boolean z11) {
        this.allowedCountryCodes = list;
        this.isPhoneNumberRequired = z11;
    }
}
