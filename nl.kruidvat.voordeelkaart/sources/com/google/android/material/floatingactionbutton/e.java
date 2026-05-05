package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import ls.j;
import qs.h;
import qs.l;
import qs.o;
import yr.i;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: classes4.dex */
class e {
    static final TimeInterpolator C = yr.b.f91155c;
    private static final int D = xr.c.I;
    private static final int E = xr.c.S;
    private static final int F = xr.c.J;
    private static final int G = xr.c.Q;
    static final int[] H = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] I = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] J = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] K = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] L = {R.attr.state_enabled};
    static final int[] M = new int[0];
    private ViewTreeObserver.OnPreDrawListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    l f17770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    h f17771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Drawable f17772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.google.android.material.floatingactionbutton.c f17773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f17774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17775f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f17777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f17778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f17779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f17780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private StateListAnimator f17781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Animator f17782m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i f17783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i f17784o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17786q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f17788s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f17789t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<f> f17790u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final FloatingActionButton f17791v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final ps.b f17792w;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f17776g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f17785p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f17787r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f17793x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f17794y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f17795z = new RectF();
    private final Matrix A = new Matrix();

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f17796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f17797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f17798c;

        a(boolean z11, g gVar) {
            this.f17797b = z11;
            this.f17798c = gVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f17796a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.f17787r = 0;
            e.this.f17782m = null;
            if (this.f17796a) {
                return;
            }
            FloatingActionButton floatingActionButton = e.this.f17791v;
            boolean z11 = this.f17797b;
            floatingActionButton.b(z11 ? 8 : 4, z11);
            g gVar = this.f17798c;
            if (gVar != null) {
                gVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.f17791v.b(0, this.f17797b);
            e.this.f17787r = 1;
            e.this.f17782m = animator;
            this.f17796a = false;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f17800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f17801b;

        b(boolean z11, g gVar) {
            this.f17800a = z11;
            this.f17801b = gVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.f17787r = 0;
            e.this.f17782m = null;
            g gVar = this.f17801b;
            if (gVar != null) {
                gVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.f17791v.b(0, this.f17800a);
            e.this.f17787r = 2;
            e.this.f17782m = animator;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class c extends yr.h {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f11, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            e.this.f17785p = f11;
            return super.evaluate(f11, matrix, matrix2);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class d implements TypeEvaluator<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final FloatEvaluator f17804a = new FloatEvaluator();

        d() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f11, Float f12, Float f13) {
            float fFloatValue = this.f17804a.evaluate(f11, (Number) f12, (Number) f13).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    static class C0256e extends h {
        C0256e(l lVar) {
            super(lVar);
        }

        @Override // qs.h, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    interface f {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    interface g {
        void a();

        void b();
    }

    e(FloatingActionButton floatingActionButton, ps.b bVar) {
        this.f17791v = floatingActionButton;
        this.f17792w = bVar;
    }

    private boolean Z() {
        return this.f17791v.isLaidOut() && !this.f17791v.isInEditMode();
    }

    public static /* synthetic */ void a(e eVar, float f11, float f12, float f13, float f14, float f15, float f16, float f17, Matrix matrix, ValueAnimator valueAnimator) {
        eVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        eVar.f17791v.setAlpha(yr.b.b(f11, f12, 0.0f, 0.2f, fFloatValue));
        eVar.f17791v.setScaleX(yr.b.a(f13, f14, fFloatValue));
        eVar.f17791v.setScaleY(yr.b.a(f15, f14, fFloatValue));
        eVar.f17785p = yr.b.a(f16, f17, fFloatValue);
        eVar.h(yr.b.a(f16, f17, fFloatValue), matrix);
        eVar.f17791v.setImageMatrix(matrix);
    }

    private void e0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new d());
    }

    private void h(float f11, @NonNull Matrix matrix) {
        matrix.reset();
        if (this.f17791v.getDrawable() == null || this.f17786q == 0) {
            return;
        }
        RectF rectF = this.f17794y;
        RectF rectF2 = this.f17795z;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i11 = this.f17786q;
        rectF2.set(0.0f, 0.0f, i11, i11);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i12 = this.f17786q;
        matrix.postScale(f11, f11, i12 / 2.0f, i12 / 2.0f);
    }

    @NonNull
    private AnimatorSet i(@NonNull i iVar, float f11, float f12, float f13) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f17791v, (Property<FloatingActionButton, Float>) View.ALPHA, f11);
        iVar.h("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f17791v, (Property<FloatingActionButton, Float>) View.SCALE_X, f12);
        iVar.h("scale").a(objectAnimatorOfFloat2);
        e0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f17791v, (Property<FloatingActionButton, Float>) View.SCALE_Y, f12);
        iVar.h("scale").a(objectAnimatorOfFloat3);
        e0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        h(f13, this.A);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f17791v, new yr.g(), new c(), new Matrix(this.A));
        iVar.h("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        yr.c.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet k(final float f11, final float f12, final float f13, int i11, int i12) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float alpha = this.f17791v.getAlpha();
        final float scaleX = this.f17791v.getScaleX();
        final float scaleY = this.f17791v.getScaleY();
        final float f14 = this.f17785p;
        final Matrix matrix = new Matrix(this.A);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.floatingactionbutton.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.a(this.f17761a, alpha, f11, scaleX, f12, scaleY, f14, f13, matrix, valueAnimator);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        yr.c.a(animatorSet, arrayList);
        animatorSet.setDuration(j.f(this.f17791v.getContext(), i11, this.f17791v.getContext().getResources().getInteger(xr.h.f87975b)));
        animatorSet.setInterpolator(j.g(this.f17791v.getContext(), i12, yr.b.f91154b));
        return animatorSet;
    }

    @NonNull
    private StateListAnimator l(float f11, float f12, float f13) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(H, m(f11, f13));
        stateListAnimator.addState(I, m(f11, f12));
        stateListAnimator.addState(J, m(f11, f12));
        stateListAnimator.addState(K, m(f11, f12));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f17791v, "elevation", f11).setDuration(0L));
        if (Build.VERSION.SDK_INT <= 24) {
            FloatingActionButton floatingActionButton = this.f17791v;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f17791v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C);
        stateListAnimator.addState(L, animatorSet);
        stateListAnimator.addState(M, m(0.0f, 0.0f));
        return stateListAnimator;
    }

    @NonNull
    private Animator m(float f11, float f12) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f17791v, "elevation", f11).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f17791v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f12).setDuration(100L));
        animatorSet.setInterpolator(C);
        return animatorSet;
    }

    void A(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i11) {
        Drawable layerDrawable;
        h hVarN = n();
        this.f17771b = hVarN;
        hVarN.setTintList(colorStateList);
        if (mode != null) {
            this.f17771b.setTintMode(mode);
        }
        this.f17771b.W(this.f17791v.getContext());
        if (i11 > 0) {
            this.f17773d = j(i11, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) n7.g.g(this.f17773d), (Drawable) n7.g.g(this.f17771b)});
        } else {
            this.f17773d = null;
            layerDrawable = this.f17771b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(os.a.a(colorStateList2), layerDrawable, null);
        this.f17772c = rippleDrawable;
        this.f17774e = rippleDrawable;
    }

    boolean B() {
        return this.f17791v.getVisibility() == 0 ? this.f17787r == 1 : this.f17787r != 2;
    }

    boolean C() {
        return this.f17791v.getVisibility() != 0 ? this.f17787r == 2 : this.f17787r != 1;
    }

    void D() {
        h hVar = this.f17771b;
        if (hVar != null) {
            qs.i.f(this.f17791v, hVar);
        }
    }

    void E() {
        c0();
    }

    void F() {
        ViewTreeObserver viewTreeObserver = this.f17791v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.B = null;
        }
    }

    void G(float f11, float f12, float f13) {
        if (this.f17791v.getStateListAnimator() == this.f17781l) {
            StateListAnimator stateListAnimatorL = l(f11, f12, f13);
            this.f17781l = stateListAnimatorL;
            this.f17791v.setStateListAnimator(stateListAnimatorL);
        }
        if (Y()) {
            c0();
        }
    }

    void H(@NonNull Rect rect) {
        n7.g.h(this.f17774e, "Didn't initialize content background");
        if (!Y()) {
            this.f17792w.b(this.f17774e);
        } else {
            this.f17792w.b(new InsetDrawable(this.f17774e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void I() {
        ArrayList<f> arrayList = this.f17790u;
        if (arrayList != null) {
            Iterator<f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    void J() {
        ArrayList<f> arrayList = this.f17790u;
        if (arrayList != null) {
            Iterator<f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    void K(ColorStateList colorStateList) {
        h hVar = this.f17771b;
        if (hVar != null) {
            hVar.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.f17773d;
        if (cVar != null) {
            cVar.c(colorStateList);
        }
    }

    void L(PorterDuff.Mode mode) {
        h hVar = this.f17771b;
        if (hVar != null) {
            hVar.setTintMode(mode);
        }
    }

    final void M(float f11) {
        if (this.f17777h != f11) {
            this.f17777h = f11;
            G(f11, this.f17778i, this.f17779j);
        }
    }

    void N(boolean z11) {
        this.f17775f = z11;
    }

    final void O(i iVar) {
        this.f17784o = iVar;
    }

    final void P(float f11) {
        if (this.f17778i != f11) {
            this.f17778i = f11;
            G(this.f17777h, f11, this.f17779j);
        }
    }

    final void Q(float f11) {
        this.f17785p = f11;
        Matrix matrix = this.A;
        h(f11, matrix);
        this.f17791v.setImageMatrix(matrix);
    }

    final void R(int i11) {
        if (this.f17786q != i11) {
            this.f17786q = i11;
            b0();
        }
    }

    void S(int i11) {
        this.f17780k = i11;
    }

    final void T(float f11) {
        if (this.f17779j != f11) {
            this.f17779j = f11;
            G(this.f17777h, this.f17778i, f11);
        }
    }

    void U(ColorStateList colorStateList) {
        Drawable drawable = this.f17772c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(os.a.a(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(os.a.a(colorStateList));
        }
    }

    void V(boolean z11) {
        this.f17776g = z11;
        c0();
    }

    final void W(@NonNull l lVar) {
        this.f17770a = lVar;
        h hVar = this.f17771b;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(lVar);
        }
        Object obj = this.f17772c;
        if (obj instanceof o) {
            ((o) obj).setShapeAppearanceModel(lVar);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.f17773d;
        if (cVar != null) {
            cVar.f(lVar);
        }
    }

    final void X(i iVar) {
        this.f17783n = iVar;
    }

    boolean Y() {
        return this.f17792w.c() || z();
    }

    void a0(g gVar, boolean z11) {
        AnimatorSet animatorSetK;
        e eVar;
        if (C()) {
            return;
        }
        Animator animator = this.f17782m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z12 = this.f17783n == null;
        if (!Z()) {
            this.f17791v.b(0, z11);
            this.f17791v.setAlpha(1.0f);
            this.f17791v.setScaleY(1.0f);
            this.f17791v.setScaleX(1.0f);
            Q(1.0f);
            if (gVar != null) {
                gVar.a();
                return;
            }
            return;
        }
        if (this.f17791v.getVisibility() != 0) {
            this.f17791v.setAlpha(0.0f);
            this.f17791v.setScaleY(z12 ? 0.4f : 0.0f);
            this.f17791v.setScaleX(z12 ? 0.4f : 0.0f);
            Q(z12 ? 0.4f : 0.0f);
        }
        i iVar = this.f17783n;
        if (iVar != null) {
            animatorSetK = i(iVar, 1.0f, 1.0f, 1.0f);
            eVar = this;
        } else {
            animatorSetK = k(1.0f, 1.0f, 1.0f, D, E);
            eVar = this;
        }
        animatorSetK.addListener(new b(z11, gVar));
        ArrayList<Animator.AnimatorListener> arrayList = eVar.f17788s;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetK.addListener(it.next());
            }
        }
        animatorSetK.start();
    }

    final void b0() {
        Q(this.f17785p);
    }

    final void c0() {
        Rect rect = this.f17793x;
        t(rect);
        H(rect);
        this.f17792w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void d0(float f11) {
        h hVar = this.f17771b;
        if (hVar != null) {
            hVar.h0(f11);
        }
    }

    public void e(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f17789t == null) {
            this.f17789t = new ArrayList<>();
        }
        this.f17789t.add(animatorListener);
    }

    void f(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f17788s == null) {
            this.f17788s = new ArrayList<>();
        }
        this.f17788s.add(animatorListener);
    }

    void g(@NonNull f fVar) {
        if (this.f17790u == null) {
            this.f17790u = new ArrayList<>();
        }
        this.f17790u.add(fVar);
    }

    @NonNull
    com.google.android.material.floatingactionbutton.c j(int i11, ColorStateList colorStateList) {
        Context context = this.f17791v.getContext();
        com.google.android.material.floatingactionbutton.c cVar = new com.google.android.material.floatingactionbutton.c((l) n7.g.g(this.f17770a));
        cVar.e(b7.a.d(context, xr.d.f87870e), b7.a.d(context, xr.d.f87869d), b7.a.d(context, xr.d.f87867b), b7.a.d(context, xr.d.f87868c));
        cVar.d(i11);
        cVar.c(colorStateList);
        return cVar;
    }

    h n() {
        return new C0256e((l) n7.g.g(this.f17770a));
    }

    final Drawable o() {
        return this.f17774e;
    }

    float p() {
        return this.f17791v.getElevation();
    }

    boolean q() {
        return this.f17775f;
    }

    final i r() {
        return this.f17784o;
    }

    float s() {
        return this.f17778i;
    }

    void t(@NonNull Rect rect) {
        if (this.f17792w.c()) {
            int iX = x();
            int iMax = Math.max(iX, (int) Math.ceil(this.f17776g ? p() + this.f17779j : 0.0f));
            int iMax2 = Math.max(iX, (int) Math.ceil(r1 * 1.5f));
            rect.set(iMax, iMax2, iMax, iMax2);
            return;
        }
        if (!z()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f17780k - this.f17791v.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    float u() {
        return this.f17779j;
    }

    final l v() {
        return this.f17770a;
    }

    final i w() {
        return this.f17783n;
    }

    int x() {
        if (this.f17775f) {
            return Math.max((this.f17780k - this.f17791v.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    void y(g gVar, boolean z11) {
        e eVar;
        AnimatorSet animatorSetK;
        if (B()) {
            return;
        }
        Animator animator = this.f17782m;
        if (animator != null) {
            animator.cancel();
        }
        if (!Z()) {
            this.f17791v.b(z11 ? 8 : 4, z11);
            if (gVar != null) {
                gVar.b();
                return;
            }
            return;
        }
        i iVar = this.f17784o;
        if (iVar != null) {
            animatorSetK = i(iVar, 0.0f, 0.0f, 0.0f);
            eVar = this;
        } else {
            eVar = this;
            animatorSetK = eVar.k(0.0f, 0.4f, 0.4f, F, G);
        }
        animatorSetK.addListener(new a(z11, gVar));
        ArrayList<Animator.AnimatorListener> arrayList = eVar.f17789t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetK.addListener(it.next());
            }
        }
        animatorSetK.start();
    }

    final boolean z() {
        return this.f17775f && this.f17791v.getSizeDimension() < this.f17780k;
    }
}
