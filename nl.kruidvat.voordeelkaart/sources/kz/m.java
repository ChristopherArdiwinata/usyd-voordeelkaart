package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfMobile;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: PromoBannerMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "Lsz/k;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;)Lsz/k;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {
    public static final sz.k a(GandalfPromoBannerComponent gandalfPromoBannerComponent) {
        GandalfImage mobile;
        s.i(gandalfPromoBannerComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfPromoBannerComponent);
        String backgroundColor = gandalfPromoBannerComponent.getBackgroundColor();
        GandalfImage backgroundImage = gandalfPromoBannerComponent.getBackgroundImage();
        GandalfUIImage gandalfUIImageA = backgroundImage != null ? jz.d.a(backgroundImage) : null;
        String content = gandalfPromoBannerComponent.getContent();
        String headline = gandalfPromoBannerComponent.getHeadline();
        String headerColor = gandalfPromoBannerComponent.getHeaderColor();
        String colorText = gandalfPromoBannerComponent.getColorText();
        String localizedURLLink = gandalfPromoBannerComponent.getLocalizedURLLink();
        GandalfImage media = gandalfPromoBannerComponent.getMedia();
        GandalfUIImage gandalfUIImageA2 = media != null ? jz.d.a(media) : null;
        GandalfMobile responsiveMedia = gandalfPromoBannerComponent.getResponsiveMedia();
        GandalfUIImage gandalfUIImageA3 = (responsiveMedia == null || (mobile = responsiveMedia.getMobile()) == null) ? null : jz.d.a(mobile);
        String urlLink = gandalfPromoBannerComponent.getUrlLink();
        GandalfButtonComponent button = gandalfPromoBannerComponent.getButton();
        return new sz.k(gandalfUIComponentPropertiesA, backgroundColor, gandalfUIImageA, content, headline, headerColor, colorText, localizedURLLink, gandalfUIImageA2, gandalfUIImageA3, urlLink, button != null ? jz.c.a(button) : null, null, null, null, 16384, null);
    }
}
