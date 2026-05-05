package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCategoryCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: CategoryCarouselMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselComponent;", "Lqz/h;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselComponent;)Lqz/h;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final qz.h a(GandalfCategoryCarouselComponent gandalfCategoryCarouselComponent) {
        kotlin.jvm.internal.s.i(gandalfCategoryCarouselComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfCategoryCarouselComponent);
        List<GandalfComponent> gandalfNestedComponents = gandalfCategoryCarouselComponent.getGandalfNestedComponents();
        if (gandalfNestedComponents == null) {
            gandalfNestedComponents = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = gandalfNestedComponents.iterator();
        while (it.hasNext()) {
            rz.a aVarA = kz.j.a((GandalfComponent) it.next());
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        return new qz.h(gandalfUIComponentPropertiesA, a70.a.d(arrayList));
    }
}
