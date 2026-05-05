package v80;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductItemListViewedEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0011\u0010\u001d¨\u0006\u001e"}, d2 = {"Lv80/d;", "Lh80/a;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "zeroIndex", "Lg80/c;", "itemListId", "", "isSponsored", "Ljd0/g;", "viewType", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Lg80/c;Ljava/lang/Boolean;Ljd0/g;)V", "b", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "c", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Lg80/c;", "a", "()Lg80/c;", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "f", "Ljd0/g;", "()Ljd0/g;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Product product;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Integer zeroIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final g80.c itemListId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Boolean isSponsored;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final jd0.g viewType;

    public d(Product product, Integer num, g80.c itemListId, Boolean bool, jd0.g gVar) {
        s.i(product, "product");
        s.i(itemListId, "itemListId");
        this.product = product;
        this.zeroIndex = num;
        this.itemListId = itemListId;
        this.isSponsored = bool;
        this.viewType = gVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final g80.c getItemListId() {
        return this.itemListId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final jd0.g getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getZeroIndex() {
        return this.zeroIndex;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getIsSponsored() {
        return this.isSponsored;
    }

    public /* synthetic */ d(Product product, Integer num, g80.c cVar, Boolean bool, jd0.g gVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(product, num, cVar, (i11 & 8) != 0 ? null : bool, (i11 & 16) != 0 ? null : gVar);
    }
}
