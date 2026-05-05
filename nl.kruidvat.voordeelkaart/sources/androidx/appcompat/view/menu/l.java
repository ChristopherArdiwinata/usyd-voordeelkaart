package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.h0;

/* JADX INFO: compiled from: StandardMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
final class l extends h implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, j, View.OnKeyListener {
    private static final int B = h0.g.f33218m;
    private boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f3133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f3136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f3137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final h0 f3138i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f3141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f3142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    View f3143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private j.a f3144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ViewTreeObserver f3145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3147r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f3148x;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f3139j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f3140k = new b();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3149y = 0;

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.a() || l.this.f3138i.A()) {
                return;
            }
            View view = l.this.f3143n;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.f3138i.show();
            }
        }
    }

    public l(Context context, e eVar, View view, int i11, int i12, boolean z11) {
        this.f3131b = context;
        this.f3132c = eVar;
        this.f3134e = z11;
        this.f3133d = new d(eVar, LayoutInflater.from(context), z11, B);
        this.f3136g = i11;
        this.f3137h = i12;
        Resources resources = context.getResources();
        this.f3135f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(h0.d.f33142d));
        this.f3142m = view;
        this.f3138i = new h0(context, null, i11, i12);
        eVar.c(this, context);
    }

    private boolean y() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f3146q || (view = this.f3142m) == null) {
            return false;
        }
        this.f3143n = view;
        this.f3138i.J(this);
        this.f3138i.K(this);
        this.f3138i.I(true);
        View view2 = this.f3143n;
        boolean z11 = this.f3145p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f3145p = viewTreeObserver;
        if (z11) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f3139j);
        }
        view2.addOnAttachStateChangeListener(this.f3140k);
        this.f3138i.C(view2);
        this.f3138i.F(this.f3149y);
        if (!this.f3147r) {
            this.f3148x = h.m(this.f3133d, null, this.f3131b, this.f3135f);
            this.f3147r = true;
        }
        this.f3138i.E(this.f3148x);
        this.f3138i.H(2);
        this.f3138i.G(l());
        this.f3138i.show();
        ListView listViewO = this.f3138i.o();
        listViewO.setOnKeyListener(this);
        if (this.A && this.f3132c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f3131b).inflate(h0.g.f33217l, (ViewGroup) listViewO, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f3132c.x());
            }
            frameLayout.setEnabled(false);
            listViewO.addHeaderView(frameLayout, null, false);
        }
        this.f3138i.m(this.f3133d);
        this.f3138i.show();
        return true;
    }

    @Override // m0.e
    public boolean a() {
        return !this.f3146q && this.f3138i.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z11) {
        if (eVar != this.f3132c) {
            return;
        }
        dismiss();
        j.a aVar = this.f3144o;
        if (aVar != null) {
            aVar.b(eVar, z11);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(j.a aVar) {
        this.f3144o = aVar;
    }

    @Override // m0.e
    public void dismiss() {
        if (a()) {
            this.f3138i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f3131b, mVar, this.f3143n, this.f3134e, this.f3136g, this.f3137h);
            iVar.j(this.f3144o);
            iVar.g(h.w(mVar));
            iVar.i(this.f3141l);
            this.f3141l = null;
            this.f3132c.e(false);
            int iC = this.f3138i.c();
            int iL = this.f3138i.l();
            if ((Gravity.getAbsoluteGravity(this.f3149y, this.f3142m.getLayoutDirection()) & 7) == 5) {
                iC += this.f3142m.getWidth();
            }
            if (iVar.n(iC, iL)) {
                j.a aVar = this.f3144o;
                if (aVar == null) {
                    return true;
                }
                aVar.c(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z11) {
        this.f3147r = false;
        d dVar = this.f3133d;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(View view) {
        this.f3142m = view;
    }

    @Override // m0.e
    public ListView o() {
        return this.f3138i.o();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f3146q = true;
        this.f3132c.close();
        ViewTreeObserver viewTreeObserver = this.f3145p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f3145p = this.f3143n.getViewTreeObserver();
            }
            this.f3145p.removeGlobalOnLayoutListener(this.f3139j);
            this.f3145p = null;
        }
        this.f3143n.removeOnAttachStateChangeListener(this.f3140k);
        PopupWindow.OnDismissListener onDismissListener = this.f3141l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i11 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(boolean z11) {
        this.f3133d.d(z11);
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(int i11) {
        this.f3149y = i11;
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i11) {
        this.f3138i.e(i11);
    }

    @Override // m0.e
    public void show() {
        if (!y()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f3141l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(boolean z11) {
        this.A = z11;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i11) {
        this.f3138i.i(i11);
    }

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f3145p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f3145p = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f3145p.removeGlobalOnLayoutListener(lVar.f3139j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void j(e eVar) {
    }
}
