package com.ovolab.asw.consumer2.network.model.page;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Brand.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0015¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/Brand;", "Landroid/os/Parcelable;", "", "code", "name", "brandUrl", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "category", "smallLogoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/catalog/Category;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/catalog/Category;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/Brand;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getName", "getBrandUrl", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "getCategory", "getSmallLogoUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Brand implements Parcelable {
    public static final Parcelable.Creator<Brand> CREATOR = new Creator();

    @SerializedName("brandUrl")
    private final String brandUrl;

    @SerializedName("category")
    private final Category category;

    @SerializedName("code")
    private final String code;

    @SerializedName("name")
    private final String name;

    @SerializedName("smallLogoUrl")
    private final String smallLogoUrl;

    /* JADX INFO: compiled from: Brand.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Brand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Brand createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new Brand(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Category.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Brand[] newArray(int i11) {
            return new Brand[i11];
        }
    }

    public Brand(String code, String name, String str, Category category, String str2) {
        s.i(code, "code");
        s.i(name, "name");
        this.code = code;
        this.name = name;
        this.brandUrl = str;
        this.category = category;
        this.smallLogoUrl = str2;
    }

    public static /* synthetic */ Brand copy$default(Brand brand, String str, String str2, String str3, Category category, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = brand.code;
        }
        if ((i11 & 2) != 0) {
            str2 = brand.name;
        }
        if ((i11 & 4) != 0) {
            str3 = brand.brandUrl;
        }
        if ((i11 & 8) != 0) {
            category = brand.category;
        }
        if ((i11 & 16) != 0) {
            str4 = brand.smallLogoUrl;
        }
        String str5 = str4;
        String str6 = str3;
        return brand.copy(str, str2, str6, category, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrandUrl() {
        return this.brandUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Category getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSmallLogoUrl() {
        return this.smallLogoUrl;
    }

    public final Brand copy(String code, String name, String brandUrl, Category category, String smallLogoUrl) {
        s.i(code, "code");
        s.i(name, "name");
        return new Brand(code, name, brandUrl, category, smallLogoUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Brand)) {
            return false;
        }
        Brand brand = (Brand) other;
        return s.e(this.code, brand.code) && s.e(this.name, brand.name) && s.e(this.brandUrl, brand.brandUrl) && s.e(this.category, brand.category) && s.e(this.smallLogoUrl, brand.smallLogoUrl);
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

    public final String getName() {
        return this.name;
    }

    public final String getSmallLogoUrl() {
        return this.smallLogoUrl;
    }

    public int hashCode() {
        int iHashCode = ((this.code.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.brandUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Category category = this.category;
        int iHashCode3 = (iHashCode2 + (category == null ? 0 : category.hashCode())) * 31;
        String str2 = this.smallLogoUrl;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Brand(code=" + this.code + ", name=" + this.name + ", brandUrl=" + this.brandUrl + ", category=" + this.category + ", smallLogoUrl=" + this.smallLogoUrl + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.name);
        dest.writeString(this.brandUrl);
        Category category = this.category;
        if (category == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            category.writeToParcel(dest, flags);
        }
        dest.writeString(this.smallLogoUrl);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Brand(String str, String str2, String str3, Category category, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        Category category2;
        str3 = (i11 & 4) != 0 ? null : str3;
        if ((i11 & 8) != 0) {
            str5 = str4;
            category2 = null;
        } else {
            str5 = str4;
            category2 = category;
        }
        this(str, str2, str3, category2, str5);
    }
}
