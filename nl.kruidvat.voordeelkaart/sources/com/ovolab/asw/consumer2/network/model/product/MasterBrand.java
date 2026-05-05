package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MasterBrand.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\"J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\"J\u0012\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b,\u0010+J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010 J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010\"J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010 J¸\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b3\u0010\"J\u0010\u00104\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b4\u0010\u001eJ\u001a\u00107\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b7\u00108R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010\"R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010=\u001a\u0004\b>\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\b?\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\b@\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\bA\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\bB\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\bC\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010D\u001a\u0004\bE\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010D\u001a\u0004\bF\u0010+R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\bG\u0010 R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\bH\u0010\"R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00109\u001a\u0004\b\u0012\u0010 R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00109\u001a\u0004\b\u0013\u0010 ¨\u0006I"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "Landroid/os/Parcelable;", "", "abrand", "", "brandUrl", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "category", "code", "customCssUrl", "hidePromotionsAndMarkdownPrice", "hideRoundel", "name", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "smallLogo", "largeLogo", "engravingEnabled", "brandType", "isAgec", "isNiche", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/catalog/Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "component4", "component5", "component6", "component7", "component8", "component9", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/catalog/Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getAbrand", "Ljava/lang/String;", "getBrandUrl", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "getCategory", "getCode", "getCustomCssUrl", "getHidePromotionsAndMarkdownPrice", "getHideRoundel", "getName", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getSmallLogo", "getLargeLogo", "getEngravingEnabled", "getBrandType", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MasterBrand implements Parcelable {
    public static final Parcelable.Creator<MasterBrand> CREATOR = new Creator();

    @SerializedName("abrand")
    private final Boolean abrand;

    @SerializedName("brandType")
    private final String brandType;

    @SerializedName("brandUrl")
    private final String brandUrl;

    @SerializedName("category")
    private final Category category;

    @SerializedName("code")
    private final String code;

    @SerializedName("customCssUrl")
    private final String customCssUrl;

    @SerializedName("engravingEnabled")
    private final Boolean engravingEnabled;

    @SerializedName("hidePromotionsAndMarkdownPrice")
    private final Boolean hidePromotionsAndMarkdownPrice;

    @SerializedName("hideRoundel")
    private final Boolean hideRoundel;

    @SerializedName("isAgec")
    private final Boolean isAgec;

    @SerializedName("isNiche")
    private final Boolean isNiche;

    @SerializedName("largeLogo")
    private final ImageResource largeLogo;

    @SerializedName("name")
    private final String name;

    @SerializedName("smallLogo")
    private final ImageResource smallLogo;

    /* JADX INFO: compiled from: MasterBrand.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<MasterBrand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MasterBrand createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Boolean boolValueOf6;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string = parcel.readString();
            Category categoryCreateFromParcel = parcel.readInt() == 0 ? null : Category.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Boolean bool = boolValueOf2;
            String string4 = parcel.readString();
            ImageResource imageResourceCreateFromParcel = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            ImageResource imageResourceCreateFromParcel2 = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf6 = null;
            } else {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new MasterBrand(boolValueOf, string, categoryCreateFromParcel, string2, string3, bool, boolValueOf3, string4, imageResourceCreateFromParcel, imageResourceCreateFromParcel2, boolValueOf4, string5, boolValueOf5, boolValueOf6);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MasterBrand[] newArray(int i11) {
            return new MasterBrand[i11];
        }
    }

    public MasterBrand() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAbrand() {
        return this.abrand;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ImageResource getLargeLogo() {
        return this.largeLogo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getEngravingEnabled() {
        return this.engravingEnabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBrandType() {
        return this.brandType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getIsAgec() {
        return this.isAgec;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsNiche() {
        return this.isNiche;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBrandUrl() {
        return this.brandUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Category getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCustomCssUrl() {
        return this.customCssUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHidePromotionsAndMarkdownPrice() {
        return this.hidePromotionsAndMarkdownPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getHideRoundel() {
        return this.hideRoundel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ImageResource getSmallLogo() {
        return this.smallLogo;
    }

    public final MasterBrand copy(Boolean abrand, String brandUrl, Category category, String code, String customCssUrl, Boolean hidePromotionsAndMarkdownPrice, Boolean hideRoundel, String name, ImageResource smallLogo, ImageResource largeLogo, Boolean engravingEnabled, String brandType, Boolean isAgec, Boolean isNiche) {
        return new MasterBrand(abrand, brandUrl, category, code, customCssUrl, hidePromotionsAndMarkdownPrice, hideRoundel, name, smallLogo, largeLogo, engravingEnabled, brandType, isAgec, isNiche);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MasterBrand)) {
            return false;
        }
        MasterBrand masterBrand = (MasterBrand) other;
        return s.e(this.abrand, masterBrand.abrand) && s.e(this.brandUrl, masterBrand.brandUrl) && s.e(this.category, masterBrand.category) && s.e(this.code, masterBrand.code) && s.e(this.customCssUrl, masterBrand.customCssUrl) && s.e(this.hidePromotionsAndMarkdownPrice, masterBrand.hidePromotionsAndMarkdownPrice) && s.e(this.hideRoundel, masterBrand.hideRoundel) && s.e(this.name, masterBrand.name) && s.e(this.smallLogo, masterBrand.smallLogo) && s.e(this.largeLogo, masterBrand.largeLogo) && s.e(this.engravingEnabled, masterBrand.engravingEnabled) && s.e(this.brandType, masterBrand.brandType) && s.e(this.isAgec, masterBrand.isAgec) && s.e(this.isNiche, masterBrand.isNiche);
    }

    public final Boolean getAbrand() {
        return this.abrand;
    }

    public final String getBrandType() {
        return this.brandType;
    }

    public final String getBrandUrl() {
        return this.brandUrl;
    }

    public final Category getCategory() {
        return this.category;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getCustomCssUrl() {
        return this.customCssUrl;
    }

    public final Boolean getEngravingEnabled() {
        return this.engravingEnabled;
    }

    public final Boolean getHidePromotionsAndMarkdownPrice() {
        return this.hidePromotionsAndMarkdownPrice;
    }

    public final Boolean getHideRoundel() {
        return this.hideRoundel;
    }

    public final ImageResource getLargeLogo() {
        return this.largeLogo;
    }

    public final String getName() {
        return this.name;
    }

    public final ImageResource getSmallLogo() {
        return this.smallLogo;
    }

    public int hashCode() {
        Boolean bool = this.abrand;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.brandUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Category category = this.category;
        int iHashCode3 = (iHashCode2 + (category == null ? 0 : category.hashCode())) * 31;
        String str2 = this.code;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.customCssUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.hidePromotionsAndMarkdownPrice;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hideRoundel;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ImageResource imageResource = this.smallLogo;
        int iHashCode9 = (iHashCode8 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        ImageResource imageResource2 = this.largeLogo;
        int iHashCode10 = (iHashCode9 + (imageResource2 == null ? 0 : imageResource2.hashCode())) * 31;
        Boolean bool4 = this.engravingEnabled;
        int iHashCode11 = (iHashCode10 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str5 = this.brandType;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool5 = this.isAgec;
        int iHashCode13 = (iHashCode12 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isNiche;
        return iHashCode13 + (bool6 != null ? bool6.hashCode() : 0);
    }

    public final Boolean isAgec() {
        return this.isAgec;
    }

    public final Boolean isNiche() {
        return this.isNiche;
    }

    public String toString() {
        return "MasterBrand(abrand=" + this.abrand + ", brandUrl=" + this.brandUrl + ", category=" + this.category + ", code=" + this.code + ", customCssUrl=" + this.customCssUrl + ", hidePromotionsAndMarkdownPrice=" + this.hidePromotionsAndMarkdownPrice + ", hideRoundel=" + this.hideRoundel + ", name=" + this.name + ", smallLogo=" + this.smallLogo + ", largeLogo=" + this.largeLogo + ", engravingEnabled=" + this.engravingEnabled + ", brandType=" + this.brandType + ", isAgec=" + this.isAgec + ", isNiche=" + this.isNiche + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.abrand;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.brandUrl);
        Category category = this.category;
        if (category == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            category.writeToParcel(dest, flags);
        }
        dest.writeString(this.code);
        dest.writeString(this.customCssUrl);
        Boolean bool2 = this.hidePromotionsAndMarkdownPrice;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.hideRoundel;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.name);
        ImageResource imageResource = this.smallLogo;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        ImageResource imageResource2 = this.largeLogo;
        if (imageResource2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource2.writeToParcel(dest, flags);
        }
        Boolean bool4 = this.engravingEnabled;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.brandType);
        Boolean bool5 = this.isAgec;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.isNiche;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
    }

    public MasterBrand(Boolean bool, String str, Category category, String str2, String str3, Boolean bool2, Boolean bool3, String str4, ImageResource imageResource, ImageResource imageResource2, Boolean bool4, String str5, Boolean bool5, Boolean bool6) {
        this.abrand = bool;
        this.brandUrl = str;
        this.category = category;
        this.code = str2;
        this.customCssUrl = str3;
        this.hidePromotionsAndMarkdownPrice = bool2;
        this.hideRoundel = bool3;
        this.name = str4;
        this.smallLogo = imageResource;
        this.largeLogo = imageResource2;
        this.engravingEnabled = bool4;
        this.brandType = str5;
        this.isAgec = bool5;
        this.isNiche = bool6;
    }

    public /* synthetic */ MasterBrand(Boolean bool, String str, Category category, String str2, String str3, Boolean bool2, Boolean bool3, String str4, ImageResource imageResource, ImageResource imageResource2, Boolean bool4, String str5, Boolean bool5, Boolean bool6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : category, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : bool2, (i11 & 64) != 0 ? null : bool3, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : imageResource, (i11 & 512) != 0 ? null : imageResource2, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : bool4, (i11 & 2048) != 0 ? null : str5, (i11 & 4096) != 0 ? null : bool5, (i11 & 8192) != 0 ? null : bool6);
    }
}
