package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfBannerBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfCategoryFeatureComponent;
import com.ovolab.aswgandalf.model.GandalfColoredBannerCarouselItemComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfContentHubTileComponent;
import com.ovolab.aswgandalf.model.GandalfGridLayoutComponent;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import com.ovolab.aswgandalf.model.GandalfImageTextBannerComponent;
import com.ovolab.aswgandalf.model.GandalfNavigationTabWithProductCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfNavigationTabWithPromoBannersComponent;
import com.ovolab.aswgandalf.model.GandalfProductBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import com.ovolab.aswgandalf.model.GandalfPromoResponsiveBannerComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: NestedComponentMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfComponent;", "Lrz/a;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfComponent;)Lrz/a;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final rz.a a(GandalfComponent gandalfComponent) {
        s.i(gandalfComponent, "<this>");
        return gandalfComponent instanceof GandalfCategoryFeatureComponent ? b.b((GandalfCategoryFeatureComponent) gandalfComponent) : gandalfComponent instanceof GandalfPromoResponsiveBannerComponent ? n.a((GandalfPromoResponsiveBannerComponent) gandalfComponent) : gandalfComponent instanceof GandalfPromoBannerComponent ? m.a((GandalfPromoBannerComponent) gandalfComponent) : gandalfComponent instanceof GandalfIconLinkComponent ? f.a((GandalfIconLinkComponent) gandalfComponent) : gandalfComponent instanceof GandalfContentHubTileComponent ? d.a((GandalfContentHubTileComponent) gandalfComponent) : gandalfComponent instanceof GandalfBannerBlockSlotComponent ? a.a((GandalfBannerBlockSlotComponent) gandalfComponent) : gandalfComponent instanceof GandalfGridLayoutComponent ? e.a((GandalfGridLayoutComponent) gandalfComponent) : gandalfComponent instanceof GandalfNavigationTabWithProductCarouselComponent ? h.a((GandalfNavigationTabWithProductCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfNavigationTabWithPromoBannersComponent ? i.a((GandalfNavigationTabWithPromoBannersComponent) gandalfComponent) : gandalfComponent instanceof GandalfImageTextBannerComponent ? g.a((GandalfImageTextBannerComponent) gandalfComponent) : gandalfComponent instanceof GandalfProductBlockSlotComponent ? k.a((GandalfProductBlockSlotComponent) gandalfComponent) : gandalfComponent instanceof GandalfColoredBannerCarouselItemComponent ? c.a((GandalfColoredBannerCarouselItemComponent) gandalfComponent) : new sz.l(iz.k.a(gandalfComponent));
    }
}
