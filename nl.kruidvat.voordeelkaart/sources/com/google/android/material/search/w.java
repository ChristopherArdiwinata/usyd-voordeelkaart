package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.x;
import com.google.android.material.internal.z;
import com.google.android.material.search.SearchView;
import java.util.Objects;

/* JADX INFO: compiled from: SearchViewAnimationHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SearchView f18205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f18206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClippableRoundedCornerLayout f18207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FrameLayout f18208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameLayout f18209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Toolbar f18210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Toolbar f18211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final LinearLayout f18212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f18213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final EditText f18214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ImageButton f18215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final View f18216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final TouchObserverFrameLayout f18217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ls.h f18218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AnimatorSet f18219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SearchBar f18220p;

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!w.this.f18205a.s()) {
                w.this.f18205a.z();
            }
            w.this.f18205a.setTransitionState(SearchView.d.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.f18207c.setVisibility(0);
            w.this.f18220p.g0();
        }
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.f18207c.setVisibility(8);
            if (!w.this.f18205a.s()) {
                w.this.f18205a.p();
            }
            w.this.f18205a.setTransitionState(SearchView.d.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.f18205a.setTransitionState(SearchView.d.HIDING);
        }
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!w.this.f18205a.s()) {
                w.this.f18205a.z();
            }
            w.this.f18205a.setTransitionState(SearchView.d.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.f18207c.setVisibility(0);
            w.this.f18205a.setTransitionState(SearchView.d.SHOWING);
        }
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.f18207c.setVisibility(8);
            if (!w.this.f18205a.s()) {
                w.this.f18205a.p();
            }
            w.this.f18205a.setTransitionState(SearchView.d.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.f18205a.setTransitionState(SearchView.d.HIDING);
        }
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f18225a;

        e(boolean z11) {
            this.f18225a = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.d0(this.f18225a ? 1.0f : 0.0f);
            w.this.f18214j.setAlpha(1.0f);
            if (w.this.f18220p != null) {
                w.this.f18220p.getTextView().setAlpha(1.0f);
            }
            w.this.f18214j.setClipBounds(null);
            w.this.f18207c.a();
            if (this.f18225a) {
                return;
            }
            w.this.f18218n.j();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.d0(this.f18225a ? 0.0f : 1.0f);
        }
    }

    w(SearchView searchView) {
        this.f18205a = searchView;
        this.f18206b = searchView.f18149a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f18150b;
        this.f18207c = clippableRoundedCornerLayout;
        this.f18208d = searchView.f18153e;
        this.f18209e = searchView.f18154f;
        this.f18210f = searchView.f18155g;
        this.f18211g = searchView.f18156h;
        this.f18213i = searchView.f18157i;
        this.f18214j = searchView.f18159k;
        this.f18215k = searchView.f18160l;
        this.f18216l = searchView.f18161m;
        this.f18217m = searchView.f18162n;
        this.f18212h = searchView.f18158j;
        this.f18218n = new ls.h(clippableRoundedCornerLayout);
    }

    private AnimatorSet A(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        q(animatorSet);
        animatorSet.setDuration(z11 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91154b));
        return animatorSet;
    }

    private AnimatorSet B(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        r(animatorSet);
        o(animatorSet);
        animatorSet.setDuration(z11 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91154b));
        return animatorSet;
    }

    private Animator C(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 50L : 42L);
        valueAnimatorOfFloat.setStartDelay(z11 ? 250L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91153a));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.e(this.f18215k));
        return valueAnimatorOfFloat;
    }

    private Animator D(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 150L : 83L);
        valueAnimatorOfFloat.setStartDelay(z11 ? 75L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91153a));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.e(this.f18216l, this.f18217m));
        return valueAnimatorOfFloat;
    }

    private Animator E(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(D(z11), G(z11), F(z11));
        return animatorSet;
    }

    private Animator F(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91154b));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.f(this.f18217m));
        return valueAnimatorOfFloat;
    }

    private Animator G(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.f18217m.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91154b));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.l(this.f18216l));
        return valueAnimatorOfFloat;
    }

    private Animator H(boolean z11) {
        Toolbar toolbar = this.f18211g;
        return S(z11, toolbar, K(toolbar), L());
    }

    private Animator I(boolean z11) {
        return T(z11, this.f18214j);
    }

    private AnimatorSet J(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f18219o == null) {
            animatorSet.playTogether(A(z11), B(z11));
        }
        animatorSet.playTogether(O(z11), N(z11), C(z11), E(z11), M(z11), H(z11), y(z11), I(z11), P(z11), Q(z11));
        animatorSet.addListener(new e(z11));
        return animatorSet;
    }

    private int K(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        int iW = W(this.f18220p);
        return z.l(this.f18220p) ? iW - marginEnd : ((iW + this.f18220p.getWidth()) + marginEnd) - this.f18205a.getWidth();
    }

    private int L() {
        return (X(this.f18220p) + (this.f18220p.getHeight() / 2)) - (this.f18209e.getTop() + (this.f18209e.getHeight() / 2));
    }

    private Animator M(boolean z11) {
        FrameLayout frameLayout = this.f18208d;
        return S(z11, frameLayout, K(frameLayout), L());
    }

    private Animator N(boolean z11) {
        Rect rectP = this.f18218n.p();
        Rect rectO = this.f18218n.o();
        if (rectP == null) {
            rectP = z.c(this.f18205a);
        }
        if (rectO == null) {
            rectO = z.b(this.f18207c, this.f18220p);
        }
        final Rect rect = new Rect(rectO);
        final float cornerSize = this.f18220p.getCornerSize();
        final float[] fArrA0 = a0(this.f18207c.getCornerRadii(), this.f18218n.n());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new com.google.android.material.internal.r(rect), rectO, rectP);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.g(this.f18194a, cornerSize, fArrA0, rect, valueAnimator);
            }
        });
        valueAnimatorOfObject.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfObject.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91154b));
        return valueAnimatorOfObject;
    }

    private Animator O(boolean z11) {
        TimeInterpolator timeInterpolator = z11 ? yr.b.f91153a : yr.b.f91154b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfFloat.setStartDelay(z11 ? 100L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.s.a(z11, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.e(this.f18206b));
        return valueAnimatorOfFloat;
    }

    private Animator P(boolean z11) {
        return T(z11, this.f18213i);
    }

    private AnimatorSet Q(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        v(animatorSet);
        t(animatorSet);
        animatorSet.setDuration(z11 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91153a));
        return animatorSet;
    }

    private AnimatorSet R(boolean z11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(V());
        q(animatorSet);
        animatorSet.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91154b));
        animatorSet.setDuration(z11 ? 350L : 300L);
        return animatorSet;
    }

    private Animator S(boolean z11, View view, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i11, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.k(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(i12, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.q.l(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z11 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91154b));
        return animatorSet;
    }

    private Animator T(boolean z11, View view) {
        TextView placeholderTextView = this.f18220p.getPlaceholderTextView();
        if (TextUtils.isEmpty(placeholderTextView.getText()) || z11) {
            placeholderTextView = this.f18220p.getTextView();
        }
        return S(z11, view, W(placeholderTextView) - (view.getLeft() + this.f18212h.getLeft()), L());
    }

    private int U(View view, @NonNull View view2) {
        if (view != null) {
            return W(view) - W(view2);
        }
        int marginStart = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).getMarginStart();
        int paddingStart = this.f18220p.getPaddingStart();
        int iW = W(this.f18220p);
        return z.l(this.f18220p) ? (((iW + this.f18220p.getWidth()) + marginStart) - paddingStart) - this.f18205a.getRight() : (iW - marginStart) + paddingStart;
    }

    private Animator V() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f18207c.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.l(this.f18207c));
        return valueAnimatorOfFloat;
    }

    private int W(@NonNull View view) {
        int left = view.getLeft();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.f18205a.getParent(); parent = parent.getParent()) {
            left += ((View) parent).getLeft();
        }
        return left;
    }

    private int X(@NonNull View view) {
        int top = view.getTop();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.f18205a.getParent(); parent = parent.getParent()) {
            top += ((View) parent).getTop();
        }
        return top;
    }

    private static float[] Z(float f11, float[] fArr, float f12) {
        return new float[]{yr.b.a(f11, fArr[0], f12), yr.b.a(f11, fArr[1], f12), yr.b.a(f11, fArr[2], f12), yr.b.a(f11, fArr[3], f12), yr.b.a(f11, fArr[4], f12), yr.b.a(f11, fArr[5], f12), yr.b.a(f11, fArr[6], f12), yr.b.a(f11, fArr[7], f12)};
    }

    public static /* synthetic */ void a(w wVar) {
        wVar.f18207c.setTranslationY(r0.getHeight());
        AnimatorSet animatorSetR = wVar.R(true);
        animatorSetR.addListener(wVar.new c());
        animatorSetR.start();
    }

    private static float[] a0(float[] fArr, float[] fArr2) {
        return new float[]{Math.max(fArr[0], fArr2[0]), Math.max(fArr[1], fArr2[1]), Math.max(fArr[2], fArr2[2]), Math.max(fArr[3], fArr2[3]), Math.max(fArr[4], fArr2[4]), Math.max(fArr[5], fArr2[5]), Math.max(fArr[6], fArr2[6]), Math.max(fArr[7], fArr2[7])};
    }

    public static /* synthetic */ void b(w wVar, ValueAnimator valueAnimator) {
        wVar.f18214j.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        wVar.f18220p.getTextView().setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void c(w wVar, Rect rect, ValueAnimator valueAnimator) {
        wVar.getClass();
        rect.right = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        wVar.f18214j.setClipBounds(rect);
    }

    private void c0(float f11) {
        ActionMenuView actionMenuViewA;
        if (!this.f18205a.v() || (actionMenuViewA = x.a(this.f18210f)) == null) {
            return;
        }
        actionMenuViewA.setAlpha(f11);
    }

    public static /* synthetic */ void d(w wVar) {
        AnimatorSet animatorSetJ = wVar.J(true);
        animatorSetJ.addListener(wVar.new a());
        animatorSetJ.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(float f11) {
        this.f18215k.setAlpha(f11);
        this.f18216l.setAlpha(f11);
        this.f18217m.setAlpha(f11);
        c0(f11);
    }

    private void e0(Drawable drawable) {
        if (drawable instanceof j0.b) {
            ((j0.b) drawable).setProgress(1.0f);
        }
        if (drawable instanceof com.google.android.material.internal.f) {
            ((com.google.android.material.internal.f) drawable).a(1.0f);
        }
    }

    private void f0(Toolbar toolbar) {
        ActionMenuView actionMenuViewA = x.a(toolbar);
        if (actionMenuViewA != null) {
            for (int i11 = 0; i11 < actionMenuViewA.getChildCount(); i11++) {
                View childAt = actionMenuViewA.getChildAt(i11);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    public static /* synthetic */ void g(w wVar, float f11, float[] fArr, Rect rect, ValueAnimator valueAnimator) {
        wVar.getClass();
        wVar.f18207c.c(rect, Z(f11, fArr, valueAnimator.getAnimatedFraction()));
    }

    private void h0() {
        Menu menu = this.f18211g.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.f18220p.getMenuResId() == -1 || !this.f18205a.v()) {
            this.f18211g.setVisibility(8);
            return;
        }
        this.f18211g.x(this.f18220p.getMenuResId());
        f0(this.f18211g);
        this.f18211g.setVisibility(0);
    }

    private AnimatorSet k0() {
        if (this.f18205a.s()) {
            this.f18205a.p();
        }
        AnimatorSet animatorSetJ = J(false);
        animatorSetJ.addListener(new b());
        animatorSetJ.start();
        return animatorSetJ;
    }

    private AnimatorSet l0() {
        if (this.f18205a.s()) {
            this.f18205a.p();
        }
        AnimatorSet animatorSetR = R(false);
        animatorSetR.addListener(new d());
        animatorSetR.start();
        return animatorSetR;
    }

    private void m0() {
        if (this.f18205a.s()) {
            this.f18205a.z();
        }
        this.f18205a.setTransitionState(SearchView.d.SHOWING);
        h0();
        this.f18214j.setText(this.f18220p.getText());
        EditText editText = this.f18214j;
        editText.setSelection(editText.getText().length());
        this.f18207c.setVisibility(4);
        this.f18207c.post(new Runnable() { // from class: com.google.android.material.search.t
            @Override // java.lang.Runnable
            public final void run() {
                w.d(this.f18202a);
            }
        });
    }

    private void n0() {
        if (this.f18205a.s()) {
            final SearchView searchView = this.f18205a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.google.android.material.search.u
                @Override // java.lang.Runnable
                public final void run() {
                    searchView.z();
                }
            }, 150L);
        }
        this.f18207c.setVisibility(4);
        this.f18207c.post(new Runnable() { // from class: com.google.android.material.search.v
            @Override // java.lang.Runnable
            public final void run() {
                w.a(this.f18204a);
            }
        });
    }

    private void o(AnimatorSet animatorSet) {
        ActionMenuView actionMenuViewA = x.a(this.f18210f);
        if (actionMenuViewA == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(U(x.a(this.f18220p), actionMenuViewA), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.k(actionMenuViewA));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(L(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.q.l(actionMenuViewA));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    private void p(AnimatorSet animatorSet, final ImageButton imageButton) {
        SearchBar searchBar = this.f18220p;
        if (searchBar == null || searchBar.getNavigationIcon() != null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                imageButton.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat);
    }

    private void q(AnimatorSet animatorSet) {
        ImageButton imageButtonD = x.d(this.f18210f);
        if (imageButtonD == null) {
            return;
        }
        Drawable drawableQ = f7.a.q(imageButtonD.getDrawable());
        if (!this.f18205a.t()) {
            e0(drawableQ);
            return;
        }
        s(animatorSet, drawableQ);
        u(animatorSet, drawableQ);
        p(animatorSet, imageButtonD);
    }

    private void r(AnimatorSet animatorSet) {
        ImageButton imageButtonD = x.d(this.f18210f);
        if (imageButtonD == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(U(x.d(this.f18220p), imageButtonD), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.q.k(imageButtonD));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(L(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.q.l(imageButtonD));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    private void s(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof j0.b) {
            final j0.b bVar = (j0.b) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.p
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    bVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    private void t(AnimatorSet animatorSet) {
        if (this.f18220p == null || !TextUtils.equals(this.f18214j.getText(), this.f18220p.getText())) {
            return;
        }
        final Rect rect = new Rect(0, 0, this.f18214j.getWidth(), this.f18214j.getHeight());
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f18220p.getTextView().getWidth(), this.f18214j.getWidth());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.c(this.f18192a, rect, valueAnimator);
            }
        });
        animatorSet.playTogether(valueAnimatorOfInt);
    }

    private void u(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof com.google.android.material.internal.f) {
            final com.google.android.material.internal.f fVar = (com.google.android.material.internal.f) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.q
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    fVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    private void v(AnimatorSet animatorSet) {
        if (this.f18220p == null || TextUtils.equals(this.f18214j.getText(), this.f18220p.getText())) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.r
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.b(this.f18200a, valueAnimator);
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat);
    }

    private Animator y(boolean z11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z11 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.s.a(z11, yr.b.f91154b));
        if (this.f18205a.v()) {
            valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.internal.g(x.a(this.f18211g), x.a(this.f18210f)));
        }
        return valueAnimatorOfFloat;
    }

    AnimatorSet Y() {
        return this.f18220p != null ? k0() : l0();
    }

    public androidx.view.b b0() {
        return this.f18218n.c();
    }

    void g0(SearchBar searchBar) {
        this.f18220p = searchBar;
    }

    void i0() {
        if (this.f18220p != null) {
            m0();
        } else {
            n0();
        }
    }

    void j0(@NonNull androidx.view.b bVar) {
        this.f18218n.v(bVar, this.f18220p);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void o0(@NonNull androidx.view.b bVar) {
        if (bVar.getProgress() <= 0.0f) {
            return;
        }
        ls.h hVar = this.f18218n;
        SearchBar searchBar = this.f18220p;
        hVar.x(bVar, searchBar, searchBar.getCornerSize());
        AnimatorSet animatorSet = this.f18219o;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (bVar.getProgress() * this.f18219o.getDuration()));
            return;
        }
        if (this.f18205a.s()) {
            this.f18205a.p();
        }
        if (this.f18205a.t()) {
            AnimatorSet animatorSetA = A(false);
            this.f18219o = animatorSetA;
            animatorSetA.start();
            this.f18219o.pause();
        }
    }

    public void w() {
        this.f18218n.i(this.f18220p);
        AnimatorSet animatorSet = this.f18219o;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.f18219o = null;
    }

    public void x() {
        this.f18218n.m(Y().getTotalDuration(), this.f18220p);
        if (this.f18219o != null) {
            B(false).start();
            this.f18219o.resume();
        }
        this.f18219o = null;
    }

    ls.h z() {
        return this.f18218n;
    }
}
