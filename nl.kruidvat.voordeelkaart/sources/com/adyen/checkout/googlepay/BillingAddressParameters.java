package com.adyen.checkout.googlepay;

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

/* JADX INFO: compiled from: BillingAddressParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001$B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b\u0005\u0010\u000b\"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", BillingAddressParameters.FORMAT, "", "isPhoneNumberRequired", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getFormat", "setFormat", "(Ljava/lang/String;)V", "Z", "setPhoneNumberRequired", "(Z)V", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BillingAddressParameters extends b {
    private static final String FORMAT = "format";
    private static final String PHONE_NUMBER_REQUIRED = "phoneNumberRequired";
    private String format;
    private boolean isPhoneNumberRequired;
    public static final Parcelable.Creator<BillingAddressParameters> CREATOR = new c();
    public static final b.a<BillingAddressParameters> SERIALIZER = new a();

    /* JADX INFO: compiled from: BillingAddressParameters.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/BillingAddressParameters$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/BillingAddressParameters;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/BillingAddressParameters;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<BillingAddressParameters> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BillingAddressParameters b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            String strE = com.adyen.checkout.core.internal.data.model.a.e(jsonObject, BillingAddressParameters.FORMAT);
            Boolean boolA = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, BillingAddressParameters.PHONE_NUMBER_REQUIRED);
            return new BillingAddressParameters(strE, boolA != null ? boolA.booleanValue() : false);
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(BillingAddressParameters modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(BillingAddressParameters.FORMAT, modelObject.getFormat());
                jSONObject.putOpt(BillingAddressParameters.PHONE_NUMBER_REQUIRED, Boolean.valueOf(modelObject.isPhoneNumberRequired()));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(BillingAddressParameters.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: BillingAddressParameters.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<BillingAddressParameters> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BillingAddressParameters createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new BillingAddressParameters(parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final BillingAddressParameters[] newArray(int i11) {
            return new BillingAddressParameters[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BillingAddressParameters() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BillingAddressParameters copy$default(BillingAddressParameters billingAddressParameters, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = billingAddressParameters.format;
        }
        if ((i11 & 2) != 0) {
            z11 = billingAddressParameters.isPhoneNumberRequired;
        }
        return billingAddressParameters.copy(str, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPhoneNumberRequired() {
        return this.isPhoneNumberRequired;
    }

    public final BillingAddressParameters copy(String format, boolean isPhoneNumberRequired) {
        return new BillingAddressParameters(format, isPhoneNumberRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingAddressParameters)) {
            return false;
        }
        BillingAddressParameters billingAddressParameters = (BillingAddressParameters) other;
        return s.e(this.format, billingAddressParameters.format) && this.isPhoneNumberRequired == billingAddressParameters.isPhoneNumberRequired;
    }

    public final String getFormat() {
        return this.format;
    }

    public int hashCode() {
        String str = this.format;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isPhoneNumberRequired);
    }

    public final boolean isPhoneNumberRequired() {
        return this.isPhoneNumberRequired;
    }

    public final void setFormat(String str) {
        this.format = str;
    }

    public final void setPhoneNumberRequired(boolean z11) {
        this.isPhoneNumberRequired = z11;
    }

    public String toString() {
        return "BillingAddressParameters(format=" + this.format + ", isPhoneNumberRequired=" + this.isPhoneNumberRequired + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.format);
        parcel.writeInt(this.isPhoneNumberRequired ? 1 : 0);
    }

    public /* synthetic */ BillingAddressParameters(String str, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? false : z11);
    }

    public BillingAddressParameters(String str, boolean z11) {
        this.format = str;
        this.isPhoneNumberRequired = z11;
    }
}
