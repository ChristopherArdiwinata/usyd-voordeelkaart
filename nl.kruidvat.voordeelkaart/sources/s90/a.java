package s90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import g80.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;

/* JADX INFO: compiled from: FirebaseProductAddAllToCartEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ls90/a;", "Lf90/a;", "", "Ls90/a$a;", "products", "", "itemListName", "itemListId", "eventLabel", "", "isSponsored", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Ljava/util/List;", "c", "Ljava/lang/String;", "d", "e", "f", "Ljava/lang/Boolean;", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<Item> products;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String itemListName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String itemListId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String eventLabel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Boolean isSponsored;

    /* JADX INFO: renamed from: s90.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: FirebaseProductAddAllToCartEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Ls90/a$a;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "quantity", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "b", "I", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(List<Item> products, String str, String itemListId, String str2, Boolean bool) {
        super("add_to_cart");
        s.i(products, "products");
        s.i(itemListId, "itemListId");
        this.products = products;
        this.itemListName = str;
        this.itemListId = itemListId;
        this.eventLabel = str2;
        this.isSponsored = bool;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        List<Item> list = this.products;
        ArrayList arrayList = new ArrayList(u.y(list, 10));
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            Item item = (Item) obj;
            Product product = item.getProduct();
            int quantity = item.getQuantity();
            String str = this.itemListName;
            String str2 = this.itemListId;
            String str3 = this.eventLabel;
            arrayList.add(f90.b.c(product, Integer.valueOf(quantity), Integer.valueOf(i11), this.isSponsored, str, str2, str3));
            i11 = i12;
        }
        return r0.f(z.a("items", new a.List(arrayList)));
    }
}
