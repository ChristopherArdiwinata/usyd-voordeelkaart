package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfContentHubTileComponent;
import com.ovolab.aswgandalf.model.GandalfStorePlusComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: StorePlusMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfStorePlusComponent;", "Lqz/o0;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfStorePlusComponent;)Lqz/o0;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {
    public static final qz.o0 a(GandalfStorePlusComponent gandalfStorePlusComponent) {
        List listN;
        kotlin.jvm.internal.s.i(gandalfStorePlusComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfStorePlusComponent);
        Double rangeMeters = gandalfStorePlusComponent.getRangeMeters();
        List<GandalfContentHubTileComponent> gandalfTiles = gandalfStorePlusComponent.getGandalfTiles();
        if (gandalfTiles != null) {
            listN = new ArrayList(kotlin.collections.u.y(gandalfTiles, 10));
            Iterator<T> it = gandalfTiles.iterator();
            while (it.hasNext()) {
                listN.add(kz.d.a((GandalfContentHubTileComponent) it.next()));
            }
        } else {
            listN = null;
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        return new qz.o0(a70.a.f(listN), rangeMeters, gandalfUIComponentPropertiesA);
    }
}
