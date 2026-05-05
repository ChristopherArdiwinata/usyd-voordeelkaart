package k8;

import android.os.Build;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.C1942o0;
import kotlin.C1943o1;
import kotlin.C1957u0;
import kotlin.C1962x;
import kotlin.EnumC1951r0;
import kotlin.InsertedViewInfo;
import kotlin.Metadata;
import kotlin.TranslationContext;

/* JADX INFO: compiled from: RadioButtonTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "Lf8/x;", "element", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/x;)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final void a(RemoteViews remoteViews, TranslationContext translationContext, C1962x c1962x) {
        int i11 = Build.VERSION.SDK_INT;
        EnumC1951r0 enumC1951r0 = i11 >= 31 ? EnumC1951r0.RadioButton : EnumC1951r0.RadioButtonBackport;
        translationContext.getContext();
        InsertedViewInfo insertedViewInfoD = C1942o0.d(remoteViews, translationContext, enumC1951r0, c1962x.getModifier());
        if (i11 >= 31) {
            insertedViewInfoD.getMainViewId();
            c.f43434a.a(remoteViews, insertedViewInfoD.getMainViewId(), c1962x.i());
            c1962x.j();
            throw null;
        }
        C1943o1.b(remoteViews, translationContext, C1957u0.I0, 0, null, 12, null);
        C1943o1.d(remoteViews, C1943o1.b(remoteViews, translationContext, C1957u0.H0, 0, null, 12, null), c1962x.i());
        c1962x.j();
        throw null;
    }
}
