package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.LocaleListCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppCompatDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c f2718a = new c(new d());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f2719b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static LocaleListCompat f2720c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static LocaleListCompat f2721d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f2722e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f2723f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f2.b<WeakReference<AppCompatDelegate>> f2724g = new f2.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f2725h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f2726i = new Object();

    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f2727a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Queue<Runnable> f2728b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f2729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Runnable f2730d;

        c(Executor executor) {
            this.f2729c = executor;
        }

        public static /* synthetic */ void a(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.b();
            }
        }

        protected void b() {
            synchronized (this.f2727a) {
                try {
                    Runnable runnablePoll = this.f2728b.poll();
                    this.f2730d = runnablePoll;
                    if (runnablePoll != null) {
                        this.f2729c.execute(runnablePoll);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f2727a) {
                try {
                    this.f2728b.add(new Runnable() { // from class: androidx.appcompat.app.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            AppCompatDelegate.c.a(this.f2737a, runnable);
                        }
                    });
                    if (this.f2730d == null) {
                        b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    AppCompatDelegate() {
    }

    static void G(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f2725h) {
            H(appCompatDelegate);
        }
    }

    private static void H(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f2725h) {
            try {
                Iterator<WeakReference<AppCompatDelegate>> it = f2724g.iterator();
                while (it.hasNext()) {
                    AppCompatDelegate appCompatDelegate2 = it.next().get();
                    if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void M(int i11) {
        if (i11 != -1 && i11 != 0 && i11 != 1 && i11 != 2 && i11 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f2719b != i11) {
            f2719b = i11;
            g();
        }
    }

    static void S(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m().e()) {
                    String strB = androidx.core.app.f.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(strB));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void T(final Context context) {
        if (x(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f2723f) {
                    return;
                }
                f2718a.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppCompatDelegate.c(context);
                    }
                });
                return;
            }
            synchronized (f2726i) {
                try {
                    LocaleListCompat localeListCompat = f2720c;
                    if (localeListCompat == null) {
                        if (f2721d == null) {
                            f2721d = LocaleListCompat.b(androidx.core.app.f.b(context));
                        }
                        if (f2721d.e()) {
                        } else {
                            f2720c = f2721d;
                        }
                    } else if (!localeListCompat.equals(f2721d)) {
                        LocaleListCompat localeListCompat2 = f2720c;
                        f2721d = localeListCompat2;
                        androidx.core.app.f.a(context, localeListCompat2.g());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        S(context);
        f2723f = true;
    }

    static void d(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f2725h) {
            H(appCompatDelegate);
            f2724g.add(new WeakReference<>(appCompatDelegate));
        }
    }

    private static void g() {
        synchronized (f2725h) {
            try {
                Iterator<WeakReference<AppCompatDelegate>> it = f2724g.iterator();
                while (it.hasNext()) {
                    AppCompatDelegate appCompatDelegate = it.next().get();
                    if (appCompatDelegate != null) {
                        appCompatDelegate.f();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    public static AppCompatDelegate j(@NonNull Activity activity, androidx.appcompat.app.d dVar) {
        return new g(activity, dVar);
    }

    @NonNull
    public static AppCompatDelegate k(@NonNull Dialog dialog, androidx.appcompat.app.d dVar) {
        return new g(dialog, dVar);
    }

    @NonNull
    public static LocaleListCompat m() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objR = r();
            if (objR != null) {
                return LocaleListCompat.h(b.a(objR));
            }
        } else {
            LocaleListCompat localeListCompat = f2720c;
            if (localeListCompat != null) {
                return localeListCompat;
            }
        }
        return LocaleListCompat.d();
    }

    public static int o() {
        return f2719b;
    }

    static Object r() {
        Context contextN;
        Iterator<WeakReference<AppCompatDelegate>> it = f2724g.iterator();
        while (it.hasNext()) {
            AppCompatDelegate appCompatDelegate = it.next().get();
            if (appCompatDelegate != null && (contextN = appCompatDelegate.n()) != null) {
                return contextN.getSystemService("locale");
            }
        }
        return null;
    }

    static LocaleListCompat t() {
        return f2720c;
    }

    static boolean x(Context context) {
        if (f2722e == null) {
            try {
                Bundle bundle = q.a(context).metaData;
                if (bundle != null) {
                    f2722e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f2722e = Boolean.FALSE;
            }
        }
        return f2722e.booleanValue();
    }

    public abstract void A();

    public abstract void B(Bundle bundle);

    public abstract void C();

    public abstract void D(Bundle bundle);

    public abstract void E();

    public abstract void F();

    public abstract boolean I(int i11);

    public abstract void J(int i11);

    public abstract void K(View view);

    public abstract void L(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void O(Toolbar toolbar);

    public abstract void Q(CharSequence charSequence);

    public abstract ActionMode R(@NonNull ActionMode.Callback callback);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean f();

    @NonNull
    public Context i(@NonNull Context context) {
        h(context);
        return context;
    }

    public abstract <T extends View> T l(int i11);

    public Context n() {
        return null;
    }

    public abstract androidx.appcompat.app.a p();

    public int q() {
        return -100;
    }

    public abstract MenuInflater s();

    public abstract ActionBar u();

    public abstract void v();

    public abstract void w();

    public abstract void y(Configuration configuration);

    public abstract void z(Bundle bundle);

    public void N(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void P(int i11) {
    }

    @Deprecated
    public void h(Context context) {
    }
}
