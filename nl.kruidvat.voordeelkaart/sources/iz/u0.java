package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfVideo;
import com.ovolab.aswgandalf.model.GandalfVideoComponent;
import kotlin.Metadata;
import oz.GandalfUIVideo;
import qz.w0;

/* JADX INFO: compiled from: VieoMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfVideoComponent;", "Lqz/w0;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfVideoComponent;)Lqz/w0;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 {
    public static final w0 a(GandalfVideoComponent gandalfVideoComponent) {
        kotlin.jvm.internal.s.i(gandalfVideoComponent, "<this>");
        GandalfVideo video = gandalfVideoComponent.getVideo();
        GandalfUIVideo gandalfUIVideoA = video != null ? jz.e.a(video) : null;
        if (gandalfUIVideoA == null) {
            return null;
        }
        return new w0(gandalfUIVideoA, k.a(gandalfVideoComponent));
    }
}
