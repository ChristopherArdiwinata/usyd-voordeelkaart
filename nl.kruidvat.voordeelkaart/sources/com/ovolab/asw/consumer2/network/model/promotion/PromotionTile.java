package com.ovolab.asw.consumer2.network.model.promotion;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PromotionTile.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001dJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0088\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b)\u0010\u001dJ\u0010\u0010*\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b*\u0010\u0019J\u001a\u0010-\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u001bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b3\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b5\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b6\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b7\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b8\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b9\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b:\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b;\u0010\u001d¨\u0006<"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;", "Landroid/os/Parcelable;", "", "available", "", "code", "dayWeekendDeal", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "image", "localizedUrlLink", "storeOnly", "subTitle", OTUXParamsKeys.OT_UX_TITLE, "availabilityPopupText", "availabilityText", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getAvailable", "Ljava/lang/String;", "getCode", "getDayWeekendDeal", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getImage", "getLocalizedUrlLink", "getStoreOnly", "getSubTitle", "getTitle", "getAvailabilityPopupText", "getAvailabilityText", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PromotionTile implements Parcelable {
    public static final Parcelable.Creator<PromotionTile> CREATOR = new Creator();

    @SerializedName("availabilityPopupText")
    private final String availabilityPopupText;

    @SerializedName("availabilityText")
    private final String availabilityText;

    @SerializedName("available")
    private final Boolean available;

    @SerializedName("code")
    private final String code;

    @SerializedName("dayWeekendDeal")
    private final Boolean dayWeekendDeal;

    @SerializedName("image")
    private final ImageResource image;

    @SerializedName("localizedURLLink")
    private final String localizedUrlLink;

    @SerializedName("storeOnly")
    private final Boolean storeOnly;

    @SerializedName("subTitle")
    private final String subTitle;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    /* JADX INFO: compiled from: PromotionTile.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PromotionTile> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PromotionTile createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            ImageResource imageResourceCreateFromParcel = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            Boolean bool = boolValueOf2;
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new PromotionTile(boolValueOf, string, bool, imageResourceCreateFromParcel, string2, boolValueOf3, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PromotionTile[] newArray(int i11) {
            return new PromotionTile[i11];
        }
    }

    public PromotionTile() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ PromotionTile copy$default(PromotionTile promotionTile, Boolean bool, String str, Boolean bool2, ImageResource imageResource, String str2, Boolean bool3, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = promotionTile.available;
        }
        if ((i11 & 2) != 0) {
            str = promotionTile.code;
        }
        if ((i11 & 4) != 0) {
            bool2 = promotionTile.dayWeekendDeal;
        }
        if ((i11 & 8) != 0) {
            imageResource = promotionTile.image;
        }
        if ((i11 & 16) != 0) {
            str2 = promotionTile.localizedUrlLink;
        }
        if ((i11 & 32) != 0) {
            bool3 = promotionTile.storeOnly;
        }
        if ((i11 & 64) != 0) {
            str3 = promotionTile.subTitle;
        }
        if ((i11 & 128) != 0) {
            str4 = promotionTile.title;
        }
        if ((i11 & 256) != 0) {
            str5 = promotionTile.availabilityPopupText;
        }
        if ((i11 & 512) != 0) {
            str6 = promotionTile.availabilityText;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        String str11 = str2;
        Boolean bool4 = bool3;
        return promotionTile.copy(bool, str, bool2, imageResource, str11, bool4, str9, str10, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAvailabilityText() {
        return this.availabilityText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getDayWeekendDeal() {
        return this.dayWeekendDeal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageResource getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocalizedUrlLink() {
        return this.localizedUrlLink;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getStoreOnly() {
        return this.storeOnly;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAvailabilityPopupText() {
        return this.availabilityPopupText;
    }

    public final PromotionTile copy(Boolean available, String code, Boolean dayWeekendDeal, ImageResource image, String localizedUrlLink, Boolean storeOnly, String subTitle, String title, String availabilityPopupText, String availabilityText) {
        return new PromotionTile(available, code, dayWeekendDeal, image, localizedUrlLink, storeOnly, subTitle, title, availabilityPopupText, availabilityText);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromotionTile)) {
            return false;
        }
        PromotionTile promotionTile = (PromotionTile) other;
        return s.e(this.available, promotionTile.available) && s.e(this.code, promotionTile.code) && s.e(this.dayWeekendDeal, promotionTile.dayWeekendDeal) && s.e(this.image, promotionTile.image) && s.e(this.localizedUrlLink, promotionTile.localizedUrlLink) && s.e(this.storeOnly, promotionTile.storeOnly) && s.e(this.subTitle, promotionTile.subTitle) && s.e(this.title, promotionTile.title) && s.e(this.availabilityPopupText, promotionTile.availabilityPopupText) && s.e(this.availabilityText, promotionTile.availabilityText);
    }

    public final String getAvailabilityPopupText() {
        return this.availabilityPopupText;
    }

    public final String getAvailabilityText() {
        return this.availabilityText;
    }

    public final Boolean getAvailable() {
        return this.available;
    }

    public final String getCode() {
        return this.code;
    }

    public final Boolean getDayWeekendDeal() {
        return this.dayWeekendDeal;
    }

    public final ImageResource getImage() {
        return this.image;
    }

    public final String getLocalizedUrlLink() {
        return this.localizedUrlLink;
    }

    public final Boolean getStoreOnly() {
        return this.storeOnly;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Boolean bool = this.available;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.dayWeekendDeal;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ImageResource imageResource = this.image;
        int iHashCode4 = (iHashCode3 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        String str2 = this.localizedUrlLink;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool3 = this.storeOnly;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str3 = this.subTitle;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.availabilityPopupText;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.availabilityText;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "PromotionTile(available=" + this.available + ", code=" + this.code + ", dayWeekendDeal=" + this.dayWeekendDeal + ", image=" + this.image + ", localizedUrlLink=" + this.localizedUrlLink + ", storeOnly=" + this.storeOnly + ", subTitle=" + this.subTitle + ", title=" + this.title + ", availabilityPopupText=" + this.availabilityPopupText + ", availabilityText=" + this.availabilityText + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.available;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.code);
        Boolean bool2 = this.dayWeekendDeal;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        ImageResource imageResource = this.image;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        dest.writeString(this.localizedUrlLink);
        Boolean bool3 = this.storeOnly;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.subTitle);
        dest.writeString(this.title);
        dest.writeString(this.availabilityPopupText);
        dest.writeString(this.availabilityText);
    }

    public PromotionTile(Boolean bool, String str, Boolean bool2, ImageResource imageResource, String str2, Boolean bool3, String str3, String str4, String str5, String str6) {
        this.available = bool;
        this.code = str;
        this.dayWeekendDeal = bool2;
        this.image = imageResource;
        this.localizedUrlLink = str2;
        this.storeOnly = bool3;
        this.subTitle = str3;
        this.title = str4;
        this.availabilityPopupText = str5;
        this.availabilityText = str6;
    }

    public /* synthetic */ PromotionTile(Boolean bool, String str, Boolean bool2, ImageResource imageResource, String str2, Boolean bool3, String str3, String str4, String str5, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : bool2, (i11 & 8) != 0 ? null : imageResource, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : bool3, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : str5, (i11 & 512) != 0 ? null : str6);
    }
}
