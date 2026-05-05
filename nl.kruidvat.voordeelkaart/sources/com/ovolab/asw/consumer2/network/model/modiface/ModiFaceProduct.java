package com.ovolab.asw.consumer2.network.model.modiface;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.product.VariantValueCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ModiFaceProduct.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b \u0010!Jj\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0019J\u0010\u0010%\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010\u001fR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010!¨\u00065"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;", "Landroid/os/Parcelable;", "", "code", "ean", "name", "shadeArray", "url", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "thumbnailImage", "", "Lcom/ovolab/asw/consumer2/network/model/product/VariantValueCategory;", "variantValuesCategory", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getEan", "getName", "getShadeArray", "getUrl", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getThumbnailImage", "Ljava/util/List;", "getVariantValuesCategory", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ModiFaceProduct implements Parcelable {
    public static final Parcelable.Creator<ModiFaceProduct> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName("ean")
    private final String ean;

    @SerializedName("name")
    private final String name;

    @SerializedName("shadeArray")
    private final String shadeArray;

    @SerializedName("thumbnailImage")
    private final ImageResource thumbnailImage;

    @SerializedName("url")
    private final String url;

    @SerializedName("variantValueCategories")
    private final List<VariantValueCategory> variantValuesCategory;

    /* JADX INFO: compiled from: ModiFaceProduct.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ModiFaceProduct> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModiFaceProduct createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            ArrayList arrayList = null;
            ImageResource imageResourceCreateFromParcel = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(VariantValueCategory.CREATOR.createFromParcel(parcel));
                }
            }
            return new ModiFaceProduct(string, string2, string3, string4, string5, imageResourceCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModiFaceProduct[] newArray(int i11) {
            return new ModiFaceProduct[i11];
        }
    }

    public ModiFaceProduct(String str, String str2, String str3, String str4, String str5, ImageResource imageResource, List<VariantValueCategory> list) {
        this.code = str;
        this.ean = str2;
        this.name = str3;
        this.shadeArray = str4;
        this.url = str5;
        this.thumbnailImage = imageResource;
        this.variantValuesCategory = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModiFaceProduct copy$default(ModiFaceProduct modiFaceProduct, String str, String str2, String str3, String str4, String str5, ImageResource imageResource, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = modiFaceProduct.code;
        }
        if ((i11 & 2) != 0) {
            str2 = modiFaceProduct.ean;
        }
        if ((i11 & 4) != 0) {
            str3 = modiFaceProduct.name;
        }
        if ((i11 & 8) != 0) {
            str4 = modiFaceProduct.shadeArray;
        }
        if ((i11 & 16) != 0) {
            str5 = modiFaceProduct.url;
        }
        if ((i11 & 32) != 0) {
            imageResource = modiFaceProduct.thumbnailImage;
        }
        if ((i11 & 64) != 0) {
            list = modiFaceProduct.variantValuesCategory;
        }
        ImageResource imageResource2 = imageResource;
        List list2 = list;
        String str6 = str5;
        String str7 = str3;
        return modiFaceProduct.copy(str, str2, str7, str4, str6, imageResource2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEan() {
        return this.ean;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShadeArray() {
        return this.shadeArray;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageResource getThumbnailImage() {
        return this.thumbnailImage;
    }

    public final List<VariantValueCategory> component7() {
        return this.variantValuesCategory;
    }

    public final ModiFaceProduct copy(String code, String ean, String name, String shadeArray, String url, ImageResource thumbnailImage, List<VariantValueCategory> variantValuesCategory) {
        return new ModiFaceProduct(code, ean, name, shadeArray, url, thumbnailImage, variantValuesCategory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModiFaceProduct)) {
            return false;
        }
        ModiFaceProduct modiFaceProduct = (ModiFaceProduct) other;
        return s.e(this.code, modiFaceProduct.code) && s.e(this.ean, modiFaceProduct.ean) && s.e(this.name, modiFaceProduct.name) && s.e(this.shadeArray, modiFaceProduct.shadeArray) && s.e(this.url, modiFaceProduct.url) && s.e(this.thumbnailImage, modiFaceProduct.thumbnailImage) && s.e(this.variantValuesCategory, modiFaceProduct.variantValuesCategory);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getEan() {
        return this.ean;
    }

    public final String getName() {
        return this.name;
    }

    public final String getShadeArray() {
        return this.shadeArray;
    }

    public final ImageResource getThumbnailImage() {
        return this.thumbnailImage;
    }

    public final String getUrl() {
        return this.url;
    }

    public final List<VariantValueCategory> getVariantValuesCategory() {
        return this.variantValuesCategory;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ean;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shadeArray;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.url;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ImageResource imageResource = this.thumbnailImage;
        int iHashCode6 = (iHashCode5 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        List<VariantValueCategory> list = this.variantValuesCategory;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ModiFaceProduct(code=" + this.code + ", ean=" + this.ean + ", name=" + this.name + ", shadeArray=" + this.shadeArray + ", url=" + this.url + ", thumbnailImage=" + this.thumbnailImage + ", variantValuesCategory=" + this.variantValuesCategory + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.ean);
        dest.writeString(this.name);
        dest.writeString(this.shadeArray);
        dest.writeString(this.url);
        ImageResource imageResource = this.thumbnailImage;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        List<VariantValueCategory> list = this.variantValuesCategory;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<VariantValueCategory> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
