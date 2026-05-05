package iz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfProductOfDayComponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProductOfTheDayMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductOfDayComponent;", "Lqz/f0;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfProductOfDayComponent;)Lqz/f0;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {
    public static final qz.f0 a(GandalfProductOfDayComponent gandalfProductOfDayComponent) {
        sz.j jVarB;
        kotlin.jvm.internal.s.i(gandalfProductOfDayComponent, "<this>");
        Product gandalfProduct = gandalfProductOfDayComponent.getGandalfProduct();
        if (gandalfProduct == null || (jVarB = kz.l.b(gandalfProduct, false, 1, null)) == null) {
            return null;
        }
        return new qz.f0(jVarB, k.a(gandalfProductOfDayComponent));
    }
}
