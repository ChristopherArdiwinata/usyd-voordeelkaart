package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfImageCarouselComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: ImageCarouselMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfImageCarouselComponent;", "Lqz/x;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfImageCarouselComponent;)Lqz/x;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {
    public static final qz.x a(GandalfImageCarouselComponent gandalfImageCarouselComponent) {
        kotlin.jvm.internal.s.i(gandalfImageCarouselComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfImageCarouselComponent);
        List<GandalfComponent> gandalfBanners = gandalfImageCarouselComponent.getGandalfBanners();
        List listP0 = gandalfBanners != null ? kotlin.collections.u.p0(gandalfBanners) : null;
        if (listP0 == null) {
            listP0 = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList.add(kz.j.a((GandalfComponent) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof sz.k) {
                arrayList2.add(obj);
            }
        }
        return new qz.x(gandalfUIComponentPropertiesA, a70.a.f(arrayList2));
    }
}
