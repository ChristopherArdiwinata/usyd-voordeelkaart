package k8;

import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: CompoundButtonApi31Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lk8/c;", "", "<init>", "()V", "Landroid/widget/RemoteViews;", "rv", "", "viewId", "", "checked", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;IZ)V", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f43434a = new c();

    private c() {
    }

    public final void a(RemoteViews rv2, int viewId, boolean checked) {
        rv2.setCompoundButtonChecked(viewId, checked);
    }
}
