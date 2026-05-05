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

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015JL\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0015¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/VariantOptionQualifier;", "Landroid/os/Parcelable;", "", "code", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "image", "name", "qualifier", "value", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/VariantOptionQualifier;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getImage", "getName", "getQualifier", "getValue", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class VariantOptionQualifier implements Parcelable {
    public static final Parcelable.Creator<VariantOptionQualifier> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName("image")
    private final ImageResource image;

    @SerializedName("name")
    private final String name;

    @SerializedName("qualifier")
    private final String qualifier;

    @SerializedName("value")
    private final String value;

    /* JADX INFO: compiled from: Product.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<VariantOptionQualifier> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VariantOptionQualifier createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new VariantOptionQualifier(parcel.readString(), parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VariantOptionQualifier[] newArray(int i11) {
            return new VariantOptionQualifier[i11];
        }
    }

    public VariantOptionQualifier() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ VariantOptionQualifier copy$default(VariantOptionQualifier variantOptionQualifier, String str, ImageResource imageResource, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = variantOptionQualifier.code;
        }
        if ((i11 & 2) != 0) {
            imageResource = variantOptionQualifier.image;
        }
        if ((i11 & 4) != 0) {
            str2 = variantOptionQualifier.name;
        }
        if ((i11 & 8) != 0) {
            str3 = variantOptionQualifier.qualifier;
        }
        if ((i11 & 16) != 0) {
            str4 = variantOptionQualifier.value;
        }
        String str5 = str4;
        String str6 = str2;
        return variantOptionQualifier.copy(str, imageResource, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageResource getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQualifier() {
        return this.qualifier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final VariantOptionQualifier copy(String code, ImageResource image, String name, String qualifier, String value) {
        return new VariantOptionQualifier(code, image, name, qualifier, value);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VariantOptionQualifier)) {
            return false;
        }
        VariantOptionQualifier variantOptionQualifier = (VariantOptionQualifier) other;
        return s.e(this.code, variantOptionQualifier.code) && s.e(this.image, variantOptionQualifier.image) && s.e(this.name, variantOptionQualifier.name) && s.e(this.qualifier, variantOptionQualifier.qualifier) && s.e(this.value, variantOptionQualifier.value);
    }

    public final String getCode() {
        return this.code;
    }

    public final ImageResource getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final String getQualifier() {
        return this.qualifier;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ImageResource imageResource = this.image;
        int iHashCode2 = (iHashCode + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.qualifier;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "VariantOptionQualifier(code=" + this.code + ", image=" + this.image + ", name=" + this.name + ", qualifier=" + this.qualifier + ", value=" + this.value + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        ImageResource imageResource = this.image;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        dest.writeString(this.qualifier);
        dest.writeString(this.value);
    }

    public VariantOptionQualifier(String str, ImageResource imageResource, String str2, String str3, String str4) {
        this.code = str;
        this.image = imageResource;
        this.name = str2;
        this.qualifier = str3;
        this.value = str4;
    }

    public /* synthetic */ VariantOptionQualifier(String str, ImageResource imageResource, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : imageResource, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4);
    }
}
