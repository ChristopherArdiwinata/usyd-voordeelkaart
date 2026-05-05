package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfExtendedImageCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfPromoResponsiveBannerComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: ExtendedImageCarouselMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfExtendedImageCarouselComponent;", "Lqz/q;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfExtendedImageCarouselComponent;)Lqz/q;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {
    public static final qz.q a(GandalfExtendedImageCarouselComponent gandalfExtendedImageCarouselComponent) {
        kotlin.jvm.internal.s.i(gandalfExtendedImageCarouselComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfExtendedImageCarouselComponent);
        List<GandalfPromoResponsiveBannerComponent> gandalfBanners = gandalfExtendedImageCarouselComponent.getGandalfBanners();
        List listP0 = gandalfBanners != null ? kotlin.collections.u.p0(gandalfBanners) : null;
        if (listP0 == null) {
            listP0 = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            sz.k kVarA = kz.n.a((GandalfPromoResponsiveBannerComponent) it.next());
            if (gandalfUIComponentPropertiesA.getLayoutType() == fz.a.BOUTIQUE_PRODUCT && kVarA.getProduct() == null) {
                kVarA = null;
            }
            if (kVarA != null) {
                arrayList.add(kVarA);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof sz.k) {
                arrayList2.add(obj);
            }
        }
        return new qz.q(gandalfUIComponentPropertiesA, a70.a.f(arrayList2));
    }
}
