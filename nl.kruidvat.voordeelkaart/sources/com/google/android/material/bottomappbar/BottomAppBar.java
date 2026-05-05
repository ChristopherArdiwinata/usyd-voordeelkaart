package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yr.l;

/* JADX INFO: loaded from: classes4.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    private static final int H2 = xr.k.f88039m;
    private static final int I2 = xr.c.I;
    private static final int J2 = xr.c.S;
    private boolean A2;
    private Behavior B2;
    private int C2;
    private int D2;
    private int E2;

    @NonNull
    AnimatorListenerAdapter F2;

    @NonNull
    l<FloatingActionButton> G2;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private Integer f17154h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private final qs.h f17155i2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private Animator f17156j2;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private Animator f17157k2;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private int f17158l2;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private int f17159m2;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private int f17160n2;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private final int f17161o2;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f17162p2;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private int f17163q2;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private final boolean f17164r2;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private boolean f17165s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private final boolean f17166t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private final boolean f17167u2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private final boolean f17168v2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f17169w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private ArrayList<j> f17170x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f17171y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f17172z2;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.f17172z2) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.K0(bottomAppBar.f17158l2, BottomAppBar.this.A2);
        }
    }

    class b implements l<FloatingActionButton> {
        b() {
        }

        @Override // yr.l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(@NonNull FloatingActionButton floatingActionButton) {
            BottomAppBar.this.f17155i2.j0((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.f17160n2 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // yr.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.f17160n2 != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().k() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().q(translationX);
                BottomAppBar.this.f17155i2.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().c() != fMax) {
                BottomAppBar.this.getTopEdgeTreatment().l(fMax);
                BottomAppBar.this.f17155i2.invalidateSelf();
            }
            BottomAppBar.this.f17155i2.j0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    class c implements z.d {
        c() {
        }

        @Override // com.google.android.material.internal.z.d
        @NonNull
        public WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull z.e eVar) {
            boolean z11;
            if (BottomAppBar.this.f17166t2) {
                BottomAppBar.this.C2 = windowInsetsCompat.i();
            }
            boolean z12 = false;
            if (BottomAppBar.this.f17167u2) {
                z11 = BottomAppBar.this.E2 != windowInsetsCompat.j();
                BottomAppBar.this.E2 = windowInsetsCompat.j();
            } else {
                z11 = false;
            }
            if (BottomAppBar.this.f17168v2) {
                boolean z13 = BottomAppBar.this.D2 != windowInsetsCompat.k();
                BottomAppBar.this.D2 = windowInsetsCompat.k();
                z12 = z13;
            }
            if (!z11 && !z12) {
                return windowInsetsCompat;
            }
            BottomAppBar.this.z0();
            BottomAppBar.this.P0();
            BottomAppBar.this.O0();
            return windowInsetsCompat;
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.D0();
            BottomAppBar.this.f17156j2 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.E0();
        }
    }

    class e extends FloatingActionButton.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17182a;

        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.D0();
            }
        }

        e(int i11) {
            this.f17182a = i11;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(@NonNull FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.I0(this.f17182a));
            floatingActionButton.q(new a());
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.D0();
            BottomAppBar.this.f17172z2 = false;
            BottomAppBar.this.f17157k2 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.E0();
        }
    }

    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f17187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f17188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f17189d;

        g(ActionMenuView actionMenuView, int i11, boolean z11) {
            this.f17187b = actionMenuView;
            this.f17188c = i11;
            this.f17189d = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f17186a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f17186a) {
                return;
            }
            boolean z11 = BottomAppBar.this.f17171y2 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.N0(bottomAppBar.f17171y2);
            BottomAppBar.this.S0(this.f17187b, this.f17188c, this.f17189d, z11);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f17191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f17193c;

        h(ActionMenuView actionMenuView, int i11, boolean z11) {
            this.f17191a = actionMenuView;
            this.f17192b = i11;
            this.f17193c = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17191a.setTranslationX(BottomAppBar.this.H0(r0, this.f17192b, this.f17193c));
        }
    }

    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.F2.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonF0 = BottomAppBar.this.F0();
            if (floatingActionButtonF0 != null) {
                floatingActionButtonF0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    interface j {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    static class k extends u7.a {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f17196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f17197d;

        class a implements Parcelable.ClassLoaderCreator<k> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(@NonNull Parcel parcel) {
                return new k(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new k(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i11) {
                return new k[i11];
            }
        }

        public k(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f17196c);
            parcel.writeInt(this.f17197d ? 1 : 0);
        }

        public k(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f17196c = parcel.readInt();
            this.f17197d = parcel.readInt() != 0;
        }
    }

    public BottomAppBar(@NonNull Context context) {
        this(context, null);
    }

    private void B0(int i11, @NonNull List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(F0(), "translationX", I0(i11));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    private void C0(int i11, boolean z11, @NonNull List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - H0(actionMenuView, i11, z11)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new g(actionMenuView, i11, z11));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        ArrayList<j> arrayList;
        int i11 = this.f17169w2 - 1;
        this.f17169w2 = i11;
        if (i11 != 0 || (arrayList = this.f17170x2) == null) {
            return;
        }
        Iterator<j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        ArrayList<j> arrayList;
        int i11 = this.f17169w2;
        this.f17169w2 = i11 + 1;
        if (i11 != 0 || (arrayList = this.f17170x2) == null) {
            return;
        }
        Iterator<j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton F0() {
        View viewG0 = G0();
        if (viewG0 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewG0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View G0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).s(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float I0(int i11) {
        boolean zL = z.l(this);
        if (i11 != 1) {
            return 0.0f;
        }
        return ((getMeasuredWidth() / 2) - ((zL ? this.E2 : this.D2) + ((this.f17162p2 == -1 || G0() == null) ? this.f17161o2 : (r6.getMeasuredWidth() / 2) + this.f17162p2))) * (zL ? -1 : 1);
    }

    private boolean J0() {
        FloatingActionButton floatingActionButtonF0 = F0();
        return floatingActionButtonF0 != null && floatingActionButtonF0.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0(int i11, boolean z11) {
        if (!isLaidOut()) {
            this.f17172z2 = false;
            N0(this.f17171y2);
            return;
        }
        Animator animator = this.f17157k2;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!J0()) {
            i11 = 0;
            z11 = false;
        }
        C0(i11, z11, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f17157k2 = animatorSet;
        animatorSet.addListener(new f());
        this.f17157k2.start();
    }

    private void L0(int i11) {
        if (this.f17158l2 == i11 || !isLaidOut()) {
            return;
        }
        Animator animator = this.f17156j2;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f17159m2 == 1) {
            B0(i11, arrayList);
        } else {
            A0(i11, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(ls.j.g(getContext(), J2, yr.b.f91153a));
        this.f17156j2 = animatorSet;
        animatorSet.addListener(new d());
        this.f17156j2.start();
    }

    private Drawable M0(Drawable drawable) {
        if (drawable == null || this.f17154h2 == null) {
            return drawable;
        }
        Drawable drawableR = f7.a.r(drawable.mutate());
        drawableR.setTint(this.f17154h2.intValue());
        return drawableR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f17157k2 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (J0()) {
            R0(actionMenuView, this.f17158l2, this.A2);
        } else {
            R0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0() {
        getTopEdgeTreatment().q(getFabTranslationX());
        this.f17155i2.j0((this.A2 && J0() && this.f17160n2 == 1) ? 1.0f : 0.0f);
        View viewG0 = G0();
        if (viewG0 != null) {
            viewG0.setTranslationY(getFabTranslationY());
            viewG0.setTranslationX(getFabTranslationX());
        }
    }

    private void R0(@NonNull ActionMenuView actionMenuView, int i11, boolean z11) {
        S0(actionMenuView, i11, z11, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0(@NonNull ActionMenuView actionMenuView, int i11, boolean z11, boolean z12) {
        h hVar = new h(actionMenuView, i11, z11);
        if (z12) {
            actionMenuView.post(hVar);
        } else {
            hVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void T0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        fVar.f6265d = 17;
        int i11 = bottomAppBar.f17160n2;
        if (i11 == 1) {
            fVar.f6265d = 17 | 48;
        }
        if (i11 == 0) {
            fVar.f6265d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.C2;
    }

    private int getFabAlignmentAnimationDuration() {
        return ls.j.f(getContext(), I2, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return I0(this.f17158l2);
    }

    private float getFabTranslationY() {
        if (this.f17160n2 == 1) {
            return -getTopEdgeTreatment().c();
        }
        return G0() != null ? (-((getMeasuredHeight() + getBottomInset()) - r0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.E2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.D2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public com.google.android.material.bottomappbar.b getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.b) this.f17155i2.K().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(@NonNull FloatingActionButton floatingActionButton) {
        floatingActionButton.e(this.F2);
        floatingActionButton.f(new i());
        floatingActionButton.g(this.G2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        Animator animator = this.f17157k2;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f17156j2;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    protected void A0(int i11, List<Animator> list) {
        FloatingActionButton floatingActionButtonF0 = F0();
        if (floatingActionButtonF0 == null || floatingActionButtonF0.m()) {
            return;
        }
        E0();
        floatingActionButtonF0.k(new e(i11));
    }

    protected int H0(@NonNull ActionMenuView actionMenuView, int i11, boolean z11) {
        int dimensionPixelOffset = 0;
        if (this.f17163q2 != 1 && (i11 != 1 || !z11)) {
            return 0;
        }
        boolean zL = z.l(this);
        int measuredWidth = zL ? getMeasuredWidth() : 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f2649a & 8388615) == 8388611) {
                measuredWidth = zL ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zL ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i13 = zL ? this.D2 : -this.E2;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(xr.e.f87906p);
            if (!zL) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i13) + dimensionPixelOffset);
    }

    public void N0(int i11) {
        if (i11 != 0) {
            this.f17171y2 = 0;
            getMenu().clear();
            x(i11);
        }
    }

    boolean Q0(int i11) {
        float f11 = i11;
        if (f11 == getTopEdgeTreatment().j()) {
            return false;
        }
        getTopEdgeTreatment().p(f11);
        this.f17155i2.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.f17155i2.O();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().c();
    }

    public int getFabAlignmentMode() {
        return this.f17158l2;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f17162p2;
    }

    public int getFabAnchorMode() {
        return this.f17160n2;
    }

    public int getFabAnimationMode() {
        return this.f17159m2;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().e();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().i();
    }

    public boolean getHideOnScroll() {
        return this.f17165s2;
    }

    public int getMenuAlignmentMode() {
        return this.f17163q2;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        qs.i.f(this, this.f17155i2);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            z0();
            P0();
            final View viewG0 = G0();
            if (viewG0 != null && viewG0.isLaidOut()) {
                viewG0.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewG0.requestLayout();
                    }
                });
            }
        }
        O0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.a());
        this.f17158l2 = kVar.f17196c;
        this.A2 = kVar.f17197d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    protected Parcelable onSaveInstanceState() {
        k kVar = new k(super.onSaveInstanceState());
        kVar.f17196c = this.f17158l2;
        kVar.f17197d = this.A2;
        return kVar;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.f17155i2.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f11) {
        if (f11 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().l(f11);
            this.f17155i2.invalidateSelf();
            P0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        this.f17155i2.h0(f11);
        getBehavior().R(this, this.f17155i2.J() - this.f17155i2.I());
    }

    public void setFabAlignmentMode(int i11) {
        setFabAlignmentModeAndReplaceMenu(i11, 0);
    }

    public void setFabAlignmentModeAndReplaceMenu(int i11, int i12) {
        this.f17171y2 = i12;
        this.f17172z2 = true;
        K0(i11, this.A2);
        L0(i11);
        this.f17158l2 = i11;
    }

    public void setFabAlignmentModeEndMargin(int i11) {
        if (this.f17162p2 != i11) {
            this.f17162p2 = i11;
            P0();
        }
    }

    public void setFabAnchorMode(int i11) {
        this.f17160n2 = i11;
        P0();
        View viewG0 = G0();
        if (viewG0 != null) {
            T0(this, viewG0);
            viewG0.requestLayout();
            this.f17155i2.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i11) {
        this.f17159m2 = i11;
    }

    void setFabCornerSize(float f11) {
        if (f11 != getTopEdgeTreatment().d()) {
            getTopEdgeTreatment().m(f11);
            this.f17155i2.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f11) {
        if (f11 != getFabCradleMargin()) {
            getTopEdgeTreatment().n(f11);
            this.f17155i2.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f11) {
        if (f11 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().o(f11);
            this.f17155i2.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z11) {
        this.f17165s2 = z11;
    }

    public void setMenuAlignmentMode(int i11) {
        if (this.f17163q2 != i11) {
            this.f17163q2 = i11;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                R0(actionMenuView, this.f17158l2, J0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(M0(drawable));
    }

    public void setNavigationIconTint(int i11) {
        this.f17154h2 = Integer.valueOf(i11);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public BottomAppBar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87830b);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public Behavior getBehavior() {
        if (this.B2 == null) {
            this.B2 = new Behavior();
        }
        return this.B2;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @NonNull
        private final Rect f17173p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private WeakReference<BottomAppBar> f17174q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f17175r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final View.OnLayoutChangeListener f17176x;

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f17174q.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.h(Behavior.this.f17173p);
                    int iHeight = Behavior.this.f17173p.height();
                    bottomAppBar.Q0(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.f17173p)));
                    height = iHeight;
                }
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (Behavior.this.f17175r == 0) {
                    if (bottomAppBar.f17160n2 == 1) {
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(xr.e.V) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    if (z.l(view)) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += bottomAppBar.f17161o2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += bottomAppBar.f17161o2;
                    }
                }
                bottomAppBar.P0();
            }
        }

        public Behavior() {
            this.f17176x = new a();
            this.f17173p = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, int i11) {
            this.f17174q = new WeakReference<>(bottomAppBar);
            View viewG0 = bottomAppBar.G0();
            if (viewG0 != null && !viewG0.isLaidOut()) {
                BottomAppBar.T0(bottomAppBar, viewG0);
                this.f17175r = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) viewG0.getLayoutParams())).bottomMargin;
                if (viewG0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewG0;
                    if (bottomAppBar.f17160n2 == 0 && bottomAppBar.f17164r2) {
                        floatingActionButton.setElevation(0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(xr.b.f87825f);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(xr.b.f87824e);
                    }
                    bottomAppBar.y0(floatingActionButton);
                }
                viewG0.addOnLayoutChangeListener(this.f17176x);
                bottomAppBar.P0();
            }
            coordinatorLayout.I(bottomAppBar, i11);
            return super.p(coordinatorLayout, bottomAppBar, i11);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, @NonNull View view, @NonNull View view2, int i11, int i12) {
            return bottomAppBar.getHideOnScroll() && super.E(coordinatorLayout, bottomAppBar, view, view2, i11, i12);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17176x = new a();
            this.f17173p = new Rect();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = H2;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        qs.h hVar = new qs.h();
        this.f17155i2 = hVar;
        this.f17169w2 = 0;
        this.f17171y2 = 0;
        this.f17172z2 = false;
        this.A2 = true;
        this.F2 = new a();
        this.G2 = new b();
        Context context2 = getContext();
        TypedArray typedArrayI = w.i(context2, attributeSet, xr.l.G, i11, i12, new int[0]);
        ColorStateList colorStateListA = ns.c.a(context2, typedArrayI, xr.l.I);
        int i13 = xr.l.T;
        if (typedArrayI.hasValue(i13)) {
            setNavigationIconTint(typedArrayI.getColor(i13, -1));
        }
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(xr.l.J, 0);
        float dimensionPixelOffset = typedArrayI.getDimensionPixelOffset(xr.l.O, 0);
        float dimensionPixelOffset2 = typedArrayI.getDimensionPixelOffset(xr.l.P, 0);
        float dimensionPixelOffset3 = typedArrayI.getDimensionPixelOffset(xr.l.Q, 0);
        this.f17158l2 = typedArrayI.getInt(xr.l.K, 0);
        this.f17159m2 = typedArrayI.getInt(xr.l.N, 0);
        this.f17160n2 = typedArrayI.getInt(xr.l.M, 1);
        this.f17164r2 = typedArrayI.getBoolean(xr.l.X, true);
        this.f17163q2 = typedArrayI.getInt(xr.l.S, 0);
        this.f17165s2 = typedArrayI.getBoolean(xr.l.R, false);
        this.f17166t2 = typedArrayI.getBoolean(xr.l.U, false);
        this.f17167u2 = typedArrayI.getBoolean(xr.l.V, false);
        this.f17168v2 = typedArrayI.getBoolean(xr.l.W, false);
        this.f17162p2 = typedArrayI.getDimensionPixelOffset(xr.l.L, -1);
        boolean z11 = typedArrayI.getBoolean(xr.l.H, true);
        typedArrayI.recycle();
        this.f17161o2 = getResources().getDimensionPixelOffset(xr.e.U);
        hVar.setShapeAppearanceModel(qs.l.a().A(new com.google.android.material.bottomappbar.b(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3)).m());
        if (z11) {
            hVar.q0(2);
        } else {
            hVar.q0(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        hVar.m0(Paint.Style.FILL);
        hVar.W(context2);
        hVar.setTintList(colorStateListA);
        setElevation(dimensionPixelSize);
        setBackground(hVar);
        z.e(this, attributeSet, i11, i12, new c());
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
