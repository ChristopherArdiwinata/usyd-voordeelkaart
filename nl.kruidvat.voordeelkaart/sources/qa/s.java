package qa;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.view.Display;
import android.view.WindowManager;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import pa.WindowMetrics;

/* JADX INFO: compiled from: WindowMetricsCompatHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lqa/s;", "Lqa/p;", "<init>", "()V", "Landroid/content/Context;", "context", "Lqa/k;", "densityCompatHelper", "Lpa/a;", "a", "(Landroid/content/Context;Lqa/k;)Lpa/a;", "Landroid/app/Activity;", "activity", "b", "(Landroid/app/Activity;Lqa/k;)Lpa/a;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f62630b = new s();

    private s() {
    }

    @Override // qa.p
    public WindowMetrics a(Context context, k densityCompatHelper) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(densityCompatHelper, "densityCompatHelper");
        Context contextA = j.f62619a.a(context);
        if (contextA instanceof Activity) {
            return b((Activity) contextA, densityCompatHelper);
        }
        if (!(contextA instanceof InputMethodService) && !(contextA instanceof Application)) {
            throw new IllegalArgumentException("Must provide a UiContext or Application Context");
        }
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        o oVar = o.f62625a;
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        kotlin.jvm.internal.s.h(defaultDisplay, "getDefaultDisplay(...)");
        Point pointA = oVar.a(defaultDisplay);
        return new WindowMetrics(new Rect(0, 0, pointA.x, pointA.y), densityCompatHelper.a(context));
    }

    public WindowMetrics b(Activity activity, k densityCompatHelper) {
        kotlin.jvm.internal.s.i(activity, "activity");
        kotlin.jvm.internal.s.i(densityCompatHelper, "densityCompatHelper");
        return new WindowMetrics(new oa.a(b.INSTANCE.a().a(activity)), densityCompatHelper.a(activity));
    }
}
