package lc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import ie0.ProductUiState;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProductMappers.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Product;", "", "isSponsored", "Lsz/j;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Z)Lsz/j;", "Lie0/e0;", "b", "(Lie0/e0;)Lsz/j;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p3 {
    public static final sz.j a(Product product, boolean z11) {
        kotlin.jvm.internal.s.i(product, "<this>");
        return sz.j.INSTANCE.a(product, z11);
    }

    public static final sz.j b(ProductUiState productUiState) {
        kotlin.jvm.internal.s.i(productUiState, "<this>");
        return a(productUiState.getProduct(), productUiState.getIsSponsored());
    }
}
