package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import com.adyen.threeds2.R;
import h5.AndroidPointerIcon;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidComposeView.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/b0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lh5/u;", "icon", "Landroid/view/PointerIcon;", "b", "(Landroid/content/Context;Lh5/u;)Landroid/view/PointerIcon;", "Landroid/view/View;", "view", "Ll30/j0;", "a", "(Landroid/view/View;Lh5/u;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f4456a = new b0();

    private b0() {
    }

    public final void a(View view, h5.u icon) {
        PointerIcon pointerIconB = b(view.getContext(), icon);
        if (kotlin.jvm.internal.s.e(view.getPointerIcon(), pointerIconB)) {
            return;
        }
        view.setPointerIcon(pointerIconB);
    }

    public final PointerIcon b(Context context, h5.u icon) {
        return icon instanceof h5.a ? ((h5.a) icon).a() : icon instanceof AndroidPointerIcon ? PointerIcon.getSystemIcon(context, ((AndroidPointerIcon) icon).getType()) : PointerIcon.getSystemIcon(context, 1000);
    }
}
