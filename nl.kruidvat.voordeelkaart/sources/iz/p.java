package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBrandsCarouselComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: ExtendedBrandsCarouselMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfExtendedBrandsCarouselComponent;", "Lqz/p;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfExtendedBrandsCarouselComponent;)Lqz/p;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    public static final qz.p a(GandalfExtendedBrandsCarouselComponent gandalfExtendedBrandsCarouselComponent) {
        kotlin.jvm.internal.s.i(gandalfExtendedBrandsCarouselComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfExtendedBrandsCarouselComponent);
        List<GandalfComponent> gandalfNestedComponents = gandalfExtendedBrandsCarouselComponent.getGandalfNestedComponents();
        if (gandalfNestedComponents == null) {
            gandalfNestedComponents = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(gandalfNestedComponents, 10));
        Iterator<T> it = gandalfNestedComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(kz.j.a((GandalfComponent) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof sz.b) {
                arrayList2.add(obj);
            }
        }
        return new qz.p(a70.a.f(arrayList2), gandalfUIComponentPropertiesA);
    }
}
