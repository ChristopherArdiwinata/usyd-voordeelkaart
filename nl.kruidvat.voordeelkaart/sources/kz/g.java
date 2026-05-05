package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfImageTextBannerComponent;
import com.ovolab.aswgandalf.model.GandalfMobile;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: ImageTextBannerMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfImageTextBannerComponent;", "Lsz/k;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfImageTextBannerComponent;)Lsz/k;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final sz.k a(GandalfImageTextBannerComponent gandalfImageTextBannerComponent) {
        GandalfImage mobile;
        s.i(gandalfImageTextBannerComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfImageTextBannerComponent);
        GandalfImage backgroundImage = gandalfImageTextBannerComponent.getBackgroundImage();
        GandalfUIImage gandalfUIImageA = null;
        GandalfUIImage gandalfUIImageA2 = backgroundImage != null ? jz.d.a(backgroundImage) : null;
        String content = gandalfImageTextBannerComponent.getContent();
        String headline = gandalfImageTextBannerComponent.getHeadline();
        GandalfImage media = gandalfImageTextBannerComponent.getMedia();
        GandalfUIImage gandalfUIImageA3 = media != null ? jz.d.a(media) : null;
        GandalfMobile responsiveMedia = gandalfImageTextBannerComponent.getResponsiveMedia();
        if (responsiveMedia != null && (mobile = responsiveMedia.getMobile()) != null) {
            gandalfUIImageA = jz.d.a(mobile);
        }
        return new sz.k(gandalfUIComponentPropertiesA, null, gandalfUIImageA2, content, headline, null, null, null, gandalfUIImageA3, gandalfUIImageA, gandalfImageTextBannerComponent.getUrlLink(), null, null, null, null, 16384, null);
    }
}
