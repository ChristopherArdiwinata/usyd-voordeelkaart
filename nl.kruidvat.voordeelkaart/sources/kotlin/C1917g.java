package kotlin;

import android.widget.RemoteViews;
import androidx.core.widget.l;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.j0;
import r8.d;

/* JADX INFO: renamed from: f8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplyModifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lf8/g;", "", "<init>", "()V", "Landroid/widget/RemoteViews;", "rv", "", "viewId", "Lr8/d;", OTUXParamsKeys.OT_UX_WIDTH, "Ll30/j0;", "c", "(Landroid/widget/RemoteViews;ILr8/d;)V", OTUXParamsKeys.OT_UX_HEIGHT, "b", "radius", "a", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C1917g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1917g f27717a = new C1917g();

    private C1917g() {
    }

    public final void a(RemoteViews rv2, int viewId, d radius) {
        l.A(rv2, viewId, true);
        if (radius instanceof d.a) {
            rv2.setViewOutlinePreferredRadius(viewId, ((d.a) radius).getDp(), 1);
        } else {
            if (radius instanceof d.C1016d) {
                rv2.setViewOutlinePreferredRadiusDimen(viewId, ((d.C1016d) radius).a());
                return;
            }
            throw new IllegalStateException(("Rounded corners should not be " + radius.getClass().getCanonicalName()).toString());
        }
    }

    public final void b(RemoteViews rv2, int viewId, d height) {
        if (height instanceof d.e) {
            rv2.setViewLayoutHeight(viewId, -2.0f, 0);
        } else if (height instanceof d.b) {
            rv2.setViewLayoutHeight(viewId, 0.0f, 0);
        } else if (height instanceof d.a) {
            rv2.setViewLayoutHeight(viewId, ((d.a) height).getDp(), 1);
        } else if (height instanceof d.C1016d) {
            rv2.setViewLayoutHeightDimen(viewId, ((d.C1016d) height).a());
        } else {
            if (!s.e(height, d.c.f64817a)) {
                throw new NoWhenBranchMatchedException();
            }
            rv2.setViewLayoutHeight(viewId, -1.0f, 0);
        }
        j0 j0Var = j0.f45804a;
    }

    public final void c(RemoteViews rv2, int viewId, d width) {
        if (width instanceof d.e) {
            rv2.setViewLayoutWidth(viewId, -2.0f, 0);
        } else if (width instanceof d.b) {
            rv2.setViewLayoutWidth(viewId, 0.0f, 0);
        } else if (width instanceof d.a) {
            rv2.setViewLayoutWidth(viewId, ((d.a) width).getDp(), 1);
        } else if (width instanceof d.C1016d) {
            rv2.setViewLayoutWidthDimen(viewId, ((d.C1016d) width).a());
        } else {
            if (!s.e(width, d.c.f64817a)) {
                throw new NoWhenBranchMatchedException();
            }
            rv2.setViewLayoutWidth(viewId, -1.0f, 0);
        }
        j0 j0Var = j0.f45804a;
    }
}
