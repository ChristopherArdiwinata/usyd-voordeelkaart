package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfMobile;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;
import pz.a;
import v4.r1;

/* JADX INFO: compiled from: PromoBannerComponentMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "Lqz/i0;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;)Lqz/i0;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0 {
    public static final qz.i0 a(GandalfPromoBannerComponent gandalfPromoBannerComponent) {
        ArrayList arrayList;
        GandalfImage mobile;
        kotlin.jvm.internal.s.i(gandalfPromoBannerComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfPromoBannerComponent);
        a.Companion companion = pz.a.INSTANCE;
        r1 r1VarA = hz.a.a(companion, gandalfPromoBannerComponent.getHeaderColor());
        String content = gandalfPromoBannerComponent.getContent();
        r1 r1VarA2 = hz.a.a(companion, gandalfPromoBannerComponent.getColorText());
        GandalfImage media = gandalfPromoBannerComponent.getMedia();
        GandalfUIImage gandalfUIImageA = media != null ? jz.d.a(media) : null;
        GandalfMobile responsiveMedia = gandalfPromoBannerComponent.getResponsiveMedia();
        GandalfUIImage gandalfUIImageA2 = (responsiveMedia == null || (mobile = responsiveMedia.getMobile()) == null) ? null : jz.d.a(mobile);
        GandalfImage backgroundImage = gandalfPromoBannerComponent.getBackgroundImage();
        GandalfUIImage gandalfUIImageA3 = backgroundImage != null ? jz.d.a(backgroundImage) : null;
        String urlLink = gandalfPromoBannerComponent.getUrlLink();
        String localizedURLLink = gandalfPromoBannerComponent.getLocalizedURLLink();
        List<GandalfPromoBannerComponent> gandalfBanners = gandalfPromoBannerComponent.getGandalfBanners();
        if (gandalfBanners != null) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(gandalfBanners, 10));
            Iterator<T> it = gandalfBanners.iterator();
            while (it.hasNext()) {
                arrayList2.add(a((GandalfPromoBannerComponent) it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        GandalfButtonComponent button = gandalfPromoBannerComponent.getButton();
        return new qz.i0(gandalfUIComponentPropertiesA, r1VarA, content, r1VarA2, gandalfUIImageA, gandalfUIImageA2, gandalfUIImageA3, urlLink, gandalfPromoBannerComponent.getHeadline(), localizedURLLink, button != null ? jz.c.a(button) : null, arrayList, null);
    }
}
