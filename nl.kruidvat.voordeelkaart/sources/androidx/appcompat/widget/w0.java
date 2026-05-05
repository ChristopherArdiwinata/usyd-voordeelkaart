package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class w0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f3738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f3740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f3741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f3742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f3743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f3744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f3746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f3747j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f3748k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f3749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f3750m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f3751n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3752o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3753p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f3754q;

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m0.a f3755a;

        a() {
            this.f3755a = new m0.a(w0.this.f3738a.getContext(), 0, R.id.home, 0, 0, w0.this.f3746i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            w0 w0Var = w0.this;
            Window.Callback callback = w0Var.f3749l;
            if (callback == null || !w0Var.f3750m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f3755a);
        }
    }

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class b extends androidx.core.view.x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3757a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3758b;

        b(int i11) {
            this.f3758b = i11;
        }

        @Override // androidx.core.view.x0, androidx.core.view.w0
        public void a(View view) {
            this.f3757a = true;
        }

        @Override // androidx.core.view.w0
        public void b(View view) {
            if (this.f3757a) {
                return;
            }
            w0.this.f3738a.setVisibility(this.f3758b);
        }

        @Override // androidx.core.view.x0, androidx.core.view.w0
        public void c(View view) {
            w0.this.f3738a.setVisibility(0);
        }
    }

    public w0(Toolbar toolbar, boolean z11) {
        this(toolbar, z11, h0.h.f33226a, h0.e.f33167n);
    }

    private void E(CharSequence charSequence) {
        this.f3746i = charSequence;
        if ((this.f3739b & 8) != 0) {
            this.f3738a.setTitle(charSequence);
            if (this.f3745h) {
                ViewCompat.l0(this.f3738a.getRootView(), charSequence);
            }
        }
    }

    private void F() {
        if ((this.f3739b & 4) != 0) {
            if (TextUtils.isEmpty(this.f3748k)) {
                this.f3738a.setNavigationContentDescription(this.f3753p);
            } else {
                this.f3738a.setNavigationContentDescription(this.f3748k);
            }
        }
    }

    private void G() {
        if ((this.f3739b & 4) == 0) {
            this.f3738a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f3738a;
        Drawable drawable = this.f3744g;
        if (drawable == null) {
            drawable = this.f3754q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void H() {
        Drawable drawable;
        int i11 = this.f3739b;
        if ((i11 & 2) == 0) {
            drawable = null;
        } else if ((i11 & 1) == 0 || (drawable = this.f3743f) == null) {
            drawable = this.f3742e;
        }
        this.f3738a.setLogo(drawable);
    }

    private int v() {
        if (this.f3738a.getNavigationIcon() == null) {
            return 11;
        }
        this.f3754q = this.f3738a.getNavigationIcon();
        return 15;
    }

    public void A(CharSequence charSequence) {
        this.f3748k = charSequence;
        F();
    }

    public void B(Drawable drawable) {
        this.f3744g = drawable;
        G();
    }

    public void C(CharSequence charSequence) {
        this.f3747j = charSequence;
        if ((this.f3739b & 8) != 0) {
            this.f3738a.setSubtitle(charSequence);
        }
    }

    public void D(CharSequence charSequence) {
        this.f3745h = true;
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.a0
    public boolean a() {
        return this.f3738a.d();
    }

    @Override // androidx.appcompat.widget.a0
    public boolean b() {
        return this.f3738a.w();
    }

    @Override // androidx.appcompat.widget.a0
    public boolean c() {
        return this.f3738a.L();
    }

    @Override // androidx.appcompat.widget.a0
    public void collapseActionView() {
        this.f3738a.e();
    }

    @Override // androidx.appcompat.widget.a0
    public boolean d() {
        return this.f3738a.B();
    }

    @Override // androidx.appcompat.widget.a0
    public boolean e() {
        return this.f3738a.A();
    }

    @Override // androidx.appcompat.widget.a0
    public boolean f() {
        return this.f3738a.v();
    }

    @Override // androidx.appcompat.widget.a0
    public void g(int i11) {
        View view;
        int i12 = this.f3739b ^ i11;
        this.f3739b = i11;
        if (i12 != 0) {
            if ((i12 & 4) != 0) {
                if ((i11 & 4) != 0) {
                    F();
                }
                G();
            }
            if ((i12 & 3) != 0) {
                H();
            }
            if ((i12 & 8) != 0) {
                if ((i11 & 8) != 0) {
                    this.f3738a.setTitle(this.f3746i);
                    this.f3738a.setSubtitle(this.f3747j);
                } else {
                    this.f3738a.setTitle((CharSequence) null);
                    this.f3738a.setSubtitle((CharSequence) null);
                }
            }
            if ((i12 & 16) == 0 || (view = this.f3741d) == null) {
                return;
            }
            if ((i11 & 16) != 0) {
                this.f3738a.addView(view);
            } else {
                this.f3738a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.a0
    public Context getContext() {
        return this.f3738a.getContext();
    }

    @Override // androidx.appcompat.widget.a0
    public CharSequence getTitle() {
        return this.f3738a.getTitle();
    }

    @Override // androidx.appcompat.widget.a0
    public Menu h() {
        return this.f3738a.getMenu();
    }

    @Override // androidx.appcompat.widget.a0
    public int i() {
        return this.f3752o;
    }

    @Override // androidx.appcompat.widget.a0
    public ViewPropertyAnimatorCompat j(int i11, long j11) {
        return ViewCompat.f(this.f3738a).b(i11 == 0 ? 1.0f : 0.0f).e(j11).g(new b(i11));
    }

    @Override // androidx.appcompat.widget.a0
    public ViewGroup k() {
        return this.f3738a;
    }

    @Override // androidx.appcompat.widget.a0
    public void m() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.a0
    public void n(boolean z11) {
        this.f3738a.setCollapsible(z11);
    }

    @Override // androidx.appcompat.widget.a0
    public void o() {
        this.f3738a.f();
    }

    @Override // androidx.appcompat.widget.a0
    public void p(l0 l0Var) {
        View view = this.f3740c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f3738a;
            if (parent == toolbar) {
                toolbar.removeView(this.f3740c);
            }
        }
        this.f3740c = l0Var;
        if (l0Var == null || this.f3752o != 2) {
            return;
        }
        this.f3738a.addView(l0Var, 0);
        Toolbar.g gVar = (Toolbar.g) this.f3740c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f2649a = 8388691;
        l0Var.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.a0
    public void q(int i11) {
        y(i11 != 0 ? i0.a.b(getContext(), i11) : null);
    }

    @Override // androidx.appcompat.widget.a0
    public void r(j.a aVar, e.a aVar2) {
        this.f3738a.setMenuCallbacks(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.a0
    public void s(int i11) {
        this.f3738a.setVisibility(i11);
    }

    @Override // androidx.appcompat.widget.a0
    public void setIcon(int i11) {
        setIcon(i11 != 0 ? i0.a.b(getContext(), i11) : null);
    }

    @Override // androidx.appcompat.widget.a0
    public void setMenu(Menu menu, j.a aVar) {
        if (this.f3751n == null) {
            c cVar = new c(this.f3738a.getContext());
            this.f3751n = cVar;
            cVar.p(h0.f.f33186g);
        }
        this.f3751n.d(aVar);
        this.f3738a.setMenu((androidx.appcompat.view.menu.e) menu, this.f3751n);
    }

    @Override // androidx.appcompat.widget.a0
    public void setMenuPrepared() {
        this.f3750m = true;
    }

    @Override // androidx.appcompat.widget.a0
    public void setWindowCallback(Window.Callback callback) {
        this.f3749l = callback;
    }

    @Override // androidx.appcompat.widget.a0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f3745h) {
            return;
        }
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.a0
    public int t() {
        return this.f3739b;
    }

    @Override // androidx.appcompat.widget.a0
    public void u() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public void w(View view) {
        View view2 = this.f3741d;
        if (view2 != null && (this.f3739b & 16) != 0) {
            this.f3738a.removeView(view2);
        }
        this.f3741d = view;
        if (view == null || (this.f3739b & 16) == 0) {
            return;
        }
        this.f3738a.addView(view);
    }

    public void x(int i11) {
        if (i11 == this.f3753p) {
            return;
        }
        this.f3753p = i11;
        if (TextUtils.isEmpty(this.f3738a.getNavigationContentDescription())) {
            z(this.f3753p);
        }
    }

    public void y(Drawable drawable) {
        this.f3743f = drawable;
        H();
    }

    public void z(int i11) {
        A(i11 == 0 ? null : getContext().getString(i11));
    }

    public w0(Toolbar toolbar, boolean z11, int i11, int i12) {
        Drawable drawable;
        this.f3752o = 0;
        this.f3753p = 0;
        this.f3738a = toolbar;
        this.f3746i = toolbar.getTitle();
        this.f3747j = toolbar.getSubtitle();
        this.f3745h = this.f3746i != null;
        this.f3744g = toolbar.getNavigationIcon();
        s0 s0VarV = s0.v(toolbar.getContext(), null, h0.j.f33247a, h0.a.f33106c, 0);
        this.f3754q = s0VarV.g(h0.j.f33308l);
        if (z11) {
            CharSequence charSequenceP = s0VarV.p(h0.j.f33338r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                D(charSequenceP);
            }
            CharSequence charSequenceP2 = s0VarV.p(h0.j.f33328p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                C(charSequenceP2);
            }
            Drawable drawableG = s0VarV.g(h0.j.f33318n);
            if (drawableG != null) {
                y(drawableG);
            }
            Drawable drawableG2 = s0VarV.g(h0.j.f33313m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f3744g == null && (drawable = this.f3754q) != null) {
                B(drawable);
            }
            g(s0VarV.k(h0.j.f33288h, 0));
            int iN = s0VarV.n(h0.j.f33283g, 0);
            if (iN != 0) {
                w(LayoutInflater.from(this.f3738a.getContext()).inflate(iN, (ViewGroup) this.f3738a, false));
                g(this.f3739b | 16);
            }
            int iM = s0VarV.m(h0.j.f33298j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f3738a.getLayoutParams();
                layoutParams.height = iM;
                this.f3738a.setLayoutParams(layoutParams);
            }
            int iE = s0VarV.e(h0.j.f33277f, -1);
            int iE2 = s0VarV.e(h0.j.f33271e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f3738a.setContentInsetsRelative(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = s0VarV.n(h0.j.f33343s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f3738a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iN2);
            }
            int iN3 = s0VarV.n(h0.j.f33333q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f3738a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iN3);
            }
            int iN4 = s0VarV.n(h0.j.f33323o, 0);
            if (iN4 != 0) {
                this.f3738a.setPopupTheme(iN4);
            }
        } else {
            this.f3739b = v();
        }
        s0VarV.x();
        x(i11);
        this.f3748k = this.f3738a.getNavigationContentDescription();
        this.f3738a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.a0
    public void setIcon(Drawable drawable) {
        this.f3742e = drawable;
        H();
    }

    @Override // androidx.appcompat.widget.a0
    public void l(boolean z11) {
    }
}
