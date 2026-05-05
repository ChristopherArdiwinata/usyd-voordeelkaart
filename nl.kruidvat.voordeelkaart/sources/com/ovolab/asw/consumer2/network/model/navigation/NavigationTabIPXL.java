package com.ovolab.asw.consumer2.network.model.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: NavigationTabIPXL.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ$\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b#\u0010$Jf\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u001bJ\u0010\u0010(\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b(\u0010\u0019J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b2\u0010\u001eR.\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u0010$¨\u00069"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTabIPXL;", "Landroid/os/Parcelable;", "", OTUXParamsKeys.OT_UX_TITLE, "type", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "navigation", "", "", "Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "brands", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;", "search", "Lcom/ovolab/asw/consumer2/network/model/navigation/GandalfNavigationPage;", "gandalf", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/util/Map;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;Lcom/ovolab/asw/consumer2/network/model/navigation/GandalfNavigationPage;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "component4", "()Ljava/util/Map;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;", "component6", "()Lcom/ovolab/asw/consumer2/network/model/navigation/GandalfNavigationPage;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/util/Map;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;Lcom/ovolab/asw/consumer2/network/model/navigation/GandalfNavigationPage;)Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTabIPXL;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getType", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "getNavigation", "Ljava/util/Map;", "getBrands", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationSearch;", "getSearch", "Lcom/ovolab/asw/consumer2/network/model/navigation/GandalfNavigationPage;", "getGandalf", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class NavigationTabIPXL implements Parcelable {
    public static final Parcelable.Creator<NavigationTabIPXL> CREATOR = new Creator();

    @SerializedName("brands")
    private final Map<String, List<MasterBrand>> brands;

    @SerializedName("gandalf")
    private final GandalfNavigationPage gandalf;

    @SerializedName("navigation")
    private final NavigationCategoryHierarchy navigation;

    @SerializedName("search")
    private final NavigationSearch search;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: NavigationTabIPXL.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<NavigationTabIPXL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigationTabIPXL createFromParcel(Parcel parcel) {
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
                        arrayList.add(MasterBrand.CREATOR.createFromParcel(parcel));
                    }
                    linkedHashMap.put(string3, arrayList);
                }
            }
            return new NavigationTabIPXL(string, string2, navigationCategoryHierarchyCreateFromParcel, linkedHashMap, parcel.readInt() == 0 ? null : NavigationSearch.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? GandalfNavigationPage.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigationTabIPXL[] newArray(int i11) {
            return new NavigationTabIPXL[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationTabIPXL(String title, String type, NavigationCategoryHierarchy navigationCategoryHierarchy, Map<String, ? extends List<MasterBrand>> map, NavigationSearch navigationSearch, GandalfNavigationPage gandalfNavigationPage) {
        s.i(title, "title");
        s.i(type, "type");
        this.title = title;
        this.type = type;
        this.navigation = navigationCategoryHierarchy;
        this.brands = map;
        this.search = navigationSearch;
        this.gandalf = gandalfNavigationPage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigationTabIPXL copy$default(NavigationTabIPXL navigationTabIPXL, String str, String str2, NavigationCategoryHierarchy navigationCategoryHierarchy, Map map, NavigationSearch navigationSearch, GandalfNavigationPage gandalfNavigationPage, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = navigationTabIPXL.title;
        }
        if ((i11 & 2) != 0) {
            str2 = navigationTabIPXL.type;
        }
        if ((i11 & 4) != 0) {
            navigationCategoryHierarchy = navigationTabIPXL.navigation;
        }
        if ((i11 & 8) != 0) {
            map = navigationTabIPXL.brands;
        }
        if ((i11 & 16) != 0) {
            navigationSearch = navigationTabIPXL.search;
        }
        if ((i11 & 32) != 0) {
            gandalfNavigationPage = navigationTabIPXL.gandalf;
        }
        NavigationSearch navigationSearch2 = navigationSearch;
        GandalfNavigationPage gandalfNavigationPage2 = gandalfNavigationPage;
        return navigationTabIPXL.copy(str, str2, navigationCategoryHierarchy, map, navigationSearch2, gandalfNavigationPage2);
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

    public final Map<String, List<MasterBrand>> component4() {
        return this.brands;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NavigationSearch getSearch() {
        return this.search;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GandalfNavigationPage getGandalf() {
        return this.gandalf;
    }

    public final NavigationTabIPXL copy(String title, String type, NavigationCategoryHierarchy navigation, Map<String, ? extends List<MasterBrand>> brands, NavigationSearch search, GandalfNavigationPage gandalf) {
        s.i(title, "title");
        s.i(type, "type");
        return new NavigationTabIPXL(title, type, navigation, brands, search, gandalf);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationTabIPXL)) {
            return false;
        }
        NavigationTabIPXL navigationTabIPXL = (NavigationTabIPXL) other;
        return s.e(this.title, navigationTabIPXL.title) && s.e(this.type, navigationTabIPXL.type) && s.e(this.navigation, navigationTabIPXL.navigation) && s.e(this.brands, navigationTabIPXL.brands) && s.e(this.search, navigationTabIPXL.search) && s.e(this.gandalf, navigationTabIPXL.gandalf);
    }

    public final Map<String, List<MasterBrand>> getBrands() {
        return this.brands;
    }

    public final GandalfNavigationPage getGandalf() {
        return this.gandalf;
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
        Map<String, List<MasterBrand>> map = this.brands;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        NavigationSearch navigationSearch = this.search;
        int iHashCode4 = (iHashCode3 + (navigationSearch == null ? 0 : navigationSearch.hashCode())) * 31;
        GandalfNavigationPage gandalfNavigationPage = this.gandalf;
        return iHashCode4 + (gandalfNavigationPage != null ? gandalfNavigationPage.hashCode() : 0);
    }

    public String toString() {
        return "NavigationTabIPXL(title=" + this.title + ", type=" + this.type + ", navigation=" + this.navigation + ", brands=" + this.brands + ", search=" + this.search + ", gandalf=" + this.gandalf + ')';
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
        Map<String, List<MasterBrand>> map = this.brands;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, List<MasterBrand>> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                List<MasterBrand> value = entry.getValue();
                dest.writeInt(value.size());
                Iterator<MasterBrand> it = value.iterator();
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
        GandalfNavigationPage gandalfNavigationPage = this.gandalf;
        if (gandalfNavigationPage == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gandalfNavigationPage.writeToParcel(dest, flags);
        }
    }
}
