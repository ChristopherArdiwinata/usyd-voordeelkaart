package k8;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.glance.appwidget.c;
import com.adyen.threeds2.R;
import h8.EmittableLazyVerticalGridListItem;
import h8.g;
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

/* JADX INFO: compiled from: LazyVerticalGridTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "Lh8/d;", "element", "Ll30/j0;", "b", "(Landroid/widget/RemoteViews;Lf8/m1;Lh8/d;)V", "Lf8/k0;", "viewDef", "c", "(Landroid/widget/RemoteViews;Lf8/m1;Lh8/d;Lf8/k0;)V", "Lh8/f;", "d", "(Landroid/widget/RemoteViews;Lf8/m1;Lh8/f;)V", "Lh8/g;", "Lf8/r0;", "a", "(Lh8/g;)Lf8/r0;", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    private static final EnumC1951r0 a(h8.g gVar) {
        return s.e(gVar, new g.b(1)) ? EnumC1951r0.VerticalGridOneColumn : s.e(gVar, new g.b(2)) ? EnumC1951r0.VerticalGridTwoColumns : s.e(gVar, new g.b(3)) ? EnumC1951r0.VerticalGridThreeColumns : s.e(gVar, new g.b(4)) ? EnumC1951r0.VerticalGridFourColumns : s.e(gVar, new g.b(5)) ? EnumC1951r0.VerticalGridFiveColumns : EnumC1951r0.VerticalGridAutoFit;
    }

    public static final void b(RemoteViews remoteViews, TranslationContext translationContext, h8.d dVar) {
        c(remoteViews, translationContext, dVar, C1942o0.d(remoteViews, translationContext, a(dVar.i()), dVar.getModifier()));
    }

    private static final void c(RemoteViews remoteViews, TranslationContext translationContext, h8.d dVar, InsertedViewInfo insertedViewInfo) {
        int count;
        if (translationContext.getIsLazyCollectionDescendant()) {
            throw new IllegalStateException("Glance does not support nested list views.");
        }
        h8.g gVarI = dVar.i();
        if ((gVarI instanceof g.b) && (1 > (count = ((g.b) gVarI).getCount()) || count >= 6)) {
            throw new IllegalArgumentException("Only counts from 1 to 5 are supported.");
        }
        remoteViews.setPendingIntentTemplate(insertedViewInfo.getMainViewId(), PendingIntent.getActivity(translationContext.getContext(), 0, new Intent(), 184549384, dVar.h()));
        c.a aVar = new c.a();
        TranslationContext translationContextE = translationContext.e(insertedViewInfo.getMainViewId());
        boolean z11 = false;
        int i11 = 0;
        for (Object obj : dVar.b()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            d8.k kVar = (d8.k) obj;
            s.g(kVar, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyVerticalGridListItem");
            long itemId = ((EmittableLazyVerticalGridListItem) kVar).getItemId();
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
        if (Build.VERSION.SDK_INT >= 31 && (gVarI instanceof g.a)) {
            androidx.core.widget.l.b(remoteViews, insertedViewInfo.getMainViewId(), ((g.a) gVarI).a(), 1);
        }
        C1920h.e(translationContext, remoteViews, dVar.getModifier(), insertedViewInfo);
    }

    public static final void d(RemoteViews remoteViews, TranslationContext translationContext, EmittableLazyVerticalGridListItem emittableLazyVerticalGridListItem) {
        if (emittableLazyVerticalGridListItem.b().size() != 1 || !s.e(emittableLazyVerticalGridListItem.getAlignment(), Alignment.INSTANCE.b())) {
            throw new IllegalArgumentException("Lazy vertical grid items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
        }
        C1910d1.l(remoteViews, translationContext, (d8.k) u.s0(emittableLazyVerticalGridListItem.b()));
    }
}
