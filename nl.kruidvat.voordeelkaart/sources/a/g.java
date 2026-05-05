package a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Pair;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f148d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f149a = new ArrayList();

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f146b = CircleProgressBar.h("Xfkf[@XR\u0002SElsIGG\u0010\u0019");
        f147c = CircleProgressBar.h("[d|dJ[C^LEeicJVnKWYPKO");
        f148d = CircleProgressBar.h("Xfkf[@XR\u0002QAjuAF\u0019\n");
    }

    public String b() {
        try {
            String str = "";
            for (Pair pair : this.f149a) {
                str = str + ((String) pair.first) + "," + pair.second + ";";
            }
            this.f149a.clear();
            return str;
        } catch (Exception e11) {
            e0.c(e11);
            return "";
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.f149a.size() < 10) {
            this.f149a.add(new Pair("2", Long.valueOf(System.currentTimeMillis())));
        }
        x.f(f147c, f148d + activity.getLocalClassName(), new Throwable[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.f149a.size() < 10) {
            this.f149a.add(new Pair("3", Long.valueOf(System.currentTimeMillis())));
        }
        x.f(f147c, f146b + activity.getLocalClassName(), new Throwable[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
