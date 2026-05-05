package v80;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductRemovedFromCartEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, d2 = {"Lv80/e;", "Lh80/a;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "quantity", "index", "Lg80/c;", "itemListId", "Ljd0/g;", "viewType", "", "isSponsored", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILjava/lang/Integer;Lg80/c;Ljd0/g;Ljava/lang/Boolean;)V", "b", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "c", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "I", "d", "()I", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "e", "Lg80/c;", "()Lg80/c;", "f", "Ljd0/g;", "()Ljd0/g;", "g", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Product product;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int quantity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Integer index;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final g80.c itemListId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final jd0.g viewType;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Boolean isSponsored;

    public e(Product product, int i11, Integer num, g80.c cVar, jd0.g gVar, Boolean bool) {
        s.i(product, "product");
        this.product = product;
        this.quantity = i11;
        this.index = num;
        this.itemListId = cVar;
        this.viewType = gVar;
        this.isSponsored = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final g80.c getItemListId() {
        return this.itemListId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final jd0.g getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIsSponsored() {
        return this.isSponsored;
    }

    public /* synthetic */ e(Product product, int i11, Integer num, g80.c cVar, jd0.g gVar, Boolean bool, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(product, i11, num, cVar, (i12 & 16) != 0 ? null : gVar, (i12 & 32) != 0 ? null : bool);
    }
}
