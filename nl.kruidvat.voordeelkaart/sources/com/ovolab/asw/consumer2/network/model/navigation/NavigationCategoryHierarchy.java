package com.ovolab.asw.consumer2.network.model.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: NavigationCategoryHierarchy.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001cJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001cJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001cJ¬\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u001cJ\u0010\u0010,\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b,\u0010\u001aJ\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b7\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b8\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b9\u0010\u001cR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b;\u0010$R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b<\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b=\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b>\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b?\u0010\u001c¨\u0006@"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "Landroid/os/Parcelable;", "", "id", "image", "headerImage", "color", "name", "categoryCode", "url", "", "subcategories", "subsections", "featuredProductCode", OTUXParamsKeys.OT_UX_WIDTH, "criteoCategory", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getImage", "getHeaderImage", "getColor", "getName", "getCategoryCode", "getUrl", "Ljava/util/List;", "getSubcategories", "getSubsections", "getFeaturedProductCode", "getWidth", "getCriteoCategory", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class NavigationCategoryHierarchy implements Parcelable {
    public static final Parcelable.Creator<NavigationCategoryHierarchy> CREATOR = new Creator();

    @SerializedName("categoryCode")
    private final String categoryCode;

    @SerializedName("color")
    private final String color;

    @SerializedName("criteoCategory")
    private final String criteoCategory;

    @SerializedName("product")
    private final String featuredProductCode;

    @SerializedName("headerImage")
    private final String headerImage;

    @SerializedName("id")
    private final String id;

    @SerializedName("image")
    private final String image;

    @SerializedName("name")
    private final String name;

    @SerializedName("subcategories")
    private final List<NavigationCategoryHierarchy> subcategories;

    @SerializedName("subsections")
    private final List<NavigationCategoryHierarchy> subsections;

    @SerializedName("url")
    private final String url;

    @SerializedName(OTUXParamsKeys.OT_UX_WIDTH)
    private final String width;

    /* JADX INFO: compiled from: NavigationCategoryHierarchy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<NavigationCategoryHierarchy> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigationCategoryHierarchy createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(NavigationCategoryHierarchy.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(NavigationCategoryHierarchy.CREATOR.createFromParcel(parcel));
                }
            }
            return new NavigationCategoryHierarchy(string, string2, string3, string4, string5, string6, string7, arrayList, arrayList2, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigationCategoryHierarchy[] newArray(int i11) {
            return new NavigationCategoryHierarchy[i11];
        }
    }

    public NavigationCategoryHierarchy() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigationCategoryHierarchy copy$default(NavigationCategoryHierarchy navigationCategoryHierarchy, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, String str8, String str9, String str10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = navigationCategoryHierarchy.id;
        }
        if ((i11 & 2) != 0) {
            str2 = navigationCategoryHierarchy.image;
        }
        if ((i11 & 4) != 0) {
            str3 = navigationCategoryHierarchy.headerImage;
        }
        if ((i11 & 8) != 0) {
            str4 = navigationCategoryHierarchy.color;
        }
        if ((i11 & 16) != 0) {
            str5 = navigationCategoryHierarchy.name;
        }
        if ((i11 & 32) != 0) {
            str6 = navigationCategoryHierarchy.categoryCode;
        }
        if ((i11 & 64) != 0) {
            str7 = navigationCategoryHierarchy.url;
        }
        if ((i11 & 128) != 0) {
            list = navigationCategoryHierarchy.subcategories;
        }
        if ((i11 & 256) != 0) {
            list2 = navigationCategoryHierarchy.subsections;
        }
        if ((i11 & 512) != 0) {
            str8 = navigationCategoryHierarchy.featuredProductCode;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            str9 = navigationCategoryHierarchy.width;
        }
        if ((i11 & 2048) != 0) {
            str10 = navigationCategoryHierarchy.criteoCategory;
        }
        String str11 = str9;
        String str12 = str10;
        List list3 = list2;
        String str13 = str8;
        String str14 = str7;
        List list4 = list;
        String str15 = str5;
        String str16 = str6;
        return navigationCategoryHierarchy.copy(str, str2, str3, str4, str15, str16, str14, list4, list3, str13, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFeaturedProductCode() {
        return this.featuredProductCode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCriteoCategory() {
        return this.criteoCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final List<NavigationCategoryHierarchy> component8() {
        return this.subcategories;
    }

    public final List<NavigationCategoryHierarchy> component9() {
        return this.subsections;
    }

    public final NavigationCategoryHierarchy copy(String id2, String image, String headerImage, String color, String name, String categoryCode, String url, List<NavigationCategoryHierarchy> subcategories, List<NavigationCategoryHierarchy> subsections, String featuredProductCode, String width, String criteoCategory) {
        return new NavigationCategoryHierarchy(id2, image, headerImage, color, name, categoryCode, url, subcategories, subsections, featuredProductCode, width, criteoCategory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationCategoryHierarchy)) {
            return false;
        }
        NavigationCategoryHierarchy navigationCategoryHierarchy = (NavigationCategoryHierarchy) other;
        return s.e(this.id, navigationCategoryHierarchy.id) && s.e(this.image, navigationCategoryHierarchy.image) && s.e(this.headerImage, navigationCategoryHierarchy.headerImage) && s.e(this.color, navigationCategoryHierarchy.color) && s.e(this.name, navigationCategoryHierarchy.name) && s.e(this.categoryCode, navigationCategoryHierarchy.categoryCode) && s.e(this.url, navigationCategoryHierarchy.url) && s.e(this.subcategories, navigationCategoryHierarchy.subcategories) && s.e(this.subsections, navigationCategoryHierarchy.subsections) && s.e(this.featuredProductCode, navigationCategoryHierarchy.featuredProductCode) && s.e(this.width, navigationCategoryHierarchy.width) && s.e(this.criteoCategory, navigationCategoryHierarchy.criteoCategory);
    }

    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getCriteoCategory() {
        return this.criteoCategory;
    }

    public final String getFeaturedProductCode() {
        return this.featuredProductCode;
    }

    public final String getHeaderImage() {
        return this.headerImage;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final List<NavigationCategoryHierarchy> getSubcategories() {
        return this.subcategories;
    }

    public final List<NavigationCategoryHierarchy> getSubsections() {
        return this.subsections;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.image;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headerImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.color;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.categoryCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.url;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<NavigationCategoryHierarchy> list = this.subcategories;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<NavigationCategoryHierarchy> list2 = this.subsections;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str8 = this.featuredProductCode;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.width;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.criteoCategory;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "NavigationCategoryHierarchy(id=" + this.id + ", image=" + this.image + ", headerImage=" + this.headerImage + ", color=" + this.color + ", name=" + this.name + ", categoryCode=" + this.categoryCode + ", url=" + this.url + ", subcategories=" + this.subcategories + ", subsections=" + this.subsections + ", featuredProductCode=" + this.featuredProductCode + ", width=" + this.width + ", criteoCategory=" + this.criteoCategory + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.image);
        dest.writeString(this.headerImage);
        dest.writeString(this.color);
        dest.writeString(this.name);
        dest.writeString(this.categoryCode);
        dest.writeString(this.url);
        List<NavigationCategoryHierarchy> list = this.subcategories;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<NavigationCategoryHierarchy> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<NavigationCategoryHierarchy> list2 = this.subsections;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<NavigationCategoryHierarchy> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.featuredProductCode);
        dest.writeString(this.width);
        dest.writeString(this.criteoCategory);
    }

    public NavigationCategoryHierarchy(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<NavigationCategoryHierarchy> list, List<NavigationCategoryHierarchy> list2, String str8, String str9, String str10) {
        this.id = str;
        this.image = str2;
        this.headerImage = str3;
        this.color = str4;
        this.name = str5;
        this.categoryCode = str6;
        this.url = str7;
        this.subcategories = list;
        this.subsections = list2;
        this.featuredProductCode = str8;
        this.width = str9;
        this.criteoCategory = str10;
    }

    public /* synthetic */ NavigationCategoryHierarchy(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, String str8, String str9, String str10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : list, (i11 & 256) != 0 ? null : list2, (i11 & 512) != 0 ? null : str8, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str9, (i11 & 2048) != 0 ? null : str10);
    }
}
