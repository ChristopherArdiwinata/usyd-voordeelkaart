package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.ContentSuggestion;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Autocomplete.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0002\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b&\u0010%J\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010!J\u0018\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010!J¬\u0001\u0010.\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00022\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b3\u0010\u001fJ\u001a\u00106\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b6\u00107R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b9\u0010!R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00108\u001a\u0004\b:\u0010!R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b;\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010<\u001a\u0004\b=\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b>\u0010%R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b?\u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bA\u0010)R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\bC\u0010+R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00108\u001a\u0004\bD\u0010!R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00108\u001a\u0004\bE\u0010!¨\u0006F"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Autocomplete;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/product/AutosuggestionBrand;", "brands", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "categories", "Lcom/ovolab/asw/consumer2/network/model/ContentSuggestion;", "contentSuggestions", "", "excludedFromSearch", "hasResults", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "products", "", "productsTotalNumberOfResults", "Lcom/ovolab/asw/consumer2/network/model/product/StaticSuggestion;", "staticSuggestion", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "stores", "Lcom/ovolab/asw/consumer2/network/model/product/AutocompleteSuggestion;", "suggestions", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/StaticSuggestion;Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "()Lcom/ovolab/asw/consumer2/network/model/product/StaticSuggestion;", "component9", "component10", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/StaticSuggestion;Ljava/util/List;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/product/Autocomplete;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBrands", "getCategories", "getContentSuggestions", "Ljava/lang/Boolean;", "getExcludedFromSearch", "getHasResults", "getProducts", "Ljava/lang/Integer;", "getProductsTotalNumberOfResults", "Lcom/ovolab/asw/consumer2/network/model/product/StaticSuggestion;", "getStaticSuggestion", "getStores", "getSuggestions", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Autocomplete implements Parcelable {
    public static final Parcelable.Creator<Autocomplete> CREATOR = new Creator();

    @SerializedName("brands")
    private final List<AutosuggestionBrand> brands;

    @SerializedName("categories")
    private final List<Category> categories;

    @SerializedName("contentSuggestions")
    private final List<ContentSuggestion> contentSuggestions;

    @SerializedName("excludedFromSearch")
    private final Boolean excludedFromSearch;

    @SerializedName("hasResults")
    private final Boolean hasResults;

    @SerializedName("products")
    private final List<Product> products;

    @SerializedName("productsTotalNumberOfResults")
    private final Integer productsTotalNumberOfResults;

    @SerializedName("staticSuggestion")
    private final StaticSuggestion staticSuggestion;

    @SerializedName("stores")
    private final List<StoreStock> stores;

    @SerializedName("suggestions")
    private final List<AutocompleteSuggestion> suggestions;

    /* JADX INFO: compiled from: Autocomplete.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Autocomplete> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Autocomplete createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            ArrayList arrayList5;
            s.i(parcel, "parcel");
            ArrayList arrayList6 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList7.add(AutosuggestionBrand.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList7;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList8 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList8.add(Category.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList8;
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i15 = parcel.readInt();
                ArrayList arrayList9 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList9.add(ContentSuggestion.CREATOR.createFromParcel(parcel));
                }
                arrayList3 = arrayList9;
            }
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int i17 = parcel.readInt();
                ArrayList arrayList10 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList10.add(Product.CREATOR.createFromParcel(parcel));
                }
                arrayList4 = arrayList10;
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            StaticSuggestion staticSuggestionCreateFromParcel = parcel.readInt() == 0 ? null : StaticSuggestion.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList5 = null;
            } else {
                int i19 = parcel.readInt();
                ArrayList arrayList11 = new ArrayList(i19);
                for (int i21 = 0; i21 != i19; i21++) {
                    arrayList11.add(StoreStock.CREATOR.createFromParcel(parcel));
                }
                arrayList5 = arrayList11;
            }
            if (parcel.readInt() != 0) {
                int i22 = parcel.readInt();
                arrayList6 = new ArrayList(i22);
                for (int i23 = 0; i23 != i22; i23++) {
                    arrayList6.add(AutocompleteSuggestion.CREATOR.createFromParcel(parcel));
                }
            }
            return new Autocomplete(arrayList, arrayList2, arrayList3, boolValueOf, boolValueOf2, arrayList4, numValueOf, staticSuggestionCreateFromParcel, arrayList5, arrayList6);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Autocomplete[] newArray(int i11) {
            return new Autocomplete[i11];
        }
    }

    public Autocomplete(List<AutosuggestionBrand> list, List<Category> list2, List<ContentSuggestion> list3, Boolean bool, Boolean bool2, List<Product> list4, Integer num, StaticSuggestion staticSuggestion, List<StoreStock> list5, List<AutocompleteSuggestion> list6) {
        this.brands = list;
        this.categories = list2;
        this.contentSuggestions = list3;
        this.excludedFromSearch = bool;
        this.hasResults = bool2;
        this.products = list4;
        this.productsTotalNumberOfResults = num;
        this.staticSuggestion = staticSuggestion;
        this.stores = list5;
        this.suggestions = list6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Autocomplete copy$default(Autocomplete autocomplete, List list, List list2, List list3, Boolean bool, Boolean bool2, List list4, Integer num, StaticSuggestion staticSuggestion, List list5, List list6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = autocomplete.brands;
        }
        if ((i11 & 2) != 0) {
            list2 = autocomplete.categories;
        }
        if ((i11 & 4) != 0) {
            list3 = autocomplete.contentSuggestions;
        }
        if ((i11 & 8) != 0) {
            bool = autocomplete.excludedFromSearch;
        }
        if ((i11 & 16) != 0) {
            bool2 = autocomplete.hasResults;
        }
        if ((i11 & 32) != 0) {
            list4 = autocomplete.products;
        }
        if ((i11 & 64) != 0) {
            num = autocomplete.productsTotalNumberOfResults;
        }
        if ((i11 & 128) != 0) {
            staticSuggestion = autocomplete.staticSuggestion;
        }
        if ((i11 & 256) != 0) {
            list5 = autocomplete.stores;
        }
        if ((i11 & 512) != 0) {
            list6 = autocomplete.suggestions;
        }
        List list7 = list5;
        List list8 = list6;
        Integer num2 = num;
        StaticSuggestion staticSuggestion2 = staticSuggestion;
        Boolean bool3 = bool2;
        List list9 = list4;
        return autocomplete.copy(list, list2, list3, bool, bool3, list9, num2, staticSuggestion2, list7, list8);
    }

    public final List<AutosuggestionBrand> component1() {
        return this.brands;
    }

    public final List<AutocompleteSuggestion> component10() {
        return this.suggestions;
    }

    public final List<Category> component2() {
        return this.categories;
    }

    public final List<ContentSuggestion> component3() {
        return this.contentSuggestions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getExcludedFromSearch() {
        return this.excludedFromSearch;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getHasResults() {
        return this.hasResults;
    }

    public final List<Product> component6() {
        return this.products;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getProductsTotalNumberOfResults() {
        return this.productsTotalNumberOfResults;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final StaticSuggestion getStaticSuggestion() {
        return this.staticSuggestion;
    }

    public final List<StoreStock> component9() {
        return this.stores;
    }

    public final Autocomplete copy(List<AutosuggestionBrand> brands, List<Category> categories, List<ContentSuggestion> contentSuggestions, Boolean excludedFromSearch, Boolean hasResults, List<Product> products, Integer productsTotalNumberOfResults, StaticSuggestion staticSuggestion, List<StoreStock> stores, List<AutocompleteSuggestion> suggestions) {
        return new Autocomplete(brands, categories, contentSuggestions, excludedFromSearch, hasResults, products, productsTotalNumberOfResults, staticSuggestion, stores, suggestions);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Autocomplete)) {
            return false;
        }
        Autocomplete autocomplete = (Autocomplete) other;
        return s.e(this.brands, autocomplete.brands) && s.e(this.categories, autocomplete.categories) && s.e(this.contentSuggestions, autocomplete.contentSuggestions) && s.e(this.excludedFromSearch, autocomplete.excludedFromSearch) && s.e(this.hasResults, autocomplete.hasResults) && s.e(this.products, autocomplete.products) && s.e(this.productsTotalNumberOfResults, autocomplete.productsTotalNumberOfResults) && s.e(this.staticSuggestion, autocomplete.staticSuggestion) && s.e(this.stores, autocomplete.stores) && s.e(this.suggestions, autocomplete.suggestions);
    }

    public final List<AutosuggestionBrand> getBrands() {
        return this.brands;
    }

    public final List<Category> getCategories() {
        return this.categories;
    }

    public final List<ContentSuggestion> getContentSuggestions() {
        return this.contentSuggestions;
    }

    public final Boolean getExcludedFromSearch() {
        return this.excludedFromSearch;
    }

    public final Boolean getHasResults() {
        return this.hasResults;
    }

    public final List<Product> getProducts() {
        return this.products;
    }

    public final Integer getProductsTotalNumberOfResults() {
        return this.productsTotalNumberOfResults;
    }

    public final StaticSuggestion getStaticSuggestion() {
        return this.staticSuggestion;
    }

    public final List<StoreStock> getStores() {
        return this.stores;
    }

    public final List<AutocompleteSuggestion> getSuggestions() {
        return this.suggestions;
    }

    public int hashCode() {
        List<AutosuggestionBrand> list = this.brands;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Category> list2 = this.categories;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ContentSuggestion> list3 = this.contentSuggestions;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.excludedFromSearch;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasResults;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<Product> list4 = this.products;
        int iHashCode6 = (iHashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num = this.productsTotalNumberOfResults;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        StaticSuggestion staticSuggestion = this.staticSuggestion;
        int iHashCode8 = (iHashCode7 + (staticSuggestion == null ? 0 : staticSuggestion.hashCode())) * 31;
        List<StoreStock> list5 = this.stores;
        int iHashCode9 = (iHashCode8 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<AutocompleteSuggestion> list6 = this.suggestions;
        return iHashCode9 + (list6 != null ? list6.hashCode() : 0);
    }

    public String toString() {
        return "Autocomplete(brands=" + this.brands + ", categories=" + this.categories + ", contentSuggestions=" + this.contentSuggestions + ", excludedFromSearch=" + this.excludedFromSearch + ", hasResults=" + this.hasResults + ", products=" + this.products + ", productsTotalNumberOfResults=" + this.productsTotalNumberOfResults + ", staticSuggestion=" + this.staticSuggestion + ", stores=" + this.stores + ", suggestions=" + this.suggestions + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<AutosuggestionBrand> list = this.brands;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AutosuggestionBrand> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<Category> list2 = this.categories;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Category> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<ContentSuggestion> list3 = this.contentSuggestions;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<ContentSuggestion> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool = this.excludedFromSearch;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.hasResults;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        List<Product> list4 = this.products;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<Product> it4 = list4.iterator();
            while (it4.hasNext()) {
                it4.next().writeToParcel(dest, flags);
            }
        }
        Integer num = this.productsTotalNumberOfResults;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        StaticSuggestion staticSuggestion = this.staticSuggestion;
        if (staticSuggestion == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            staticSuggestion.writeToParcel(dest, flags);
        }
        List<StoreStock> list5 = this.stores;
        if (list5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list5.size());
            Iterator<StoreStock> it5 = list5.iterator();
            while (it5.hasNext()) {
                it5.next().writeToParcel(dest, flags);
            }
        }
        List<AutocompleteSuggestion> list6 = this.suggestions;
        if (list6 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list6.size());
        Iterator<AutocompleteSuggestion> it6 = list6.iterator();
        while (it6.hasNext()) {
            it6.next().writeToParcel(dest, flags);
        }
    }
}
