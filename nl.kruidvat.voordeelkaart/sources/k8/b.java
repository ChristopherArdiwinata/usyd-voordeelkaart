package k8;

import android.content.res.ColorStateList;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.C1920h;
import kotlin.C1942o0;
import kotlin.C1956u;
import kotlin.EnumC1951r0;
import kotlin.InsertedViewInfo;
import kotlin.Metadata;
import kotlin.TranslationContext;
import r8.FixedColorProvider;
import r8.ResourceColorProvider;
import v4.t1;

/* JADX INFO: compiled from: CircularProgressIndicatorTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "Lf8/u;", "element", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/u;)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final void a(RemoteViews remoteViews, TranslationContext translationContext, C1956u c1956u) {
        InsertedViewInfo insertedViewInfoD = C1942o0.d(remoteViews, translationContext, EnumC1951r0.CircularProgressIndicator, c1956u.getModifier());
        remoteViews.setProgressBar(insertedViewInfoD.getMainViewId(), 0, 0, true);
        if (Build.VERSION.SDK_INT >= 31) {
            r8.a aVarA = c1956u.a();
            if (aVarA instanceof FixedColorProvider) {
                androidx.core.widget.l.j(remoteViews, insertedViewInfoD.getMainViewId(), ColorStateList.valueOf(t1.j(((FixedColorProvider) aVarA).getColor())));
            } else if (aVarA instanceof ResourceColorProvider) {
                androidx.core.widget.l.i(remoteViews, insertedViewInfoD.getMainViewId(), ((ResourceColorProvider) aVarA).getResId());
            } else if (aVarA instanceof l8.b) {
                l8.b bVar = (l8.b) aVarA;
                androidx.core.widget.l.k(remoteViews, insertedViewInfoD.getMainViewId(), ColorStateList.valueOf(t1.j(bVar.b())), ColorStateList.valueOf(t1.j(bVar.c())));
            } else {
                Log.w("GlanceAppWidget", "Unexpected progress indicator color: " + aVarA);
            }
        }
        C1920h.e(translationContext, remoteViews, c1956u.getModifier(), insertedViewInfoD);
    }
}
