package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import ls.j;

/* JADX INFO: loaded from: classes4.dex */
public class HideViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f17117o = xr.c.I;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f17118p = xr.c.L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f17119q = xr.c.S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f17120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AccessibilityManager f17121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AccessibilityManager.TouchExplorationStateChangeListener f17122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinkedHashSet<c> f17124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TimeInterpolator f17127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TimeInterpolator f17128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ViewPropertyAnimator f17132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17133n;

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideViewOnScrollBehavior.this.f17132m = null;
        }
    }

    public interface c {
        void a(@NonNull View view, int i11);
    }

    public HideViewOnScrollBehavior() {
        this.f17123d = true;
        this.f17124e = new LinkedHashSet<>();
        this.f17129j = 0;
        this.f17130k = 2;
        this.f17131l = 0;
        this.f17133n = false;
    }

    public static /* synthetic */ void I(HideViewOnScrollBehavior hideViewOnScrollBehavior, View view, boolean z11) {
        if (hideViewOnScrollBehavior.f17123d && z11 && hideViewOnScrollBehavior.S()) {
            hideViewOnScrollBehavior.V(view);
        }
    }

    private void N(@NonNull V v11, int i11, long j11, @NonNull TimeInterpolator timeInterpolator) {
        this.f17132m = this.f17120a.d(v11, i11).setInterpolator(timeInterpolator).setDuration(j11).setListener(new b());
    }

    private void O(final V v11) {
        if (this.f17121b == null) {
            this.f17121b = (AccessibilityManager) b7.a.k(v11.getContext(), AccessibilityManager.class);
        }
        if (this.f17121b == null || this.f17122c != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: zr.b
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z11) {
                HideViewOnScrollBehavior.I(this.f93573a, v11, z11);
            }
        };
        this.f17122c = touchExplorationStateChangeListener;
        this.f17121b.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        v11.addOnAttachStateChangeListener(new a());
    }

    private boolean P(int i11) {
        return i11 == 80 || i11 == 81;
    }

    private boolean Q(int i11) {
        return i11 == 3 || i11 == 19;
    }

    private void T(@NonNull V v11, int i11) {
        if (this.f17133n) {
            return;
        }
        int i12 = ((CoordinatorLayout.f) v11.getLayoutParams()).f6264c;
        if (P(i12)) {
            U(1);
        } else {
            U(Q(Gravity.getAbsoluteGravity(i12, i11)) ? 2 : 0);
        }
    }

    private void U(int i11) {
        d dVar = this.f17120a;
        if (dVar == null || dVar.c() != i11) {
            if (i11 == 0) {
                this.f17120a = new com.google.android.material.behavior.c();
                return;
            }
            if (i11 == 1) {
                this.f17120a = new com.google.android.material.behavior.a();
                return;
            }
            if (i11 == 2) {
                this.f17120a = new com.google.android.material.behavior.b();
                return;
            }
            throw new IllegalArgumentException("Invalid view edge position value: " + i11 + ". Must be 0, 1 or 2.");
        }
    }

    private void Z(@NonNull V v11, int i11) {
        this.f17130k = i11;
        Iterator<c> it = this.f17124e.iterator();
        while (it.hasNext()) {
            it.next().a(v11, this.f17130k);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, @NonNull View view2, int i11, int i12) {
        return i11 == 2;
    }

    public boolean R() {
        return this.f17130k == 2;
    }

    public boolean S() {
        return this.f17130k == 1;
    }

    public void V(@NonNull V v11) {
        W(v11, true);
    }

    public void W(@NonNull V v11, boolean z11) {
        if (R()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f17132m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v11.clearAnimation();
        }
        Z(v11, 2);
        int iB = this.f17120a.b();
        if (z11) {
            N(v11, iB, this.f17125f, this.f17127h);
        } else {
            this.f17120a.e(v11, iB);
        }
    }

    public void X(@NonNull V v11) {
        Y(v11, true);
    }

    public void Y(@NonNull V v11, boolean z11) {
        AccessibilityManager accessibilityManager;
        if (S()) {
            return;
        }
        if (this.f17123d && (accessibilityManager = this.f17121b) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f17132m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v11.clearAnimation();
        }
        Z(v11, 1);
        int i11 = this.f17129j + this.f17131l;
        if (z11) {
            N(v11, i11, this.f17126g, this.f17128i);
        } else {
            this.f17120a.e(v11, i11);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
        O(v11);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v11.getLayoutParams();
        T(v11, i11);
        this.f17129j = this.f17120a.a(v11, marginLayoutParams);
        this.f17125f = j.f(v11.getContext(), f17117o, 225);
        this.f17126g = j.f(v11.getContext(), f17118p, 175);
        Context context = v11.getContext();
        int i12 = f17119q;
        this.f17127h = j.g(context, i12, yr.b.f91156d);
        this.f17128i = j.g(v11.getContext(), i12, yr.b.f91155c);
        return super.p(coordinatorLayout, v11, i11);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, int i13, int i14, int i15, @NonNull int[] iArr) {
        if (i12 > 0) {
            X(v11);
        } else if (i12 < 0) {
            V(v11);
        }
    }

    public HideViewOnScrollBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17123d = true;
        this.f17124e = new LinkedHashSet<>();
        this.f17129j = 0;
        this.f17130k = 2;
        this.f17131l = 0;
        this.f17133n = false;
    }

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NonNull View view) {
            if (HideViewOnScrollBehavior.this.f17122c == null || HideViewOnScrollBehavior.this.f17121b == null) {
                return;
            }
            HideViewOnScrollBehavior.this.f17121b.removeTouchExplorationStateChangeListener(HideViewOnScrollBehavior.this.f17122c);
            HideViewOnScrollBehavior.this.f17122c = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NonNull View view) {
        }
    }
}
