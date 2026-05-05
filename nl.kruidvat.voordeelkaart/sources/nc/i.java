package nc;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import nc.c;

/* JADX INFO: compiled from: Svg.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"Lnc/c$b;", "", "b", "(Lnc/c$b;)F", OTUXParamsKeys.OT_UX_WIDTH, "a", OTUXParamsKeys.OT_UX_HEIGHT, "coil-svg_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final float a(c.ViewBox viewBox) {
        return viewBox.getBottom() - viewBox.getTop();
    }

    public static final float b(c.ViewBox viewBox) {
        return viewBox.getRight() - viewBox.getLeft();
    }
}
