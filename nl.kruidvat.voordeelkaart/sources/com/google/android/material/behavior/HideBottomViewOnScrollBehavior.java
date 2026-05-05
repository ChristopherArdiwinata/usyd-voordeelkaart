package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import ls.j;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f17100m = xr.c.I;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f17101n = xr.c.L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f17102o = xr.c.S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinkedHashSet<c> f17103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f17106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeInterpolator f17107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AccessibilityManager f17109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AccessibilityManager.TouchExplorationStateChangeListener f17110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ViewPropertyAnimator f17114l;

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f17114l = null;
        }
    }

    public interface c {
        void a(@NonNull View view, int i11);
    }

    public HideBottomViewOnScrollBehavior() {
        this.f17103a = new LinkedHashSet<>();
        this.f17108f = 0;
        this.f17111i = true;
        this.f17112j = 2;
        this.f17113k = 0;
    }

    public static /* synthetic */ void I(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior, View view, boolean z11) {
        if (!z11) {
            hideBottomViewOnScrollBehavior.getClass();
        } else if (hideBottomViewOnScrollBehavior.P()) {
            hideBottomViewOnScrollBehavior.U(view);
        }
    }

    private void N(@NonNull V v11, int i11, long j11, TimeInterpolator timeInterpolator) {
        this.f17114l = v11.animate().translationY(i11).setInterpolator(timeInterpolator).setDuration(j11).setListener(new b());
    }

    private void O(final V v11) {
        if (this.f17109g == null) {
            this.f17109g = (AccessibilityManager) b7.a.k(v11.getContext(), AccessibilityManager.class);
        }
        if (this.f17109g == null || this.f17110h != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: zr.a
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z11) {
                HideBottomViewOnScrollBehavior.I(this.f93571a, v11, z11);
            }
        };
        this.f17110h = touchExplorationStateChangeListener;
        this.f17109g.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        v11.addOnAttachStateChangeListener(new a());
    }

    private void W(@NonNull V v11, int i11) {
        this.f17112j = i11;
        Iterator<c> it = this.f17103a.iterator();
        while (it.hasNext()) {
            it.next().a(v11, this.f17112j);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, @NonNull View view2, int i11, int i12) {
        return i11 == 2;
    }

    public boolean P() {
        return this.f17112j == 1;
    }

    public boolean Q() {
        return this.f17112j == 2;
    }

    public void R(@NonNull V v11, int i11) {
        this.f17113k = i11;
        if (this.f17112j == 1) {
            v11.setTranslationY(this.f17108f + i11);
        }
    }

    public void S(@NonNull V v11) {
        T(v11, true);
    }

    public void T(@NonNull V v11, boolean z11) {
        AccessibilityManager accessibilityManager;
        if (P()) {
            return;
        }
        if (this.f17111i && (accessibilityManager = this.f17109g) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f17114l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v11.clearAnimation();
        }
        W(v11, 1);
        int i11 = this.f17108f + this.f17113k;
        if (z11) {
            N(v11, i11, this.f17105c, this.f17107e);
        } else {
            v11.setTranslationY(i11);
        }
    }

    public void U(@NonNull V v11) {
        V(v11, true);
    }

    public void V(@NonNull V v11, boolean z11) {
        if (Q()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f17114l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v11.clearAnimation();
        }
        W(v11, 2);
        if (z11) {
            N(v11, 0, this.f17104b, this.f17106d);
        } else {
            v11.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
        this.f17108f = v11.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v11.getLayoutParams()).bottomMargin;
        this.f17104b = j.f(v11.getContext(), f17100m, 225);
        this.f17105c = j.f(v11.getContext(), f17101n, 175);
        Context context = v11.getContext();
        int i12 = f17102o;
        this.f17106d = j.g(context, i12, yr.b.f91156d);
        this.f17107e = j.g(v11.getContext(), i12, yr.b.f91155c);
        O(v11);
        return super.p(coordinatorLayout, v11, i11);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, int i13, int i14, int i15, @NonNull int[] iArr) {
        if (i12 > 0) {
            S(v11);
        } else if (i12 < 0) {
            U(v11);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17103a = new LinkedHashSet<>();
        this.f17108f = 0;
        this.f17111i = true;
        this.f17112j = 2;
        this.f17113k = 0;
    }

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NonNull View view) {
            if (HideBottomViewOnScrollBehavior.this.f17110h == null || HideBottomViewOnScrollBehavior.this.f17109g == null) {
                return;
            }
            HideBottomViewOnScrollBehavior.this.f17109g.removeTouchExplorationStateChangeListener(HideBottomViewOnScrollBehavior.this.f17110h);
            HideBottomViewOnScrollBehavior.this.f17110h = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NonNull View view) {
        }
    }
}
