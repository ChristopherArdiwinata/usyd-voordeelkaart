package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.ProductSearch;
import kotlin.Metadata;

/* JADX INFO: renamed from: na0.a0, reason: from toString */
/* JADX INFO: compiled from: ProductsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lna0/a0;", "", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "productSearch", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "()Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductSearchResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final ProductSearch productSearch;

    public ProductSearchResult(ProductSearch productSearch) {
        kotlin.jvm.internal.s.i(productSearch, "productSearch");
        this.productSearch = productSearch;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ProductSearch getProductSearch() {
        return this.productSearch;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProductSearchResult) && kotlin.jvm.internal.s.e(this.productSearch, ((ProductSearchResult) other).productSearch);
    }

    public int hashCode() {
        return this.productSearch.hashCode();
    }

    public String toString() {
        return "ProductSearchResult(productSearch=" + this.productSearch + ")";
    }
}
