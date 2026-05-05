package s90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FirebaseProductItemListOpenedEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lv80/c;", "Ls90/g;", "a", "(Lv80/c;)Ls90/g;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final g a(v80.c cVar) {
        s.i(cVar, "<this>");
        Product product = cVar.getProduct();
        Integer zeroIndex = cVar.getZeroIndex();
        Boolean isSponsored = cVar.getIsSponsored();
        jd0.g viewType = cVar.getViewType();
        return new g(product, zeroIndex, e90.c.b(cVar.getItemListId()), e90.c.a(cVar.getItemListId()), viewType != null ? d90.d.d(viewType) : null, isSponsored);
    }
}
