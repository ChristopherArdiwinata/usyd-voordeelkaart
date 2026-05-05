package com.ovolab.asw.consumer2.network.model.cart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Cart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001bJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001bJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001bJ\u0094\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010*\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b*\u0010\u0019J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u001bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b3\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b6\u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b7\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b8\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b9\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b:\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b;\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b<\u0010\u001b¨\u0006="}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/AdditionalDeliveryInfo;", "Landroid/os/Parcelable;", "", "selectedDeliveryDate", "deliveryPromise", "estimatedDeliveryDate", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "address", "fallbackAddress", "code", OTUXParamsKeys.OT_UX_LOGO_URL, "name", "deliveryPromiseEnd", "deliveryPromiseStart", "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/cart/AdditionalDeliveryInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSelectedDeliveryDate", "getDeliveryPromise", "getEstimatedDeliveryDate", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getAddress", "getFallbackAddress", "getCode", "getLogoUrl", "getName", "getDeliveryPromiseEnd", "getDeliveryPromiseStart", "getPhoneNumber", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AdditionalDeliveryInfo implements Parcelable {
    public static final Parcelable.Creator<AdditionalDeliveryInfo> CREATOR = new Creator();

    @SerializedName("address")
    private final Address address;

    @SerializedName("code")
    private final String code;

    @SerializedName("deliveryPromise")
    private final String deliveryPromise;

    @SerializedName("deliveryPromiseEnd")
    private final String deliveryPromiseEnd;

    @SerializedName("deliveryPromiseStart")
    private final String deliveryPromiseStart;

    @SerializedName("estimatedDeliveryDate")
    private final String estimatedDeliveryDate;

    @SerializedName("fallbackAddress")
    private final Address fallbackAddress;

    @SerializedName(OTUXParamsKeys.OT_UX_LOGO_URL)
    private final String logoUrl;

    @SerializedName("name")
    private final String name;

    @SerializedName("phoneNumber")
    private final String phoneNumber;

    @SerializedName("selectedDeliveryDate")
    private final String selectedDeliveryDate;

    /* JADX INFO: compiled from: Cart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<AdditionalDeliveryInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AdditionalDeliveryInfo createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new AdditionalDeliveryInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Address.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AdditionalDeliveryInfo[] newArray(int i11) {
            return new AdditionalDeliveryInfo[i11];
        }
    }

    public AdditionalDeliveryInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ AdditionalDeliveryInfo copy$default(AdditionalDeliveryInfo additionalDeliveryInfo, String str, String str2, String str3, Address address, Address address2, String str4, String str5, String str6, String str7, String str8, String str9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = additionalDeliveryInfo.selectedDeliveryDate;
        }
        if ((i11 & 2) != 0) {
            str2 = additionalDeliveryInfo.deliveryPromise;
        }
        if ((i11 & 4) != 0) {
            str3 = additionalDeliveryInfo.estimatedDeliveryDate;
        }
        if ((i11 & 8) != 0) {
            address = additionalDeliveryInfo.address;
        }
        if ((i11 & 16) != 0) {
            address2 = additionalDeliveryInfo.fallbackAddress;
        }
        if ((i11 & 32) != 0) {
            str4 = additionalDeliveryInfo.code;
        }
        if ((i11 & 64) != 0) {
            str5 = additionalDeliveryInfo.logoUrl;
        }
        if ((i11 & 128) != 0) {
            str6 = additionalDeliveryInfo.name;
        }
        if ((i11 & 256) != 0) {
            str7 = additionalDeliveryInfo.deliveryPromiseEnd;
        }
        if ((i11 & 512) != 0) {
            str8 = additionalDeliveryInfo.deliveryPromiseStart;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            str9 = additionalDeliveryInfo.phoneNumber;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str4;
        String str15 = str5;
        Address address3 = address2;
        String str16 = str3;
        return additionalDeliveryInfo.copy(str, str2, str16, address, address3, str14, str15, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSelectedDeliveryDate() {
        return this.selectedDeliveryDate;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDeliveryPromiseStart() {
        return this.deliveryPromiseStart;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryPromise() {
        return this.deliveryPromise;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEstimatedDeliveryDate() {
        return this.estimatedDeliveryDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Address getFallbackAddress() {
        return this.fallbackAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeliveryPromiseEnd() {
        return this.deliveryPromiseEnd;
    }

    public final AdditionalDeliveryInfo copy(String selectedDeliveryDate, String deliveryPromise, String estimatedDeliveryDate, Address address, Address fallbackAddress, String code, String logoUrl, String name, String deliveryPromiseEnd, String deliveryPromiseStart, String phoneNumber) {
        return new AdditionalDeliveryInfo(selectedDeliveryDate, deliveryPromise, estimatedDeliveryDate, address, fallbackAddress, code, logoUrl, name, deliveryPromiseEnd, deliveryPromiseStart, phoneNumber);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalDeliveryInfo)) {
            return false;
        }
        AdditionalDeliveryInfo additionalDeliveryInfo = (AdditionalDeliveryInfo) other;
        return s.e(this.selectedDeliveryDate, additionalDeliveryInfo.selectedDeliveryDate) && s.e(this.deliveryPromise, additionalDeliveryInfo.deliveryPromise) && s.e(this.estimatedDeliveryDate, additionalDeliveryInfo.estimatedDeliveryDate) && s.e(this.address, additionalDeliveryInfo.address) && s.e(this.fallbackAddress, additionalDeliveryInfo.fallbackAddress) && s.e(this.code, additionalDeliveryInfo.code) && s.e(this.logoUrl, additionalDeliveryInfo.logoUrl) && s.e(this.name, additionalDeliveryInfo.name) && s.e(this.deliveryPromiseEnd, additionalDeliveryInfo.deliveryPromiseEnd) && s.e(this.deliveryPromiseStart, additionalDeliveryInfo.deliveryPromiseStart) && s.e(this.phoneNumber, additionalDeliveryInfo.phoneNumber);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDeliveryPromise() {
        return this.deliveryPromise;
    }

    public final String getDeliveryPromiseEnd() {
        return this.deliveryPromiseEnd;
    }

    public final String getDeliveryPromiseStart() {
        return this.deliveryPromiseStart;
    }

    public final String getEstimatedDeliveryDate() {
        return this.estimatedDeliveryDate;
    }

    public final Address getFallbackAddress() {
        return this.fallbackAddress;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getSelectedDeliveryDate() {
        return this.selectedDeliveryDate;
    }

    public int hashCode() {
        String str = this.selectedDeliveryDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deliveryPromise;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.estimatedDeliveryDate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Address address = this.address;
        int iHashCode4 = (iHashCode3 + (address == null ? 0 : address.hashCode())) * 31;
        Address address2 = this.fallbackAddress;
        int iHashCode5 = (iHashCode4 + (address2 == null ? 0 : address2.hashCode())) * 31;
        String str4 = this.code;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.logoUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.name;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deliveryPromiseEnd;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deliveryPromiseStart;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.phoneNumber;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "AdditionalDeliveryInfo(selectedDeliveryDate=" + this.selectedDeliveryDate + ", deliveryPromise=" + this.deliveryPromise + ", estimatedDeliveryDate=" + this.estimatedDeliveryDate + ", address=" + this.address + ", fallbackAddress=" + this.fallbackAddress + ", code=" + this.code + ", logoUrl=" + this.logoUrl + ", name=" + this.name + ", deliveryPromiseEnd=" + this.deliveryPromiseEnd + ", deliveryPromiseStart=" + this.deliveryPromiseStart + ", phoneNumber=" + this.phoneNumber + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.selectedDeliveryDate);
        dest.writeString(this.deliveryPromise);
        dest.writeString(this.estimatedDeliveryDate);
        Address address = this.address;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        Address address2 = this.fallbackAddress;
        if (address2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address2.writeToParcel(dest, flags);
        }
        dest.writeString(this.code);
        dest.writeString(this.logoUrl);
        dest.writeString(this.name);
        dest.writeString(this.deliveryPromiseEnd);
        dest.writeString(this.deliveryPromiseStart);
        dest.writeString(this.phoneNumber);
    }

    public AdditionalDeliveryInfo(String str, String str2, String str3, Address address, Address address2, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.selectedDeliveryDate = str;
        this.deliveryPromise = str2;
        this.estimatedDeliveryDate = str3;
        this.address = address;
        this.fallbackAddress = address2;
        this.code = str4;
        this.logoUrl = str5;
        this.name = str6;
        this.deliveryPromiseEnd = str7;
        this.deliveryPromiseStart = str8;
        this.phoneNumber = str9;
    }

    public /* synthetic */ AdditionalDeliveryInfo(String str, String str2, String str3, Address address, Address address2, String str4, String str5, String str6, String str7, String str8, String str9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : address, (i11 & 16) != 0 ? null : address2, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & 512) != 0 ? null : str8, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str9);
    }
}
