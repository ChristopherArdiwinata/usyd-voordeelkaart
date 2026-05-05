package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.e;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.s0;
import androidx.appcompat.widget.z;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.b0;
import androidx.core.view.n;
import androidx.core.view.x0;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import d7.h;
import f2.l1;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class g extends AppCompatDelegate implements e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private static final l1<String, Integer> f2739t2 = new l1<>();

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private static final boolean f2740u2 = false;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private static final int[] f2741v2 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final boolean f2742w2 = !"robolectric".equals(Build.FINGERPRINT);
    ActionMode A;
    ActionBarContextView B;
    PopupWindow C;
    Runnable D;
    ViewPropertyAnimatorCompat E;
    private boolean F;
    private boolean H;
    ViewGroup L;
    private TextView M;
    private View N;
    private boolean Q;
    private s[] W1;
    private boolean X;
    private s X1;
    boolean Y;
    private boolean Y1;
    boolean Z;
    private boolean Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private boolean f2743a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    boolean f2744b2;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private Configuration f2745c2;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    boolean f2746d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private int f2747d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private int f2748e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private int f2749f2;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private boolean f2750g2;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private p f2751h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private p f2752i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Object f2753j;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    boolean f2754j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Context f2755k;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    int f2756k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window f2757l;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private final Runnable f2758l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f2759m;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private boolean f2760m2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.d f2761n;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private Rect f2762n2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ActionBar f2763o;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private Rect f2764o2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    MenuInflater f2765p;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private androidx.appcompat.app.p f2766p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f2767q;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private androidx.appcompat.app.r f2768q2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private z f2769r;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private OnBackInvokedDispatcher f2770r2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    boolean f2771s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private OnBackInvokedCallback f2772s2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private h f2773x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    boolean f2774x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private t f2775y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f2776y1;

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            if ((gVar.f2756k2 & 1) != 0) {
                gVar.k0(0);
            }
            g gVar2 = g.this;
            if ((gVar2.f2756k2 & 4096) != 0) {
                gVar2.k0(108);
            }
            g gVar3 = g.this;
            gVar3.f2754j2 = false;
            gVar3.f2756k2 = 0;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class b implements b0 {
        b() {
        }

        @Override // androidx.core.view.b0
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            int iL = windowInsetsCompat.l();
            int iG1 = g.this.g1(windowInsetsCompat, null);
            if (iL != iG1) {
                windowInsetsCompat = windowInsetsCompat.r(windowInsetsCompat.j(), iG1, windowInsetsCompat.k(), windowInsetsCompat.i());
            }
            return ViewCompat.U(view, windowInsetsCompat);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class d implements Runnable {

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends x0 {
            a() {
            }

            @Override // androidx.core.view.w0
            public void b(View view) {
                g.this.B.setAlpha(1.0f);
                g.this.E.g(null);
                g.this.E = null;
            }

            @Override // androidx.core.view.x0, androidx.core.view.w0
            public void c(View view) {
                g.this.B.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.C.showAtLocation(gVar.B, 55, 0, 0);
            g.this.l0();
            if (!g.this.W0()) {
                g.this.B.setAlpha(1.0f);
                g.this.B.setVisibility(0);
            } else {
                g.this.B.setAlpha(0.0f);
                g gVar2 = g.this;
                gVar2.E = ViewCompat.f(gVar2.B).b(1.0f);
                g.this.E.g(new a());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class e extends x0 {
        e() {
        }

        @Override // androidx.core.view.w0
        public void b(View view) {
            g.this.B.setAlpha(1.0f);
            g.this.E.g(null);
            g.this.E = null;
        }

        @Override // androidx.core.view.x0, androidx.core.view.w0
        public void c(View view) {
            g.this.B.setVisibility(0);
            if (g.this.B.getParent() instanceof View) {
                ViewCompat.g0((View) g.this.B.getParent());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class f implements androidx.appcompat.app.a {
        f() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    interface InterfaceC0029g {
        boolean a(int i11);

        View onCreatePanelView(int i11);
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class h implements j.a {
        h() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar, boolean z11) {
            g.this.b0(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(@NonNull androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackX0 = g.this.x0();
            if (callbackX0 == null) {
                return true;
            }
            callbackX0.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class i implements ActionMode.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ActionMode.Callback f2785a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends x0 {
            a() {
            }

            @Override // androidx.core.view.w0
            public void b(View view) {
                g.this.B.setVisibility(8);
                g gVar = g.this;
                PopupWindow popupWindow = gVar.C;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (gVar.B.getParent() instanceof View) {
                    ViewCompat.g0((View) g.this.B.getParent());
                }
                g.this.B.k();
                g.this.E.g(null);
                g gVar2 = g.this;
                gVar2.E = null;
                ViewCompat.g0(gVar2.L);
            }
        }

        public i(ActionMode.Callback callback) {
            this.f2785a = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public void a(ActionMode actionMode) {
            this.f2785a.a(actionMode);
            g gVar = g.this;
            if (gVar.C != null) {
                gVar.f2757l.getDecorView().removeCallbacks(g.this.D);
            }
            g gVar2 = g.this;
            if (gVar2.B != null) {
                gVar2.l0();
                g gVar3 = g.this;
                gVar3.E = ViewCompat.f(gVar3.B).b(0.0f);
                g.this.E.g(new a());
            }
            g gVar4 = g.this;
            androidx.appcompat.app.d dVar = gVar4.f2761n;
            if (dVar != null) {
                dVar.onSupportActionModeFinished(gVar4.A);
            }
            g gVar5 = g.this;
            gVar5.A = null;
            ViewCompat.g0(gVar5.L);
            g.this.e1();
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean b(ActionMode actionMode, Menu menu) {
            return this.f2785a.b(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean c(ActionMode actionMode, MenuItem menuItem) {
            return this.f2785a.c(actionMode, menuItem);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean d(ActionMode actionMode, Menu menu) {
            ViewCompat.g0(g.this.L);
            return this.f2785a.d(actionMode, menu);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class j {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class k {
        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static LocaleListCompat b(Configuration configuration) {
            return LocaleListCompat.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(LocaleListCompat localeListCompat) {
            LocaleList.setDefault(LocaleList.forLanguageTags(localeListCompat.g()));
        }

        static void d(Configuration configuration, LocaleListCompat localeListCompat) {
            configuration.setLocales(LocaleList.forLanguageTags(localeListCompat.g()));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class l {
        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i11 = configuration.colorMode & 3;
            int i12 = configuration2.colorMode;
            if (i11 != (i12 & 3)) {
                configuration3.colorMode |= i12 & 3;
            }
            int i13 = configuration.colorMode & 12;
            int i14 = configuration2.colorMode;
            if (i13 != (i14 & 12)) {
                configuration3.colorMode |= i14 & 12;
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class m {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final g gVar) {
            Objects.requireNonNull(gVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.l
                public final void onBackInvoked() {
                    gVar.F0();
                }
            };
            androidx.appcompat.app.k.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.k.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.j.a(obj2));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class n extends androidx.appcompat.view.h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC0029g f2788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2791e;

        n(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f2790d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f2790d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f2789c = true;
                callback.onContentChanged();
            } finally {
                this.f2789c = false;
            }
        }

        public void d(Window.Callback callback, int i11, Menu menu) {
            try {
                this.f2791e = true;
                callback.onPanelClosed(i11, menu);
            } finally {
                this.f2791e = false;
            }
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f2790d ? a().dispatchKeyEvent(keyEvent) : g.this.j0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || g.this.I0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(InterfaceC0029g interfaceC0029g) {
            this.f2788b = interfaceC0029g;
        }

        final android.view.ActionMode f(ActionMode.Callback callback) {
            e.a aVar = new e.a(g.this.f2755k, callback);
            androidx.appcompat.view.ActionMode actionModeR = g.this.R(aVar);
            if (actionModeR != null) {
                return aVar.e(actionModeR);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f2789c) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i11, Menu menu) {
            if (i11 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i11, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public View onCreatePanelView(int i11) {
            View viewOnCreatePanelView;
            InterfaceC0029g interfaceC0029g = this.f2788b;
            return (interfaceC0029g == null || (viewOnCreatePanelView = interfaceC0029g.onCreatePanelView(i11)) == null) ? super.onCreatePanelView(i11) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public boolean onMenuOpened(int i11, Menu menu) {
            super.onMenuOpened(i11, menu);
            g.this.L0(i11);
            return true;
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public void onPanelClosed(int i11, Menu menu) {
            if (this.f2791e) {
                a().onPanelClosed(i11, menu);
            } else {
                super.onPanelClosed(i11, menu);
                g.this.M0(i11);
            }
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public boolean onPreparePanel(int i11, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i11 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.b0(true);
            }
            InterfaceC0029g interfaceC0029g = this.f2788b;
            boolean zOnPreparePanel = interfaceC0029g != null && interfaceC0029g.a(i11);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i11, view, menu);
            }
            if (eVar != null) {
                eVar.b0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i11) {
            androidx.appcompat.view.menu.e eVar;
            s sVarV0 = g.this.v0(0, true);
            if (sVarV0 == null || (eVar = sVarV0.f2810j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i11);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i11);
            }
        }

        @Override // android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.h, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i11) {
            return (g.this.D0() && i11 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i11);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class o extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f2793c;

        o(@NonNull Context context) {
            super();
            this.f2793c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.g.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.g.p
        public int c() {
            return j.a(this.f2793c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.g.p
        public void d() {
            g.this.f();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f2795a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                p.this.d();
            }
        }

        p() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f2795a;
            if (broadcastReceiver != null) {
                try {
                    g.this.f2755k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f2795a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f2795a == null) {
                this.f2795a = new a();
            }
            g.this.f2755k.registerReceiver(this.f2795a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class q extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final w f2798c;

        q(@NonNull w wVar) {
            super();
            this.f2798c = wVar;
        }

        @Override // androidx.appcompat.app.g.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.g.p
        public int c() {
            return this.f2798c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.g.p
        public void d() {
            g.this.f();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class r extends ContentFrameLayout {
        public r(Context context) {
            super(context);
        }

        private boolean a(int i11, int i12) {
            return i11 < -5 || i12 < -5 || i11 > getWidth() + 5 || i12 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return g.this.j0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            g.this.d0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i11) {
            setBackgroundDrawable(i0.a.b(getContext(), i11));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    protected static final class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2804d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2805e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2806f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f2807g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f2808h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f2809i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f2810j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f2811k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f2812l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f2813m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f2814n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f2815o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f2816p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f2817q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f2818r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f2819s;

        s(int i11) {
            this.f2801a = i11;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.f2810j == null) {
                return null;
            }
            if (this.f2811k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f2812l, h0.g.f33215j);
                this.f2811k = cVar;
                cVar.d(aVar);
                this.f2810j.b(this.f2811k);
            }
            return this.f2811k.j(this.f2807g);
        }

        public boolean b() {
            if (this.f2808h == null) {
                return false;
            }
            return this.f2809i != null || this.f2811k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f2810j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.P(this.f2811k);
            }
            this.f2810j = eVar;
            if (eVar == null || (cVar = this.f2811k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(h0.a.f33104a, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            }
            themeNewTheme.resolveAttribute(h0.a.J, typedValue, true);
            int i12 = typedValue.resourceId;
            if (i12 != 0) {
                themeNewTheme.applyStyle(i12, true);
            } else {
                themeNewTheme.applyStyle(h0.i.f33243d, true);
            }
            androidx.appcompat.view.c cVar = new androidx.appcompat.view.c(context, 0);
            cVar.getTheme().setTo(themeNewTheme);
            this.f2812l = cVar;
            TypedArray typedArrayObtainStyledAttributes = cVar.obtainStyledAttributes(h0.j.f33374y0);
            this.f2802b = typedArrayObtainStyledAttributes.getResourceId(h0.j.B0, 0);
            this.f2806f = typedArrayObtainStyledAttributes.getResourceId(h0.j.A0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class t implements j.a {
        t() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar, boolean z11) {
            androidx.appcompat.view.menu.e eVarD = eVar.D();
            boolean z12 = eVarD != eVar;
            g gVar = g.this;
            if (z12) {
                eVar = eVarD;
            }
            s sVarO0 = gVar.o0(eVar);
            if (sVarO0 != null) {
                if (!z12) {
                    g.this.e0(sVarO0, z11);
                } else {
                    g.this.a0(sVarO0.f2801a, sVarO0, eVarD);
                    g.this.e0(sVarO0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(@NonNull androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackX0;
            if (eVar != eVar.D()) {
                return true;
            }
            g gVar = g.this;
            if (!gVar.Y || (callbackX0 = gVar.x0()) == null || g.this.f2744b2) {
                return true;
            }
            callbackX0.onMenuOpened(108, eVar);
            return true;
        }
    }

    g(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private boolean A0(s sVar) {
        sVar.d(q0());
        sVar.f2807g = new r(sVar.f2812l);
        sVar.f2803c = 81;
        return true;
    }

    private boolean B0(s sVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f2755k;
        int i11 = sVar.f2801a;
        if ((i11 == 0 || i11 == 108) && this.f2769r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(h0.a.f33110g, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(h0.a.f33111h, typedValue, true);
            } else {
                theme.resolveAttribute(h0.a.f33111h, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.c cVar = new androidx.appcompat.view.c(context, 0);
                cVar.getTheme().setTo(themeNewTheme);
                context = cVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.S(this);
        sVar.c(eVar);
        return true;
    }

    private void C0(int i11) {
        this.f2756k2 = (1 << i11) | this.f2756k2;
        if (this.f2754j2) {
            return;
        }
        ViewCompat.b0(this.f2757l.getDecorView(), this.f2758l2);
        this.f2754j2 = true;
    }

    private boolean H0(int i11, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        s sVarV0 = v0(i11, true);
        if (sVarV0.f2815o) {
            return false;
        }
        return R0(sVarV0, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean K0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            androidx.appcompat.view.ActionMode r0 = r4.A
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.g$s r2 = r4.v0(r5, r0)
            if (r5 != 0) goto L43
            androidx.appcompat.widget.z r5 = r4.f2769r
            if (r5 == 0) goto L43
            boolean r5 = r5.a()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.f2755k
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            androidx.appcompat.widget.z r5 = r4.f2769r
            boolean r5 = r5.d()
            if (r5 != 0) goto L3c
            boolean r5 = r4.f2744b2
            if (r5 != 0) goto L62
            boolean r5 = r4.R0(r2, r6)
            if (r5 == 0) goto L62
            androidx.appcompat.widget.z r5 = r4.f2769r
            boolean r0 = r5.c()
            goto L68
        L3c:
            androidx.appcompat.widget.z r5 = r4.f2769r
            boolean r0 = r5.b()
            goto L68
        L43:
            boolean r5 = r2.f2815o
            if (r5 != 0) goto L64
            boolean r3 = r2.f2814n
            if (r3 == 0) goto L4c
            goto L64
        L4c:
            boolean r5 = r2.f2813m
            if (r5 == 0) goto L62
            boolean r5 = r2.f2818r
            if (r5 == 0) goto L5b
            r2.f2813m = r1
            boolean r5 = r4.R0(r2, r6)
            goto L5c
        L5b:
            r5 = r0
        L5c:
            if (r5 == 0) goto L62
            r4.O0(r2, r6)
            goto L68
        L62:
            r0 = r1
            goto L68
        L64:
            r4.e0(r2, r0)
            r0 = r5
        L68:
            if (r0 == 0) goto L85
            android.content.Context r5 = r4.f2755k
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L7e
            r5.playSoundEffect(r1)
            return r0
        L7e:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r6 = "Couldn't get audio manager"
            android.util.Log.w(r5, r6)
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.K0(int, android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void O0(androidx.appcompat.app.g.s r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.O0(androidx.appcompat.app.g$s, android.view.KeyEvent):void");
    }

    private boolean Q0(s sVar, int i11, KeyEvent keyEvent, int i12) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((sVar.f2813m || R0(sVar, keyEvent)) && (eVar = sVar.f2810j) != null) {
            zPerformShortcut = eVar.performShortcut(i11, keyEvent, i12);
        }
        if (zPerformShortcut && (i12 & 1) == 0 && this.f2769r == null) {
            e0(sVar, true);
        }
        return zPerformShortcut;
    }

    private boolean R0(s sVar, KeyEvent keyEvent) {
        z zVar;
        z zVar2;
        z zVar3;
        if (this.f2744b2) {
            return false;
        }
        if (sVar.f2813m) {
            return true;
        }
        s sVar2 = this.X1;
        if (sVar2 != null && sVar2 != sVar) {
            e0(sVar2, false);
        }
        Window.Callback callbackX0 = x0();
        if (callbackX0 != null) {
            sVar.f2809i = callbackX0.onCreatePanelView(sVar.f2801a);
        }
        int i11 = sVar.f2801a;
        boolean z11 = i11 == 0 || i11 == 108;
        if (z11 && (zVar3 = this.f2769r) != null) {
            zVar3.setMenuPrepared();
        }
        if (sVar.f2809i == null && (!z11 || !(P0() instanceof u))) {
            androidx.appcompat.view.menu.e eVar = sVar.f2810j;
            if (eVar == null || sVar.f2818r) {
                if (eVar == null && (!B0(sVar) || sVar.f2810j == null)) {
                    return false;
                }
                if (z11 && this.f2769r != null) {
                    if (this.f2773x == null) {
                        this.f2773x = new h();
                    }
                    this.f2769r.setMenu(sVar.f2810j, this.f2773x);
                }
                sVar.f2810j.e0();
                if (!callbackX0.onCreatePanelMenu(sVar.f2801a, sVar.f2810j)) {
                    sVar.c(null);
                    if (z11 && (zVar = this.f2769r) != null) {
                        zVar.setMenu(null, this.f2773x);
                    }
                    return false;
                }
                sVar.f2818r = false;
            }
            sVar.f2810j.e0();
            Bundle bundle = sVar.f2819s;
            if (bundle != null) {
                sVar.f2810j.Q(bundle);
                sVar.f2819s = null;
            }
            if (!callbackX0.onPreparePanel(0, sVar.f2809i, sVar.f2810j)) {
                if (z11 && (zVar2 = this.f2769r) != null) {
                    zVar2.setMenu(null, this.f2773x);
                }
                sVar.f2810j.d0();
                return false;
            }
            boolean z12 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            sVar.f2816p = z12;
            sVar.f2810j.setQwertyMode(z12);
            sVar.f2810j.d0();
        }
        sVar.f2813m = true;
        sVar.f2814n = false;
        this.X1 = sVar;
        return true;
    }

    private void S0(boolean z11) {
        z zVar = this.f2769r;
        if (zVar == null || !zVar.a() || (ViewConfiguration.get(this.f2755k).hasPermanentMenuKey() && !this.f2769r.e())) {
            s sVarV0 = v0(0, true);
            sVarV0.f2817q = true;
            e0(sVarV0, false);
            O0(sVarV0, null);
            return;
        }
        Window.Callback callbackX0 = x0();
        if (this.f2769r.d() && z11) {
            this.f2769r.b();
            if (this.f2744b2) {
                return;
            }
            callbackX0.onPanelClosed(108, v0(0, true).f2810j);
            return;
        }
        if (callbackX0 == null || this.f2744b2) {
            return;
        }
        if (this.f2754j2 && (this.f2756k2 & 1) != 0) {
            this.f2757l.getDecorView().removeCallbacks(this.f2758l2);
            this.f2758l2.run();
        }
        s sVarV02 = v0(0, true);
        androidx.appcompat.view.menu.e eVar = sVarV02.f2810j;
        if (eVar == null || sVarV02.f2818r || !callbackX0.onPreparePanel(0, sVarV02.f2809i, eVar)) {
            return;
        }
        callbackX0.onMenuOpened(108, sVarV02.f2810j);
        this.f2769r.c();
    }

    private int T0(int i11) {
        if (i11 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i11 != 9) {
            return i11;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean U(boolean z11) {
        return V(z11, true);
    }

    private boolean V(boolean z11, boolean z12) {
        if (this.f2744b2) {
            return false;
        }
        int iZ = Z();
        int iE0 = E0(this.f2755k, iZ);
        LocaleListCompat localeListCompatY = Build.VERSION.SDK_INT < 33 ? Y(this.f2755k) : null;
        if (!z12 && localeListCompatY != null) {
            localeListCompatY = u0(this.f2755k.getResources().getConfiguration());
        }
        boolean zD1 = d1(iE0, localeListCompatY, z11);
        if (iZ == 0) {
            t0(this.f2755k).e();
        } else {
            p pVar = this.f2751h2;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iZ == 3) {
            s0(this.f2755k).e();
            return zD1;
        }
        p pVar2 = this.f2752i2;
        if (pVar2 != null) {
            pVar2.a();
        }
        return zD1;
    }

    private void W() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.L.findViewById(R.id.content);
        View decorView = this.f2757l.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f2755k.obtainStyledAttributes(h0.j.f33374y0);
        typedArrayObtainStyledAttributes.getValue(h0.j.K0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(h0.j.L0, contentFrameLayout.getMinWidthMinor());
        int i11 = h0.j.I0;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            typedArrayObtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedWidthMajor());
        }
        int i12 = h0.j.J0;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            typedArrayObtainStyledAttributes.getValue(i12, contentFrameLayout.getFixedWidthMinor());
        }
        int i13 = h0.j.G0;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            typedArrayObtainStyledAttributes.getValue(i13, contentFrameLayout.getFixedHeightMajor());
        }
        int i14 = h0.j.H0;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            typedArrayObtainStyledAttributes.getValue(i14, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void X(@NonNull Window window) {
        if (this.f2757l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f2759m = nVar;
        window.setCallback(nVar);
        s0 s0VarU = s0.u(this.f2755k, null, f2741v2);
        Drawable drawableH = s0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        s0VarU.x();
        this.f2757l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f2770r2 != null) {
            return;
        }
        N(null);
    }

    private boolean X0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f2757l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int Z() {
        int i11 = this.f2747d2;
        return i11 != -100 ? i11 : AppCompatDelegate.o();
    }

    private void a1() {
        if (this.H) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private androidx.appcompat.app.c b1() {
        for (Context baseContext = this.f2755k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void c0() {
        p pVar = this.f2751h2;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.f2752i2;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c1(Configuration configuration) {
        Activity activity = (Activity) this.f2753j;
        if (activity instanceof LifecycleOwner) {
            if (((LifecycleOwner) activity).getLifecycle().getState().b(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f2743a2 || this.f2744b2) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean d1(int r11, androidx.core.os.LocaleListCompat r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.d1(int, androidx.core.os.LocaleListCompat, boolean):boolean");
    }

    @NonNull
    private Configuration f0(@NonNull Context context, int i11, LocaleListCompat localeListCompat, Configuration configuration, boolean z11) {
        int i12 = i11 != 1 ? i11 != 2 ? z11 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i12 | (configuration2.uiMode & (-49));
        if (localeListCompat != null) {
            U0(configuration2, localeListCompat);
        }
        return configuration2;
    }

    private void f1(int i11, LocaleListCompat localeListCompat, boolean z11, Configuration configuration) {
        Resources resources = this.f2755k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i11 | (resources.getConfiguration().uiMode & (-49));
        if (localeListCompat != null) {
            U0(configuration2, localeListCompat);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            androidx.appcompat.app.t.a(resources);
        }
        int i12 = this.f2748e2;
        if (i12 != 0) {
            this.f2755k.setTheme(i12);
            this.f2755k.getTheme().applyStyle(this.f2748e2, true);
        }
        if (z11 && (this.f2753j instanceof Activity)) {
            c1(configuration2);
        }
    }

    private ViewGroup g0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f2755k.obtainStyledAttributes(h0.j.f33374y0);
        int i11 = h0.j.D0;
        if (!typedArrayObtainStyledAttributes.hasValue(i11)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(h0.j.M0, false)) {
            I(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i11, false)) {
            I(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(h0.j.E0, false)) {
            I(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(h0.j.F0, false)) {
            I(10);
        }
        this.f2771s1 = typedArrayObtainStyledAttributes.getBoolean(h0.j.f33379z0, false);
        typedArrayObtainStyledAttributes.recycle();
        n0();
        this.f2757l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2755k);
        if (this.f2774x1) {
            viewGroup = this.f2746d1 ? (ViewGroup) layoutInflaterFrom.inflate(h0.g.f33220o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(h0.g.f33219n, (ViewGroup) null);
        } else if (this.f2771s1) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(h0.g.f33211f, (ViewGroup) null);
            this.Z = false;
            this.Y = false;
        } else if (this.Y) {
            TypedValue typedValue = new TypedValue();
            this.f2755k.getTheme().resolveAttribute(h0.a.f33110g, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.c(this.f2755k, typedValue.resourceId) : this.f2755k).inflate(h0.g.f33221p, (ViewGroup) null);
            z zVar = (z) viewGroup.findViewById(h0.f.f33195p);
            this.f2769r = zVar;
            zVar.setWindowCallback(x0());
            if (this.Z) {
                this.f2769r.f(109);
            }
            if (this.Q) {
                this.f2769r.f(2);
            }
            if (this.X) {
                this.f2769r.f(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.Y + ", windowActionBarOverlay: " + this.Z + ", android:windowIsFloating: " + this.f2771s1 + ", windowActionModeOverlay: " + this.f2746d1 + ", windowNoTitle: " + this.f2774x1 + " }");
        }
        ViewCompat.u0(viewGroup, new b());
        if (this.f2769r == null) {
            this.M = (TextView) viewGroup.findViewById(h0.f.M);
        }
        d1.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(h0.f.f33181b);
        ViewGroup viewGroup2 = (ViewGroup) this.f2757l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f2757l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void h1(View view) {
        view.setBackgroundColor((ViewCompat.J(view) & 8192) != 0 ? b7.a.d(this.f2755k, h0.c.f33132b) : b7.a.d(this.f2755k, h0.c.f33131a));
    }

    private void m0() {
        if (this.H) {
            return;
        }
        this.L = g0();
        CharSequence charSequenceW0 = w0();
        if (!TextUtils.isEmpty(charSequenceW0)) {
            z zVar = this.f2769r;
            if (zVar != null) {
                zVar.setWindowTitle(charSequenceW0);
            } else if (P0() != null) {
                P0().s(charSequenceW0);
            } else {
                TextView textView = this.M;
                if (textView != null) {
                    textView.setText(charSequenceW0);
                }
            }
        }
        W();
        N0(this.L);
        this.H = true;
        s sVarV0 = v0(0, false);
        if (this.f2744b2) {
            return;
        }
        if (sVarV0 == null || sVarV0.f2810j == null) {
            C0(108);
        }
    }

    private void n0() {
        if (this.f2757l == null) {
            Object obj = this.f2753j;
            if (obj instanceof Activity) {
                X(((Activity) obj).getWindow());
            }
        }
        if (this.f2757l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @NonNull
    private static Configuration p0(@NonNull Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f11 = configuration.fontScale;
            float f12 = configuration2.fontScale;
            if (f11 != f12) {
                configuration3.fontScale = f12;
            }
            int i11 = configuration.mcc;
            int i12 = configuration2.mcc;
            if (i11 != i12) {
                configuration3.mcc = i12;
            }
            int i13 = configuration.mnc;
            int i14 = configuration2.mnc;
            if (i13 != i14) {
                configuration3.mnc = i14;
            }
            int i15 = Build.VERSION.SDK_INT;
            k.a(configuration, configuration2, configuration3);
            int i16 = configuration.touchscreen;
            int i17 = configuration2.touchscreen;
            if (i16 != i17) {
                configuration3.touchscreen = i17;
            }
            int i18 = configuration.keyboard;
            int i19 = configuration2.keyboard;
            if (i18 != i19) {
                configuration3.keyboard = i19;
            }
            int i21 = configuration.keyboardHidden;
            int i22 = configuration2.keyboardHidden;
            if (i21 != i22) {
                configuration3.keyboardHidden = i22;
            }
            int i23 = configuration.navigation;
            int i24 = configuration2.navigation;
            if (i23 != i24) {
                configuration3.navigation = i24;
            }
            int i25 = configuration.navigationHidden;
            int i26 = configuration2.navigationHidden;
            if (i25 != i26) {
                configuration3.navigationHidden = i26;
            }
            int i27 = configuration.orientation;
            int i28 = configuration2.orientation;
            if (i27 != i28) {
                configuration3.orientation = i28;
            }
            int i29 = configuration.screenLayout & 15;
            int i31 = configuration2.screenLayout;
            if (i29 != (i31 & 15)) {
                configuration3.screenLayout |= i31 & 15;
            }
            int i32 = configuration.screenLayout & 192;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & 192)) {
                configuration3.screenLayout |= i33 & 192;
            }
            int i34 = configuration.screenLayout & 48;
            int i35 = configuration2.screenLayout;
            if (i34 != (i35 & 48)) {
                configuration3.screenLayout |= i35 & 48;
            }
            int i36 = configuration.screenLayout & 768;
            int i37 = configuration2.screenLayout;
            if (i36 != (i37 & 768)) {
                configuration3.screenLayout |= i37 & 768;
            }
            if (i15 >= 26) {
                l.a(configuration, configuration2, configuration3);
            }
            int i38 = configuration.uiMode & 15;
            int i39 = configuration2.uiMode;
            if (i38 != (i39 & 15)) {
                configuration3.uiMode |= i39 & 15;
            }
            int i41 = configuration.uiMode & 48;
            int i42 = configuration2.uiMode;
            if (i41 != (i42 & 48)) {
                configuration3.uiMode |= i42 & 48;
            }
            int i43 = configuration.screenWidthDp;
            int i44 = configuration2.screenWidthDp;
            if (i43 != i44) {
                configuration3.screenWidthDp = i44;
            }
            int i45 = configuration.screenHeightDp;
            int i46 = configuration2.screenHeightDp;
            if (i45 != i46) {
                configuration3.screenHeightDp = i46;
            }
            int i47 = configuration.smallestScreenWidthDp;
            int i48 = configuration2.smallestScreenWidthDp;
            if (i47 != i48) {
                configuration3.smallestScreenWidthDp = i48;
            }
            int i49 = configuration.densityDpi;
            int i51 = configuration2.densityDpi;
            if (i49 != i51) {
                configuration3.densityDpi = i51;
            }
        }
        return configuration3;
    }

    private int r0(Context context) {
        if (!this.f2750g2 && (this.f2753j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f2753j.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f2749f2 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e11) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e11);
                this.f2749f2 = 0;
            }
        }
        this.f2750g2 = true;
        return this.f2749f2;
    }

    private p s0(@NonNull Context context) {
        if (this.f2752i2 == null) {
            this.f2752i2 = new o(context);
        }
        return this.f2752i2;
    }

    private p t0(@NonNull Context context) {
        if (this.f2751h2 == null) {
            this.f2751h2 = new q(w.a(context));
        }
        return this.f2751h2;
    }

    private void y0() {
        m0();
        if (this.Y && this.f2763o == null) {
            Object obj = this.f2753j;
            if (obj instanceof Activity) {
                this.f2763o = new x((Activity) this.f2753j, this.Z);
            } else if (obj instanceof Dialog) {
                this.f2763o = new x((Dialog) this.f2753j);
            }
            ActionBar actionBar = this.f2763o;
            if (actionBar != null) {
                actionBar.q(this.f2760m2);
            }
        }
    }

    private boolean z0(s sVar) {
        View view = sVar.f2809i;
        if (view != null) {
            sVar.f2808h = view;
            return true;
        }
        if (sVar.f2810j == null) {
            return false;
        }
        if (this.f2775y == null) {
            this.f2775y = new t();
        }
        View view2 = (View) sVar.a(this.f2775y);
        sVar.f2808h = view2;
        return view2 != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2753j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.AppCompatDelegate.G(r3)
        L9:
            boolean r0 = r3.f2754j2
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f2757l
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f2758l2
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.f2744b2 = r0
            int r0 = r3.f2747d2
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f2753j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            f2.l1<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.g.f2739t2
            java.lang.Object r1 = r3.f2753j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f2747d2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            f2.l1<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.g.f2739t2
            java.lang.Object r1 = r3.f2753j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.ActionBar r0 = r3.f2763o
            if (r0 == 0) goto L5b
            r0.m()
        L5b:
            r3.c0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.A():void");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void B(Bundle bundle) {
        m0();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void C() {
        ActionBar actionBarU = u();
        if (actionBarU != null) {
            actionBarU.r(true);
        }
    }

    public boolean D0() {
        return this.F;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void E() {
        V(true, false);
    }

    int E0(@NonNull Context context, int i11) {
        if (i11 == -100) {
            return -1;
        }
        if (i11 != -1) {
            if (i11 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return t0(context).c();
            }
            if (i11 != 1 && i11 != 2) {
                if (i11 == 3) {
                    return s0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i11;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void F() {
        ActionBar actionBarU = u();
        if (actionBarU != null) {
            actionBarU.r(false);
        }
    }

    boolean F0() {
        boolean z11 = this.Y1;
        this.Y1 = false;
        s sVarV0 = v0(0, false);
        if (sVarV0 != null && sVarV0.f2815o) {
            if (!z11) {
                e0(sVarV0, true);
            }
            return true;
        }
        androidx.appcompat.view.ActionMode actionMode = this.A;
        if (actionMode != null) {
            actionMode.c();
            return true;
        }
        ActionBar actionBarU = u();
        return actionBarU != null && actionBarU.g();
    }

    boolean G0(int i11, KeyEvent keyEvent) {
        if (i11 == 4) {
            this.Y1 = (keyEvent.getFlags() & 128) != 0;
        } else if (i11 == 82) {
            H0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean I(int i11) {
        int iT0 = T0(i11);
        if (this.f2774x1 && iT0 == 108) {
            return false;
        }
        if (this.Y && iT0 == 1) {
            this.Y = false;
        }
        if (iT0 == 1) {
            a1();
            this.f2774x1 = true;
            return true;
        }
        if (iT0 == 2) {
            a1();
            this.Q = true;
            return true;
        }
        if (iT0 == 5) {
            a1();
            this.X = true;
            return true;
        }
        if (iT0 == 10) {
            a1();
            this.f2746d1 = true;
            return true;
        }
        if (iT0 == 108) {
            a1();
            this.Y = true;
            return true;
        }
        if (iT0 != 109) {
            return this.f2757l.requestFeature(iT0);
        }
        a1();
        this.Z = true;
        return true;
    }

    boolean I0(int i11, KeyEvent keyEvent) {
        ActionBar actionBarU = u();
        if (actionBarU != null && actionBarU.n(i11, keyEvent)) {
            return true;
        }
        s sVar = this.X1;
        if (sVar != null && Q0(sVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            s sVar2 = this.X1;
            if (sVar2 != null) {
                sVar2.f2814n = true;
            }
            return true;
        }
        if (this.X1 == null) {
            s sVarV0 = v0(0, true);
            R0(sVarV0, keyEvent);
            boolean zQ0 = Q0(sVarV0, keyEvent.getKeyCode(), keyEvent, 1);
            sVarV0.f2813m = false;
            if (zQ0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void J(int i11) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f2755k).inflate(i11, viewGroup);
        this.f2759m.c(this.f2757l.getCallback());
    }

    boolean J0(int i11, KeyEvent keyEvent) {
        if (i11 != 4) {
            if (i11 == 82) {
                K0(0, keyEvent);
                return true;
            }
        } else if (F0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void K(View view) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f2759m.c(this.f2757l.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void L(View view, ViewGroup.LayoutParams layoutParams) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f2759m.c(this.f2757l.getCallback());
    }

    void L0(int i11) {
        ActionBar actionBarU;
        if (i11 != 108 || (actionBarU = u()) == null) {
            return;
        }
        actionBarU.h(true);
    }

    void M0(int i11) {
        if (i11 == 108) {
            ActionBar actionBarU = u();
            if (actionBarU != null) {
                actionBarU.h(false);
                return;
            }
            return;
        }
        if (i11 == 0) {
            s sVarV0 = v0(i11, true);
            if (sVarV0.f2815o) {
                e0(sVarV0, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void N(android.window.OnBackInvokedDispatcher r3) {
        /*
            r2 = this;
            super.N(r3)
            android.window.OnBackInvokedDispatcher r0 = r2.f2770r2
            if (r0 == 0) goto L11
            android.window.OnBackInvokedCallback r1 = r2.f2772s2
            if (r1 == 0) goto L11
            androidx.appcompat.app.g.m.c(r0, r1)
            r0 = 0
            r2.f2772s2 = r0
        L11:
            if (r3 != 0) goto L2c
            java.lang.Object r0 = r2.f2753j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L2c
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L2c
            java.lang.Object r3 = r2.f2753j
            android.app.Activity r3 = (android.app.Activity) r3
            android.window.OnBackInvokedDispatcher r3 = androidx.appcompat.app.g.m.a(r3)
            r2.f2770r2 = r3
            goto L2e
        L2c:
            r2.f2770r2 = r3
        L2e:
            r2.e1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.N(android.window.OnBackInvokedDispatcher):void");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void O(Toolbar toolbar) {
        if (this.f2753j instanceof Activity) {
            ActionBar actionBarU = u();
            if (actionBarU instanceof x) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f2765p = null;
            if (actionBarU != null) {
                actionBarU.m();
            }
            this.f2763o = null;
            if (toolbar != null) {
                u uVar = new u(toolbar, w0(), this.f2759m);
                this.f2763o = uVar;
                this.f2759m.e(uVar.f2848c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f2759m.e(null);
            }
            w();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void P(int i11) {
        this.f2748e2 = i11;
    }

    final ActionBar P0() {
        return this.f2763o;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void Q(CharSequence charSequence) {
        this.f2767q = charSequence;
        z zVar = this.f2769r;
        if (zVar != null) {
            zVar.setWindowTitle(charSequence);
            return;
        }
        if (P0() != null) {
            P0().s(charSequence);
            return;
        }
        TextView textView = this.M;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public androidx.appcompat.view.ActionMode R(@NonNull ActionMode.Callback callback) {
        androidx.appcompat.app.d dVar;
        if (callback == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.ActionMode actionMode = this.A;
        if (actionMode != null) {
            actionMode.c();
        }
        i iVar = new i(callback);
        ActionBar actionBarU = u();
        if (actionBarU != null) {
            androidx.appcompat.view.ActionMode actionModeT = actionBarU.t(iVar);
            this.A = actionModeT;
            if (actionModeT != null && (dVar = this.f2761n) != null) {
                dVar.onSupportActionModeStarted(actionModeT);
            }
        }
        if (this.A == null) {
            this.A = Z0(iVar);
        }
        e1();
        return this.A;
    }

    void U0(Configuration configuration, @NonNull LocaleListCompat localeListCompat) {
        k.d(configuration, localeListCompat);
    }

    void V0(LocaleListCompat localeListCompat) {
        k.c(localeListCompat);
    }

    final boolean W0() {
        ViewGroup viewGroup;
        return this.H && (viewGroup = this.L) != null && viewGroup.isLaidOut();
    }

    LocaleListCompat Y(@NonNull Context context) {
        LocaleListCompat localeListCompatT;
        if (Build.VERSION.SDK_INT >= 33 || (localeListCompatT = AppCompatDelegate.t()) == null) {
            return null;
        }
        LocaleListCompat localeListCompatU0 = u0(context.getApplicationContext().getResources().getConfiguration());
        LocaleListCompat localeListCompatB = androidx.appcompat.app.s.b(localeListCompatT, localeListCompatU0);
        return localeListCompatB.e() ? localeListCompatU0 : localeListCompatB;
    }

    boolean Y0() {
        if (this.f2770r2 == null) {
            return false;
        }
        s sVarV0 = v0(0, false);
        return (sVarV0 != null && sVarV0.f2815o) || this.A != null;
    }

    androidx.appcompat.view.ActionMode Z0(@NonNull ActionMode.Callback callback) {
        androidx.appcompat.view.ActionMode actionModeOnWindowStartingSupportActionMode;
        Context cVar;
        androidx.appcompat.app.d dVar;
        l0();
        androidx.appcompat.view.ActionMode actionMode = this.A;
        if (actionMode != null) {
            actionMode.c();
        }
        if (!(callback instanceof i)) {
            callback = new i(callback);
        }
        androidx.appcompat.app.d dVar2 = this.f2761n;
        if (dVar2 == null || this.f2744b2) {
            actionModeOnWindowStartingSupportActionMode = null;
        } else {
            try {
                actionModeOnWindowStartingSupportActionMode = dVar2.onWindowStartingSupportActionMode(callback);
            } catch (AbstractMethodError unused) {
                actionModeOnWindowStartingSupportActionMode = null;
            }
        }
        if (actionModeOnWindowStartingSupportActionMode != null) {
            this.A = actionModeOnWindowStartingSupportActionMode;
        } else {
            if (this.B == null) {
                if (this.f2771s1) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f2755k.getTheme();
                    theme.resolveAttribute(h0.a.f33110g, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f2755k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        cVar = new androidx.appcompat.view.c(this.f2755k, 0);
                        cVar.getTheme().setTo(themeNewTheme);
                    } else {
                        cVar = this.f2755k;
                    }
                    this.B = new ActionBarContextView(cVar);
                    PopupWindow popupWindow = new PopupWindow(cVar, (AttributeSet) null, h0.a.f33113j);
                    this.C = popupWindow;
                    androidx.core.widget.k.b(popupWindow, 2);
                    this.C.setContentView(this.B);
                    this.C.setWidth(-1);
                    cVar.getTheme().resolveAttribute(h0.a.f33105b, typedValue, true);
                    this.B.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, cVar.getResources().getDisplayMetrics()));
                    this.C.setHeight(-2);
                    this.D = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.L.findViewById(h0.f.f33187h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(q0()));
                        this.B = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.B != null) {
                l0();
                this.B.k();
                androidx.appcompat.view.d dVar3 = new androidx.appcompat.view.d(this.B.getContext(), this.B, callback, this.C == null);
                if (callback.b(dVar3, dVar3.e())) {
                    dVar3.k();
                    this.B.h(dVar3);
                    this.A = dVar3;
                    if (W0()) {
                        this.B.setAlpha(0.0f);
                        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatB = ViewCompat.f(this.B).b(1.0f);
                        this.E = viewPropertyAnimatorCompatB;
                        viewPropertyAnimatorCompatB.g(new e());
                    } else {
                        this.B.setAlpha(1.0f);
                        this.B.setVisibility(0);
                        if (this.B.getParent() instanceof View) {
                            ViewCompat.g0((View) this.B.getParent());
                        }
                    }
                    if (this.C != null) {
                        this.f2757l.getDecorView().post(this.D);
                    }
                } else {
                    this.A = null;
                }
            }
        }
        androidx.appcompat.view.ActionMode actionMode2 = this.A;
        if (actionMode2 != null && (dVar = this.f2761n) != null) {
            dVar.onSupportActionModeStarted(actionMode2);
        }
        e1();
        return this.A;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
        s sVarO0;
        Window.Callback callbackX0 = x0();
        if (callbackX0 == null || this.f2744b2 || (sVarO0 = o0(eVar.D())) == null) {
            return false;
        }
        return callbackX0.onMenuItemSelected(sVarO0.f2801a, menuItem);
    }

    void a0(int i11, s sVar, Menu menu) {
        if (menu == null) {
            if (sVar == null && i11 >= 0) {
                s[] sVarArr = this.W1;
                if (i11 < sVarArr.length) {
                    sVar = sVarArr[i11];
                }
            }
            if (sVar != null) {
                menu = sVar.f2810j;
            }
        }
        if ((sVar == null || sVar.f2815o) && !this.f2744b2) {
            this.f2759m.d(this.f2757l.getCallback(), i11, menu);
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(@NonNull androidx.appcompat.view.menu.e eVar) {
        S0(true);
    }

    void b0(@NonNull androidx.appcompat.view.menu.e eVar) {
        if (this.f2776y1) {
            return;
        }
        this.f2776y1 = true;
        this.f2769r.g();
        Window.Callback callbackX0 = x0();
        if (callbackX0 != null && !this.f2744b2) {
            callbackX0.onPanelClosed(108, eVar);
        }
        this.f2776y1 = false;
    }

    void d0(int i11) {
        e0(v0(i11, true), true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        m0();
        ((ViewGroup) this.L.findViewById(R.id.content)).addView(view, layoutParams);
        this.f2759m.c(this.f2757l.getCallback());
    }

    void e0(s sVar, boolean z11) {
        ViewGroup viewGroup;
        z zVar;
        if (z11 && sVar.f2801a == 0 && (zVar = this.f2769r) != null && zVar.d()) {
            b0(sVar.f2810j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f2755k.getSystemService("window");
        if (windowManager != null && sVar.f2815o && (viewGroup = sVar.f2807g) != null) {
            windowManager.removeView(viewGroup);
            if (z11) {
                a0(sVar.f2801a, sVar, null);
            }
        }
        sVar.f2813m = false;
        sVar.f2814n = false;
        sVar.f2815o = false;
        sVar.f2808h = null;
        sVar.f2817q = true;
        if (this.X1 == sVar) {
            this.X1 = null;
        }
        if (sVar.f2801a == 0) {
            e1();
        }
    }

    void e1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zY0 = Y0();
            if (zY0 && this.f2772s2 == null) {
                this.f2772s2 = m.b(this.f2770r2, this);
            } else {
                if (zY0 || (onBackInvokedCallback = this.f2772s2) == null) {
                    return;
                }
                m.c(this.f2770r2, onBackInvokedCallback);
                this.f2772s2 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean f() {
        return U(true);
    }

    final int g1(WindowInsetsCompat windowInsetsCompat, Rect rect) {
        boolean z11;
        boolean z12;
        int iL = windowInsetsCompat != null ? windowInsetsCompat.l() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.B;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z11 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.B.getLayoutParams();
            if (this.B.isShown()) {
                if (this.f2762n2 == null) {
                    this.f2762n2 = new Rect();
                    this.f2764o2 = new Rect();
                }
                Rect rect2 = this.f2762n2;
                Rect rect3 = this.f2764o2;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.j(), windowInsetsCompat.l(), windowInsetsCompat.k(), windowInsetsCompat.i());
                }
                d1.a(this.L, rect2, rect3);
                int i11 = rect2.top;
                int i12 = rect2.left;
                int i13 = rect2.right;
                WindowInsetsCompat windowInsetsCompatE = ViewCompat.E(this.L);
                int iJ = windowInsetsCompatE == null ? 0 : windowInsetsCompatE.j();
                int iK = windowInsetsCompatE == null ? 0 : windowInsetsCompatE.k();
                if (marginLayoutParams.topMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13) {
                    z12 = false;
                } else {
                    marginLayoutParams.topMargin = i11;
                    marginLayoutParams.leftMargin = i12;
                    marginLayoutParams.rightMargin = i13;
                    z12 = true;
                }
                if (i11 <= 0 || this.N != null) {
                    View view = this.N;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i14 = marginLayoutParams2.height;
                        int i15 = marginLayoutParams.topMargin;
                        if (i14 != i15 || marginLayoutParams2.leftMargin != iJ || marginLayoutParams2.rightMargin != iK) {
                            marginLayoutParams2.height = i15;
                            marginLayoutParams2.leftMargin = iJ;
                            marginLayoutParams2.rightMargin = iK;
                            this.N.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f2755k);
                    this.N = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iJ;
                    layoutParams.rightMargin = iK;
                    this.L.addView(this.N, -1, layoutParams);
                }
                View view3 = this.N;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    h1(this.N);
                }
                if (!this.f2746d1 && z) {
                    iL = 0;
                }
                z11 = z;
                z = z12;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z11 = false;
            } else {
                z11 = false;
                z = false;
            }
            if (z) {
                this.B.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.setVisibility(z11 ? 0 : 8);
        }
        return iL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View h0(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z11;
        if (this.f2766p2 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f2755k.obtainStyledAttributes(h0.j.f33374y0);
            String string = typedArrayObtainStyledAttributes.getString(h0.j.C0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f2766p2 = new androidx.appcompat.app.p();
            } else {
                try {
                    this.f2766p2 = (androidx.appcompat.app.p) this.f2755k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th2);
                    this.f2766p2 = new androidx.appcompat.app.p();
                }
            }
        }
        boolean z12 = f2740u2;
        boolean zX0 = false;
        if (z12) {
            if (this.f2768q2 == null) {
                this.f2768q2 = new androidx.appcompat.app.r();
            }
            if (this.f2768q2.a(attributeSet)) {
                z11 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zX0 = X0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zX0 = true;
                }
                z11 = zX0;
            }
        } else {
            z11 = zX0;
        }
        return this.f2766p2.r(view, str, context, attributeSet, z11, z12, true, c1.c());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @NonNull
    public Context i(@NonNull Context context) {
        Context context2;
        this.Z1 = true;
        int iE0 = E0(context, Z());
        if (AppCompatDelegate.x(context)) {
            AppCompatDelegate.T(context);
        }
        LocaleListCompat localeListCompatY = Y(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(f0(context2, iE0, localeListCompatY, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.c) {
            try {
                ((androidx.appcompat.view.c) context2).a(f0(context2, iE0, localeListCompatY, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f2742w2) {
            return super.i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationF0 = f0(context2, iE0, localeListCompatY, !configuration2.equals(configuration3) ? p0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.c cVar = new androidx.appcompat.view.c(context2, h0.i.f33244e);
        cVar.a(configurationF0);
        try {
            if (context2.getTheme() != null) {
                h.f.a(cVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(cVar);
    }

    void i0() {
        androidx.appcompat.view.menu.e eVar;
        z zVar = this.f2769r;
        if (zVar != null) {
            zVar.g();
        }
        if (this.C != null) {
            this.f2757l.getDecorView().removeCallbacks(this.D);
            if (this.C.isShowing()) {
                try {
                    this.C.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.C = null;
        }
        l0();
        s sVarV0 = v0(0, false);
        if (sVarV0 == null || (eVar = sVarV0.f2810j) == null) {
            return;
        }
        eVar.close();
    }

    boolean j0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f2753j;
        if (((obj instanceof n.a) || (obj instanceof androidx.appcompat.app.n)) && (decorView = this.f2757l.getDecorView()) != null && androidx.core.view.n.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f2759m.b(this.f2757l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? G0(keyCode, keyEvent) : J0(keyCode, keyEvent);
    }

    void k0(int i11) {
        s sVarV0;
        s sVarV02 = v0(i11, true);
        if (sVarV02.f2810j != null) {
            Bundle bundle = new Bundle();
            sVarV02.f2810j.R(bundle);
            if (bundle.size() > 0) {
                sVarV02.f2819s = bundle;
            }
            sVarV02.f2810j.e0();
            sVarV02.f2810j.clear();
        }
        sVarV02.f2818r = true;
        sVarV02.f2817q = true;
        if ((i11 != 108 && i11 != 0) || this.f2769r == null || (sVarV0 = v0(0, false)) == null) {
            return;
        }
        sVarV0.f2813m = false;
        R0(sVarV0, null);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public <T extends View> T l(int i11) {
        m0();
        return (T) this.f2757l.findViewById(i11);
    }

    void l0() {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.E;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.c();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public Context n() {
        return this.f2755k;
    }

    s o0(Menu menu) {
        s[] sVarArr = this.W1;
        int length = sVarArr != null ? sVarArr.length : 0;
        for (int i11 = 0; i11 < length; i11++) {
            s sVar = sVarArr[i11];
            if (sVar != null && sVar.f2810j == menu) {
                return sVar;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return h0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final androidx.appcompat.app.a p() {
        return new f();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public int q() {
        return this.f2747d2;
    }

    final Context q0() {
        ActionBar actionBarU = u();
        Context contextJ = actionBarU != null ? actionBarU.j() : null;
        return contextJ == null ? this.f2755k : contextJ;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater s() {
        if (this.f2765p == null) {
            y0();
            ActionBar actionBar = this.f2763o;
            this.f2765p = new androidx.appcompat.view.f(actionBar != null ? actionBar.j() : this.f2755k);
        }
        return this.f2765p;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBar u() {
        y0();
        return this.f2763o;
    }

    LocaleListCompat u0(Configuration configuration) {
        return k.b(configuration);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void v() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2755k);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.view.o.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof g) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    protected s v0(int i11, boolean z11) {
        s[] sVarArr = this.W1;
        if (sVarArr == null || sVarArr.length <= i11) {
            s[] sVarArr2 = new s[i11 + 1];
            if (sVarArr != null) {
                System.arraycopy(sVarArr, 0, sVarArr2, 0, sVarArr.length);
            }
            this.W1 = sVarArr2;
            sVarArr = sVarArr2;
        }
        s sVar = sVarArr[i11];
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(i11);
        sVarArr[i11] = sVar2;
        return sVar2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void w() {
        if (P0() == null || u().k()) {
            return;
        }
        C0(0);
    }

    final CharSequence w0() {
        Object obj = this.f2753j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f2767q;
    }

    final Window.Callback x0() {
        return this.f2757l.getCallback();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void y(Configuration configuration) {
        ActionBar actionBarU;
        if (this.Y && this.H && (actionBarU = u()) != null) {
            actionBarU.l(configuration);
        }
        androidx.appcompat.widget.h.b().g(this.f2755k);
        this.f2745c2 = new Configuration(this.f2755k.getResources().getConfiguration());
        V(false, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void z(Bundle bundle) {
        String strC;
        this.Z1 = true;
        U(false);
        n0();
        Object obj = this.f2753j;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.k.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                ActionBar actionBarP0 = P0();
                if (actionBarP0 == null) {
                    this.f2760m2 = true;
                } else {
                    actionBarP0.q(true);
                }
            }
            AppCompatDelegate.d(this);
        }
        this.f2745c2 = new Configuration(this.f2755k.getResources().getConfiguration());
        this.f2743a2 = true;
    }

    g(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private g(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        l1<String, Integer> l1Var;
        Integer num;
        androidx.appcompat.app.c cVarB1;
        this.E = null;
        this.F = true;
        this.f2747d2 = -100;
        this.f2758l2 = new a();
        this.f2755k = context;
        this.f2761n = dVar;
        this.f2753j = obj;
        if (this.f2747d2 == -100 && (obj instanceof Dialog) && (cVarB1 = b1()) != null) {
            this.f2747d2 = cVarB1.getDelegate().q();
        }
        if (this.f2747d2 == -100 && (num = (l1Var = f2739t2).get(obj.getClass().getName())) != null) {
            this.f2747d2 = num.intValue();
            l1Var.remove(obj.getClass().getName());
        }
        if (window != null) {
            X(window);
        }
        androidx.appcompat.widget.h.h();
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            g.this.i0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void D(Bundle bundle) {
    }

    void N0(ViewGroup viewGroup) {
    }
}
