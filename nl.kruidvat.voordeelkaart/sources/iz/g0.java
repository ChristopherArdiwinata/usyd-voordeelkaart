package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCMSLinkComponent;
import com.ovolab.aswgandalf.model.GandalfProductRecallComponent;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: ProductRecallMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;", "Lqz/g0;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;)Lqz/g0;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {
    public static final qz.g0 a(GandalfProductRecallComponent gandalfProductRecallComponent) {
        kotlin.jvm.internal.s.i(gandalfProductRecallComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfProductRecallComponent);
        String text = gandalfProductRecallComponent.getText();
        String titleColor = gandalfProductRecallComponent.getTitleColor();
        String date = gandalfProductRecallComponent.getDate();
        GandalfCMSLinkComponent link = gandalfProductRecallComponent.getLink();
        return new qz.g0(gandalfUIComponentPropertiesA, text, titleColor, date, link != null ? link.getLocalizedUrl() : null);
    }
}
