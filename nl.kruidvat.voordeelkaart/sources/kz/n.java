package kz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfMobile;
import com.ovolab.aswgandalf.model.GandalfPromoResponsiveBannerComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: PromoResponsiveBannerMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfPromoResponsiveBannerComponent;", "Lsz/k;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfPromoResponsiveBannerComponent;)Lsz/k;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {
    public static final sz.k a(GandalfPromoResponsiveBannerComponent gandalfPromoResponsiveBannerComponent) {
        GandalfUIImage gandalfUIImage;
        GandalfImage mobile;
        s.i(gandalfPromoResponsiveBannerComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfPromoResponsiveBannerComponent);
        String backgroundColor = gandalfPromoResponsiveBannerComponent.getBackgroundColor();
        GandalfImage backgroundImage = gandalfPromoResponsiveBannerComponent.getBackgroundImage();
        sz.j jVarB = null;
        GandalfUIImage gandalfUIImageA = backgroundImage != null ? jz.d.a(backgroundImage) : null;
        String content = gandalfPromoResponsiveBannerComponent.getContent();
        String headline = gandalfPromoResponsiveBannerComponent.getHeadline();
        String headerColor = gandalfPromoResponsiveBannerComponent.getHeaderColor();
        String colorText = gandalfPromoResponsiveBannerComponent.getColorText();
        String localizedURLLink = gandalfPromoResponsiveBannerComponent.getLocalizedURLLink();
        GandalfImage media = gandalfPromoResponsiveBannerComponent.getMedia();
        GandalfUIImage gandalfUIImageA2 = media != null ? jz.d.a(media) : null;
        GandalfMobile responsiveMedia = gandalfPromoResponsiveBannerComponent.getResponsiveMedia();
        GandalfUIImage gandalfUIImageA3 = (responsiveMedia == null || (mobile = responsiveMedia.getMobile()) == null) ? null : jz.d.a(mobile);
        String urlLink = gandalfPromoResponsiveBannerComponent.getUrlLink();
        GandalfButtonComponent button = gandalfPromoResponsiveBannerComponent.getButton();
        oz.c cVarA = button != null ? jz.c.a(button) : null;
        Product gandalfProduct = gandalfPromoResponsiveBannerComponent.getGandalfProduct();
        if (gandalfProduct != null) {
            gandalfUIImage = gandalfUIImageA;
            jVarB = l.b(gandalfProduct, false, 1, null);
        } else {
            gandalfUIImage = gandalfUIImageA;
        }
        return new sz.k(gandalfUIComponentPropertiesA, backgroundColor, gandalfUIImage, content, headline, headerColor, colorText, localizedURLLink, gandalfUIImageA2, gandalfUIImageA3, urlLink, cVarA, jVarB, gandalfPromoResponsiveBannerComponent.getAlternativeText(), null, 16384, null);
    }
}
