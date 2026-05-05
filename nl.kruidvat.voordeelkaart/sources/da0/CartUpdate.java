package da0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;

/* JADX INFO: renamed from: da0.f, reason: from toString */
/* JADX INFO: compiled from: CartEvents.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ<\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lda0/f;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "index", "Lg80/c;", "listId", "Lda0/p;", "quantityUpdate", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Lg80/c;Lda0/p;)V", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Lg80/c;Lda0/p;)Lda0/f;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "e", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "b", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "Lg80/c;", "d", "()Lg80/c;", "Lda0/p;", "f", "()Lda0/p;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CartUpdate {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Product product;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer index;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final g80.c listId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final QuantityUpdate quantityUpdate;

    public CartUpdate(Product product, Integer num, g80.c cVar, QuantityUpdate quantityUpdate) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(quantityUpdate, "quantityUpdate");
        this.product = product;
        this.index = num;
        this.listId = cVar;
        this.quantityUpdate = quantityUpdate;
    }

    public static /* synthetic */ CartUpdate b(CartUpdate cartUpdate, Product product, Integer num, g80.c cVar, QuantityUpdate quantityUpdate, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            product = cartUpdate.product;
        }
        if ((i11 & 2) != 0) {
            num = cartUpdate.index;
        }
        if ((i11 & 4) != 0) {
            cVar = cartUpdate.listId;
        }
        if ((i11 & 8) != 0) {
            quantityUpdate = cartUpdate.quantityUpdate;
        }
        return cartUpdate.a(product, num, cVar, quantityUpdate);
    }

    public final CartUpdate a(Product product, Integer index, g80.c listId, QuantityUpdate quantityUpdate) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(quantityUpdate, "quantityUpdate");
        return new CartUpdate(product, index, listId, quantityUpdate);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final g80.c getListId() {
        return this.listId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartUpdate)) {
            return false;
        }
        CartUpdate cartUpdate = (CartUpdate) other;
        return kotlin.jvm.internal.s.e(this.product, cartUpdate.product) && kotlin.jvm.internal.s.e(this.index, cartUpdate.index) && kotlin.jvm.internal.s.e(this.listId, cartUpdate.listId) && kotlin.jvm.internal.s.e(this.quantityUpdate, cartUpdate.quantityUpdate);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final QuantityUpdate getQuantityUpdate() {
        return this.quantityUpdate;
    }

    public int hashCode() {
        int iHashCode = this.product.hashCode() * 31;
        Integer num = this.index;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        g80.c cVar = this.listId;
        return ((iHashCode2 + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.quantityUpdate.hashCode();
    }

    public String toString() {
        return "CartUpdate(product=" + this.product + ", index=" + this.index + ", listId=" + this.listId + ", quantityUpdate=" + this.quantityUpdate + ")";
    }
}
