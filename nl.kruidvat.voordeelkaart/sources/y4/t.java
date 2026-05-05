package y4;

import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ly4/t;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "target", "Ll30/j0;", "b", "(Landroid/view/View;I)V", "c", "a", "(Landroid/view/View;)V", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f89732a = new t();

    private t() {
    }

    public final void a(View view) {
        view.resetPivot();
    }

    public final void b(View view, int target) {
        view.setOutlineAmbientShadowColor(target);
    }

    public final void c(View view, int target) {
        view.setOutlineSpotShadowColor(target);
    }
}
