package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfBlocksGridComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfGridLayoutComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlocksGridMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBlocksGridComponent;", "Lqz/b;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfBlocksGridComponent;)Lqz/b;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final qz.b a(GandalfBlocksGridComponent gandalfBlocksGridComponent) {
        List listN;
        kotlin.jvm.internal.s.i(gandalfBlocksGridComponent, "<this>");
        List<GandalfGridLayoutComponent> gandalfGridLayoutsComponents = gandalfBlocksGridComponent.getGandalfGridLayoutsComponents();
        if (gandalfGridLayoutsComponents != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = gandalfGridLayoutsComponents.iterator();
            while (it.hasNext()) {
                List<GandalfComponent> gandalfBlockSlotsComponents = ((GandalfGridLayoutComponent) it.next()).getGandalfBlockSlotsComponents();
                if (gandalfBlockSlotsComponents == null) {
                    gandalfBlockSlotsComponents = kotlin.collections.u.n();
                }
                kotlin.collections.u.D(arrayList, gandalfBlockSlotsComponents);
            }
            listN = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                rz.a aVarA = kz.j.a((GandalfComponent) it2.next());
                if (aVarA != null) {
                    listN.add(aVarA);
                }
            }
        } else {
            listN = null;
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        return new qz.b(a70.a.f(listN), gandalfBlocksGridComponent.getGridLayoutsComponents(), k.a(gandalfBlocksGridComponent));
    }
}
