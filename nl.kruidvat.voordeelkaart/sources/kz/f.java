package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfIconComponent;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: IconLinkMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "Lsz/f;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;)Lsz/f;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final sz.f a(GandalfIconLinkComponent gandalfIconLinkComponent) {
        GandalfImage image;
        s.i(gandalfIconLinkComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfIconLinkComponent);
        String urlLink = gandalfIconLinkComponent.getUrlLink();
        String linkName = gandalfIconLinkComponent.getLinkName();
        String localizedUrl = gandalfIconLinkComponent.getLocalizedUrl();
        GandalfIconComponent icon = gandalfIconLinkComponent.getIcon();
        return new sz.f(gandalfUIComponentPropertiesA, linkName, localizedUrl, urlLink, (icon == null || (image = icon.getImage()) == null) ? null : jz.d.a(image));
    }
}
