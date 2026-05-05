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

/* JADX INFO: compiled from: FirebaseProductItemListViewedEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ls90/i;", "Lf90/a;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "index", "", "itemListName", "itemListId", "eventLabel", "", "isSponsored", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "c", "Ljava/lang/Integer;", "d", "Ljava/lang/String;", "e", "f", "g", "Ljava/lang/Boolean;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Product product;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Integer index;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String itemListName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String itemListId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String eventLabel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Boolean isSponsored;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Product product, Integer num, String str, String str2, String str3, Boolean bool) {
        super("view_item_list");
        s.i(product, "product");
        this.product = product;
        this.index = num;
        this.itemListName = str;
        this.itemListId = str2;
        this.eventLabel = str3;
        this.isSponsored = bool;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        Product product = this.product;
        Integer num = this.index;
        String str = this.itemListName;
        return r0.f(z.a("items", new a.List(u.e(f90.b.e(product, null, num, this.isSponsored, str, this.itemListId, this.eventLabel, 1, null)))));
    }
}
