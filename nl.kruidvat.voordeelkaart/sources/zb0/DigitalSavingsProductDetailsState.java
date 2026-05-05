package zb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: zb0.u1, reason: from toString */
/* JADX INFO: compiled from: DigitalSavingsUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lzb0/u1;", "", "", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "products", "<init>", "(Ljava/util/Map;)V", "a", "(Ljava/util/Map;)Lzb0/u1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DigitalSavingsProductDetailsState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, Product> products;

    /* JADX WARN: Multi-variable type inference failed */
    public DigitalSavingsProductDetailsState() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final DigitalSavingsProductDetailsState a(Map<String, Product> products) {
        kotlin.jvm.internal.s.i(products, "products");
        return new DigitalSavingsProductDetailsState(products);
    }

    public final Map<String, Product> b() {
        return this.products;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DigitalSavingsProductDetailsState) && kotlin.jvm.internal.s.e(this.products, ((DigitalSavingsProductDetailsState) other).products);
    }

    public int hashCode() {
        return this.products.hashCode();
    }

    public String toString() {
        return "DigitalSavingsProductDetailsState(products=" + this.products + ")";
    }

    public DigitalSavingsProductDetailsState(Map<String, Product> products) {
        kotlin.jvm.internal.s.i(products, "products");
        this.products = products;
    }

    public /* synthetic */ DigitalSavingsProductDetailsState(Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? kotlin.collections.r0.i() : map);
    }
}
