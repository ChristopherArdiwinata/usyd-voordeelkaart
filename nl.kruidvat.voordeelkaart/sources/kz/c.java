package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfColoredBannerCarouselItemComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: ColoredBannerCarouselItemMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfColoredBannerCarouselItemComponent;", "Lsz/c;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfColoredBannerCarouselItemComponent;)Lsz/c;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final sz.c a(GandalfColoredBannerCarouselItemComponent gandalfColoredBannerCarouselItemComponent) {
        s.i(gandalfColoredBannerCarouselItemComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfColoredBannerCarouselItemComponent);
        String url = gandalfColoredBannerCarouselItemComponent.getUrl();
        String localizedURLLink = gandalfColoredBannerCarouselItemComponent.getLocalizedURLLink();
        GandalfImage media = gandalfColoredBannerCarouselItemComponent.getMedia();
        return new sz.c(gandalfUIComponentPropertiesA, media != null ? jz.d.a(media) : null, url, localizedURLLink);
    }
}
