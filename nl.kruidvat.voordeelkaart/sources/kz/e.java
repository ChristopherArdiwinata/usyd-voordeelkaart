package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfGridLayoutComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GridLayoutMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfGridLayoutComponent;", "Lsz/e;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfGridLayoutComponent;)Lsz/e;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final sz.e a(GandalfGridLayoutComponent gandalfGridLayoutComponent) {
        a70.f fVarF;
        s.i(gandalfGridLayoutComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfGridLayoutComponent);
        String blockSlotsComponents = gandalfGridLayoutComponent.getBlockSlotsComponents();
        List<GandalfComponent> gandalfBlockSlotsComponents = gandalfGridLayoutComponent.getGandalfBlockSlotsComponents();
        if (gandalfBlockSlotsComponents != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = gandalfBlockSlotsComponents.iterator();
            while (it.hasNext()) {
                rz.a aVarA = j.a((GandalfComponent) it.next());
                if (aVarA != null) {
                    arrayList.add(aVarA);
                }
            }
            fVarF = a70.a.f(arrayList);
        } else {
            fVarF = null;
        }
        return new sz.e(gandalfUIComponentPropertiesA, blockSlotsComponents, fVarF);
    }
}
