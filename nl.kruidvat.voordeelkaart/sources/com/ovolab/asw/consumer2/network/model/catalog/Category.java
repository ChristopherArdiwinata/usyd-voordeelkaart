package com.ovolab.asw.consumer2.network.model.catalog;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Category.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0012\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0094\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b,\u0010\u001eJ\u0010\u0010-\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b-\u0010\u001aJ\u001a\u00100\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b6\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b9\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b:\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b;\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b<\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\b>\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b?\u0010\u001eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b@\u0010\u001e¨\u0006A"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "brandSmallLogo", "", "code", "color", "", "count", "image", "name", "promotionNumber", "queryValue", "", "reviewDisabled", "seoText", "url", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "component7", "component8", "component9", "()Ljava/lang/Boolean;", "component10", "component11", "copy", "(Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getBrandSmallLogo", "Ljava/lang/String;", "getCode", "getColor", "Ljava/lang/Integer;", "getCount", "getImage", "getName", "getPromotionNumber", "getQueryValue", "Ljava/lang/Boolean;", "getReviewDisabled", "getSeoText", "getUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Category implements Parcelable {
    public static final Parcelable.Creator<Category> CREATOR = new Creator();

    @SerializedName("brandSmallLogo")
    private final ImageResource brandSmallLogo;

    @SerializedName("code")
    private final String code;

    @SerializedName("color")
    private final String color;

    @SerializedName("count")
    private final Integer count;

    @SerializedName("image")
    private final ImageResource image;

    @SerializedName("name")
    private final String name;

    @SerializedName("promotionNumber")
    private final String promotionNumber;

    @SerializedName("queryValue")
    private final String queryValue;

    @SerializedName("reviewDisabled")
    private final Boolean reviewDisabled;

    @SerializedName("seoText")
    private final String seoText;

    @SerializedName("url")
    private final String url;

    /* JADX INFO: compiled from: Category.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Category> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Category createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            Boolean boolValueOf = null;
            ImageResource imageResourceCreateFromParcel = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            ImageResource imageResourceCreateFromParcel2 = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Category(imageResourceCreateFromParcel, string, string2, numValueOf, imageResourceCreateFromParcel2, string3, string4, string5, boolValueOf, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Category[] newArray(int i11) {
            return new Category[i11];
        }
    }

    public Category(ImageResource imageResource, String str, String str2, Integer num, ImageResource imageResource2, String str3, String str4, String str5, Boolean bool, String str6, String str7) {
        this.brandSmallLogo = imageResource;
        this.code = str;
        this.color = str2;
        this.count = num;
        this.image = imageResource2;
        this.name = str3;
        this.promotionNumber = str4;
        this.queryValue = str5;
        this.reviewDisabled = bool;
        this.seoText = str6;
        this.url = str7;
    }

    public static /* synthetic */ Category copy$default(Category category, ImageResource imageResource, String str, String str2, Integer num, ImageResource imageResource2, String str3, String str4, String str5, Boolean bool, String str6, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            imageResource = category.brandSmallLogo;
        }
        if ((i11 & 2) != 0) {
            str = category.code;
        }
        if ((i11 & 4) != 0) {
            str2 = category.color;
        }
        if ((i11 & 8) != 0) {
            num = category.count;
        }
        if ((i11 & 16) != 0) {
            imageResource2 = category.image;
        }
        if ((i11 & 32) != 0) {
            str3 = category.name;
        }
        if ((i11 & 64) != 0) {
            str4 = category.promotionNumber;
        }
        if ((i11 & 128) != 0) {
            str5 = category.queryValue;
        }
        if ((i11 & 256) != 0) {
            bool = category.reviewDisabled;
        }
        if ((i11 & 512) != 0) {
            str6 = category.seoText;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            str7 = category.url;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        Boolean bool2 = bool;
        String str11 = str3;
        String str12 = str4;
        ImageResource imageResource3 = imageResource2;
        String str13 = str2;
        return category.copy(imageResource, str, str13, num, imageResource3, str11, str12, str10, bool2, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageResource getBrandSmallLogo() {
        return this.brandSmallLogo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSeoText() {
        return this.seoText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageResource getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPromotionNumber() {
        return this.promotionNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getQueryValue() {
        return this.queryValue;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getReviewDisabled() {
        return this.reviewDisabled;
    }

    public final Category copy(ImageResource brandSmallLogo, String code, String color, Integer count, ImageResource image, String name, String promotionNumber, String queryValue, Boolean reviewDisabled, String seoText, String url) {
        return new Category(brandSmallLogo, code, color, count, image, name, promotionNumber, queryValue, reviewDisabled, seoText, url);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Category)) {
            return false;
        }
        Category category = (Category) other;
        return s.e(this.brandSmallLogo, category.brandSmallLogo) && s.e(this.code, category.code) && s.e(this.color, category.color) && s.e(this.count, category.count) && s.e(this.image, category.image) && s.e(this.name, category.name) && s.e(this.promotionNumber, category.promotionNumber) && s.e(this.queryValue, category.queryValue) && s.e(this.reviewDisabled, category.reviewDisabled) && s.e(this.seoText, category.seoText) && s.e(this.url, category.url);
    }

    public final ImageResource getBrandSmallLogo() {
        return this.brandSmallLogo;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getColor() {
        return this.color;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final ImageResource getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPromotionNumber() {
        return this.promotionNumber;
    }

    public final String getQueryValue() {
        return this.queryValue;
    }

    public final Boolean getReviewDisabled() {
        return this.reviewDisabled;
    }

    public final String getSeoText() {
        return this.seoText;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        ImageResource imageResource = this.brandSmallLogo;
        int iHashCode = (imageResource == null ? 0 : imageResource.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.color;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.count;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        ImageResource imageResource2 = this.image;
        int iHashCode5 = (iHashCode4 + (imageResource2 == null ? 0 : imageResource2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.promotionNumber;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.queryValue;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.reviewDisabled;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.seoText;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.url;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "Category(brandSmallLogo=" + this.brandSmallLogo + ", code=" + this.code + ", color=" + this.color + ", count=" + this.count + ", image=" + this.image + ", name=" + this.name + ", promotionNumber=" + this.promotionNumber + ", queryValue=" + this.queryValue + ", reviewDisabled=" + this.reviewDisabled + ", seoText=" + this.seoText + ", url=" + this.url + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        ImageResource imageResource = this.brandSmallLogo;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        dest.writeString(this.code);
        dest.writeString(this.color);
        Integer num = this.count;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        ImageResource imageResource2 = this.image;
        if (imageResource2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource2.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        dest.writeString(this.promotionNumber);
        dest.writeString(this.queryValue);
        Boolean bool = this.reviewDisabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.seoText);
        dest.writeString(this.url);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Category(ImageResource imageResource, String str, String str2, Integer num, ImageResource imageResource2, String str3, String str4, String str5, Boolean bool, String str6, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        imageResource = (i11 & 1) != 0 ? null : imageResource;
        str2 = (i11 & 4) != 0 ? null : str2;
        num = (i11 & 8) != 0 ? null : num;
        imageResource2 = (i11 & 16) != 0 ? null : imageResource2;
        str4 = (i11 & 64) != 0 ? null : str4;
        bool = (i11 & 256) != 0 ? null : bool;
        if ((i11 & 512) != 0) {
            str8 = str7;
            str9 = null;
        } else {
            str8 = str7;
            str9 = str6;
        }
        this(imageResource, str, str2, num, imageResource2, str3, str4, str5, bool, str9, str8);
    }
}
