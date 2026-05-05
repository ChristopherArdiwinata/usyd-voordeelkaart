package ld0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.ovolab.asw.consumer2.network.model.product.Facet;
import com.ovolab.asw.consumer2.network.model.product.Value;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ld0.b, reason: from toString */
/* JADX INFO: compiled from: ProductFiltersUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ¶\u0001\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b\u0003\u0010%R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010%R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b(\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b3\u00105\u001a\u0004\b0\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010$\u001a\u0004\b:\u0010%R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b;\u0010%R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b6\u0010%R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b<\u0010%R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b<\u0010'\u001a\u0004\b*\u0010)R\u0013\u0010=\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b,\u00109¨\u0006>"}, d2 = {"Lld0/b;", "", "", "isLoading", "", "Lld0/a;", "filters", "", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sorts", "", "detailFacetCode", "showResetAllButton", "showResetDetailsButton", "", "productsCount", "expandedFiltersIndexes", "Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "promoQuickFilter", "showPromoQuickFilter", "isPromoQuickFilterActive", "showBrandQuickFilter", "isBrandQuickFilterActive", "Lcom/ovolab/asw/consumer2/network/model/product/Value;", "brandValueFacets", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/Integer;ILcom/ovolab/asw/consumer2/network/model/product/Facet;ZZZZLjava/util/List;)V", "a", "(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/Integer;ILcom/ovolab/asw/consumer2/network/model/product/Facet;ZZZZLjava/util/List;)Lld0/b;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "b", "Ljava/util/List;", "g", "()Ljava/util/List;", "c", "m", "d", "Ljava/lang/String;", "e", "k", "f", "l", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "I", "i", "Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "getPromoQuickFilter", "()Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "j", "o", "n", "detailFacet", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductFiltersUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ProductFacetEntryState> filters;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<SortType> sorts;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String detailFacetCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showResetAllButton;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showResetDetailsButton;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer productsCount;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final int expandedFiltersIndexes;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final Facet promoQuickFilter;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showPromoQuickFilter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isPromoQuickFilterActive;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showBrandQuickFilter;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isBrandQuickFilterActive;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Value> brandValueFacets;

    public ProductFiltersUiState() {
        this(false, null, null, null, false, false, null, 0, null, false, false, false, false, null, 16383, null);
    }

    public final ProductFiltersUiState a(boolean isLoading, List<ProductFacetEntryState> filters, List<SortType> sorts, String detailFacetCode, boolean showResetAllButton, boolean showResetDetailsButton, Integer productsCount, int expandedFiltersIndexes, Facet promoQuickFilter, boolean showPromoQuickFilter, boolean isPromoQuickFilterActive, boolean showBrandQuickFilter, boolean isBrandQuickFilterActive, List<Value> brandValueFacets) {
        s.i(filters, "filters");
        s.i(sorts, "sorts");
        return new ProductFiltersUiState(isLoading, filters, sorts, detailFacetCode, showResetAllButton, showResetDetailsButton, productsCount, expandedFiltersIndexes, promoQuickFilter, showPromoQuickFilter, isPromoQuickFilterActive, showBrandQuickFilter, isBrandQuickFilterActive, brandValueFacets);
    }

    public final List<Value> c() {
        return this.brandValueFacets;
    }

    public final Facet d() {
        Object next;
        Iterator<T> it = this.filters.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((ProductFacetEntryState) next).getFacet().getCode(), this.detailFacetCode)) {
                break;
            }
        }
        ProductFacetEntryState productFacetEntryState = (ProductFacetEntryState) next;
        if (productFacetEntryState != null) {
            return productFacetEntryState.getFacet();
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDetailFacetCode() {
        return this.detailFacetCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductFiltersUiState)) {
            return false;
        }
        ProductFiltersUiState productFiltersUiState = (ProductFiltersUiState) other;
        return this.isLoading == productFiltersUiState.isLoading && s.e(this.filters, productFiltersUiState.filters) && s.e(this.sorts, productFiltersUiState.sorts) && s.e(this.detailFacetCode, productFiltersUiState.detailFacetCode) && this.showResetAllButton == productFiltersUiState.showResetAllButton && this.showResetDetailsButton == productFiltersUiState.showResetDetailsButton && s.e(this.productsCount, productFiltersUiState.productsCount) && this.expandedFiltersIndexes == productFiltersUiState.expandedFiltersIndexes && s.e(this.promoQuickFilter, productFiltersUiState.promoQuickFilter) && this.showPromoQuickFilter == productFiltersUiState.showPromoQuickFilter && this.isPromoQuickFilterActive == productFiltersUiState.isPromoQuickFilterActive && this.showBrandQuickFilter == productFiltersUiState.showBrandQuickFilter && this.isBrandQuickFilterActive == productFiltersUiState.isBrandQuickFilterActive && s.e(this.brandValueFacets, productFiltersUiState.brandValueFacets);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getExpandedFiltersIndexes() {
        return this.expandedFiltersIndexes;
    }

    public final List<ProductFacetEntryState> g() {
        return this.filters;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getProductsCount() {
        return this.productsCount;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isLoading) * 31) + this.filters.hashCode()) * 31) + this.sorts.hashCode()) * 31;
        String str = this.detailFacetCode;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showResetAllButton)) * 31) + Boolean.hashCode(this.showResetDetailsButton)) * 31;
        Integer num = this.productsCount;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.expandedFiltersIndexes)) * 31;
        Facet facet = this.promoQuickFilter;
        int iHashCode4 = (((((((((iHashCode3 + (facet == null ? 0 : facet.hashCode())) * 31) + Boolean.hashCode(this.showPromoQuickFilter)) * 31) + Boolean.hashCode(this.isPromoQuickFilterActive)) * 31) + Boolean.hashCode(this.showBrandQuickFilter)) * 31) + Boolean.hashCode(this.isBrandQuickFilterActive)) * 31;
        List<Value> list = this.brandValueFacets;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getShowBrandQuickFilter() {
        return this.showBrandQuickFilter;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getShowPromoQuickFilter() {
        return this.showPromoQuickFilter;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getShowResetAllButton() {
        return this.showResetAllButton;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getShowResetDetailsButton() {
        return this.showResetDetailsButton;
    }

    public final List<SortType> m() {
        return this.sorts;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIsBrandQuickFilterActive() {
        return this.isBrandQuickFilterActive;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getIsPromoQuickFilterActive() {
        return this.isPromoQuickFilterActive;
    }

    public String toString() {
        return "ProductFiltersUiState(isLoading=" + this.isLoading + ", filters=" + this.filters + ", sorts=" + this.sorts + ", detailFacetCode=" + this.detailFacetCode + ", showResetAllButton=" + this.showResetAllButton + ", showResetDetailsButton=" + this.showResetDetailsButton + ", productsCount=" + this.productsCount + ", expandedFiltersIndexes=" + this.expandedFiltersIndexes + ", promoQuickFilter=" + this.promoQuickFilter + ", showPromoQuickFilter=" + this.showPromoQuickFilter + ", isPromoQuickFilterActive=" + this.isPromoQuickFilterActive + ", showBrandQuickFilter=" + this.showBrandQuickFilter + ", isBrandQuickFilterActive=" + this.isBrandQuickFilterActive + ", brandValueFacets=" + this.brandValueFacets + ")";
    }

    public ProductFiltersUiState(boolean z11, List<ProductFacetEntryState> filters, List<SortType> sorts, String str, boolean z12, boolean z13, Integer num, int i11, Facet facet, boolean z14, boolean z15, boolean z16, boolean z17, List<Value> list) {
        s.i(filters, "filters");
        s.i(sorts, "sorts");
        this.isLoading = z11;
        this.filters = filters;
        this.sorts = sorts;
        this.detailFacetCode = str;
        this.showResetAllButton = z12;
        this.showResetDetailsButton = z13;
        this.productsCount = num;
        this.expandedFiltersIndexes = i11;
        this.promoQuickFilter = facet;
        this.showPromoQuickFilter = z14;
        this.isPromoQuickFilterActive = z15;
        this.showBrandQuickFilter = z16;
        this.isBrandQuickFilterActive = z17;
        this.brandValueFacets = list;
    }

    public /* synthetic */ ProductFiltersUiState(boolean z11, List list, List list2, String str, boolean z12, boolean z13, Integer num, int i11, Facet facet, boolean z14, boolean z15, boolean z16, boolean z17, List list3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? false : z11, (i12 & 2) != 0 ? new ArrayList() : list, (i12 & 4) != 0 ? u.n() : list2, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? false : z12, (i12 & 32) != 0 ? false : z13, (i12 & 64) != 0 ? null : num, (i12 & 128) != 0 ? 0 : i11, (i12 & 256) != 0 ? null : facet, (i12 & 512) != 0 ? false : z14, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? false : z15, (i12 & 2048) != 0 ? false : z16, (i12 & 4096) == 0 ? z17 : false, (i12 & 8192) != 0 ? null : list3);
    }
}
