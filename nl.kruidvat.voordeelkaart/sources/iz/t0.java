package iz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfTopProductsComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: TopProductMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfTopProductsComponent;", "Lqz/u0;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfTopProductsComponent;)Lqz/u0;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t0 {
    public static final qz.u0 a(GandalfTopProductsComponent gandalfTopProductsComponent) {
        kotlin.jvm.internal.s.i(gandalfTopProductsComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfTopProductsComponent);
        List<Product> gandalfProducts = gandalfTopProductsComponent.getGandalfProducts();
        if (gandalfProducts == null) {
            gandalfProducts = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(gandalfProducts, 10));
        Iterator<T> it = gandalfProducts.iterator();
        while (it.hasNext()) {
            arrayList.add(kz.l.b((Product) it.next(), false, 1, null));
        }
        return new qz.u0(gandalfUIComponentPropertiesA, a70.a.f(arrayList));
    }
}
