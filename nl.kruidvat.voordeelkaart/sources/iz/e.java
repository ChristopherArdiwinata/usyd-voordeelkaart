package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCMSImageComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: CMSImageMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCMSImageComponent;", "Lqz/e;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfCMSImageComponent;)Lqz/e;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final qz.e a(GandalfCMSImageComponent gandalfCMSImageComponent) {
        kotlin.jvm.internal.s.i(gandalfCMSImageComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfCMSImageComponent);
        GandalfImage media = gandalfCMSImageComponent.getMedia();
        return new qz.e(gandalfUIComponentPropertiesA, media != null ? media.getUrl() : null);
    }
}
