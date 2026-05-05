package v80;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductRemovedFromWishlistEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, d2 = {"Lv80/f;", "Lh80/a;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "index", "Lg80/c;", "itemListId", "Ljd0/g;", "viewType", "", "isSponsored", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Lg80/c;Ljd0/g;Ljava/lang/Boolean;)V", "b", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "c", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "d", "Lg80/c;", "()Lg80/c;", "e", "Ljd0/g;", "()Ljd0/g;", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Product product;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Integer index;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final g80.c itemListId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final jd0.g viewType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Boolean isSponsored;

    public f(Product product, Integer num, g80.c cVar, jd0.g gVar, Boolean bool) {
        s.i(product, "product");
        this.product = product;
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
    public final jd0.g getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getIsSponsored() {
        return this.isSponsored;
    }

    public /* synthetic */ f(Product product, Integer num, g80.c cVar, jd0.g gVar, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(product, num, cVar, (i11 & 8) != 0 ? null : gVar, (i11 & 16) != 0 ? null : bool);
    }
}
