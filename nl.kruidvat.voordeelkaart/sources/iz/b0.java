package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfMainBannerComponent;
import com.ovolab.aswgandalf.model.GandalfMobile;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: MainBannerMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfMainBannerComponent;", "Lqz/c0;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfMainBannerComponent;)Lqz/c0;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {
    public static final qz.c0 a(GandalfMainBannerComponent gandalfMainBannerComponent) {
        GandalfImage mobile;
        kotlin.jvm.internal.s.i(gandalfMainBannerComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfMainBannerComponent);
        String headline = gandalfMainBannerComponent.getHeadline();
        String subtitle = gandalfMainBannerComponent.getSubtitle();
        String colorText = gandalfMainBannerComponent.getColorText();
        String localizedUrlLink = gandalfMainBannerComponent.getLocalizedUrlLink();
        String urlLink = gandalfMainBannerComponent.getUrlLink();
        String contentTitle = gandalfMainBannerComponent.getContentTitle();
        String contentTitleColor = gandalfMainBannerComponent.getContentTitleColor();
        GandalfMobile backgroundMedia = gandalfMainBannerComponent.getBackgroundMedia();
        return new qz.c0(gandalfUIComponentPropertiesA, headline, subtitle, colorText, localizedUrlLink, urlLink, contentTitle, contentTitleColor, (backgroundMedia == null || (mobile = backgroundMedia.getMobile()) == null) ? null : jz.d.a(mobile));
    }
}
