package kz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfProductBlockSlotComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;
import tz.GandalfUIProduct;

/* JADX INFO: compiled from: ProductBlockSlotMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductBlockSlotComponent;", "Lsz/i;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfProductBlockSlotComponent;)Lsz/i;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    public static final sz.i a(GandalfProductBlockSlotComponent gandalfProductBlockSlotComponent) {
        s.i(gandalfProductBlockSlotComponent, "<this>");
        Product gandalfProduct = gandalfProductBlockSlotComponent.getGandalfProduct();
        GandalfUIProduct gandalfUIProductD = gandalfProduct != null ? tz.g.d(gandalfProduct) : null;
        if (gandalfUIProductD == null) {
            return null;
        }
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfProductBlockSlotComponent);
        String gridLayoutsComponents = gandalfProductBlockSlotComponent.getGridLayoutsComponents();
        GandalfBlockSlotComponent.Size horizontalLength = gandalfProductBlockSlotComponent.getHorizontalLength();
        oz.e eVarB = horizontalLength != null ? hz.a.b(horizontalLength) : null;
        GandalfBlockSlotComponent.Size verticalLength = gandalfProductBlockSlotComponent.getVerticalLength();
        return new sz.i(gandalfUIComponentPropertiesA, gandalfUIProductD, gridLayoutsComponents, eVarB, verticalLength != null ? hz.a.b(verticalLength) : null);
    }
}
