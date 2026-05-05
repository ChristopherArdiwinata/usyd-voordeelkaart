package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductBadge.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJX\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u001d¨\u00060"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "Landroid/os/Parcelable;", "", "backgroundColorHexCode", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "image", "headline", "label", "textColorHexCode", "", "priority", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component3", "component4", "component5", "component6", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBackgroundColorHexCode", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getImage", "getHeadline", "getLabel", "getTextColorHexCode", "Ljava/lang/Integer;", "getPriority", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductBadge implements Parcelable {
    public static final Parcelable.Creator<ProductBadge> CREATOR = new Creator();

    @SerializedName("backgroundColorHexCode")
    private final String backgroundColorHexCode;

    @SerializedName("headline")
    private final String headline;

    @SerializedName("image")
    private final ImageResource image;

    @SerializedName("label")
    private final String label;

    @SerializedName("priority")
    private final Integer priority;

    @SerializedName("textColorHexCode")
    private final String textColorHexCode;

    /* JADX INFO: compiled from: ProductBadge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ProductBadge> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductBadge createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ProductBadge(parcel.readString(), parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductBadge[] newArray(int i11) {
            return new ProductBadge[i11];
        }
    }

    public ProductBadge(String str, ImageResource imageResource, String str2, String str3, String str4, Integer num) {
        this.backgroundColorHexCode = str;
        this.image = imageResource;
        this.headline = str2;
        this.label = str3;
        this.textColorHexCode = str4;
        this.priority = num;
    }

    public static /* synthetic */ ProductBadge copy$default(ProductBadge productBadge, String str, ImageResource imageResource, String str2, String str3, String str4, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = productBadge.backgroundColorHexCode;
        }
        if ((i11 & 2) != 0) {
            imageResource = productBadge.image;
        }
        if ((i11 & 4) != 0) {
            str2 = productBadge.headline;
        }
        if ((i11 & 8) != 0) {
            str3 = productBadge.label;
        }
        if ((i11 & 16) != 0) {
            str4 = productBadge.textColorHexCode;
        }
        if ((i11 & 32) != 0) {
            num = productBadge.priority;
        }
        String str5 = str4;
        Integer num2 = num;
        return productBadge.copy(str, imageResource, str2, str3, str5, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColorHexCode() {
        return this.backgroundColorHexCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageResource getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeadline() {
        return this.headline;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTextColorHexCode() {
        return this.textColorHexCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    public final ProductBadge copy(String backgroundColorHexCode, ImageResource image, String headline, String label, String textColorHexCode, Integer priority) {
        return new ProductBadge(backgroundColorHexCode, image, headline, label, textColorHexCode, priority);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductBadge)) {
            return false;
        }
        ProductBadge productBadge = (ProductBadge) other;
        return s.e(this.backgroundColorHexCode, productBadge.backgroundColorHexCode) && s.e(this.image, productBadge.image) && s.e(this.headline, productBadge.headline) && s.e(this.label, productBadge.label) && s.e(this.textColorHexCode, productBadge.textColorHexCode) && s.e(this.priority, productBadge.priority);
    }

    public final String getBackgroundColorHexCode() {
        return this.backgroundColorHexCode;
    }

    public final String getHeadline() {
        return this.headline;
    }

    public final ImageResource getImage() {
        return this.image;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getTextColorHexCode() {
        return this.textColorHexCode;
    }

    public int hashCode() {
        String str = this.backgroundColorHexCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ImageResource imageResource = this.image;
        int iHashCode2 = (iHashCode + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        String str2 = this.headline;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.label;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColorHexCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.priority;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ProductBadge(backgroundColorHexCode=" + this.backgroundColorHexCode + ", image=" + this.image + ", headline=" + this.headline + ", label=" + this.label + ", textColorHexCode=" + this.textColorHexCode + ", priority=" + this.priority + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.backgroundColorHexCode);
        ImageResource imageResource = this.image;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        dest.writeString(this.headline);
        dest.writeString(this.label);
        dest.writeString(this.textColorHexCode);
        Integer num = this.priority;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public /* synthetic */ ProductBadge(String str, ImageResource imageResource, String str2, String str3, String str4, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, imageResource, str2, str3, str4, (i11 & 32) != 0 ? null : num);
    }
}
