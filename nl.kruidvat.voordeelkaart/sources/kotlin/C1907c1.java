package kotlin;

import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: f8.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RemoteViewsTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lf8/c1;", "", "<init>", "()V", "Landroid/widget/RemoteViews;", "rv", "", "viewId", "childView", "stableId", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;ILandroid/widget/RemoteViews;I)V", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C1907c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1907c1 f27590a = new C1907c1();

    private C1907c1() {
    }

    public final void a(RemoteViews rv2, int viewId, RemoteViews childView, int stableId) {
        rv2.addStableView(viewId, childView, stableId);
    }
}
