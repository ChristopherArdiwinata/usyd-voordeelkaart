package androidx.glance.appwidget;

import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: GlanceRemoteViewsService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/glance/appwidget/a;", "", "<init>", "()V", "Landroid/widget/RemoteViews;", "remoteViews", "", "viewId", "Landroidx/glance/appwidget/c;", "items", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;ILandroidx/glance/appwidget/c;)V", "Landroid/widget/RemoteViews$RemoteCollectionItems;", "b", "(Landroidx/glance/appwidget/c;)Landroid/widget/RemoteViews$RemoteCollectionItems;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7303a = new a();

    private a() {
    }

    public final void a(RemoteViews remoteViews, int viewId, c items) {
        remoteViews.setRemoteAdapter(viewId, b(items));
    }

    public final RemoteViews.RemoteCollectionItems b(c items) {
        RemoteViews.RemoteCollectionItems.Builder viewTypeCount = new RemoteViews.RemoteCollectionItems.Builder().setHasStableIds(items.getHasStableIds()).setViewTypeCount(items.get_viewTypeCount());
        int iB = items.b();
        for (int i11 = 0; i11 < iB; i11++) {
            viewTypeCount.addItem(items.c(i11), items.d(i11));
        }
        return viewTypeCount.build();
    }
}
