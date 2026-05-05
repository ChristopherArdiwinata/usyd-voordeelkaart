package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfColoredBannerCarouselItemComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;
import vy.GandalfColoredBannerCarouselComponent;

/* JADX INFO: compiled from: ColoredBannerCarouselMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lvy/a;", "Lqz/j;", "a", "(Lvy/a;)Lqz/j;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final qz.j a(GandalfColoredBannerCarouselComponent gandalfColoredBannerCarouselComponent) {
        kotlin.jvm.internal.s.i(gandalfColoredBannerCarouselComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfColoredBannerCarouselComponent);
        List<GandalfColoredBannerCarouselItemComponent> gandalfNestedComponents = gandalfColoredBannerCarouselComponent.getGandalfNestedComponents();
        if (gandalfNestedComponents == null) {
            gandalfNestedComponents = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(gandalfNestedComponents, 10));
        Iterator<T> it = gandalfNestedComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(kz.c.a((GandalfColoredBannerCarouselItemComponent) it.next()));
        }
        return new qz.j(gandalfUIComponentPropertiesA, a70.a.f(arrayList));
    }
}
