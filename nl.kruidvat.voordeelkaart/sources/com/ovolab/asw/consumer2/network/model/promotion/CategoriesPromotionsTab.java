package com.ovolab.asw.consumer2.network.model.promotion;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CategoriesPromotionsTab.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010!Jj\u0010\"\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u001a\u0010(\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b+\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b.\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b/\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b0\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b1\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u0010!¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsTab;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;", "categories", "", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "type", "uid", "localizedUrlLink", "", "enableCategoryView", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsTab;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getCategories", "Ljava/lang/String;", "getTitle", "getSubtitle", "getType", "getUid", "getLocalizedUrlLink", "Ljava/lang/Boolean;", "getEnableCategoryView", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CategoriesPromotionsTab implements Parcelable {
    public static final Parcelable.Creator<CategoriesPromotionsTab> CREATOR = new Creator();

    @SerializedName("categories")
    private final List<CategoryPromotions> categories;

    @SerializedName("enableCategoryView")
    private final Boolean enableCategoryView;

    @SerializedName("localizedURLLink")
    private final String localizedUrlLink;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("type")
    private final String type;

    @SerializedName("uid")
    private final String uid;

    /* JADX INFO: compiled from: CategoriesPromotionsTab.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<CategoriesPromotionsTab> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CategoriesPromotionsTab createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(CategoryPromotions.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new CategoriesPromotionsTab(arrayList, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CategoriesPromotionsTab[] newArray(int i11) {
            return new CategoriesPromotionsTab[i11];
        }
    }

    public CategoriesPromotionsTab() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategoriesPromotionsTab copy$default(CategoriesPromotionsTab categoriesPromotionsTab, List list, String str, String str2, String str3, String str4, String str5, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = categoriesPromotionsTab.categories;
        }
        if ((i11 & 2) != 0) {
            str = categoriesPromotionsTab.title;
        }
        if ((i11 & 4) != 0) {
            str2 = categoriesPromotionsTab.subtitle;
        }
        if ((i11 & 8) != 0) {
            str3 = categoriesPromotionsTab.type;
        }
        if ((i11 & 16) != 0) {
            str4 = categoriesPromotionsTab.uid;
        }
        if ((i11 & 32) != 0) {
            str5 = categoriesPromotionsTab.localizedUrlLink;
        }
        if ((i11 & 64) != 0) {
            bool = categoriesPromotionsTab.enableCategoryView;
        }
        String str6 = str5;
        Boolean bool2 = bool;
        String str7 = str4;
        String str8 = str2;
        return categoriesPromotionsTab.copy(list, str, str8, str3, str7, str6, bool2);
    }

    public final List<CategoryPromotions> component1() {
        return this.categories;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLocalizedUrlLink() {
        return this.localizedUrlLink;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getEnableCategoryView() {
        return this.enableCategoryView;
    }

    public final CategoriesPromotionsTab copy(List<CategoryPromotions> categories, String title, String subtitle, String type, String uid, String localizedUrlLink, Boolean enableCategoryView) {
        return new CategoriesPromotionsTab(categories, title, subtitle, type, uid, localizedUrlLink, enableCategoryView);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoriesPromotionsTab)) {
            return false;
        }
        CategoriesPromotionsTab categoriesPromotionsTab = (CategoriesPromotionsTab) other;
        return s.e(this.categories, categoriesPromotionsTab.categories) && s.e(this.title, categoriesPromotionsTab.title) && s.e(this.subtitle, categoriesPromotionsTab.subtitle) && s.e(this.type, categoriesPromotionsTab.type) && s.e(this.uid, categoriesPromotionsTab.uid) && s.e(this.localizedUrlLink, categoriesPromotionsTab.localizedUrlLink) && s.e(this.enableCategoryView, categoriesPromotionsTab.enableCategoryView);
    }

    public final List<CategoryPromotions> getCategories() {
        return this.categories;
    }

    public final Boolean getEnableCategoryView() {
        return this.enableCategoryView;
    }

    public final String getLocalizedUrlLink() {
        return this.localizedUrlLink;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        List<CategoryPromotions> list = this.categories;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.uid;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.localizedUrlLink;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.enableCategoryView;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "CategoriesPromotionsTab(categories=" + this.categories + ", title=" + this.title + ", subtitle=" + this.subtitle + ", type=" + this.type + ", uid=" + this.uid + ", localizedUrlLink=" + this.localizedUrlLink + ", enableCategoryView=" + this.enableCategoryView + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<CategoryPromotions> list = this.categories;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CategoryPromotions> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.type);
        dest.writeString(this.uid);
        dest.writeString(this.localizedUrlLink);
        Boolean bool = this.enableCategoryView;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public CategoriesPromotionsTab(List<CategoryPromotions> list, String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this.categories = list;
        this.title = str;
        this.subtitle = str2;
        this.type = str3;
        this.uid = str4;
        this.localizedUrlLink = str5;
        this.enableCategoryView = bool;
    }

    public /* synthetic */ CategoriesPromotionsTab(List list, String str, String str2, String str3, String str4, String str5, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : bool);
    }
}
