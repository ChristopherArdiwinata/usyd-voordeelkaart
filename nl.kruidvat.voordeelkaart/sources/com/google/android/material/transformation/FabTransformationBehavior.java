package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.adyen.threeds2.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import es.d;
import java.util.ArrayList;
import java.util.List;
import xr.g;
import yr.f;
import yr.i;
import yr.j;
import yr.k;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f18596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f18597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f18598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f18599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f18600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f18601h;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f18602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f18603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f18604c;

        a(boolean z11, View view, View view2) {
            this.f18602a = z11;
            this.f18603b = view;
            this.f18604c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f18602a) {
                return;
            }
            this.f18603b.setVisibility(4);
            this.f18604c.setAlpha(1.0f);
            this.f18604c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f18602a) {
                this.f18603b.setVisibility(0);
                this.f18604c.setAlpha(0.0f);
                this.f18604c.setVisibility(4);
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f18606a;

        b(View view) {
            this.f18606a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f18606a.invalidate();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ es.d f18608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Drawable f18609b;

        c(es.d dVar, Drawable drawable) {
            this.f18608a = dVar;
            this.f18609b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18608a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18608a.setCircularRevealOverlayDrawable(this.f18609b);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ es.d f18611a;

        d(es.d dVar) {
            this.f18611a = dVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.e revealInfo = this.f18611a.getRevealInfo();
            revealInfo.f26720c = Float.MAX_VALUE;
            this.f18611a.setRevealInfo(revealInfo);
        }
    }

    protected static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f18613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k f18614b;

        protected e() {
        }
    }

    public FabTransformationBehavior() {
        this.f18596c = new Rect();
        this.f18597d = new RectF();
        this.f18598e = new RectF();
        this.f18599f = new int[2];
    }

    private ViewGroup O(@NonNull View view) {
        View viewFindViewById = view.findViewById(g.E);
        return viewFindViewById != null ? j0(viewFindViewById) : ((view instanceof us.b) || (view instanceof us.a)) ? j0(((ViewGroup) view).getChildAt(0)) : j0(view);
    }

    private void P(@NonNull View view, @NonNull e eVar, @NonNull j jVar, @NonNull j jVar2, float f11, float f12, float f13, float f14, @NonNull RectF rectF) {
        float fW = W(eVar, jVar, f11, f13);
        float fW2 = W(eVar, jVar2, f12, f14);
        Rect rect = this.f18596c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f18597d;
        rectF2.set(rect);
        RectF rectF3 = this.f18598e;
        X(view, rectF3);
        rectF3.offset(fW, fW2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void Q(@NonNull View view, @NonNull RectF rectF) {
        X(view, rectF);
        rectF.offset(this.f18600g, this.f18601h);
    }

    @NonNull
    private Pair<j, j> R(float f11, float f12, boolean z11, @NonNull e eVar) {
        j jVarH;
        j jVarH2;
        if (f11 == 0.0f || f12 == 0.0f) {
            jVarH = eVar.f18613a.h("translationXLinear");
            jVarH2 = eVar.f18613a.h("translationYLinear");
        } else if ((!z11 || f12 >= 0.0f) && (z11 || f12 <= 0.0f)) {
            jVarH = eVar.f18613a.h("translationXCurveDownwards");
            jVarH2 = eVar.f18613a.h("translationYCurveDownwards");
        } else {
            jVarH = eVar.f18613a.h("translationXCurveUpwards");
            jVarH2 = eVar.f18613a.h("translationYCurveUpwards");
        }
        return new Pair<>(jVarH, jVarH2);
    }

    private float S(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        RectF rectF = this.f18597d;
        RectF rectF2 = this.f18598e;
        Q(view, rectF);
        X(view2, rectF2);
        rectF2.offset(-U(view, view2, kVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float T(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        RectF rectF = this.f18597d;
        RectF rectF2 = this.f18598e;
        Q(view, rectF);
        X(view2, rectF2);
        rectF2.offset(0.0f, -V(view, view2, kVar));
        return rectF.centerY() - rectF2.top;
    }

    private float U(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        float fCenterX;
        float fCenterX2;
        float f11;
        RectF rectF = this.f18597d;
        RectF rectF2 = this.f18598e;
        Q(view, rectF);
        X(view2, rectF2);
        int i11 = kVar.f91172a & 7;
        if (i11 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else if (i11 == 3) {
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        } else {
            if (i11 != 5) {
                f11 = 0.0f;
                return f11 + kVar.f91173b;
            }
            fCenterX = rectF2.right;
            fCenterX2 = rectF.right;
        }
        f11 = fCenterX - fCenterX2;
        return f11 + kVar.f91173b;
    }

    private float V(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        float fCenterY;
        float fCenterY2;
        float f11;
        RectF rectF = this.f18597d;
        RectF rectF2 = this.f18598e;
        Q(view, rectF);
        X(view2, rectF2);
        int i11 = kVar.f91172a & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i11 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else if (i11 == 48) {
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        } else {
            if (i11 != 80) {
                f11 = 0.0f;
                return f11 + kVar.f91174c;
            }
            fCenterY = rectF2.bottom;
            fCenterY2 = rectF.bottom;
        }
        f11 = fCenterY - fCenterY2;
        return f11 + kVar.f91174c;
    }

    private float W(@NonNull e eVar, @NonNull j jVar, float f11, float f12) {
        long jC = jVar.c();
        long jD = jVar.d();
        j jVarH = eVar.f18613a.h("expansion");
        return yr.b.a(f11, f12, jVar.e().getInterpolation((((jVarH.c() + jVarH.d()) + 17) - jC) / jD));
    }

    private void X(@NonNull View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f18599f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void Y(View view, View view2, boolean z11, boolean z12, @NonNull e eVar, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupO;
        ObjectAnimator objectAnimatorOfFloat;
        if ((view2 instanceof ViewGroup) && (viewGroupO = O(view2)) != null) {
            if (z11) {
                if (!z12) {
                    yr.e.f91159a.set(viewGroupO, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupO, yr.e.f91159a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupO, yr.e.f91159a, 0.0f);
            }
            eVar.f18613a.h("contentFade").a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z(@NonNull View view, View view2, boolean z11, boolean z12, @NonNull e eVar, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof es.d) {
            es.d dVar = (es.d) view2;
            int iH0 = h0(view);
            int i11 = 16777215 & iH0;
            if (z11) {
                if (!z12) {
                    dVar.setCircularRevealScrimColor(iH0);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar, d.C0382d.f26717a, i11);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar, d.C0382d.f26717a, iH0);
            }
            objectAnimatorOfInt.setEvaluator(yr.d.b());
            eVar.f18613a.h("color").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    private void a0(@NonNull View view, @NonNull View view2, boolean z11, @NonNull e eVar, @NonNull List<Animator> list) {
        float fU = U(view, view2, eVar.f18614b);
        float fV = V(view, view2, eVar.f18614b);
        Pair<j, j> pairR = R(fU, fV, z11, eVar);
        j jVar = (j) pairR.first;
        j jVar2 = (j) pairR.second;
        Property property = View.TRANSLATION_X;
        if (!z11) {
            fU = this.f18600g;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fU);
        Property property2 = View.TRANSLATION_Y;
        if (!z11) {
            fV = this.f18601h;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fV);
        jVar.a(objectAnimatorOfFloat);
        jVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private void b0(View view, @NonNull View view2, boolean z11, boolean z12, @NonNull e eVar, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float elevation = view2.getElevation() - view.getElevation();
        if (z11) {
            if (!z12) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        eVar.f18613a.h("elevation").a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c0(@NonNull View view, View view2, boolean z11, boolean z12, @NonNull e eVar, float f11, float f12, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        Animator animatorA;
        if (view2 instanceof es.d) {
            es.d dVar = (es.d) view2;
            float fS = S(view, view2, eVar.f18614b);
            float fT = T(view, view2, eVar.f18614b);
            ((FloatingActionButton) view).h(this.f18596c);
            float fWidth = this.f18596c.width() / 2.0f;
            j jVarH = eVar.f18613a.h("expansion");
            if (z11) {
                if (!z12) {
                    dVar.setRevealInfo(new d.e(fS, fT, fWidth));
                }
                if (z12) {
                    fWidth = dVar.getRevealInfo().f26720c;
                }
                animatorA = es.a.a(dVar, fS, fT, ks.a.c(fS, fT, 0.0f, 0.0f, f11, f12));
                animatorA.addListener(new d(dVar));
                f0(view2, jVarH.c(), (int) fS, (int) fT, fWidth, list);
            } else {
                float f13 = dVar.getRevealInfo().f26720c;
                Animator animatorA2 = es.a.a(dVar, fS, fT, fWidth);
                int i11 = (int) fS;
                int i12 = (int) fT;
                f0(view2, jVarH.c(), i11, i12, f13, list);
                e0(view2, jVarH.c(), jVarH.d(), eVar.f18613a.i(), i11, i12, fWidth, list);
                animatorA = animatorA2;
            }
            jVarH.a(animatorA);
            list.add(animatorA);
            list2.add(es.a.b(dVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d0(View view, View view2, boolean z11, boolean z12, @NonNull e eVar, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof es.d) && (view instanceof ImageView)) {
            es.d dVar = (es.d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z11) {
                if (!z12) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, f.f91160a, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, f.f91160a, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new b(view2));
            eVar.f18613a.h("iconFade").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new c(dVar, drawable));
        }
    }

    private void e0(View view, long j11, long j12, long j13, int i11, int i12, float f11, @NonNull List<Animator> list) {
        long j14 = j11 + j12;
        if (j14 < j13) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i11, i12, f11, f11);
            animatorCreateCircularReveal.setStartDelay(j14);
            animatorCreateCircularReveal.setDuration(j13 - j14);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void f0(View view, long j11, int i11, int i12, float f11, @NonNull List<Animator> list) {
        if (j11 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i11, i12, f11, f11);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j11);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void g0(@NonNull View view, @NonNull View view2, boolean z11, boolean z12, @NonNull e eVar, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2, @NonNull RectF rectF) {
        j jVar;
        j jVar2;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fU = U(view, view2, eVar.f18614b);
        float fV = V(view, view2, eVar.f18614b);
        Pair<j, j> pairR = R(fU, fV, z11, eVar);
        j jVar3 = (j) pairR.first;
        j jVar4 = (j) pairR.second;
        if (z11) {
            if (!z12) {
                view2.setTranslationX(-fU);
                view2.setTranslationY(-fV);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            jVar = jVar4;
            jVar2 = jVar3;
            P(view2, eVar, jVar2, jVar, -fU, -fV, 0.0f, 0.0f, rectF);
        } else {
            jVar = jVar4;
            jVar2 = jVar3;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fU);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fV);
        }
        jVar2.a(objectAnimatorOfFloat);
        jVar.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private int h0(@NonNull View view) {
        ColorStateList backgroundTintList = view.getBackgroundTintList();
        if (backgroundTintList != null) {
            return backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor());
        }
        return 0;
    }

    private ViewGroup j0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    protected AnimatorSet N(@NonNull View view, @NonNull View view2, boolean z11, boolean z12) {
        e eVarI0 = i0(view2.getContext(), z11);
        if (z11) {
            this.f18600g = view.getTranslationX();
            this.f18601h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        b0(view, view2, z11, z12, eVarI0, arrayList, arrayList2);
        RectF rectF = this.f18597d;
        g0(view, view2, z11, z12, eVarI0, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        a0(view, view2, z11, eVarI0, arrayList);
        d0(view, view2, z11, z12, eVarI0, arrayList, arrayList2);
        c0(view, view2, z11, z12, eVarI0, fWidth, fHeight, arrayList, arrayList2);
        Z(view, view2, z11, z12, eVarI0, arrayList, arrayList2);
        Y(view, view2, z11, z12, eVarI0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        yr.c.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z11, view2, view));
        int size = arrayList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            animatorSet.addListener(arrayList2.get(i11));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    protected abstract e i0(Context context, boolean z11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void k(@NonNull CoordinatorLayout.f fVar) {
        if (fVar.f6269h == 0) {
            fVar.f6269h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18596c = new Rect();
        this.f18597d = new RectF();
        this.f18598e = new RectF();
        this.f18599f = new int[2];
    }
}
