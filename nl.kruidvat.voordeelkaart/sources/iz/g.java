package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCategoriesComponent;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: CategoriesComponentMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCategoriesComponent;", "Lqz/g;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfCategoriesComponent;)Lqz/g;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final qz.g a(GandalfCategoriesComponent gandalfCategoriesComponent) {
        List listN;
        kotlin.jvm.internal.s.i(gandalfCategoriesComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfCategoriesComponent);
        List<GandalfIconLinkComponent> gandalfIconLinkComponents = gandalfCategoriesComponent.getGandalfIconLinkComponents();
        if (gandalfIconLinkComponents != null) {
            listN = new ArrayList(kotlin.collections.u.y(gandalfIconLinkComponents, 10));
            Iterator<T> it = gandalfIconLinkComponents.iterator();
            while (it.hasNext()) {
                listN.add(kz.f.a((GandalfIconLinkComponent) it.next()));
            }
        } else {
            listN = null;
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        return new qz.g(gandalfUIComponentPropertiesA, a70.a.f(listN));
    }
}
