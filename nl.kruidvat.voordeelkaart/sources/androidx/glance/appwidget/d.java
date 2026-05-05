package androidx.glance.appwidget;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GlanceRemoteViewsService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/glance/appwidget/d;", "", "<init>", "()V", "", "appWidgetId", "viewId", "", "sizeInfo", "b", "(IILjava/lang/String;)Ljava/lang/String;", "Landroidx/glance/appwidget/c;", "remoteCollectionItems", "Ll30/j0;", "d", "(IILjava/lang/String;Landroidx/glance/appwidget/c;)V", "a", "(IILjava/lang/String;)Landroidx/glance/appwidget/c;", "c", "(IILjava/lang/String;)V", "", "Ljava/util/Map;", "items", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Map<String, c> items = new LinkedHashMap();

    private final String b(int appWidgetId, int viewId, String sizeInfo) {
        return appWidgetId + '-' + viewId + '-' + sizeInfo;
    }

    public final c a(int appWidgetId, int viewId, String sizeInfo) {
        c cVar = this.items.get(b(appWidgetId, viewId, sizeInfo));
        return cVar == null ? c.INSTANCE.a() : cVar;
    }

    public final void c(int appWidgetId, int viewId, String sizeInfo) {
        this.items.remove(b(appWidgetId, viewId, sizeInfo));
    }

    public final void d(int appWidgetId, int viewId, String sizeInfo, c remoteCollectionItems) {
        this.items.put(b(appWidgetId, viewId, sizeInfo), remoteCollectionItems);
    }
}
