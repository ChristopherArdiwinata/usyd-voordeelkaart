package kz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfNavigationTabWithProductCarouselComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: NavigationTabWithProductCarouselComponentMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfNavigationTabWithProductCarouselComponent;", "Lsz/g;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfNavigationTabWithProductCarouselComponent;)Lsz/g;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final sz.g a(GandalfNavigationTabWithProductCarouselComponent gandalfNavigationTabWithProductCarouselComponent) {
        s.i(gandalfNavigationTabWithProductCarouselComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfNavigationTabWithProductCarouselComponent);
        List<Product> gandalfProducts = gandalfNavigationTabWithProductCarouselComponent.getGandalfProducts();
        if (gandalfProducts == null) {
            gandalfProducts = u.n();
        }
        ArrayList arrayList = new ArrayList(u.y(gandalfProducts, 10));
        Iterator<T> it = gandalfProducts.iterator();
        while (it.hasNext()) {
            arrayList.add(new sz.j(new GandalfUIComponentProperties(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null), tz.g.d((Product) it.next()), false));
        }
        return new sz.g(gandalfUIComponentPropertiesA, a70.a.f(arrayList));
    }
}
