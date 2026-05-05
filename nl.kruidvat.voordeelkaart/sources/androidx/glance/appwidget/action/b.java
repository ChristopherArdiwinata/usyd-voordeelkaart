package androidx.glance.appwidget.action;

import android.app.PendingIntent;
import android.content.Intent;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApplyAction.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/glance/appwidget/action/b;", "", "<init>", "()V", "Landroid/widget/RemoteViews;", "rv", "", "viewId", "Landroid/app/PendingIntent;", "intent", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;ILandroid/app/PendingIntent;)V", "Landroid/content/Intent;", "b", "(Landroid/widget/RemoteViews;ILandroid/content/Intent;)V", "c", "(Landroid/widget/RemoteViews;I)V", "d", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7309a = new b();

    private b() {
    }

    public final void a(RemoteViews rv2, int viewId, PendingIntent intent) {
        rv2.setOnCheckedChangeResponse(viewId, RemoteViews.RemoteResponse.fromPendingIntent(intent));
    }

    public final void b(RemoteViews rv2, int viewId, Intent intent) {
        rv2.setOnCheckedChangeResponse(viewId, RemoteViews.RemoteResponse.fromFillInIntent(intent));
    }

    public final void c(RemoteViews rv2, int viewId) {
        rv2.setOnCheckedChangeResponse(viewId, new RemoteViews.RemoteResponse());
    }

    public final void d(RemoteViews rv2, int viewId) {
        rv2.setOnClickResponse(viewId, new RemoteViews.RemoteResponse());
    }
}
