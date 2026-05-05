package v80;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductsAddAllToCartEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"Lv80/h;", "Lh80/a;", "", "Lv80/h$a;", "products", "Lg80/c;", "itemListId", "Ljd0/g;", "viewType", "", "isSponsored", "<init>", "(Ljava/util/List;Lg80/c;Ljd0/g;Ljava/lang/Boolean;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "Lg80/c;", "a", "()Lg80/c;", "d", "Ljd0/g;", "()Ljd0/g;", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<Item> products;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g80.c itemListId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final jd0.g viewType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Boolean isSponsored;

    /* JADX INFO: renamed from: v80.h$a, reason: from toString */
    /* JADX INFO: compiled from: ProductsAddAllToCartEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Lv80/h$a;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "quantity", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "b", "I", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Item {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Product product;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int quantity;

        public Item(Product product, int i11) {
            s.i(product, "product");
            this.product = product;
            this.quantity = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Product getProduct() {
            return this.product;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getQuantity() {
            return this.quantity;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return s.e(this.product, item.product) && this.quantity == item.quantity;
        }

        public int hashCode() {
            return (this.product.hashCode() * 31) + Integer.hashCode(this.quantity);
        }

        public String toString() {
            return "Item(product=" + this.product + ", quantity=" + this.quantity + ")";
        }
    }

    public h(List<Item> products, g80.c itemListId, jd0.g gVar, Boolean bool) {
        s.i(products, "products");
        s.i(itemListId, "itemListId");
        this.products = products;
        this.itemListId = itemListId;
        this.viewType = gVar;
        this.isSponsored = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final g80.c getItemListId() {
        return this.itemListId;
    }

    public final List<Item> b() {
        return this.products;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final jd0.g getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getIsSponsored() {
        return this.isSponsored;
    }

    public /* synthetic */ h(List list, g80.c cVar, jd0.g gVar, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, cVar, (i11 & 4) != 0 ? null : gVar, (i11 & 8) != 0 ? null : bool);
    }
}
