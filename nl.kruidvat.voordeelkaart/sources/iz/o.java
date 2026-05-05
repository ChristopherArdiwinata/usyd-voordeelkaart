package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBannerCarouselComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExtendedBannerCarouselMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfExtendedBannerCarouselComponent;", "Lqz/o;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfExtendedBannerCarouselComponent;)Lqz/o;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    public static final qz.o a(GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent) {
        kotlin.jvm.internal.s.i(gandalfExtendedBannerCarouselComponent, "<this>");
        List<GandalfComponent> gandalfBanners = gandalfExtendedBannerCarouselComponent.getGandalfBanners();
        if (gandalfBanners == null) {
            gandalfBanners = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(gandalfBanners, 10));
        Iterator<T> it = gandalfBanners.iterator();
        while (it.hasNext()) {
            arrayList.add(kz.j.a((GandalfComponent) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof sz.k) {
                arrayList2.add(obj);
            }
        }
        a70.f fVarF = a70.a.f(arrayList2);
        GandalfButtonComponent button = gandalfExtendedBannerCarouselComponent.getButton();
        return new qz.o(fVarF, button != null ? jz.c.a(button) : null, k.a(gandalfExtendedBannerCarouselComponent));
    }
}
