package iz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfProductCarouselComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: ProductCarouselComponentMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductCarouselComponent;", "Lqz/h0;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfProductCarouselComponent;)Lqz/h0;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {
    public static final qz.h0 a(GandalfProductCarouselComponent gandalfProductCarouselComponent) {
        kotlin.jvm.internal.s.i(gandalfProductCarouselComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfProductCarouselComponent);
        List<Product> gandalfProducts = gandalfProductCarouselComponent.getGandalfProducts();
        List listN = null;
        if (gandalfProducts != null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(gandalfProducts, 10));
            Iterator<T> it = gandalfProducts.iterator();
            while (it.hasNext()) {
                arrayList.add(kz.l.b((Product) it.next(), false, 1, null));
            }
            listN = arrayList;
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        return new qz.h0(gandalfUIComponentPropertiesA, a70.a.f(listN));
    }
}
