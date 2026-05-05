package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfBannerBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: BannerBlockSlotMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBannerBlockSlotComponent;", "Lsz/a;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfBannerBlockSlotComponent;)Lsz/a;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final sz.a a(GandalfBannerBlockSlotComponent gandalfBannerBlockSlotComponent) {
        s.i(gandalfBannerBlockSlotComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfBannerBlockSlotComponent);
        GandalfPromoBannerComponent banner = gandalfBannerBlockSlotComponent.getBanner();
        sz.k kVarA = banner != null ? m.a(banner) : null;
        String buttonText = gandalfBannerBlockSlotComponent.getButtonText();
        String content = gandalfBannerBlockSlotComponent.getContent();
        String gridLayoutsComponents = gandalfBannerBlockSlotComponent.getGridLayoutsComponents();
        String urlLink = gandalfBannerBlockSlotComponent.getUrlLink();
        if (urlLink == null) {
            GandalfPromoBannerComponent banner2 = gandalfBannerBlockSlotComponent.getBanner();
            urlLink = banner2 != null ? banner2.getUrlLink() : null;
        }
        GandalfBlockSlotComponent.Size horizontalLength = gandalfBannerBlockSlotComponent.getHorizontalLength();
        oz.e eVarB = horizontalLength != null ? hz.a.b(horizontalLength) : null;
        GandalfBlockSlotComponent.Size verticalLength = gandalfBannerBlockSlotComponent.getVerticalLength();
        return new sz.a(gandalfUIComponentPropertiesA, kVarA, buttonText, content, gridLayoutsComponents, urlLink, eVarB, verticalLength != null ? hz.a.b(verticalLength) : null);
    }
}
