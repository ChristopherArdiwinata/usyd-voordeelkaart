package com.adyen.checkout.googlepay.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: IsReadyToPayRequestModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0081\b\u0018\u0000 02\u00020\u0001:\u00011B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rJ\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010&R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010&R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010,R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010-\u001a\u0004\b\t\u0010\u0012\"\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/adyen/checkout/googlepay/internal/data/model/IsReadyToPayRequestModel;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", IsReadyToPayRequestModel.API_VERSION, IsReadyToPayRequestModel.API_VERSION_MINOR, "", "Lcom/adyen/checkout/googlepay/internal/data/model/GooglePayPaymentMethodModel;", IsReadyToPayRequestModel.ALLOWED_PAYMENT_METHODS, "", "isExistingPaymentMethodRequired", "<init>", "(IILjava/util/List;Z)V", "component1", "()I", "component2", "component3", "()Ljava/util/List;", "component4", "()Z", "copy", "(IILjava/util/List;Z)Lcom/adyen/checkout/googlepay/internal/data/model/IsReadyToPayRequestModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getApiVersion", "setApiVersion", "(I)V", "getApiVersionMinor", "setApiVersionMinor", "Ljava/util/List;", "getAllowedPaymentMethods", "setAllowedPaymentMethods", "(Ljava/util/List;)V", "Z", "setExistingPaymentMethodRequired", "(Z)V", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class IsReadyToPayRequestModel extends b {
    private static final String ALLOWED_PAYMENT_METHODS = "allowedPaymentMethods";
    private static final String API_VERSION = "apiVersion";
    private static final String API_VERSION_MINOR = "apiVersionMinor";
    private static final String EXISTING_PAYMENT_METHOD_REQUIRED = "existingPaymentMethodRequired";
    private List<GooglePayPaymentMethodModel> allowedPaymentMethods;
    private int apiVersion;
    private int apiVersionMinor;
    private boolean isExistingPaymentMethodRequired;
    public static final Parcelable.Creator<IsReadyToPayRequestModel> CREATOR = new c();
    public static final b.a<IsReadyToPayRequestModel> SERIALIZER = new a();

    /* JADX INFO: compiled from: IsReadyToPayRequestModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/internal/data/model/IsReadyToPayRequestModel$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/internal/data/model/IsReadyToPayRequestModel;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/internal/data/model/IsReadyToPayRequestModel;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/internal/data/model/IsReadyToPayRequestModel;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<IsReadyToPayRequestModel> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public IsReadyToPayRequestModel b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            Integer numB = com.adyen.checkout.core.internal.data.model.a.b(jsonObject, IsReadyToPayRequestModel.API_VERSION);
            int iIntValue = numB != null ? numB.intValue() : 0;
            Integer numB2 = com.adyen.checkout.core.internal.data.model.a.b(jsonObject, IsReadyToPayRequestModel.API_VERSION_MINOR);
            int iIntValue2 = numB2 != null ? numB2.intValue() : 0;
            List listB = com.adyen.checkout.core.internal.data.model.c.b(jsonObject.optJSONArray(IsReadyToPayRequestModel.ALLOWED_PAYMENT_METHODS), GooglePayPaymentMethodModel.SERIALIZER);
            Boolean boolA = com.adyen.checkout.core.internal.data.model.a.a(jsonObject, IsReadyToPayRequestModel.EXISTING_PAYMENT_METHOD_REQUIRED);
            return new IsReadyToPayRequestModel(iIntValue, iIntValue2, listB, boolA != null ? boolA.booleanValue() : false);
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(IsReadyToPayRequestModel modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(IsReadyToPayRequestModel.API_VERSION, Integer.valueOf(modelObject.getApiVersion()));
                jSONObject.putOpt(IsReadyToPayRequestModel.API_VERSION_MINOR, Integer.valueOf(modelObject.getApiVersionMinor()));
                jSONObject.putOpt(IsReadyToPayRequestModel.ALLOWED_PAYMENT_METHODS, com.adyen.checkout.core.internal.data.model.c.d(modelObject.getAllowedPaymentMethods(), GooglePayPaymentMethodModel.SERIALIZER));
                jSONObject.putOpt(IsReadyToPayRequestModel.EXISTING_PAYMENT_METHOD_REQUIRED, Boolean.valueOf(modelObject.isExistingPaymentMethodRequired()));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(IsReadyToPayRequestModel.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: IsReadyToPayRequestModel.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<IsReadyToPayRequestModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IsReadyToPayRequestModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(GooglePayPaymentMethodModel.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new IsReadyToPayRequestModel(i11, i12, arrayList, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final IsReadyToPayRequestModel[] newArray(int i11) {
            return new IsReadyToPayRequestModel[i11];
        }
    }

    public IsReadyToPayRequestModel() {
        this(0, 0, null, false, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IsReadyToPayRequestModel copy$default(IsReadyToPayRequestModel isReadyToPayRequestModel, int i11, int i12, List list, boolean z11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = isReadyToPayRequestModel.apiVersion;
        }
        if ((i13 & 2) != 0) {
            i12 = isReadyToPayRequestModel.apiVersionMinor;
        }
        if ((i13 & 4) != 0) {
            list = isReadyToPayRequestModel.allowedPaymentMethods;
        }
        if ((i13 & 8) != 0) {
            z11 = isReadyToPayRequestModel.isExistingPaymentMethodRequired;
        }
        return isReadyToPayRequestModel.copy(i11, i12, list, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getApiVersion() {
        return this.apiVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getApiVersionMinor() {
        return this.apiVersionMinor;
    }

    public final List<GooglePayPaymentMethodModel> component3() {
        return this.allowedPaymentMethods;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsExistingPaymentMethodRequired() {
        return this.isExistingPaymentMethodRequired;
    }

    public final IsReadyToPayRequestModel copy(int apiVersion, int apiVersionMinor, List<GooglePayPaymentMethodModel> allowedPaymentMethods, boolean isExistingPaymentMethodRequired) {
        return new IsReadyToPayRequestModel(apiVersion, apiVersionMinor, allowedPaymentMethods, isExistingPaymentMethodRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IsReadyToPayRequestModel)) {
            return false;
        }
        IsReadyToPayRequestModel isReadyToPayRequestModel = (IsReadyToPayRequestModel) other;
        return this.apiVersion == isReadyToPayRequestModel.apiVersion && this.apiVersionMinor == isReadyToPayRequestModel.apiVersionMinor && s.e(this.allowedPaymentMethods, isReadyToPayRequestModel.allowedPaymentMethods) && this.isExistingPaymentMethodRequired == isReadyToPayRequestModel.isExistingPaymentMethodRequired;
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

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.apiVersion) * 31) + Integer.hashCode(this.apiVersionMinor)) * 31;
        List<GooglePayPaymentMethodModel> list = this.allowedPaymentMethods;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.isExistingPaymentMethodRequired);
    }

    public final boolean isExistingPaymentMethodRequired() {
        return this.isExistingPaymentMethodRequired;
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

    public final void setExistingPaymentMethodRequired(boolean z11) {
        this.isExistingPaymentMethodRequired = z11;
    }

    public String toString() {
        return "IsReadyToPayRequestModel(apiVersion=" + this.apiVersion + ", apiVersionMinor=" + this.apiVersionMinor + ", allowedPaymentMethods=" + this.allowedPaymentMethods + ", isExistingPaymentMethodRequired=" + this.isExistingPaymentMethodRequired + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeInt(this.apiVersion);
        parcel.writeInt(this.apiVersionMinor);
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
        parcel.writeInt(this.isExistingPaymentMethodRequired ? 1 : 0);
    }

    public /* synthetic */ IsReadyToPayRequestModel(int i11, int i12, List list, boolean z11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12, (i13 & 4) != 0 ? null : list, (i13 & 8) != 0 ? false : z11);
    }

    public IsReadyToPayRequestModel(int i11, int i12, List<GooglePayPaymentMethodModel> list, boolean z11) {
        this.apiVersion = i11;
        this.apiVersionMinor = i12;
        this.allowedPaymentMethods = list;
        this.isExistingPaymentMethodRequired = z11;
    }
}
