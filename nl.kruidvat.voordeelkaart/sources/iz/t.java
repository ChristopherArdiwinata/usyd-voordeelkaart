package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfGeneralContainerComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GeneralContainerMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfGeneralContainerComponent;", "Lqz/t;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfGeneralContainerComponent;)Lqz/t;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    public static final qz.t a(GandalfGeneralContainerComponent gandalfGeneralContainerComponent) {
        kotlin.jvm.internal.s.i(gandalfGeneralContainerComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesB = GandalfUIComponentProperties.b(k.a(gandalfGeneralContainerComponent), null, null, null, null, null, null, null, gandalfGeneralContainerComponent.getBackgroundColor(), null, null, null, null, null, null, null, null, null, null, 262015, null);
        List<GandalfComponent> gandalfNestedComponents = gandalfGeneralContainerComponent.getGandalfNestedComponents();
        if (gandalfNestedComponents == null) {
            gandalfNestedComponents = kotlin.collections.u.n();
        }
        List listP0 = kotlin.collections.u.p0(gandalfNestedComponents);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList.add(kz.j.a((GandalfComponent) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof sz.b) {
                arrayList2.add(obj);
            }
        }
        return new qz.t(a70.a.f(arrayList2), gandalfGeneralContainerComponent.getNestedComponents(), gandalfUIComponentPropertiesB);
    }
}
