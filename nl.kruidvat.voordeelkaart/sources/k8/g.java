package k8;

import android.app.PendingIntent;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.glance.appwidget.c;
import com.adyen.threeds2.R;
import h8.EmittableLazyList;
import h8.EmittableLazyListItem;
import java.util.List;
import kotlin.C1910d1;
import kotlin.C1920h;
import kotlin.C1933l0;
import kotlin.C1942o0;
import kotlin.EnumC1951r0;
import kotlin.InsertedViewInfo;
import kotlin.Metadata;
import kotlin.TranslationContext;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import m8.Alignment;

/* JADX INFO: compiled from: LazyListTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "Lh8/a;", "element", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;Lf8/m1;Lh8/a;)V", "Lh8/b;", "Lf8/k0;", "viewDef", "b", "(Landroid/widget/RemoteViews;Lf8/m1;Lh8/b;Lf8/k0;)V", "Lh8/c;", "c", "(Landroid/widget/RemoteViews;Lf8/m1;Lh8/c;)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final void a(RemoteViews remoteViews, TranslationContext translationContext, h8.a aVar) {
        b(remoteViews, translationContext, aVar, C1942o0.d(remoteViews, translationContext, EnumC1951r0.List, aVar.getModifier()));
    }

    private static final void b(RemoteViews remoteViews, TranslationContext translationContext, EmittableLazyList emittableLazyList, InsertedViewInfo insertedViewInfo) {
        if (translationContext.getIsLazyCollectionDescendant()) {
            throw new IllegalStateException("Glance does not support nested list views.");
        }
        remoteViews.setPendingIntentTemplate(insertedViewInfo.getMainViewId(), PendingIntent.getActivity(translationContext.getContext(), 0, new Intent(), 184549384, emittableLazyList.getActivityOptions()));
        c.a aVar = new c.a();
        TranslationContext translationContextE = translationContext.e(insertedViewInfo.getMainViewId());
        boolean z11 = false;
        int i11 = 0;
        for (Object obj : emittableLazyList.b()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            d8.k kVar = (d8.k) obj;
            s.g(kVar, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyListItem");
            long itemId = ((EmittableLazyListItem) kVar).getItemId();
            TranslationContext translationContextF = translationContextE.f(i11, 1048576);
            List listE = u.e(kVar);
            C1933l0 layoutConfiguration = translationContext.getLayoutConfiguration();
            aVar.a(itemId, C1910d1.m(translationContextF, listE, layoutConfiguration != null ? layoutConfiguration.c(kVar) : -1));
            z11 = z11 || itemId > -4611686018427387904L;
            i11 = i12;
        }
        aVar.c(z11);
        aVar.d(C1942o0.b());
        androidx.glance.appwidget.b.a(remoteViews, translationContext.getContext(), translationContext.getAppWidgetId(), insertedViewInfo.getMainViewId(), C1910d1.k(translationContext.getLayoutSize()), aVar.b());
        C1920h.e(translationContext, remoteViews, emittableLazyList.getModifier(), insertedViewInfo);
    }

    public static final void c(RemoteViews remoteViews, TranslationContext translationContext, EmittableLazyListItem emittableLazyListItem) {
        if (emittableLazyListItem.b().size() != 1 || !s.e(emittableLazyListItem.getAlignment(), Alignment.INSTANCE.b())) {
            throw new IllegalArgumentException("Lazy list items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
        }
        C1910d1.l(remoteViews, translationContext, (d8.k) u.s0(emittableLazyListItem.b()));
    }
}
