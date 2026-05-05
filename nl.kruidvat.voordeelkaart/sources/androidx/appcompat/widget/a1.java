package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: TooltipCompatHandler.java */
/* JADX INFO: loaded from: classes.dex */
class a1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static a1 f3447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static a1 f3448l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f3449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f3450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f3452d = new Runnable() { // from class: androidx.appcompat.widget.y0
        @Override // java.lang.Runnable
        public final void run() {
            this.f3776a.h(false);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f3453e = new Runnable() { // from class: androidx.appcompat.widget.z0
        @Override // java.lang.Runnable
        public final void run() {
            this.f3777a.d();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b1 f3456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3458j;

    private a1(View view, CharSequence charSequence) {
        this.f3449a = view;
        this.f3450b = charSequence;
        this.f3451c = androidx.core.view.p0.g(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f3449a.removeCallbacks(this.f3452d);
    }

    private void c() {
        this.f3458j = true;
    }

    private void e() {
        this.f3449a.postDelayed(this.f3452d, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(a1 a1Var) {
        a1 a1Var2 = f3447k;
        if (a1Var2 != null) {
            a1Var2.b();
        }
        f3447k = a1Var;
        if (a1Var != null) {
            a1Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        a1 a1Var = f3447k;
        if (a1Var != null && a1Var.f3449a == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new a1(view, charSequence);
            return;
        }
        a1 a1Var2 = f3448l;
        if (a1Var2 != null && a1Var2.f3449a == view) {
            a1Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(MotionEvent motionEvent) {
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        if (!this.f3458j && Math.abs(x11 - this.f3454f) <= this.f3451c && Math.abs(y11 - this.f3455g) <= this.f3451c) {
            return false;
        }
        this.f3454f = x11;
        this.f3455g = y11;
        this.f3458j = false;
        return true;
    }

    void d() {
        if (f3448l == this) {
            f3448l = null;
            b1 b1Var = this.f3456h;
            if (b1Var != null) {
                b1Var.c();
                this.f3456h = null;
                c();
                this.f3449a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f3447k == this) {
            f(null);
        }
        this.f3449a.removeCallbacks(this.f3453e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z11) {
        long longPressTimeout;
        long j11;
        long j12;
        if (this.f3449a.isAttachedToWindow()) {
            f(null);
            a1 a1Var = f3448l;
            if (a1Var != null) {
                a1Var.d();
            }
            f3448l = this;
            this.f3457i = z11;
            b1 b1Var = new b1(this.f3449a.getContext());
            this.f3456h = b1Var;
            b1Var.e(this.f3449a, this.f3454f, this.f3455g, this.f3457i, this.f3450b);
            this.f3449a.addOnAttachStateChangeListener(this);
            if (this.f3457i) {
                j12 = 2500;
            } else {
                if ((ViewCompat.J(this.f3449a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j11 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j11 = 15000;
                }
                j12 = j11 - longPressTimeout;
            }
            this.f3449a.removeCallbacks(this.f3453e);
            this.f3449a.postDelayed(this.f3453e, j12);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f3456h != null && this.f3457i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f3449a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f3449a.isEnabled() && this.f3456h == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f3454f = view.getWidth() / 2;
        this.f3455g = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
