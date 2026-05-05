package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.DeprecatedPagination;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\"J\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010$J\u0012\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0018\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\"J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\"J\u0018\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\"J\u0012\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b.\u0010$J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010$J\u0012\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b0\u0010$J¾\u0001\u00101\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00022\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b3\u0010$J\u0010\u00104\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b4\u0010 J\u001a\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b8\u00109R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010:\u001a\u0004\b;\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b=\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010>\u001a\u0004\b?\u0010&R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b@\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\bA\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010B\u001a\u0004\bC\u0010*R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010:\u001a\u0004\bD\u0010\"\"\u0004\bE\u0010FR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010:\u001a\u0004\bG\u0010\"\"\u0004\bH\u0010FR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010:\u001a\u0004\bI\u0010\"R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010<\u001a\u0004\bJ\u0010$R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010<\u001a\u0004\bK\u0010$R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010<\u001a\u0004\bL\u0010$¨\u0006M"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Breadcrumb;", "breadcrumbs", "", "catalogName", "Lcom/ovolab/asw/consumer2/network/model/product/Query;", "currentQuery", "Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "facets", "freeTextSearch", "Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "pagination", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "products", "highlightedProducts", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sorts", "keywordRedirectUrl", "categoryCode", "autoCorrectQuery", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Query;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/Query;", "component4", "component5", "component6", "()Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Query;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBreadcrumbs", "Ljava/lang/String;", "getCatalogName", "Lcom/ovolab/asw/consumer2/network/model/product/Query;", "getCurrentQuery", "getFacets", "getFreeTextSearch", "Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "getPagination", "getProducts", "setProducts", "(Ljava/util/List;)V", "getHighlightedProducts", "setHighlightedProducts", "getSorts", "getKeywordRedirectUrl", "getCategoryCode", "getAutoCorrectQuery", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductSearch implements Parcelable {
    public static final Parcelable.Creator<ProductSearch> CREATOR = new Creator();

    @SerializedName("autoCorrectQuery")
    private final String autoCorrectQuery;

    @SerializedName("breadcrumbs")
    private final List<Breadcrumb> breadcrumbs;

    @SerializedName("catalogName")
    private final String catalogName;

    @SerializedName("categoryCode")
    private final String categoryCode;

    @SerializedName("currentQuery")
    private final Query currentQuery;

    @SerializedName("facets")
    private final List<Facet> facets;

    @SerializedName("freeTextSearch")
    private final String freeTextSearch;

    @SerializedName("highlightedProducts")
    private List<Product> highlightedProducts;

    @SerializedName("keywordRedirectUrl")
    private final String keywordRedirectUrl;

    @SerializedName("pagination")
    private final DeprecatedPagination pagination;

    @SerializedName("products")
    private List<Product> products;

    @SerializedName("sorts")
    private final List<SortType> sorts;

    /* JADX INFO: compiled from: Product.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ProductSearch> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductSearch createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            s.i(parcel, "parcel");
            ArrayList arrayList5 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList6.add(Breadcrumb.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList6;
            }
            String string = parcel.readString();
            Query queryCreateFromParcel = parcel.readInt() == 0 ? null : Query.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList7.add(Facet.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList7;
            }
            String string2 = parcel.readString();
            DeprecatedPagination deprecatedPaginationCreateFromParcel = parcel.readInt() == 0 ? null : DeprecatedPagination.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i15 = parcel.readInt();
                ArrayList arrayList8 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList8.add(Product.CREATOR.createFromParcel(parcel));
                }
                arrayList3 = arrayList8;
            }
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int i17 = parcel.readInt();
                ArrayList arrayList9 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList9.add(Product.CREATOR.createFromParcel(parcel));
                }
                arrayList4 = arrayList9;
            }
            if (parcel.readInt() != 0) {
                int i19 = parcel.readInt();
                arrayList5 = new ArrayList(i19);
                for (int i21 = 0; i21 != i19; i21++) {
                    arrayList5.add(SortType.CREATOR.createFromParcel(parcel));
                }
            }
            return new ProductSearch(arrayList, string, queryCreateFromParcel, arrayList2, string2, deprecatedPaginationCreateFromParcel, arrayList3, arrayList4, arrayList5, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductSearch[] newArray(int i11) {
            return new ProductSearch[i11];
        }
    }

    public ProductSearch(List<Breadcrumb> list, String str, Query query, List<Facet> list2, String str2, DeprecatedPagination deprecatedPagination, List<Product> list3, List<Product> list4, List<SortType> list5, String str3, String str4, String str5) {
        this.breadcrumbs = list;
        this.catalogName = str;
        this.currentQuery = query;
        this.facets = list2;
        this.freeTextSearch = str2;
        this.pagination = deprecatedPagination;
        this.products = list3;
        this.highlightedProducts = list4;
        this.sorts = list5;
        this.keywordRedirectUrl = str3;
        this.categoryCode = str4;
        this.autoCorrectQuery = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductSearch copy$default(ProductSearch productSearch, List list, String str, Query query, List list2, String str2, DeprecatedPagination deprecatedPagination, List list3, List list4, List list5, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = productSearch.breadcrumbs;
        }
        if ((i11 & 2) != 0) {
            str = productSearch.catalogName;
        }
        if ((i11 & 4) != 0) {
            query = productSearch.currentQuery;
        }
        if ((i11 & 8) != 0) {
            list2 = productSearch.facets;
        }
        if ((i11 & 16) != 0) {
            str2 = productSearch.freeTextSearch;
        }
        if ((i11 & 32) != 0) {
            deprecatedPagination = productSearch.pagination;
        }
        if ((i11 & 64) != 0) {
            list3 = productSearch.products;
        }
        if ((i11 & 128) != 0) {
            list4 = productSearch.highlightedProducts;
        }
        if ((i11 & 256) != 0) {
            list5 = productSearch.sorts;
        }
        if ((i11 & 512) != 0) {
            str3 = productSearch.keywordRedirectUrl;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            str4 = productSearch.categoryCode;
        }
        if ((i11 & 2048) != 0) {
            str5 = productSearch.autoCorrectQuery;
        }
        String str6 = str4;
        String str7 = str5;
        List list6 = list5;
        String str8 = str3;
        List list7 = list3;
        List list8 = list4;
        String str9 = str2;
        DeprecatedPagination deprecatedPagination2 = deprecatedPagination;
        return productSearch.copy(list, str, query, list2, str9, deprecatedPagination2, list7, list8, list6, str8, str6, str7);
    }

    public final List<Breadcrumb> component1() {
        return this.breadcrumbs;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getKeywordRedirectUrl() {
        return this.keywordRedirectUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAutoCorrectQuery() {
        return this.autoCorrectQuery;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCatalogName() {
        return this.catalogName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Query getCurrentQuery() {
        return this.currentQuery;
    }

    public final List<Facet> component4() {
        return this.facets;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFreeTextSearch() {
        return this.freeTextSearch;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DeprecatedPagination getPagination() {
        return this.pagination;
    }

    public final List<Product> component7() {
        return this.products;
    }

    public final List<Product> component8() {
        return this.highlightedProducts;
    }

    public final List<SortType> component9() {
        return this.sorts;
    }

    public final ProductSearch copy(List<Breadcrumb> breadcrumbs, String catalogName, Query currentQuery, List<Facet> facets, String freeTextSearch, DeprecatedPagination pagination, List<Product> products, List<Product> highlightedProducts, List<SortType> sorts, String keywordRedirectUrl, String categoryCode, String autoCorrectQuery) {
        return new ProductSearch(breadcrumbs, catalogName, currentQuery, facets, freeTextSearch, pagination, products, highlightedProducts, sorts, keywordRedirectUrl, categoryCode, autoCorrectQuery);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSearch)) {
            return false;
        }
        ProductSearch productSearch = (ProductSearch) other;
        return s.e(this.breadcrumbs, productSearch.breadcrumbs) && s.e(this.catalogName, productSearch.catalogName) && s.e(this.currentQuery, productSearch.currentQuery) && s.e(this.facets, productSearch.facets) && s.e(this.freeTextSearch, productSearch.freeTextSearch) && s.e(this.pagination, productSearch.pagination) && s.e(this.products, productSearch.products) && s.e(this.highlightedProducts, productSearch.highlightedProducts) && s.e(this.sorts, productSearch.sorts) && s.e(this.keywordRedirectUrl, productSearch.keywordRedirectUrl) && s.e(this.categoryCode, productSearch.categoryCode) && s.e(this.autoCorrectQuery, productSearch.autoCorrectQuery);
    }

    public final String getAutoCorrectQuery() {
        return this.autoCorrectQuery;
    }

    public final List<Breadcrumb> getBreadcrumbs() {
        return this.breadcrumbs;
    }

    public final String getCatalogName() {
        return this.catalogName;
    }

    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final Query getCurrentQuery() {
        return this.currentQuery;
    }

    public final List<Facet> getFacets() {
        return this.facets;
    }

    public final String getFreeTextSearch() {
        return this.freeTextSearch;
    }

    public final List<Product> getHighlightedProducts() {
        return this.highlightedProducts;
    }

    public final String getKeywordRedirectUrl() {
        return this.keywordRedirectUrl;
    }

    public final DeprecatedPagination getPagination() {
        return this.pagination;
    }

    public final List<Product> getProducts() {
        return this.products;
    }

    public final List<SortType> getSorts() {
        return this.sorts;
    }

    public int hashCode() {
        List<Breadcrumb> list = this.breadcrumbs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.catalogName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Query query = this.currentQuery;
        int iHashCode3 = (iHashCode2 + (query == null ? 0 : query.hashCode())) * 31;
        List<Facet> list2 = this.facets;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.freeTextSearch;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DeprecatedPagination deprecatedPagination = this.pagination;
        int iHashCode6 = (iHashCode5 + (deprecatedPagination == null ? 0 : deprecatedPagination.hashCode())) * 31;
        List<Product> list3 = this.products;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Product> list4 = this.highlightedProducts;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<SortType> list5 = this.sorts;
        int iHashCode9 = (iHashCode8 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str3 = this.keywordRedirectUrl;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.categoryCode;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.autoCorrectQuery;
        return iHashCode11 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setHighlightedProducts(List<Product> list) {
        this.highlightedProducts = list;
    }

    public final void setProducts(List<Product> list) {
        this.products = list;
    }

    public String toString() {
        return "ProductSearch(breadcrumbs=" + this.breadcrumbs + ", catalogName=" + this.catalogName + ", currentQuery=" + this.currentQuery + ", facets=" + this.facets + ", freeTextSearch=" + this.freeTextSearch + ", pagination=" + this.pagination + ", products=" + this.products + ", highlightedProducts=" + this.highlightedProducts + ", sorts=" + this.sorts + ", keywordRedirectUrl=" + this.keywordRedirectUrl + ", categoryCode=" + this.categoryCode + ", autoCorrectQuery=" + this.autoCorrectQuery + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Breadcrumb> list = this.breadcrumbs;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Breadcrumb> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.catalogName);
        Query query = this.currentQuery;
        if (query == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            query.writeToParcel(dest, flags);
        }
        List<Facet> list2 = this.facets;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Facet> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.freeTextSearch);
        DeprecatedPagination deprecatedPagination = this.pagination;
        if (deprecatedPagination == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deprecatedPagination.writeToParcel(dest, flags);
        }
        List<Product> list3 = this.products;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<Product> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        List<Product> list4 = this.highlightedProducts;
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
        List<SortType> list5 = this.sorts;
        if (list5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list5.size());
            Iterator<SortType> it5 = list5.iterator();
            while (it5.hasNext()) {
                it5.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.keywordRedirectUrl);
        dest.writeString(this.categoryCode);
        dest.writeString(this.autoCorrectQuery);
    }
}
