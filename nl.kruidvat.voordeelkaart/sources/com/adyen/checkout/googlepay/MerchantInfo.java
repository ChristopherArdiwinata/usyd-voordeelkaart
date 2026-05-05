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

/* JADX INFO: compiled from: MerchantInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001*B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\"R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\"R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/adyen/checkout/googlepay/MerchantInfo;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", MerchantInfo.MERCHANT_NAME, MerchantInfo.MERCHANT_ID, "Lcom/adyen/checkout/googlepay/SoftwareInfo;", MerchantInfo.SOFTWARE_INFO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/googlepay/SoftwareInfo;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/adyen/checkout/googlepay/SoftwareInfo;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/googlepay/SoftwareInfo;)Lcom/adyen/checkout/googlepay/MerchantInfo;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getMerchantName", "setMerchantName", "(Ljava/lang/String;)V", "getMerchantId", "setMerchantId", "Lcom/adyen/checkout/googlepay/SoftwareInfo;", "getSoftwareInfo", "setSoftwareInfo", "(Lcom/adyen/checkout/googlepay/SoftwareInfo;)V", "Companion", "b", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MerchantInfo extends b {
    private static final String MERCHANT_ID = "merchantId";
    private static final String MERCHANT_NAME = "merchantName";
    private static final String SOFTWARE_INFO = "softwareInfo";
    private String merchantId;
    private String merchantName;
    private SoftwareInfo softwareInfo;
    public static final Parcelable.Creator<MerchantInfo> CREATOR = new c();
    public static final b.a<MerchantInfo> SERIALIZER = new a();

    /* JADX INFO: compiled from: MerchantInfo.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/googlepay/MerchantInfo$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/googlepay/MerchantInfo;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/googlepay/MerchantInfo;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/googlepay/MerchantInfo;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<MerchantInfo> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public MerchantInfo b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            return new MerchantInfo(com.adyen.checkout.core.internal.data.model.a.e(jsonObject, MerchantInfo.MERCHANT_NAME), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, MerchantInfo.MERCHANT_ID), (SoftwareInfo) com.adyen.checkout.core.internal.data.model.c.a(jsonObject.optJSONObject(MerchantInfo.SOFTWARE_INFO), SoftwareInfo.SERIALIZER));
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(MerchantInfo modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(MerchantInfo.MERCHANT_NAME, modelObject.getMerchantName());
                jSONObject.putOpt(MerchantInfo.MERCHANT_ID, modelObject.getMerchantId());
                jSONObject.putOpt(MerchantInfo.SOFTWARE_INFO, com.adyen.checkout.core.internal.data.model.c.c(modelObject.getSoftwareInfo(), SoftwareInfo.SERIALIZER));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(MerchantInfo.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: MerchantInfo.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<MerchantInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MerchantInfo createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new MerchantInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : SoftwareInfo.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final MerchantInfo[] newArray(int i11) {
            return new MerchantInfo[i11];
        }
    }

    public MerchantInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MerchantInfo copy$default(MerchantInfo merchantInfo, String str, String str2, SoftwareInfo softwareInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = merchantInfo.merchantName;
        }
        if ((i11 & 2) != 0) {
            str2 = merchantInfo.merchantId;
        }
        if ((i11 & 4) != 0) {
            softwareInfo = merchantInfo.softwareInfo;
        }
        return merchantInfo.copy(str, str2, softwareInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SoftwareInfo getSoftwareInfo() {
        return this.softwareInfo;
    }

    public final MerchantInfo copy(String merchantName, String merchantId, SoftwareInfo softwareInfo) {
        return new MerchantInfo(merchantName, merchantId, softwareInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchantInfo)) {
            return false;
        }
        MerchantInfo merchantInfo = (MerchantInfo) other;
        return s.e(this.merchantName, merchantInfo.merchantName) && s.e(this.merchantId, merchantInfo.merchantId) && s.e(this.softwareInfo, merchantInfo.softwareInfo);
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final SoftwareInfo getSoftwareInfo() {
        return this.softwareInfo;
    }

    public int hashCode() {
        String str = this.merchantName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merchantId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SoftwareInfo softwareInfo = this.softwareInfo;
        return iHashCode2 + (softwareInfo != null ? softwareInfo.hashCode() : 0);
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setMerchantName(String str) {
        this.merchantName = str;
    }

    public final void setSoftwareInfo(SoftwareInfo softwareInfo) {
        this.softwareInfo = softwareInfo;
    }

    public String toString() {
        return "MerchantInfo(merchantName=" + this.merchantName + ", merchantId=" + this.merchantId + ", softwareInfo=" + this.softwareInfo + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.merchantName);
        parcel.writeString(this.merchantId);
        SoftwareInfo softwareInfo = this.softwareInfo;
        if (softwareInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            softwareInfo.writeToParcel(parcel, flags);
        }
    }

    public /* synthetic */ MerchantInfo(String str, String str2, SoftwareInfo softwareInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : softwareInfo);
    }

    public MerchantInfo(String str, String str2, SoftwareInfo softwareInfo) {
        this.merchantName = str;
        this.merchantId = str2;
        this.softwareInfo = softwareInfo;
    }
}
