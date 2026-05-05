package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJd\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b0\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b1\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b2\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b3\u0010\u001a¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/LegalAttribute;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/product/EnvironmentalSpecifications;", "environmentalSpecifications", "", "hazardDescription", "Lcom/ovolab/asw/consumer2/network/model/product/HazardIcons;", "hazardIcons", "recyclingTips", "recyclingTipsUrl", "vendorAddress", "vendorEmail", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/EnvironmentalSpecifications;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/HazardIcons;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/product/EnvironmentalSpecifications;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/HazardIcons;", "component4", "component5", "component6", "component7", "copy", "(Lcom/ovolab/asw/consumer2/network/model/product/EnvironmentalSpecifications;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/HazardIcons;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/LegalAttribute;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/product/EnvironmentalSpecifications;", "getEnvironmentalSpecifications", "Ljava/lang/String;", "getHazardDescription", "Lcom/ovolab/asw/consumer2/network/model/product/HazardIcons;", "getHazardIcons", "getRecyclingTips", "getRecyclingTipsUrl", "getVendorAddress", "getVendorEmail", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LegalAttribute implements Parcelable {
    public static final Parcelable.Creator<LegalAttribute> CREATOR = new Creator();

    @SerializedName("environmentalSpecifications")
    private final EnvironmentalSpecifications environmentalSpecifications;

    @SerializedName("hazardDescription")
    private final String hazardDescription;

    @SerializedName("hazardIcons")
    private final HazardIcons hazardIcons;

    @SerializedName("recyclingTips")
    private final String recyclingTips;

    @SerializedName("recyclingTipsUrl")
    private final String recyclingTipsUrl;

    @SerializedName("vendorAddress")
    private final String vendorAddress;

    @SerializedName("vendorEmail")
    private final String vendorEmail;

    /* JADX INFO: compiled from: Product.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<LegalAttribute> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LegalAttribute createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new LegalAttribute(parcel.readInt() == 0 ? null : EnvironmentalSpecifications.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0 ? HazardIcons.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LegalAttribute[] newArray(int i11) {
            return new LegalAttribute[i11];
        }
    }

    public LegalAttribute() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ LegalAttribute copy$default(LegalAttribute legalAttribute, EnvironmentalSpecifications environmentalSpecifications, String str, HazardIcons hazardIcons, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            environmentalSpecifications = legalAttribute.environmentalSpecifications;
        }
        if ((i11 & 2) != 0) {
            str = legalAttribute.hazardDescription;
        }
        if ((i11 & 4) != 0) {
            hazardIcons = legalAttribute.hazardIcons;
        }
        if ((i11 & 8) != 0) {
            str2 = legalAttribute.recyclingTips;
        }
        if ((i11 & 16) != 0) {
            str3 = legalAttribute.recyclingTipsUrl;
        }
        if ((i11 & 32) != 0) {
            str4 = legalAttribute.vendorAddress;
        }
        if ((i11 & 64) != 0) {
            str5 = legalAttribute.vendorEmail;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        HazardIcons hazardIcons2 = hazardIcons;
        return legalAttribute.copy(environmentalSpecifications, str, hazardIcons2, str2, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EnvironmentalSpecifications getEnvironmentalSpecifications() {
        return this.environmentalSpecifications;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHazardDescription() {
        return this.hazardDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HazardIcons getHazardIcons() {
        return this.hazardIcons;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRecyclingTips() {
        return this.recyclingTips;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecyclingTipsUrl() {
        return this.recyclingTipsUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVendorAddress() {
        return this.vendorAddress;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVendorEmail() {
        return this.vendorEmail;
    }

    public final LegalAttribute copy(EnvironmentalSpecifications environmentalSpecifications, String hazardDescription, HazardIcons hazardIcons, String recyclingTips, String recyclingTipsUrl, String vendorAddress, String vendorEmail) {
        return new LegalAttribute(environmentalSpecifications, hazardDescription, hazardIcons, recyclingTips, recyclingTipsUrl, vendorAddress, vendorEmail);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegalAttribute)) {
            return false;
        }
        LegalAttribute legalAttribute = (LegalAttribute) other;
        return s.e(this.environmentalSpecifications, legalAttribute.environmentalSpecifications) && s.e(this.hazardDescription, legalAttribute.hazardDescription) && s.e(this.hazardIcons, legalAttribute.hazardIcons) && s.e(this.recyclingTips, legalAttribute.recyclingTips) && s.e(this.recyclingTipsUrl, legalAttribute.recyclingTipsUrl) && s.e(this.vendorAddress, legalAttribute.vendorAddress) && s.e(this.vendorEmail, legalAttribute.vendorEmail);
    }

    public final EnvironmentalSpecifications getEnvironmentalSpecifications() {
        return this.environmentalSpecifications;
    }

    public final String getHazardDescription() {
        return this.hazardDescription;
    }

    public final HazardIcons getHazardIcons() {
        return this.hazardIcons;
    }

    public final String getRecyclingTips() {
        return this.recyclingTips;
    }

    public final String getRecyclingTipsUrl() {
        return this.recyclingTipsUrl;
    }

    public final String getVendorAddress() {
        return this.vendorAddress;
    }

    public final String getVendorEmail() {
        return this.vendorEmail;
    }

    public int hashCode() {
        EnvironmentalSpecifications environmentalSpecifications = this.environmentalSpecifications;
        int iHashCode = (environmentalSpecifications == null ? 0 : environmentalSpecifications.hashCode()) * 31;
        String str = this.hazardDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        HazardIcons hazardIcons = this.hazardIcons;
        int iHashCode3 = (iHashCode2 + (hazardIcons == null ? 0 : hazardIcons.hashCode())) * 31;
        String str2 = this.recyclingTips;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.recyclingTipsUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vendorAddress;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vendorEmail;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "LegalAttribute(environmentalSpecifications=" + this.environmentalSpecifications + ", hazardDescription=" + this.hazardDescription + ", hazardIcons=" + this.hazardIcons + ", recyclingTips=" + this.recyclingTips + ", recyclingTipsUrl=" + this.recyclingTipsUrl + ", vendorAddress=" + this.vendorAddress + ", vendorEmail=" + this.vendorEmail + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        EnvironmentalSpecifications environmentalSpecifications = this.environmentalSpecifications;
        if (environmentalSpecifications == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            environmentalSpecifications.writeToParcel(dest, flags);
        }
        dest.writeString(this.hazardDescription);
        HazardIcons hazardIcons = this.hazardIcons;
        if (hazardIcons == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            hazardIcons.writeToParcel(dest, flags);
        }
        dest.writeString(this.recyclingTips);
        dest.writeString(this.recyclingTipsUrl);
        dest.writeString(this.vendorAddress);
        dest.writeString(this.vendorEmail);
    }

    public LegalAttribute(EnvironmentalSpecifications environmentalSpecifications, String str, HazardIcons hazardIcons, String str2, String str3, String str4, String str5) {
        this.environmentalSpecifications = environmentalSpecifications;
        this.hazardDescription = str;
        this.hazardIcons = hazardIcons;
        this.recyclingTips = str2;
        this.recyclingTipsUrl = str3;
        this.vendorAddress = str4;
        this.vendorEmail = str5;
    }

    public /* synthetic */ LegalAttribute(EnvironmentalSpecifications environmentalSpecifications, String str, HazardIcons hazardIcons, String str2, String str3, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : environmentalSpecifications, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : hazardIcons, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5);
    }
}
