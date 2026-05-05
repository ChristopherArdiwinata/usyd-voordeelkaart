package s90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FirebaseProductRemovedFromCartEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lv80/e;", "Ls90/k;", "a", "(Lv80/e;)Ls90/k;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final k a(v80.e eVar) {
        s.i(eVar, "<this>");
        Product product = eVar.getProduct();
        int quantity = eVar.getQuantity();
        Integer index = eVar.getIndex();
        Boolean isSponsored = eVar.getIsSponsored();
        jd0.g viewType = eVar.getViewType();
        String strD = viewType != null ? d90.d.d(viewType) : null;
        g80.c itemListId = eVar.getItemListId();
        String strB = itemListId != null ? e90.c.b(itemListId) : null;
        g80.c itemListId2 = eVar.getItemListId();
        return new k(product, quantity, index, strB, itemListId2 != null ? e90.c.a(itemListId2) : null, strD, isSponsored);
    }
}
