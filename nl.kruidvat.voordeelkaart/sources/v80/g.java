package v80;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductViewedEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lv80/g;", "Lh80/a;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "index", "quantity", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Ljava/lang/Integer;)V", "b", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "a", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "c", "Ljava/lang/Integer;", "getIndex", "()Ljava/lang/Integer;", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Product product;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Integer index;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Integer quantity;

    public g(Product product, Integer num, Integer num2) {
        s.i(product, "product");
        this.product = product;
        this.index = num;
        this.quantity = num2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }
}
