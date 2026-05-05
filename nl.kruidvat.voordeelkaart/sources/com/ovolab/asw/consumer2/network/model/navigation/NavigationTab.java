package com.ovolab.asw.consumer2.network.model.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.catalog.BrandData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: NavigationTab.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00122\u0010\u000b\u001a.\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007j\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u0001`\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ<\u0010\u001e\u001a.\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007j\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u0001`\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b \u0010!Jr\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u000524\b\u0002\u0010\u000b\u001a.\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007j\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u0001`\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010%\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b%\u0010\u0018J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u0010\u001dRF\u0010\u000b\u001a.\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007j\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u0001`\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b3\u0010!¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "Landroid/os/Parcelable;", "", OTUXParamsKeys.OT_UX_TITLE, "type", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "navigation", "Ljava/util/LinkedHashMap;", "", "Lcom/ovolab/asw/consumer2/network/model/catalog/BrandData;", "Lkotlin/collections/LinkedHashMap;", "brands", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;", "search", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/util/LinkedHashMap;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "component4", "()Ljava/util/LinkedHashMap;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/util/LinkedHashMap;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;)Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getType", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "getNavigation", "Ljava/util/LinkedHashMap;", "getBrands", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;", "getSearch", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class NavigationTab implements Parcelable {
    public static final Parcelable.Creator<NavigationTab> CREATOR = new Creator();

    @SerializedName("brands")
    private final LinkedHashMap<String, List<BrandData>> brands;

    @SerializedName("navigation")
    private final NavigationCategoryHierarchy navigation;

    @SerializedName("search")
    private final NavigationSearch search;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: NavigationTab.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<NavigationTab> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigationTab createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            NavigationCategoryHierarchy navigationCategoryHierarchyCreateFromParcel = parcel.readInt() == 0 ? null : NavigationCategoryHierarchy.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i11 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    String string3 = parcel.readString();
                    int i13 = parcel.readInt();
                    ArrayList arrayList = new ArrayList(i13);
                    for (int i14 = 0; i14 != i13; i14++) {
                        arrayList.add(BrandData.CREATOR.createFromParcel(parcel));
                    }
                    linkedHashMap.put(string3, arrayList);
                }
            }
            return new NavigationTab(string, string2, navigationCategoryHierarchyCreateFromParcel, linkedHashMap, parcel.readInt() != 0 ? NavigationSearch.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigationTab[] newArray(int i11) {
            return new NavigationTab[i11];
        }
    }

    public NavigationTab(String title, String type, NavigationCategoryHierarchy navigationCategoryHierarchy, LinkedHashMap<String, List<BrandData>> linkedHashMap, NavigationSearch navigationSearch) {
        s.i(title, "title");
        s.i(type, "type");
        this.title = title;
        this.type = type;
        this.navigation = navigationCategoryHierarchy;
        this.brands = linkedHashMap;
        this.search = navigationSearch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigationTab copy$default(NavigationTab navigationTab, String str, String str2, NavigationCategoryHierarchy navigationCategoryHierarchy, LinkedHashMap linkedHashMap, NavigationSearch navigationSearch, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = navigationTab.title;
        }
        if ((i11 & 2) != 0) {
            str2 = navigationTab.type;
        }
        if ((i11 & 4) != 0) {
            navigationCategoryHierarchy = navigationTab.navigation;
        }
        if ((i11 & 8) != 0) {
            linkedHashMap = navigationTab.brands;
        }
        if ((i11 & 16) != 0) {
            navigationSearch = navigationTab.search;
        }
        NavigationSearch navigationSearch2 = navigationSearch;
        NavigationCategoryHierarchy navigationCategoryHierarchy2 = navigationCategoryHierarchy;
        return navigationTab.copy(str, str2, navigationCategoryHierarchy2, linkedHashMap, navigationSearch2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NavigationCategoryHierarchy getNavigation() {
        return this.navigation;
    }

    public final LinkedHashMap<String, List<BrandData>> component4() {
        return this.brands;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NavigationSearch getSearch() {
        return this.search;
    }

    public final NavigationTab copy(String title, String type, NavigationCategoryHierarchy navigation, LinkedHashMap<String, List<BrandData>> brands, NavigationSearch search) {
        s.i(title, "title");
        s.i(type, "type");
        return new NavigationTab(title, type, navigation, brands, search);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationTab)) {
            return false;
        }
        NavigationTab navigationTab = (NavigationTab) other;
        return s.e(this.title, navigationTab.title) && s.e(this.type, navigationTab.type) && s.e(this.navigation, navigationTab.navigation) && s.e(this.brands, navigationTab.brands) && s.e(this.search, navigationTab.search);
    }

    public final LinkedHashMap<String, List<BrandData>> getBrands() {
        return this.brands;
    }

    public final NavigationCategoryHierarchy getNavigation() {
        return this.navigation;
    }

    public final NavigationSearch getSearch() {
        return this.search;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.type.hashCode()) * 31;
        NavigationCategoryHierarchy navigationCategoryHierarchy = this.navigation;
        int iHashCode2 = (iHashCode + (navigationCategoryHierarchy == null ? 0 : navigationCategoryHierarchy.hashCode())) * 31;
        LinkedHashMap<String, List<BrandData>> linkedHashMap = this.brands;
        int iHashCode3 = (iHashCode2 + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31;
        NavigationSearch navigationSearch = this.search;
        return iHashCode3 + (navigationSearch != null ? navigationSearch.hashCode() : 0);
    }

    public String toString() {
        return "NavigationTab(title=" + this.title + ", type=" + this.type + ", navigation=" + this.navigation + ", brands=" + this.brands + ", search=" + this.search + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.type);
        NavigationCategoryHierarchy navigationCategoryHierarchy = this.navigation;
        if (navigationCategoryHierarchy == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            navigationCategoryHierarchy.writeToParcel(dest, flags);
        }
        LinkedHashMap<String, List<BrandData>> linkedHashMap = this.brands;
        if (linkedHashMap == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(linkedHashMap.size());
            for (Map.Entry<String, List<BrandData>> entry : linkedHashMap.entrySet()) {
                dest.writeString(entry.getKey());
                List<BrandData> value = entry.getValue();
                dest.writeInt(value.size());
                Iterator<BrandData> it = value.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, flags);
                }
            }
        }
        NavigationSearch navigationSearch = this.search;
        if (navigationSearch == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            navigationSearch.writeToParcel(dest, flags);
        }
    }
}
