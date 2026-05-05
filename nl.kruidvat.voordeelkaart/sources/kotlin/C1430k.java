package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import ga0.c;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import lc0.e3;
import x60.o;
import x60.r;

/* JADX INFO: renamed from: ca0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GandalfComponentExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "index", "", "a", "(Lcom/ovolab/aswgandalf/model/GandalfComponent;I)Ljava/lang/String;", "b", "(Lcom/ovolab/aswgandalf/model/GandalfComponent;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1430k {
    public static final String a(GandalfComponent gandalfComponent, int i11) {
        s.i(gandalfComponent, "<this>");
        String str = s.e(gandalfComponent.getGandalfState(), e3.BABY_CLUB_MEMBER.getState()) ? "baby_club" : "rewards";
        String layout = gandalfComponent.getLayout();
        if (s.e(layout, c.DEFAULT.getValue())) {
            return null;
        }
        if (s.e(layout, c.MISSING_POINTS.getValue())) {
            return str + "_points";
        }
        if (s.e(layout, c.FREE_PRODUCTS.getValue())) {
            return str + "_gratis";
        }
        if (s.e(layout, c.DONATE_POINTS.getValue())) {
            return str + "_carroussel";
        }
        if (gandalfComponent.getTitle() == null) {
            return null;
        }
        String title = gandalfComponent.getTitle();
        if (title == null) {
            title = "";
        }
        String lowerCase = title.toLowerCase(Locale.ROOT);
        s.h(lowerCase, "toLowerCase(...)");
        return ((Object) (((Object) "membercorner_") + new o("[^A-Za-z0-9]").k(r.P(lowerCase, " ", "_", false, 4, null), ""))) + "_carroussel";
    }

    public static final String b(GandalfComponent gandalfComponent) {
        s.i(gandalfComponent, "<this>");
        if (gandalfComponent.getTitle() == null) {
            return null;
        }
        String title = gandalfComponent.getTitle();
        if (title == null) {
            title = "";
        }
        String lowerCase = title.toLowerCase(Locale.ROOT);
        s.h(lowerCase, "toLowerCase(...)");
        return ((Object) (((Object) "membercorner_") + new o("[^A-Za-z0-9]").k(r.P(lowerCase, " ", "_", false, 4, null), ""))) + "_banner";
    }
}
