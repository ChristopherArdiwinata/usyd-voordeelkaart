package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class p extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f18417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f18418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TimeInterpolator f18419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AutoCompleteTextView f18420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f18421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnFocusChangeListener f18422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AccessibilityManager.TouchExplorationStateChangeListener f18423k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18424l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18425m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18426n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f18427o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessibilityManager f18428p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f18429q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f18430r;

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.this.r();
            p.this.f18430r.start();
        }
    }

    p(@NonNull r rVar) {
        super(rVar);
        this.f18421i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f18413a.J();
            }
        };
        this.f18422j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                p.y(this.f18414a, view, z11);
            }
        };
        this.f18423k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.google.android.material.textfield.n
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z11) {
                p.w(this.f18415a, z11);
            }
        };
        this.f18427o = Long.MAX_VALUE;
        Context context = rVar.getContext();
        int i11 = xr.c.O;
        this.f18418f = ls.j.f(context, i11, 67);
        this.f18417e = ls.j.f(rVar.getContext(), i11, 50);
        this.f18419g = ls.j.g(rVar.getContext(), xr.c.T, yr.b.f91153a);
    }

    public static /* synthetic */ void A(p pVar) {
        pVar.K();
        pVar.H(false);
    }

    @NonNull
    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i11, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f18419g);
        valueAnimatorOfFloat.setDuration(i11);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p.x(this.f18410a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void F() {
        this.f18430r = E(this.f18418f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorE = E(this.f18417e, 1.0f, 0.0f);
        this.f18429q = valueAnimatorE;
        valueAnimatorE.addListener(new a());
    }

    private boolean G() {
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f18427o;
        return jUptimeMillis < 0 || jUptimeMillis > 300;
    }

    private void H(boolean z11) {
        if (this.f18426n != z11) {
            this.f18426n = z11;
            this.f18430r.cancel();
            this.f18429q.start();
        }
    }

    private void I() {
        this.f18420h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return p.z(this.f18411a, view, motionEvent);
            }
        });
        this.f18420h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                p.A(this.f18412a);
            }
        });
        this.f18420h.setThreshold(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f18420h == null) {
            return;
        }
        if (G()) {
            this.f18425m = false;
        }
        if (this.f18425m) {
            this.f18425m = false;
            return;
        }
        H(!this.f18426n);
        if (!this.f18426n) {
            this.f18420h.dismissDropDown();
        } else {
            this.f18420h.requestFocus();
            this.f18420h.showDropDown();
        }
    }

    private void K() {
        this.f18425m = true;
        this.f18427o = SystemClock.uptimeMillis();
    }

    public static /* synthetic */ void v(p pVar) {
        boolean zIsPopupShowing = pVar.f18420h.isPopupShowing();
        pVar.H(zIsPopupShowing);
        pVar.f18425m = zIsPopupShowing;
    }

    public static /* synthetic */ void w(p pVar, boolean z11) {
        AutoCompleteTextView autoCompleteTextView = pVar.f18420h;
        if (autoCompleteTextView == null || q.a(autoCompleteTextView)) {
            return;
        }
        pVar.f18462d.setImportantForAccessibility(z11 ? 2 : 1);
    }

    public static /* synthetic */ void x(p pVar, ValueAnimator valueAnimator) {
        pVar.getClass();
        pVar.f18462d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(p pVar, View view, boolean z11) {
        pVar.f18424l = z11;
        pVar.r();
        if (z11) {
            return;
        }
        pVar.H(false);
        pVar.f18425m = false;
    }

    public static /* synthetic */ boolean z(p pVar, View view, MotionEvent motionEvent) {
        pVar.getClass();
        if (motionEvent.getAction() == 1) {
            if (pVar.G()) {
                pVar.f18425m = false;
            }
            pVar.J();
            pVar.K();
        }
        return false;
    }

    @Override // com.google.android.material.textfield.s
    public void a(Editable editable) {
        if (this.f18428p.isTouchExplorationEnabled() && q.a(this.f18420h) && !this.f18462d.hasFocus()) {
            this.f18420h.dismissDropDown();
        }
        this.f18420h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                p.v(this.f18416a);
            }
        });
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return xr.j.f88008g;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return xr.f.f87931j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f18422j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f18421i;
    }

    @Override // com.google.android.material.textfield.s
    public AccessibilityManager.TouchExplorationStateChangeListener h() {
        return this.f18423k;
    }

    @Override // com.google.android.material.textfield.s
    boolean i(int i11) {
        return i11 != 0;
    }

    @Override // com.google.android.material.textfield.s
    boolean j() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean k() {
        return this.f18424l;
    }

    @Override // com.google.android.material.textfield.s
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean m() {
        return this.f18426n;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f18420h = D(editText);
        I();
        this.f18459a.setErrorIconDrawable((Drawable) null);
        if (!q.a(editText) && this.f18428p.isTouchExplorationEnabled()) {
            this.f18462d.setImportantForAccessibility(2);
        }
        this.f18459a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.s
    public void o(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (!q.a(this.f18420h)) {
            accessibilityNodeInfoCompat.t0(Spinner.class.getName());
        }
        if (accessibilityNodeInfoCompat.c0()) {
            accessibilityNodeInfoCompat.I0(null);
        }
    }

    @Override // com.google.android.material.textfield.s
    public void p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
        if (!this.f18428p.isEnabled() || q.a(this.f18420h)) {
            return;
        }
        boolean z11 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f18426n && !this.f18420h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z11) {
            J();
            K();
        }
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        F();
        this.f18428p = (AccessibilityManager) this.f18461c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.s
    boolean t() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        AutoCompleteTextView autoCompleteTextView = this.f18420h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f18420h.setOnDismissListener(null);
        }
    }
}
