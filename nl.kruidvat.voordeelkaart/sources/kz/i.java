package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfNavigationTabWithPromoBannersComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: NavigationTabWithPromoBannersComponentMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfNavigationTabWithPromoBannersComponent;", "Lsz/h;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfNavigationTabWithPromoBannersComponent;)Lsz/h;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final sz.h a(GandalfNavigationTabWithPromoBannersComponent gandalfNavigationTabWithPromoBannersComponent) {
        s.i(gandalfNavigationTabWithPromoBannersComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfNavigationTabWithPromoBannersComponent);
        List<GandalfComponent> gandalfBanners = gandalfNavigationTabWithPromoBannersComponent.getGandalfBanners();
        if (gandalfBanners == null) {
            gandalfBanners = u.n();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = gandalfBanners.iterator();
        while (it.hasNext()) {
            rz.a aVarA = j.a((GandalfComponent) it.next());
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        return new sz.h(gandalfUIComponentPropertiesA, a70.a.f(arrayList));
    }
}
