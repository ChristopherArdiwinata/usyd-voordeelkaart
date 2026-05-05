package androidx.view;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.view.g0;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import z30.l;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\u000e\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\" \u0010\u0011\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000b\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/activity/g0;", "statusBarStyle", "navigationBarStyle", "Ll30/j0;", "b", "(Landroidx/activity/ComponentActivity;Landroidx/activity/g0;Landroidx/activity/g0;)V", "", "a", "I", "getDefaultLightScrim", "()I", "getDefaultLightScrim$annotations", "()V", "DefaultLightScrim", "getDefaultDarkScrim", "getDefaultDarkScrim$annotations", "DefaultDarkScrim", "Landroidx/activity/y;", "c", "Landroidx/activity/y;", "Impl", "activity_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f2624a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2625b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static y f2626c;

    public static final void a(ComponentActivity componentActivity) {
        s.i(componentActivity, "<this>");
        c(componentActivity, null, null, 3, null);
    }

    public static final void b(ComponentActivity componentActivity, g0 statusBarStyle, g0 navigationBarStyle) {
        s.i(componentActivity, "<this>");
        s.i(statusBarStyle, "statusBarStyle");
        s.i(navigationBarStyle, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        s.h(decorView, "window.decorView");
        l<Resources, Boolean> lVarB = statusBarStyle.b();
        Resources resources = decorView.getResources();
        s.h(resources, "view.resources");
        boolean zBooleanValue = lVarB.invoke(resources).booleanValue();
        l<Resources, Boolean> lVarB2 = navigationBarStyle.b();
        Resources resources2 = decorView.getResources();
        s.h(resources2, "view.resources");
        boolean zBooleanValue2 = lVarB2.invoke(resources2).booleanValue();
        y wVar = f2626c;
        if (wVar == null) {
            int i11 = Build.VERSION.SDK_INT;
            wVar = i11 >= 30 ? new w() : i11 >= 29 ? new v() : i11 >= 28 ? new u() : i11 >= 26 ? new s() : new r();
        }
        y yVar = wVar;
        Window window = componentActivity.getWindow();
        s.h(window, "window");
        yVar.b(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = componentActivity.getWindow();
        s.h(window2, "window");
        yVar.a(window2);
    }

    public static /* synthetic */ void c(ComponentActivity componentActivity, g0 g0Var, g0 g0Var2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            g0Var = g0.Companion.b(g0.INSTANCE, 0, 0, null, 4, null);
        }
        if ((i11 & 2) != 0) {
            g0Var2 = g0.Companion.b(g0.INSTANCE, f2624a, f2625b, null, 4, null);
        }
        b(componentActivity, g0Var, g0Var2);
    }
}
