package s90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import g80.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;

/* JADX INFO: compiled from: FirebaseProductViewedEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ls90/o;", "Lf90/a;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "quantity", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;)V", "", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "c", "Ljava/lang/Integer;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Product product;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Integer quantity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Product product, Integer num) {
        super("view_item");
        s.i(product, "product");
        this.product = product;
        this.quantity = num;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        return r0.f(z.a("items", new a.List(u.e(f90.b.e(this.product, this.quantity, null, null, null, null, null, 60, null)))));
    }
}
