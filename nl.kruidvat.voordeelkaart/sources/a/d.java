package a;

import PwJ.Tgm.Nzw;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Nzw f114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static String f116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static String f117g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f118a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f119b = 0;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f113c = CircleProgressBar.h("Xfkf[@XR\u0002bRzgPGG\u0010\u0019");
        f114d = CircleProgressBar.h("Xfkf[@XR\u0002eElrVMZO]\u0002\u0017");
        f115e = CircleProgressBar.h("Xfkf[@XR\u0002qAjuAF\u0019\n");
        f116f = CircleProgressBar.h("Xfkf[@XR\u0002sElsIGG\u0010");
        f117g = CircleProgressBar.h("UlyjNPOGGbAsjFC@AJ");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        x.f(f117g, f113c + activity.getLocalClassName(), new Throwable[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        x.f(f117g, ((String) f114d) + activity.getLocalClassName(), new Throwable[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        x.f(f117g, f115e + activity.getLocalClassName(), new Throwable[0]);
        int i11 = this.f118a + (-1);
        this.f118a = i11;
        if (i11 == 0) {
            com.cyberfend.cyfsecurity.c.f();
            com.cyberfend.cyfsecurity.c.q(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        x.f(f117g, f116f + activity.getLocalClassName(), new Throwable[0]);
        if (this.f118a == 0) {
            com.cyberfend.cyfsecurity.c.e(activity);
            com.cyberfend.cyfsecurity.c.q(true);
        }
        this.f118a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.f119b == 0) {
            com.cyberfend.cyfsecurity.c.d(activity.getApplication());
        }
        this.f119b++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f119b--;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
