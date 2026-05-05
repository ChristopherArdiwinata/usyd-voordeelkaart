package com.ovolab.asw.consumer2.network.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ImageResource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016JL\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b/\u0010\u0016¨\u00060"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "Landroid/os/Parcelable;", "", "altText", "Lcom/ovolab/asw/consumer2/network/model/ImageFormat;", "format", "", "galleryIndex", "Lcom/ovolab/asw/consumer2/network/model/ImageType;", "imageType", "url", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageFormat;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/ImageType;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/ImageFormat;", "component3", "()Ljava/lang/Integer;", "component4", "()Lcom/ovolab/asw/consumer2/network/model/ImageType;", "component5", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageFormat;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/ImageType;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAltText", "Lcom/ovolab/asw/consumer2/network/model/ImageFormat;", "getFormat", "Ljava/lang/Integer;", "getGalleryIndex", "Lcom/ovolab/asw/consumer2/network/model/ImageType;", "getImageType", "getUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ImageResource implements Parcelable {
    public static final Parcelable.Creator<ImageResource> CREATOR = new Creator();

    @SerializedName("altText")
    private final String altText;

    @SerializedName("format")
    private final ImageFormat format;

    @SerializedName("galleryIndex")
    private final Integer galleryIndex;

    @SerializedName("imageType")
    private final ImageType imageType;

    @SerializedName("url")
    private final String url;

    /* JADX INFO: compiled from: ImageResource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ImageResource> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageResource createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ImageResource(parcel.readString(), parcel.readInt() == 0 ? null : ImageFormat.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? ImageType.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageResource[] newArray(int i11) {
            return new ImageResource[i11];
        }
    }

    public ImageResource() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ImageResource copy$default(ImageResource imageResource, String str, ImageFormat imageFormat, Integer num, ImageType imageType, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = imageResource.altText;
        }
        if ((i11 & 2) != 0) {
            imageFormat = imageResource.format;
        }
        if ((i11 & 4) != 0) {
            num = imageResource.galleryIndex;
        }
        if ((i11 & 8) != 0) {
            imageType = imageResource.imageType;
        }
        if ((i11 & 16) != 0) {
            str2 = imageResource.url;
        }
        String str3 = str2;
        Integer num2 = num;
        return imageResource.copy(str, imageFormat, num2, imageType, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAltText() {
        return this.altText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageFormat getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getGalleryIndex() {
        return this.galleryIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageType getImageType() {
        return this.imageType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final ImageResource copy(String altText, ImageFormat format, Integer galleryIndex, ImageType imageType, String url) {
        return new ImageResource(altText, format, galleryIndex, imageType, url);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageResource)) {
            return false;
        }
        ImageResource imageResource = (ImageResource) other;
        return s.e(this.altText, imageResource.altText) && this.format == imageResource.format && s.e(this.galleryIndex, imageResource.galleryIndex) && this.imageType == imageResource.imageType && s.e(this.url, imageResource.url);
    }

    public final String getAltText() {
        return this.altText;
    }

    public final ImageFormat getFormat() {
        return this.format;
    }

    public final Integer getGalleryIndex() {
        return this.galleryIndex;
    }

    public final ImageType getImageType() {
        return this.imageType;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.altText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ImageFormat imageFormat = this.format;
        int iHashCode2 = (iHashCode + (imageFormat == null ? 0 : imageFormat.hashCode())) * 31;
        Integer num = this.galleryIndex;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ImageType imageType = this.imageType;
        int iHashCode4 = (iHashCode3 + (imageType == null ? 0 : imageType.hashCode())) * 31;
        String str2 = this.url;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ImageResource(altText=" + this.altText + ", format=" + this.format + ", galleryIndex=" + this.galleryIndex + ", imageType=" + this.imageType + ", url=" + this.url + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.altText);
        ImageFormat imageFormat = this.format;
        if (imageFormat == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageFormat.writeToParcel(dest, flags);
        }
        Integer num = this.galleryIndex;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        ImageType imageType = this.imageType;
        if (imageType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageType.writeToParcel(dest, flags);
        }
        dest.writeString(this.url);
    }

    public ImageResource(String str, ImageFormat imageFormat, Integer num, ImageType imageType, String str2) {
        this.altText = str;
        this.format = imageFormat;
        this.galleryIndex = num;
        this.imageType = imageType;
        this.url = str2;
    }

    public /* synthetic */ ImageResource(String str, ImageFormat imageFormat, Integer num, ImageType imageType, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : imageFormat, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : imageType, (i11 & 16) != 0 ? null : str2);
    }
}
