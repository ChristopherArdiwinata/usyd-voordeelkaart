package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.l0;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.w0;
import androidx.core.view.x0;
import androidx.core.view.y0;
import com.adyen.checkout.components.core.Address;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: WindowDecorActionBar.java */
/* JADX INFO: loaded from: classes.dex */
public class x extends ActionBar implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f2871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f2873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f2874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f2875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    a0 f2876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f2877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f2878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    l0 f2879i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f2883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ActionMode f2884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ActionMode.Callback f2885o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2886p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2888r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f2891u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f2892v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f2893w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.g f2895y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f2896z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Object> f2880j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2881k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList<ActionBar.b> f2887q = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2889s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f2890t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f2894x = true;
    final w0 B = new a();
    final w0 C = new b();
    final y0 D = new c();

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class a extends x0 {
        a() {
        }

        @Override // androidx.core.view.w0
        public void b(View view) {
            View view2;
            x xVar = x.this;
            if (xVar.f2890t && (view2 = xVar.f2878h) != null) {
                view2.setTranslationY(0.0f);
                x.this.f2875e.setTranslationY(0.0f);
            }
            x.this.f2875e.setVisibility(8);
            x.this.f2875e.setTransitioning(false);
            x xVar2 = x.this;
            xVar2.f2895y = null;
            xVar2.w();
            ActionBarOverlayLayout actionBarOverlayLayout = x.this.f2874d;
            if (actionBarOverlayLayout != null) {
                ViewCompat.g0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class b extends x0 {
        b() {
        }

        @Override // androidx.core.view.w0
        public void b(View view) {
            x xVar = x.this;
            xVar.f2895y = null;
            xVar.f2875e.requestLayout();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class c implements y0 {
        c() {
        }

        @Override // androidx.core.view.y0
        public void a(View view) {
            ((View) x.this.f2875e.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class d extends ActionMode implements e.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f2900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f2901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ActionMode.Callback f2902e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<View> f2903f;

        public d(Context context, ActionMode.Callback callback) {
            this.f2900c = context;
            this.f2902e = callback;
            androidx.appcompat.view.menu.e eVarT = new androidx.appcompat.view.menu.e(context).T(1);
            this.f2901d = eVarT;
            eVarT.S(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
            ActionMode.Callback callback = this.f2902e;
            if (callback != null) {
                return callback.c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar) {
            if (this.f2902e == null) {
                return;
            }
            k();
            x.this.f2877g.l();
        }

        @Override // androidx.appcompat.view.ActionMode
        public void c() {
            x xVar = x.this;
            if (xVar.f2883m != this) {
                return;
            }
            if (x.v(xVar.f2891u, xVar.f2892v, false)) {
                this.f2902e.a(this);
            } else {
                x xVar2 = x.this;
                xVar2.f2884n = this;
                xVar2.f2885o = this.f2902e;
            }
            this.f2902e = null;
            x.this.u(false);
            x.this.f2877g.g();
            x xVar3 = x.this;
            xVar3.f2874d.setHideOnContentScrollEnabled(xVar3.A);
            x.this.f2883m = null;
        }

        @Override // androidx.appcompat.view.ActionMode
        public View d() {
            WeakReference<View> weakReference = this.f2903f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.ActionMode
        public Menu e() {
            return this.f2901d;
        }

        @Override // androidx.appcompat.view.ActionMode
        public MenuInflater f() {
            return new androidx.appcompat.view.f(this.f2900c);
        }

        @Override // androidx.appcompat.view.ActionMode
        public CharSequence g() {
            return x.this.f2877g.getSubtitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        public CharSequence i() {
            return x.this.f2877g.getTitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        public void k() {
            if (x.this.f2883m != this) {
                return;
            }
            this.f2901d.e0();
            try {
                this.f2902e.d(this, this.f2901d);
            } finally {
                this.f2901d.d0();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        public boolean l() {
            return x.this.f2877g.j();
        }

        @Override // androidx.appcompat.view.ActionMode
        public void m(View view) {
            x.this.f2877g.setCustomView(view);
            this.f2903f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.ActionMode
        public void n(int i11) {
            o(x.this.f2871a.getResources().getString(i11));
        }

        @Override // androidx.appcompat.view.ActionMode
        public void o(CharSequence charSequence) {
            x.this.f2877g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        public void q(int i11) {
            r(x.this.f2871a.getResources().getString(i11));
        }

        @Override // androidx.appcompat.view.ActionMode
        public void r(CharSequence charSequence) {
            x.this.f2877g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        public void s(boolean z11) {
            super.s(z11);
            x.this.f2877g.setTitleOptional(z11);
        }

        public boolean t() {
            this.f2901d.e0();
            try {
                return this.f2902e.b(this, this.f2901d);
            } finally {
                this.f2901d.d0();
            }
        }
    }

    public x(Activity activity, boolean z11) {
        this.f2873c = activity;
        View decorView = activity.getWindow().getDecorView();
        C(decorView);
        if (z11) {
            return;
        }
        this.f2878h = decorView.findViewById(R.id.content);
    }

    private void B() {
        if (this.f2893w) {
            this.f2893w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f2874d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            L(false);
        }
    }

    private void C(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(h0.f.f33195p);
        this.f2874d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f2876f = z(view.findViewById(h0.f.f33180a));
        this.f2877g = (ActionBarContextView) view.findViewById(h0.f.f33185f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(h0.f.f33182c);
        this.f2875e = actionBarContainer;
        a0 a0Var = this.f2876f;
        if (a0Var == null || this.f2877g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f2871a = a0Var.getContext();
        boolean z11 = (this.f2876f.t() & 4) != 0;
        if (z11) {
            this.f2882l = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f2871a);
        I(aVarB.a() || z11);
        G(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f2871a.obtainStyledAttributes(null, h0.j.f33247a, h0.a.f33106c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(h0.j.f33303k, false)) {
            H(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(h0.j.f33293i, 0);
        if (dimensionPixelSize != 0) {
            F(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void G(boolean z11) {
        this.f2888r = z11;
        if (z11) {
            this.f2875e.setTabContainer(null);
            this.f2876f.p(this.f2879i);
        } else {
            this.f2876f.p(null);
            this.f2875e.setTabContainer(this.f2879i);
        }
        boolean z12 = A() == 2;
        l0 l0Var = this.f2879i;
        if (l0Var != null) {
            if (z12) {
                l0Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f2874d;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.g0(actionBarOverlayLayout);
                }
            } else {
                l0Var.setVisibility(8);
            }
        }
        this.f2876f.n(!this.f2888r && z12);
        this.f2874d.setHasNonEmbeddedTabs(!this.f2888r && z12);
    }

    private boolean J() {
        return this.f2875e.isLaidOut();
    }

    private void K() {
        if (this.f2893w) {
            return;
        }
        this.f2893w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2874d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        L(false);
    }

    private void L(boolean z11) {
        if (v(this.f2891u, this.f2892v, this.f2893w)) {
            if (this.f2894x) {
                return;
            }
            this.f2894x = true;
            y(z11);
            return;
        }
        if (this.f2894x) {
            this.f2894x = false;
            x(z11);
        }
    }

    static boolean v(boolean z11, boolean z12, boolean z13) {
        if (z13) {
            return true;
        }
        return (z11 || z12) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private a0 z(View view) {
        if (view instanceof a0) {
            return (a0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : Address.ADDRESS_NULL_PLACEHOLDER);
        throw new IllegalStateException(sb2.toString());
    }

    public int A() {
        return this.f2876f.i();
    }

    public void D(boolean z11) {
        E(z11 ? 4 : 0, 4);
    }

    public void E(int i11, int i12) {
        int iT = this.f2876f.t();
        if ((i12 & 4) != 0) {
            this.f2882l = true;
        }
        this.f2876f.g((i11 & i12) | ((~i12) & iT));
    }

    public void F(float f11) {
        ViewCompat.p0(this.f2875e, f11);
    }

    public void H(boolean z11) {
        if (z11 && !this.f2874d.v()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z11;
        this.f2874d.setHideOnContentScrollEnabled(z11);
    }

    public void I(boolean z11) {
        this.f2876f.l(z11);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f2892v) {
            this.f2892v = false;
            L(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z11) {
        this.f2890t = z11;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f2892v) {
            return;
        }
        this.f2892v = true;
        L(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.g gVar = this.f2895y;
        if (gVar != null) {
            gVar.a();
            this.f2895y = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        a0 a0Var = this.f2876f;
        if (a0Var == null || !a0Var.f()) {
            return false;
        }
        this.f2876f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean z11) {
        if (z11 == this.f2886p) {
            return;
        }
        this.f2886p = z11;
        int size = this.f2887q.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f2887q.get(i11).onMenuVisibilityChanged(z11);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f2876f.t();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        if (this.f2872b == null) {
            TypedValue typedValue = new TypedValue();
            this.f2871a.getTheme().resolveAttribute(h0.a.f33111h, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                this.f2872b = new ContextThemeWrapper(this.f2871a, i11);
            } else {
                this.f2872b = this.f2871a;
            }
        }
        return this.f2872b;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l(Configuration configuration) {
        G(androidx.appcompat.view.a.b(this.f2871a).g());
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean n(int i11, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f2883m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i11, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i11) {
        this.f2889s = i11;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void q(boolean z11) {
        if (this.f2882l) {
            return;
        }
        D(z11);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r(boolean z11) {
        androidx.appcompat.view.g gVar;
        this.f2896z = z11;
        if (z11 || (gVar = this.f2895y) == null) {
            return;
        }
        gVar.a();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(CharSequence charSequence) {
        this.f2876f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionMode t(ActionMode.Callback callback) {
        d dVar = this.f2883m;
        if (dVar != null) {
            dVar.c();
        }
        this.f2874d.setHideOnContentScrollEnabled(false);
        this.f2877g.k();
        d dVar2 = new d(this.f2877g.getContext(), callback);
        if (!dVar2.t()) {
            return null;
        }
        this.f2883m = dVar2;
        dVar2.k();
        this.f2877g.h(dVar2);
        u(true);
        return dVar2;
    }

    public void u(boolean z11) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatJ;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatF;
        if (z11) {
            K();
        } else {
            B();
        }
        if (!J()) {
            if (z11) {
                this.f2876f.s(4);
                this.f2877g.setVisibility(0);
                return;
            } else {
                this.f2876f.s(0);
                this.f2877g.setVisibility(8);
                return;
            }
        }
        if (z11) {
            viewPropertyAnimatorCompatF = this.f2876f.j(4, 100L);
            viewPropertyAnimatorCompatJ = this.f2877g.f(0, 200L);
        } else {
            viewPropertyAnimatorCompatJ = this.f2876f.j(0, 200L);
            viewPropertyAnimatorCompatF = this.f2877g.f(8, 100L);
        }
        androidx.appcompat.view.g gVar = new androidx.appcompat.view.g();
        gVar.d(viewPropertyAnimatorCompatF, viewPropertyAnimatorCompatJ);
        gVar.h();
    }

    void w() {
        ActionMode.Callback callback = this.f2885o;
        if (callback != null) {
            callback.a(this.f2884n);
            this.f2884n = null;
            this.f2885o = null;
        }
    }

    public void x(boolean z11) {
        View view;
        androidx.appcompat.view.g gVar = this.f2895y;
        if (gVar != null) {
            gVar.a();
        }
        if (this.f2889s != 0 || (!this.f2896z && !z11)) {
            this.B.b(null);
            return;
        }
        this.f2875e.setAlpha(1.0f);
        this.f2875e.setTransitioning(true);
        androidx.appcompat.view.g gVar2 = new androidx.appcompat.view.g();
        float f11 = -this.f2875e.getHeight();
        if (z11) {
            this.f2875e.getLocationInWindow(new int[]{0, 0});
            f11 -= r5[1];
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatL = ViewCompat.f(this.f2875e).l(f11);
        viewPropertyAnimatorCompatL.j(this.D);
        gVar2.c(viewPropertyAnimatorCompatL);
        if (this.f2890t && (view = this.f2878h) != null) {
            gVar2.c(ViewCompat.f(view).l(f11));
        }
        gVar2.f(E);
        gVar2.e(250L);
        gVar2.g(this.B);
        this.f2895y = gVar2;
        gVar2.h();
    }

    public void y(boolean z11) {
        View view;
        View view2;
        androidx.appcompat.view.g gVar = this.f2895y;
        if (gVar != null) {
            gVar.a();
        }
        this.f2875e.setVisibility(0);
        if (this.f2889s == 0 && (this.f2896z || z11)) {
            this.f2875e.setTranslationY(0.0f);
            float f11 = -this.f2875e.getHeight();
            if (z11) {
                this.f2875e.getLocationInWindow(new int[]{0, 0});
                f11 -= r5[1];
            }
            this.f2875e.setTranslationY(f11);
            androidx.appcompat.view.g gVar2 = new androidx.appcompat.view.g();
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatL = ViewCompat.f(this.f2875e).l(0.0f);
            viewPropertyAnimatorCompatL.j(this.D);
            gVar2.c(viewPropertyAnimatorCompatL);
            if (this.f2890t && (view2 = this.f2878h) != null) {
                view2.setTranslationY(f11);
                gVar2.c(ViewCompat.f(this.f2878h).l(0.0f));
            }
            gVar2.f(F);
            gVar2.e(250L);
            gVar2.g(this.C);
            this.f2895y = gVar2;
            gVar2.h();
        } else {
            this.f2875e.setAlpha(1.0f);
            this.f2875e.setTranslationY(0.0f);
            if (this.f2890t && (view = this.f2878h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2874d;
        if (actionBarOverlayLayout != null) {
            ViewCompat.g0(actionBarOverlayLayout);
        }
    }

    public x(Dialog dialog) {
        C(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }
}
