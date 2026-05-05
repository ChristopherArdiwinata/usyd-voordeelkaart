package ve;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: CardViewExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroid/view/View;", "", "enable", "Ll30/j0;", "b", "(Landroid/view/View;Z)V", "Landroid/content/Context;", "context", "Landroid/app/Activity;", "a", "(Landroid/content/Context;)Landroid/app/Activity;", "card_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {
    private static final Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        kotlin.jvm.internal.s.h(baseContext, "getBaseContext(...)");
        return a(baseContext);
    }

    public static final void b(View view, boolean z11) {
        kotlin.jvm.internal.s.i(view, "<this>");
        xf.a aVar = xf.a.f87346a;
        Context context = view.getContext();
        kotlin.jvm.internal.s.h(context, "getContext(...)");
        if (aVar.a(context)) {
            return;
        }
        View rootView = view.getRootView();
        Context context2 = view.getContext();
        kotlin.jvm.internal.s.h(context2, "getContext(...)");
        Activity activityA = a(context2);
        Window window = activityA != null ? activityA.getWindow() : null;
        if (window != null && kotlin.jvm.internal.s.e(rootView, window.getDecorView())) {
            if (z11) {
                window.addFlags(8192);
                return;
            } else {
                window.clearFlags(8192);
                return;
            }
        }
        Object systemService = view.getContext().getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (windowManager == null || !(layoutParams instanceof WindowManager.LayoutParams)) {
            return;
        }
        if (z11) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.flags = 8192 | layoutParams2.flags;
        } else {
            ((WindowManager.LayoutParams) layoutParams).flags &= -8193;
        }
        try {
            windowManager.updateViewLayout(rootView, layoutParams);
        } catch (IllegalArgumentException e11) {
            sf.a aVar2 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar2)) {
                String name = view.getClass().getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                sf.b.INSTANCE.a().a(aVar2, "CO." + name, "Failed to update view layout with secure flag", e11);
            }
        }
    }
}
