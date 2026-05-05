package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class<?> f6300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f6301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f6302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f6303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f6304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f6305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f6306g = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f6307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f6308b;

        a(d dVar, Object obj) {
            this.f6307a = dVar;
            this.f6308b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6307a.f6313a = this.f6308b;
        }
    }

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f6309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f6310b;

        b(Application application, d dVar) {
            this.f6309a = application;
            this.f6310b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6309a.unregisterActivityLifecycleCallbacks(this.f6310b);
        }
    }

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f6311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f6312b;

        c(Object obj, Object obj2) {
            this.f6311a = obj;
            this.f6312b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = e.f6303d;
                if (method != null) {
                    method.invoke(this.f6311a, this.f6312b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    e.f6304e.invoke(this.f6311a, this.f6312b, Boolean.FALSE);
                }
            } catch (RuntimeException e11) {
                if (e11.getClass() == RuntimeException.class && e11.getMessage() != null && e11.getMessage().startsWith("Unable to stop")) {
                    throw e11;
                }
            } catch (Throwable th2) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th2);
            }
        }
    }

    static {
        Class<?> clsA = a();
        f6300a = clsA;
        f6301b = b();
        f6302c = f();
        f6303d = d(clsA);
        f6304e = c(clsA);
        f6305f = e(clsA);
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        if (g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i11 = Build.VERSION.SDK_INT;
        return i11 == 26 || i11 == 27;
    }

    protected static boolean h(Object obj, int i11, Activity activity) {
        try {
            Object obj2 = f6302c.get(activity);
            if (obj2 == obj && activity.hashCode() == i11) {
                f6306g.postAtFrontOfQueue(new c(f6301b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th2) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th2);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f6305f == null) {
            return false;
        }
        if (f6304e == null && f6303d == null) {
            return false;
        }
        try {
            Object obj2 = f6302c.get(activity);
            if (obj2 == null || (obj = f6301b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            Handler handler = f6306g;
            handler.post(new a(dVar, obj2));
            try {
                if (g()) {
                    Method method = f6305f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable th2) {
                f6306g.post(new b(application, dVar));
                throw th2;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ActivityRecreator.java */
    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Activity f6314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f6315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f6316d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6317e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f6318f = false;

        d(Activity activity) {
            this.f6314b = activity;
            this.f6315c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f6314b == activity) {
                this.f6314b = null;
                this.f6317e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f6317e || this.f6318f || this.f6316d || !e.h(this.f6313a, this.f6315c, activity)) {
                return;
            }
            this.f6318f = true;
            this.f6313a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f6314b == activity) {
                this.f6316d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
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
}
