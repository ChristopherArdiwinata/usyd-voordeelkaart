package ld0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Facet;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ld0.a, reason: from toString */
/* JADX INFO: compiled from: ProductFiltersUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lld0/a;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "facet", "", "breadcrumbsString", "", "showDetails", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Facet;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "b", "()Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "Ljava/lang/String;", "c", "Z", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductFacetEntryState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Facet facet;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String breadcrumbsString;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showDetails;

    public ProductFacetEntryState(Facet facet, String str, boolean z11) {
        s.i(facet, "facet");
        this.facet = facet;
        this.breadcrumbsString = str;
        this.showDetails = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBreadcrumbsString() {
        return this.breadcrumbsString;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Facet getFacet() {
        return this.facet;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getShowDetails() {
        return this.showDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductFacetEntryState)) {
            return false;
        }
        ProductFacetEntryState productFacetEntryState = (ProductFacetEntryState) other;
        return s.e(this.facet, productFacetEntryState.facet) && s.e(this.breadcrumbsString, productFacetEntryState.breadcrumbsString) && this.showDetails == productFacetEntryState.showDetails;
    }

    public int hashCode() {
        int iHashCode = this.facet.hashCode() * 31;
        String str = this.breadcrumbsString;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showDetails);
    }

    public String toString() {
        return "ProductFacetEntryState(facet=" + this.facet + ", breadcrumbsString=" + this.breadcrumbsString + ", showDetails=" + this.showDetails + ")";
    }
}
