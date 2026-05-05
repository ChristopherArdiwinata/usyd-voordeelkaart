package qa;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import com.adyen.threeds2.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;

/* JADX INFO: compiled from: BoundsHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lqa/d;", "Lqa/b;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "a", "(Landroid/app/Activity;)Landroid/graphics/Rect;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f62616b = new d();

    private d() {
    }

    @Override // qa.b
    public Rect a(Activity activity) throws Exception {
        kotlin.jvm.internal.s.i(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (a.f62611a.a(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                kotlin.jvm.internal.s.g(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                kotlin.jvm.internal.s.g(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e11) {
            if (!(e11 instanceof NoSuchFieldException) && !(e11 instanceof NoSuchMethodException) && !(e11 instanceof IllegalAccessException) && !(e11 instanceof InvocationTargetException)) {
                throw e11;
            }
            Log.w(b.INSTANCE.b(), e11);
            i.f(activity, rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        a aVar = a.f62611a;
        if (!aVar.a(activity)) {
            int iE = i.e(activity);
            int i11 = rect.bottom;
            if (i11 + iE == point.y) {
                rect.bottom = i11 + iE;
            } else {
                int i12 = rect.right;
                if (i12 + iE == point.x) {
                    rect.right = i12 + iE;
                } else if (rect.left == iE) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !aVar.a(activity)) {
            kotlin.jvm.internal.s.f(defaultDisplay);
            DisplayCutout displayCutoutD = i.d(defaultDisplay);
            if (displayCutoutD != null) {
                int i13 = rect.left;
                n nVar = n.f62624a;
                if (i13 == nVar.b(displayCutoutD)) {
                    rect.left = 0;
                }
                if (point.x - rect.right == nVar.c(displayCutoutD)) {
                    rect.right += nVar.c(displayCutoutD);
                }
                if (rect.top == nVar.d(displayCutoutD)) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == nVar.a(displayCutoutD)) {
                    rect.bottom += nVar.a(displayCutoutD);
                }
            }
        }
        return rect;
    }
}
