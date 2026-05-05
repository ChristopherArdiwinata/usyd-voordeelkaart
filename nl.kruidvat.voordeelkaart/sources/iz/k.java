package iz;

import android.graphics.Color;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfBlocksGridComponent;
import com.ovolab.aswgandalf.model.GandalfBlogInspirationComponent;
import com.ovolab.aswgandalf.model.GandalfBuyAgainComponent;
import com.ovolab.aswgandalf.model.GandalfCMSImageComponent;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import com.ovolab.aswgandalf.model.GandalfCategoriesComponent;
import com.ovolab.aswgandalf.model.GandalfCategoryCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfCollapsibleParagraphComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfCountdownComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent;
import com.ovolab.aswgandalf.model.GandalfDotVuComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBannerCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBrandsCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedImageCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfFeaturedComponent;
import com.ovolab.aswgandalf.model.GandalfFragranceFinderComponent;
import com.ovolab.aswgandalf.model.GandalfGeneralContainerComponent;
import com.ovolab.aswgandalf.model.GandalfGeneralTabComponent;
import com.ovolab.aswgandalf.model.GandalfHairColoringComponent;
import com.ovolab.aswgandalf.model.GandalfHarmochromiaComponent;
import com.ovolab.aswgandalf.model.GandalfImageCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfImageTextBannerComponent;
import com.ovolab.aswgandalf.model.GandalfInsiderComponent;
import com.ovolab.aswgandalf.model.GandalfLastOrderComponent;
import com.ovolab.aswgandalf.model.GandalfLoyaltyComponent;
import com.ovolab.aswgandalf.model.GandalfMainBannerComponent;
import com.ovolab.aswgandalf.model.GandalfModifaceComponent;
import com.ovolab.aswgandalf.model.GandalfProductCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfProductGridComponent;
import com.ovolab.aswgandalf.model.GandalfProductOfDayComponent;
import com.ovolab.aswgandalf.model.GandalfProductRecallComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import com.ovolab.aswgandalf.model.GandalfQuickLinksComponent;
import com.ovolab.aswgandalf.model.GandalfSeoComponent;
import com.ovolab.aswgandalf.model.GandalfServicesComponent;
import com.ovolab.aswgandalf.model.GandalfSocialComponent;
import com.ovolab.aswgandalf.model.GandalfStoreLocatorComponent;
import com.ovolab.aswgandalf.model.GandalfStorePlusComponent;
import com.ovolab.aswgandalf.model.GandalfTextComponent;
import com.ovolab.aswgandalf.model.GandalfTextWithTitleComponent;
import com.ovolab.aswgandalf.model.GandalfTitleComponent;
import com.ovolab.aswgandalf.model.GandalfTopCategoriesComponent;
import com.ovolab.aswgandalf.model.GandalfTopImageCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfTopProductsComponent;
import com.ovolab.aswgandalf.model.GandalfVideoComponent;
import java.util.Locale;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;
import qz.v0;
import v4.r1;
import v4.t1;
import vy.GandalfColoredBannerCarouselComponent;

/* JADX INFO: compiled from: ComponentMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfComponent;", "Lpz/a;", "b", "(Lcom/ovolab/aswgandalf/model/GandalfComponent;)Lpz/a;", "Lpz/b;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfComponent;)Lpz/b;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    public static final GandalfUIComponentProperties a(GandalfComponent gandalfComponent) {
        fz.a aVarValueOf;
        kotlin.jvm.internal.s.i(gandalfComponent, "<this>");
        Boolean gandalfHybrisSync = gandalfComponent.getGandalfHybrisSync();
        Boolean gandalfHybrisSyncable = gandalfComponent.getGandalfHybrisSyncable();
        Boolean gandalfHybrisHidden = gandalfComponent.getGandalfHybrisHidden();
        Boolean gandalfMobileComponent = gandalfComponent.getGandalfMobileComponent();
        Boolean gandalfSchedule = gandalfComponent.getGandalfSchedule();
        String gandalfState = gandalfComponent.getGandalfState();
        String buttonText = gandalfComponent.getButtonText();
        String title = gandalfComponent.getTitle();
        String name = gandalfComponent.getName();
        String backgroundColor = gandalfComponent.getBackgroundColor();
        String backgroundColor2 = gandalfComponent.getBackgroundColor();
        r1 r1VarJ = null;
        if (backgroundColor2 != null) {
            try {
                r1VarJ = r1.j(t1.b(Color.parseColor(backgroundColor2)));
            } catch (Throwable unused) {
            }
        }
        String typeCode = gandalfComponent.getTypeCode();
        String uid = gandalfComponent.getUid();
        String uuid = gandalfComponent.getUuid();
        String header = gandalfComponent.getHeader();
        Float gandalfRatio = gandalfComponent.getGandalfRatio();
        String layout = gandalfComponent.getLayout();
        if (gandalfComponent.getLayout() != null) {
            try {
                String layout2 = gandalfComponent.getLayout();
                if (layout2 == null) {
                    layout2 = "";
                }
                String upperCase = layout2.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
                aVarValueOf = fz.a.valueOf(upperCase);
            } catch (Throwable unused2) {
                aVarValueOf = fz.a.DEFAULT;
            }
        } else {
            aVarValueOf = fz.a.DEFAULT;
        }
        return new GandalfUIComponentProperties(gandalfHybrisSync, gandalfHybrisSyncable, gandalfHybrisHidden, gandalfMobileComponent, gandalfSchedule, gandalfState, title, backgroundColor, r1VarJ, name, typeCode, uid, uuid, layout, buttonText, header, gandalfRatio, aVarValueOf, null);
    }

    public static final pz.a b(GandalfComponent gandalfComponent) {
        kotlin.jvm.internal.s.i(gandalfComponent, "<this>");
        return gandalfComponent instanceof GandalfTopImageCarouselComponent ? s0.a((GandalfTopImageCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfImageCarouselComponent ? x.a((GandalfImageCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfGeneralContainerComponent ? t.a((GandalfGeneralContainerComponent) gandalfComponent) : gandalfComponent instanceof GandalfLoyaltyComponent ? new qz.b0(a(gandalfComponent)) : gandalfComponent instanceof GandalfExtendedBrandsCarouselComponent ? p.a((GandalfExtendedBrandsCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfExtendedBannerCarouselComponent ? o.a((GandalfExtendedBannerCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfFeaturedComponent ? r.a((GandalfFeaturedComponent) gandalfComponent) : gandalfComponent instanceof GandalfTopCategoriesComponent ? r0.a((GandalfTopCategoriesComponent) gandalfComponent) : gandalfComponent instanceof GandalfCategoriesComponent ? g.a((GandalfCategoriesComponent) gandalfComponent) : gandalfComponent instanceof GandalfSocialComponent ? l0.a((GandalfSocialComponent) gandalfComponent) : gandalfComponent instanceof GandalfPromoBannerComponent ? h0.a((GandalfPromoBannerComponent) gandalfComponent) : gandalfComponent instanceof GandalfBlogInspirationComponent ? c.a((GandalfBlogInspirationComponent) gandalfComponent) : gandalfComponent instanceof GandalfProductCarouselComponent ? d0.a((GandalfProductCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfLastOrderComponent ? a0.a((GandalfLastOrderComponent) gandalfComponent) : gandalfComponent instanceof GandalfBlocksGridComponent ? b.a((GandalfBlocksGridComponent) gandalfComponent) : gandalfComponent instanceof GandalfTextComponent ? o0.a((GandalfTextComponent) gandalfComponent) : gandalfComponent instanceof GandalfHarmochromiaComponent ? w.a((GandalfHarmochromiaComponent) gandalfComponent) : gandalfComponent instanceof GandalfGeneralTabComponent ? u.a((GandalfGeneralTabComponent) gandalfComponent) : gandalfComponent instanceof GandalfStoreLocatorComponent ? m0.a((GandalfStoreLocatorComponent) gandalfComponent) : gandalfComponent instanceof GandalfQuickLinksComponent ? i0.a((GandalfQuickLinksComponent) gandalfComponent) : gandalfComponent instanceof GandalfProductOfDayComponent ? f0.a((GandalfProductOfDayComponent) gandalfComponent) : gandalfComponent instanceof GandalfInsiderComponent ? z.a((GandalfInsiderComponent) gandalfComponent) : gandalfComponent instanceof GandalfStorePlusComponent ? n0.a((GandalfStorePlusComponent) gandalfComponent) : gandalfComponent instanceof GandalfDotVuComponent ? n.a((GandalfDotVuComponent) gandalfComponent) : gandalfComponent instanceof GandalfBuyAgainComponent ? d.a((GandalfBuyAgainComponent) gandalfComponent) : gandalfComponent instanceof GandalfHairColoringComponent ? v.a((GandalfHairColoringComponent) gandalfComponent) : gandalfComponent instanceof GandalfModifaceComponent ? c0.a((GandalfModifaceComponent) gandalfComponent) : gandalfComponent instanceof GandalfServicesComponent ? k0.a((GandalfServicesComponent) gandalfComponent) : gandalfComponent instanceof GandalfFragranceFinderComponent ? s.a((GandalfFragranceFinderComponent) gandalfComponent) : gandalfComponent instanceof GandalfCMSImageComponent ? e.a((GandalfCMSImageComponent) gandalfComponent) : gandalfComponent instanceof GandalfCMSParagraphComponent ? f.a((GandalfCMSParagraphComponent) gandalfComponent) : gandalfComponent instanceof GandalfTitleComponent ? q0.a((GandalfTitleComponent) gandalfComponent) : gandalfComponent instanceof GandalfMainBannerComponent ? b0.a((GandalfMainBannerComponent) gandalfComponent) : gandalfComponent instanceof GandalfColoredBannerCarouselComponent ? j.a((GandalfColoredBannerCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfCountdownComponent ? l.b((GandalfCountdownComponent) gandalfComponent) : gandalfComponent instanceof GandalfTopProductsComponent ? t0.a((GandalfTopProductsComponent) gandalfComponent) : gandalfComponent instanceof GandalfCategoryCarouselComponent ? h.a((GandalfCategoryCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfProductRecallComponent ? g0.a((GandalfProductRecallComponent) gandalfComponent) : gandalfComponent instanceof GandalfDigitalSavingsComponent ? m.a((GandalfDigitalSavingsComponent) gandalfComponent) : gandalfComponent instanceof GandalfVideoComponent ? u0.a((GandalfVideoComponent) gandalfComponent) : gandalfComponent instanceof GandalfTextWithTitleComponent ? p0.a((GandalfTextWithTitleComponent) gandalfComponent) : gandalfComponent instanceof GandalfImageTextBannerComponent ? y.a((GandalfImageTextBannerComponent) gandalfComponent) : gandalfComponent instanceof GandalfAccountPersonalOffersComponent ? a.a((GandalfAccountPersonalOffersComponent) gandalfComponent) : gandalfComponent instanceof GandalfExtendedImageCarouselComponent ? q.a((GandalfExtendedImageCarouselComponent) gandalfComponent) : gandalfComponent instanceof GandalfSeoComponent ? j0.a((GandalfSeoComponent) gandalfComponent) : gandalfComponent instanceof GandalfCollapsibleParagraphComponent ? i.a((GandalfCollapsibleParagraphComponent) gandalfComponent) : gandalfComponent instanceof GandalfProductGridComponent ? e0.a((GandalfProductGridComponent) gandalfComponent) : new v0(a(gandalfComponent));
    }
}
