package k8;

import android.content.res.ColorStateList;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.C1920h;
import kotlin.C1942o0;
import kotlin.C1960w;
import kotlin.EnumC1951r0;
import kotlin.InsertedViewInfo;
import kotlin.Metadata;
import kotlin.TranslationContext;
import r8.FixedColorProvider;
import r8.ResourceColorProvider;
import v4.t1;

/* JADX INFO: compiled from: LinearProgressIndicatorTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "Lf8/w;", "element", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/w;)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final void a(RemoteViews remoteViews, TranslationContext translationContext, C1960w c1960w) {
        InsertedViewInfo insertedViewInfoD = C1942o0.d(remoteViews, translationContext, EnumC1951r0.LinearProgressIndicator, c1960w.getModifier());
        remoteViews.setProgressBar(insertedViewInfoD.getMainViewId(), 100, (int) (c1960w.f() * 100), c1960w.c());
        if (Build.VERSION.SDK_INT >= 31) {
            r8.a aVarB = c1960w.b();
            if (aVarB instanceof FixedColorProvider) {
                androidx.core.widget.l.p(remoteViews, insertedViewInfoD.getMainViewId(), ColorStateList.valueOf(t1.j(((FixedColorProvider) aVarB).getColor())));
            } else if (aVarB instanceof ResourceColorProvider) {
                androidx.core.widget.l.o(remoteViews, insertedViewInfoD.getMainViewId(), ((ResourceColorProvider) aVarB).getResId());
            } else if (aVarB instanceof l8.b) {
                l8.b bVar = (l8.b) aVarB;
                androidx.core.widget.l.q(remoteViews, insertedViewInfoD.getMainViewId(), ColorStateList.valueOf(t1.j(bVar.b())), ColorStateList.valueOf(t1.j(bVar.c())));
            } else {
                Log.w("GlanceAppWidget", "Unexpected progress indicator color: " + aVarB);
            }
            r8.a aVarA = c1960w.a();
            if (aVarA instanceof FixedColorProvider) {
                androidx.core.widget.l.m(remoteViews, insertedViewInfoD.getMainViewId(), ColorStateList.valueOf(t1.j(((FixedColorProvider) aVarA).getColor())));
            } else if (aVarA instanceof ResourceColorProvider) {
                androidx.core.widget.l.l(remoteViews, insertedViewInfoD.getMainViewId(), ((ResourceColorProvider) aVarA).getResId());
            } else if (aVarA instanceof l8.b) {
                l8.b bVar2 = (l8.b) aVarA;
                androidx.core.widget.l.n(remoteViews, insertedViewInfoD.getMainViewId(), ColorStateList.valueOf(t1.j(bVar2.b())), ColorStateList.valueOf(t1.j(bVar2.c())));
            } else {
                Log.w("GlanceAppWidget", "Unexpected progress indicator background color: " + aVarA);
            }
        }
        C1920h.e(translationContext, remoteViews, c1960w.getModifier(), insertedViewInfoD);
    }
}
