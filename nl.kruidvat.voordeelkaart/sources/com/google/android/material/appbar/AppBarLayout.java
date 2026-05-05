package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.b0;
import androidx.core.view.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import ls.j;
import qs.h;
import qs.i;
import xr.k;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {
    private static final int L = k.f88030d;
    private final TimeInterpolator A;
    private int[] B;
    private int C;
    private Drawable D;
    private Integer E;
    private final float F;
    private Behavior H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WindowInsetsCompat f17026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<b> f17027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f17029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f17030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17031l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f17032m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17033n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WeakReference<View> f17034o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f17035p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f17036q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List<f> f17037r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final LinkedHashSet<g> f17038x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final long f17039y;

    protected static class BaseBehavior<T extends AppBarLayout> extends com.google.android.material.appbar.c<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f17040k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f17041l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ValueAnimator f17042m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private c f17043n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private WeakReference<View> f17044o;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f17045a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f17046b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f17045a = coordinatorLayout;
                this.f17046b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                BaseBehavior.this.T(this.f17045a, this.f17046b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        class b extends androidx.core.view.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f17048a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f17049b;

            b(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f17048a = appBarLayout;
                this.f17049b = coordinatorLayout;
            }

            @Override // androidx.core.view.a
            public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                View viewJ0;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.t0(ScrollView.class.getName());
                if (this.f17048a.getTotalScrollRange() == 0 || (viewJ0 = BaseBehavior.this.j0(this.f17049b)) == null || !BaseBehavior.this.f0(this.f17048a)) {
                    return;
                }
                if (BaseBehavior.this.Q() != (-this.f17048a.getTotalScrollRange())) {
                    accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6586q);
                    accessibilityNodeInfoCompat.X0(true);
                }
                if (BaseBehavior.this.Q() != 0) {
                    if (!viewJ0.canScrollVertically(-1)) {
                        accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6587r);
                        accessibilityNodeInfoCompat.X0(true);
                    } else if ((-this.f17048a.getDownNestedPreScrollRange()) != 0) {
                        accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6587r);
                        accessibilityNodeInfoCompat.X0(true);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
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
            @Override // androidx.core.view.a
            public boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
                if (i11 == 4096) {
                    this.f17048a.setExpanded(false);
                    return true;
                }
                if (i11 != 8192) {
                    return super.performAccessibilityAction(view, i11, bundle);
                }
                if (BaseBehavior.this.Q() != 0) {
                    View viewJ0 = BaseBehavior.this.j0(this.f17049b);
                    if (!viewJ0.canScrollVertically(-1)) {
                        this.f17048a.setExpanded(true);
                        return true;
                    }
                    int i12 = -this.f17048a.getDownNestedPreScrollRange();
                    if (i12 != 0) {
                        BaseBehavior.this.u(this.f17049b, this.f17048a, viewJ0, 0, i12, new int[]{0, 0}, 1);
                        return true;
                    }
                }
                return false;
            }
        }

        public BaseBehavior() {
        }

        private void A0(CoordinatorLayout coordinatorLayout, @NonNull T t11) {
            int topInset = t11.getTopInset() + t11.getPaddingTop();
            int iQ = Q() - topInset;
            int iI0 = i0(t11, iQ);
            if (iI0 >= 0) {
                View childAt = t11.getChildAt(iI0);
                e eVar = (e) childAt.getLayoutParams();
                int iC = eVar.c();
                if ((iC & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int minimumHeight = -childAt.getBottom();
                    if (iI0 == 0 && t11.getFitsSystemWindows() && childAt.getFitsSystemWindows()) {
                        topInset2 -= t11.getTopInset();
                    }
                    if (e0(iC, 2)) {
                        minimumHeight += childAt.getMinimumHeight();
                    } else if (e0(iC, 5)) {
                        int minimumHeight2 = childAt.getMinimumHeight() + minimumHeight;
                        if (iQ < minimumHeight2) {
                            topInset2 = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if (e0(iC, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) eVar).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    }
                    Z(coordinatorLayout, t11, h7.a.b(b0(iQ, minimumHeight, topInset2) + topInset, -t11.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void B0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11, int i11, int i12, boolean z11) {
            View viewH0 = h0(t11, i11);
            boolean zD = false;
            if (viewH0 != null) {
                int iC = ((e) viewH0.getLayoutParams()).c();
                if ((iC & 1) != 0) {
                    int minimumHeight = viewH0.getMinimumHeight();
                    if (i12 <= 0 || (iC & 12) == 0 ? !((iC & 2) == 0 || (-i11) < (viewH0.getBottom() - minimumHeight) - t11.getTopInset()) : (-i11) >= (viewH0.getBottom() - minimumHeight) - t11.getTopInset()) {
                        zD = true;
                    }
                }
            }
            if (t11.p()) {
                zD = t11.D(g0(coordinatorLayout));
            }
            boolean zA = t11.A(zD);
            if (z11 || (zA && z0(coordinatorLayout, t11))) {
                if (t11.getBackground() != null) {
                    t11.getBackground().jumpToCurrentState();
                }
                if (t11.getForeground() != null) {
                    t11.getForeground().jumpToCurrentState();
                }
                if (t11.getStateListAnimator() != null) {
                    t11.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        private void Y(CoordinatorLayout coordinatorLayout, @NonNull T t11) {
            if (ViewCompat.L(coordinatorLayout)) {
                return;
            }
            ViewCompat.j0(coordinatorLayout, new b(t11, coordinatorLayout));
        }

        private void Z(CoordinatorLayout coordinatorLayout, @NonNull T t11, int i11, float f11) {
            int iAbs = Math.abs(Q() - i11);
            float fAbs = Math.abs(f11);
            a0(coordinatorLayout, t11, i11, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t11.getHeight()) + 1.0f) * 150.0f));
        }

        private void a0(CoordinatorLayout coordinatorLayout, T t11, int i11, int i12) {
            int iQ = Q();
            if (iQ == i11) {
                ValueAnimator valueAnimator = this.f17042m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f17042m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f17042m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f17042m = valueAnimator3;
                valueAnimator3.setInterpolator(yr.b.f91157e);
                this.f17042m.addUpdateListener(new a(coordinatorLayout, t11));
            } else {
                valueAnimator2.cancel();
            }
            this.f17042m.setDuration(Math.min(i12, 600));
            this.f17042m.setIntValues(iQ, i11);
            this.f17042m.start();
        }

        private int b0(int i11, int i12, int i13) {
            return i11 < (i12 + i13) / 2 ? i12 : i13;
        }

        private boolean d0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11, @NonNull View view) {
            return t11.l() && coordinatorLayout.getHeight() - view.getHeight() <= t11.getHeight();
        }

        private static boolean e0(int i11, int i12) {
            return (i11 & i12) == i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean f0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (((e) appBarLayout.getChildAt(i11).getLayoutParams()).f17059a != 0) {
                    return true;
                }
            }
            return false;
        }

        private View g0(@NonNull CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                if ((childAt instanceof w) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View h0(@NonNull AppBarLayout appBarLayout, int i11) {
            int iAbs = Math.abs(i11);
            int childCount = appBarLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = appBarLayout.getChildAt(i12);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int i0(@NonNull T t11, int i11) {
            int childCount = t11.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = t11.getChildAt(i12);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                e eVar = (e) childAt.getLayoutParams();
                if (e0(eVar.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) eVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) eVar).bottomMargin;
                }
                int i13 = -i11;
                if (top <= i13 && bottom >= i13) {
                    return i12;
                }
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public View j0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int m0(@NonNull T t11, int i11) {
            int iAbs = Math.abs(i11);
            int childCount = t11.getChildCount();
            int topInset = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    break;
                }
                View childAt = t11.getChildAt(i12);
                e eVar = (e) childAt.getLayoutParams();
                Interpolator interpolatorD = eVar.d();
                if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                    i12++;
                } else if (interpolatorD != null) {
                    int iC = eVar.c();
                    if ((iC & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                        if ((iC & 2) != 0) {
                            topInset -= childAt.getMinimumHeight();
                        }
                    }
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= t11.getTopInset();
                    }
                    if (topInset > 0) {
                        float f11 = topInset;
                        return Integer.signum(i11) * (childAt.getTop() + Math.round(f11 * interpolatorD.getInterpolation((iAbs - childAt.getTop()) / f11)));
                    }
                }
            }
            return i11;
        }

        private boolean z0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11) {
            List<View> listS = coordinatorLayout.s(t11);
            int size = listS.size();
            for (int i11 = 0; i11 < size; i11++) {
                CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) listS.get(i11).getLayoutParams()).f();
                if (cVarF instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) cVarF).O() != 0;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.c
        int Q() {
            return I() + this.f17040k;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public boolean L(T t11) {
            WeakReference<View> weakReference = this.f17044o;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public int O(@NonNull T t11) {
            return (-t11.getDownNestedScrollRange()) + t11.getTopInset();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public int P(@NonNull T t11) {
            return t11.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public void R(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11) {
            A0(coordinatorLayout, t11);
            if (t11.p()) {
                t11.A(t11.D(g0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11, int i11) {
            boolean zP = super.p(coordinatorLayout, t11, i11);
            int pendingAction = t11.getPendingAction();
            c cVar = this.f17043n;
            if (cVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z11 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i12 = -t11.getUpNestedPreScrollRange();
                        if (z11) {
                            Z(coordinatorLayout, t11, i12, 0.0f);
                        } else {
                            T(coordinatorLayout, t11, i12);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z11) {
                            Z(coordinatorLayout, t11, 0, 0.0f);
                        } else {
                            T(coordinatorLayout, t11, 0);
                        }
                    }
                }
            } else if (cVar.f17051c) {
                T(coordinatorLayout, t11, -t11.getTotalScrollRange());
            } else if (cVar.f17052d) {
                T(coordinatorLayout, t11, 0);
            } else {
                View childAt = t11.getChildAt(cVar.f17053e);
                T(coordinatorLayout, t11, (-childAt.getBottom()) + (this.f17043n.f17055g ? childAt.getMinimumHeight() + t11.getTopInset() : Math.round(childAt.getHeight() * this.f17043n.f17054f)));
            }
            t11.x();
            this.f17043n = null;
            K(h7.a.b(I(), -t11.getTotalScrollRange(), 0));
            B0(coordinatorLayout, t11, I(), 0, true);
            t11.u(I());
            Y(coordinatorLayout, t11);
            return zP;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11, int i11, int i12, int i13, int i14) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) t11.getLayoutParams())).height != -2) {
                return super.q(coordinatorLayout, t11, i11, i12, i13, i14);
            }
            coordinatorLayout.J(t11, i11, i12, View.MeasureSpec.makeMeasureSpec(0, 0), i14);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void u(androidx.coordinatorlayout.widget.CoordinatorLayout r7, @androidx.annotation.NonNull T r8, android.view.View r9, int r10, int r11, int[] r12, int r13) {
            /*
                r6 = this;
                if (r11 == 0) goto L26
                if (r11 >= 0) goto L11
                int r10 = r8.getTotalScrollRange()
                int r10 = -r10
                int r13 = r8.getDownNestedPreScrollRange()
                int r13 = r13 + r10
            Le:
                r4 = r10
                r5 = r13
                goto L18
            L11:
                int r10 = r8.getUpNestedPreScrollRange()
                int r10 = -r10
                r13 = 0
                goto Le
            L18:
                if (r4 == r5) goto L26
                r10 = 1
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r11
                int r7 = r0.S(r1, r2, r3, r4, r5)
                r12[r10] = r7
                goto L27
            L26:
                r2 = r8
            L27:
                boolean r7 = r2.p()
                if (r7 == 0) goto L34
                boolean r7 = r2.D(r9)
                r2.A(r7)
            L34:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.u(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int, int[], int):void");
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void x(CoordinatorLayout coordinatorLayout, @NonNull T t11, View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            T t12;
            int i16;
            if (i14 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                t12 = t11;
                i16 = i14;
                iArr[1] = S(coordinatorLayout2, t12, i16, -t11.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                t12 = t11;
                i16 = i14;
            }
            if (i16 == 0) {
                Y(coordinatorLayout2, t12);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
        public void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11, Parcelable parcelable) {
            if (parcelable instanceof c) {
                w0((c) parcelable, true);
                super.B(coordinatorLayout, t11, this.f17043n.a());
            } else {
                super.B(coordinatorLayout, t11, parcelable);
                this.f17043n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
        public Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11) {
            Parcelable parcelableC = super.C(coordinatorLayout, t11);
            c cVarX0 = x0(parcelableC, t11);
            return cVarX0 == null ? parcelableC : cVarX0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
        public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11, @NonNull View view, View view2, int i11, int i12) {
            ValueAnimator valueAnimator;
            boolean z11 = (i11 & 2) != 0 && (t11.p() || t11.r() || d0(coordinatorLayout, t11, view));
            if (z11 && (valueAnimator = this.f17042m) != null) {
                valueAnimator.cancel();
            }
            this.f17044o = null;
            this.f17041l = i12;
            return z11;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
        public void G(CoordinatorLayout coordinatorLayout, @NonNull T t11, View view, int i11) {
            if (this.f17041l == 0 || i11 == 1) {
                A0(coordinatorLayout, t11);
                if (t11.p()) {
                    t11.A(t11.D(view));
                }
            }
            this.f17044o = new WeakReference<>(view);
        }

        void w0(c cVar, boolean z11) {
            if (this.f17043n == null || z11) {
                this.f17043n = cVar;
            }
        }

        c x0(Parcelable parcelable, @NonNull T t11) {
            int I = I();
            int childCount = t11.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t11.getChildAt(i11);
                int bottom = childAt.getBottom() + I;
                if (childAt.getTop() + I <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = u7.a.f75328b;
                    }
                    c cVar = new c(parcelable);
                    boolean z11 = I == 0;
                    cVar.f17052d = z11;
                    cVar.f17051c = !z11 && (-I) >= t11.getTotalScrollRange();
                    cVar.f17053e = i11;
                    cVar.f17055g = bottom == childAt.getMinimumHeight() + t11.getTopInset();
                    cVar.f17054f = bottom / childAt.getHeight();
                    return cVar;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public int U(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t11, int i11, int i12, int i13) {
            CoordinatorLayout coordinatorLayout2;
            T t12;
            int iQ = Q();
            int i14 = 0;
            if (i12 == 0 || iQ < i12 || iQ > i13) {
                coordinatorLayout2 = coordinatorLayout;
                t12 = t11;
                this.f17040k = 0;
            } else {
                int iB = h7.a.b(i11, i12, i13);
                if (iQ != iB) {
                    int iM0 = t11.j() ? m0(t11, iB) : iB;
                    boolean zK = K(iM0);
                    int i15 = iQ - iB;
                    this.f17040k = iB - iM0;
                    if (zK) {
                        while (i14 < t11.getChildCount()) {
                            e eVar = (e) t11.getChildAt(i14).getLayoutParams();
                            c cVarB = eVar.b();
                            if (cVarB != null && (eVar.c() & 1) != 0) {
                                cVarB.a(t11, t11.getChildAt(i14), I());
                            }
                            i14++;
                        }
                    }
                    if (!zK && t11.j()) {
                        coordinatorLayout.f(t11);
                    }
                    t11.u(I());
                    coordinatorLayout2 = coordinatorLayout;
                    t12 = t11;
                    B0(coordinatorLayout2, t12, iB, iB < iQ ? -1 : 1, false);
                    i14 = i15;
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                    t12 = t11;
                }
            }
            Y(coordinatorLayout2, t12);
            return i14;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        protected static class c extends u7.a {
            public static final Parcelable.Creator<c> CREATOR = new a();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            boolean f17051c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f17052d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f17053e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            float f17054f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            boolean f17055g;

            class a implements Parcelable.ClassLoaderCreator<c> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public c createFromParcel(@NonNull Parcel parcel) {
                    return new c(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                @NonNull
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public c createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                    return new c(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                @NonNull
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public c[] newArray(int i11) {
                    return new c[i11];
                }
            }

            public c(@NonNull Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f17051c = parcel.readByte() != 0;
                this.f17052d = parcel.readByte() != 0;
                this.f17053e = parcel.readInt();
                this.f17054f = parcel.readFloat();
                this.f17055g = parcel.readByte() != 0;
            }

            @Override // u7.a, android.os.Parcelable
            public void writeToParcel(@NonNull Parcel parcel, int i11) {
                super.writeToParcel(parcel, i11);
                parcel.writeByte(this.f17051c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f17052d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f17053e);
                parcel.writeFloat(this.f17054f);
                parcel.writeByte(this.f17055g ? (byte) 1 : (byte) 0);
            }

            public c(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            return super.H(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.e
        public /* bridge */ /* synthetic */ int I() {
            return super.I();
        }

        @Override // com.google.android.material.appbar.e
        public /* bridge */ /* synthetic */ boolean K(int i11) {
            return super.K(i11);
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            return super.o(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o0 */
        public /* bridge */ /* synthetic */ boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i11) {
            return super.p(coordinatorLayout, appBarLayout, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: p0 */
        public /* bridge */ /* synthetic */ boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i11, int i12, int i13, int i14) {
            return super.q(coordinatorLayout, appBarLayout, i11, i12, i13, i14);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: q0 */
        public /* bridge */ /* synthetic */ void u(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i11, int i12, int[] iArr, int i13) {
            super.u(coordinatorLayout, appBarLayout, view, i11, i12, iArr, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: r0 */
        public /* bridge */ /* synthetic */ void x(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
            super.x(coordinatorLayout, appBarLayout, view, i11, i12, i13, i14, i15, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: s0 */
        public /* bridge */ /* synthetic */ void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, Parcelable parcelable) {
            super.B(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: t0 */
        public /* bridge */ /* synthetic */ Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout) {
            return super.C(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: u0 */
        public /* bridge */ /* synthetic */ boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull View view, View view2, int i11, int i12) {
            return super.E(coordinatorLayout, appBarLayout, view, view2, i11, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: v0 */
        public /* bridge */ /* synthetic */ void G(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i11) {
            super.G(coordinatorLayout, appBarLayout, view, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends com.google.android.material.appbar.d {
        public ScrollingViewBehavior() {
        }

        private static int V(@NonNull AppBarLayout appBarLayout) {
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f();
            if (cVarF instanceof BaseBehavior) {
                return ((BaseBehavior) cVarF).Q();
            }
            return 0;
        }

        private void W(@NonNull View view, @NonNull View view2) {
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) view2.getLayoutParams()).f();
            if (cVarF instanceof BaseBehavior) {
                ViewCompat.T(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) cVarF).f17040k) + Q()) - M(view2));
            }
        }

        private void X(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.p()) {
                    appBarLayout.A(appBarLayout.D(view));
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean A(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull Rect rect, boolean z11) {
            AppBarLayout appBarLayoutL = L(coordinatorLayout.r(view));
            if (appBarLayoutL != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f17085d;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutL.setExpanded(false, !z11);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.d
        float N(View view) {
            int i11;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iV = V(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iV > downNestedPreScrollRange) && (i11 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iV / i11) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.d
        int P(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.P(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.d
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public AppBarLayout L(@NonNull List<View> list) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = list.get(i11);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            W(view, view2);
            X(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            if (view2 instanceof AppBarLayout) {
                ViewCompat.j0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i11) {
            return super.p(coordinatorLayout, view, i11);
        }

        @Override // com.google.android.material.appbar.d, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i11, int i12, int i13, int i14) {
            return super.q(coordinatorLayout, view, i11, i12, i13, i14);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f88189n5);
            S(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f88199o5, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    class a implements b0 {
        a() {
        }

        @Override // androidx.core.view.b0
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            return AppBarLayout.this.v(windowInsetsCompat);
        }
    }

    public interface b<T extends AppBarLayout> {
        void a(T t11, int i11);
    }

    public static abstract class c {
        public abstract void a(@NonNull AppBarLayout appBarLayout, @NonNull View view, float f11);
    }

    public static class d extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f17057a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f17058b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c
        public void a(@NonNull AppBarLayout appBarLayout, @NonNull View view, float f11) {
            b(this.f17057a, appBarLayout, view);
            float fAbs = this.f17057a.top - Math.abs(f11);
            if (fAbs > 0.0f) {
                view.setClipBounds(null);
                view.setTranslationY(0.0f);
                view.setAlpha(1.0f);
                return;
            }
            float fA = 1.0f - h7.a.a(Math.abs(fAbs / this.f17057a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.f17057a.height() * 0.3f) * (1.0f - (fA * fA)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f17058b);
            this.f17058b.offset(0, (int) (-fHeight));
            if (fHeight >= this.f17058b.height()) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            view.setClipBounds(this.f17058b);
        }
    }

    @Deprecated
    public interface f {
        void a(float f11, int i11);
    }

    public static abstract class g {
        public abstract void a(float f11, int i11, float f12);
    }

    public AppBarLayout(@NonNull Context context) {
        this(context, null);
    }

    private boolean C() {
        return this.D != null && getTopInset() > 0;
    }

    private boolean E() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                return true;
            }
        }
        return false;
    }

    private void F(float f11, float f12) {
        ValueAnimator valueAnimator = this.f17035p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
        this.f17035p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f17039y);
        this.f17035p.setInterpolator(this.A);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f17036q;
        if (animatorUpdateListener != null) {
            this.f17035p.addUpdateListener(animatorUpdateListener);
        }
        this.f17035p.start();
    }

    private void G() {
        setWillNotDraw(!C());
    }

    public static /* synthetic */ void a(AppBarLayout appBarLayout, h hVar, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        hVar.h0(fFloatValue);
        Drawable drawable = appBarLayout.D;
        if (drawable instanceof h) {
            ((h) drawable).h0(fFloatValue);
        }
        Iterator<f> it = appBarLayout.f17037r.iterator();
        while (it.hasNext()) {
            it.next().a(fFloatValue, hVar.G());
        }
        Iterator<g> it2 = appBarLayout.f17038x.iterator();
        while (it2.hasNext()) {
            it2.next().a(fFloatValue, hVar.G(), fFloatValue / appBarLayout.F);
        }
    }

    public static /* synthetic */ void b(AppBarLayout appBarLayout, ColorStateList colorStateList, h hVar, Integer num, ValueAnimator valueAnimator) {
        Integer num2;
        appBarLayout.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int iJ = gs.a.j(appBarLayout.C, colorStateList.getDefaultColor(), fFloatValue);
        hVar.i0(ColorStateList.valueOf(iJ));
        if (appBarLayout.D != null && (num2 = appBarLayout.E) != null && num2.equals(num)) {
            appBarLayout.D.setTint(iJ);
        }
        if (!appBarLayout.f17037r.isEmpty()) {
            for (f fVar : appBarLayout.f17037r) {
                if (hVar.D() != null) {
                    fVar.a(0.0f, iJ);
                }
            }
        }
        if (appBarLayout.f17038x.isEmpty()) {
            return;
        }
        Iterator<g> it = appBarLayout.f17038x.iterator();
        while (it.hasNext()) {
            it.next().a(0.0f, iJ, fFloatValue);
        }
    }

    private void d() {
        WeakReference<View> weakReference = this.f17034o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f17034o = null;
    }

    private Integer e() {
        Drawable drawable = this.D;
        if (drawable instanceof h) {
            return Integer.valueOf(((h) drawable).G());
        }
        ColorStateList colorStateListF = com.google.android.material.drawable.c.f(drawable);
        if (colorStateListF != null) {
            return Integer.valueOf(colorStateListF.getDefaultColor());
        }
        return null;
    }

    private View f(View view) {
        int i11;
        if (this.f17034o == null && (i11 = this.f17033n) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i11) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f17033n);
            }
            if (viewFindViewById != null) {
                this.f17034o = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f17034o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean k() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (((e) getChildAt(i11).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void m(final h hVar, @NonNull final ColorStateList colorStateList) {
        final Integer numF = gs.a.f(getContext(), xr.c.f87848k);
        this.f17036q = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.b(this.f17069a, colorStateList, hVar, numF, valueAnimator);
            }
        };
    }

    private void n(Context context, final h hVar) {
        hVar.W(context);
        this.f17036q = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.a(this.f17073a, hVar, valueAnimator);
            }
        };
    }

    private void o() {
        Behavior behavior = this.H;
        BaseBehavior.c cVarX0 = (behavior == null || this.f17021b == -1 || this.f17025f != 0) ? null : behavior.x0(u7.a.f75328b, this);
        this.f17021b = -1;
        this.f17022c = -1;
        this.f17023d = -1;
        if (cVarX0 != null) {
            this.H.w0(cVarX0, false);
        }
    }

    private boolean q() {
        return getBackground() instanceof h;
    }

    private h s(Drawable drawable) {
        if (drawable instanceof h) {
            return (h) drawable;
        }
        ColorStateList colorStateListF = com.google.android.material.drawable.c.f(drawable);
        if (colorStateListF == null) {
            return null;
        }
        h hVar = new h();
        hVar.i0(colorStateListF);
        return hVar;
    }

    private Drawable t(@NonNull Context context, @NonNull Drawable drawable) {
        h hVarS = s(drawable);
        if (hVarS == null || hVarS.D() == null) {
            return drawable;
        }
        this.C = hVarS.D().getDefaultColor();
        ColorStateList colorStateList = this.f17032m;
        if (colorStateList != null) {
            m(hVarS, colorStateList);
            return hVarS;
        }
        n(context, hVarS);
        return hVarS;
    }

    private void y(boolean z11, boolean z12, boolean z13) {
        this.f17025f = (z11 ? 1 : 2) | (z12 ? 4 : 0) | (z13 ? 8 : 0);
        requestLayout();
    }

    private boolean z(boolean z11) {
        if (this.f17029j == z11) {
            return false;
        }
        this.f17029j = z11;
        refreshDrawableState();
        return true;
    }

    boolean A(boolean z11) {
        return B(z11, !this.f17028i);
    }

    boolean B(boolean z11, boolean z12) {
        if (!z12 || this.f17030k == z11) {
            return false;
        }
        this.f17030k = z11;
        refreshDrawableState();
        if (!q()) {
            return true;
        }
        if (this.f17032m != null) {
            F(z11 ? 0.0f : 1.0f, z11 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f17031l) {
            return true;
        }
        F(z11 ? 0.0f : this.F, z11 ? this.F : 0.0f);
        return true;
    }

    boolean D(View view) {
        View viewF = f(view);
        if (viewF != null) {
            view = viewF;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public void c(@NonNull g gVar) {
        this.f17038x.add(gVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (C()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f17020a);
            this.D.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.D;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.H = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i11 = this.f17022c;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = eVar.f17059a;
                if ((i13 & 5) != 5) {
                    if (i12 > 0) {
                        break;
                    }
                } else {
                    int i14 = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    if ((i13 & 8) != 0) {
                        minimumHeight = childAt.getMinimumHeight();
                    } else if ((i13 & 2) != 0) {
                        minimumHeight = measuredHeight - childAt.getMinimumHeight();
                    } else {
                        iMin = i14 + measuredHeight;
                        if (childCount == 0 && childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i12 += iMin;
                    }
                    iMin = i14 + minimumHeight;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i12 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i12);
        this.f17022c = iMax;
        return iMax;
    }

    int getDownNestedScrollRange() {
        int i11 = this.f17023d;
        if (i11 != -1) {
            return i11;
        }
        int childCount = getChildCount();
        int i12 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                int i13 = eVar.f17059a;
                if ((i13 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i13 & 2) != 0) {
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
            i12++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f17023d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f17033n;
    }

    public h getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof h) {
            return (h) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int minimumHeight = getMinimumHeight();
        if (minimumHeight != 0) {
            int i11 = (minimumHeight * 2) + topInset;
            return i11 < getHeight() ? i11 : minimumHeight + topInset;
        }
        int childCount = getChildCount();
        int minimumHeight2 = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
        if (minimumHeight2 == 0) {
            return getHeight() / 3;
        }
        int i12 = (minimumHeight2 * 2) + topInset;
        return i12 < getHeight() ? i12 : minimumHeight2 + topInset;
    }

    int getPendingAction() {
        return this.f17025f;
    }

    public Drawable getStatusBarForeground() {
        return this.D;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.f17026g;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.l();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i11 = this.f17021b;
        if (i11 != -1) {
            return i11;
        }
        int childCount = getChildCount();
        int i12 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = eVar.f17059a;
                if ((i13 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                if (i12 == 0 && childAt.getFitsSystemWindows()) {
                    minimumHeight -= getTopInset();
                }
                if ((i13 & 2) != 0) {
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
            i12++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f17021b = iMax;
        return iMax;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new e((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    boolean j() {
        return this.f17024e;
    }

    boolean l() {
        return getTotalScrollRange() != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        if (this.B == null) {
            this.B = new int[4];
        }
        int[] iArr = this.B;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + iArr.length);
        boolean z11 = this.f17029j;
        int i12 = xr.c.f87843h0;
        if (!z11) {
            i12 = -i12;
        }
        iArr[0] = i12;
        iArr[1] = (z11 && this.f17030k) ? xr.c.f87845i0 : -xr.c.f87845i0;
        int i13 = xr.c.f87835d0;
        if (!z11) {
            i13 = -i13;
        }
        iArr[2] = i13;
        iArr[3] = (z11 && this.f17030k) ? xr.c.f87833c0 : -xr.c.f87833c0;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        boolean z12 = true;
        if (getFitsSystemWindows() && E()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                ViewCompat.T(getChildAt(childCount), topInset);
            }
        }
        o();
        this.f17024e = false;
        int childCount2 = getChildCount();
        int i15 = 0;
        while (true) {
            if (i15 >= childCount2) {
                break;
            }
            if (((e) getChildAt(i15).getLayoutParams()).d() != null) {
                this.f17024e = true;
                break;
            }
            i15++;
        }
        Drawable drawable = this.D;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f17028i) {
            return;
        }
        if (!this.f17031l && !k()) {
            z12 = false;
        }
        z(z12);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        if (mode != 1073741824 && getFitsSystemWindows() && E()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = h7.a.b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i12));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        o();
    }

    public boolean p() {
        return this.f17031l;
    }

    public boolean r() {
        return this.f17030k;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(t(getContext(), drawable));
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        i.d(this, f11);
    }

    public void setExpanded(boolean z11) {
        setExpanded(z11, isLaidOut());
    }

    public void setLiftOnScroll(boolean z11) {
        this.f17031l = z11;
    }

    public void setLiftOnScrollColor(ColorStateList colorStateList) {
        if (this.f17032m != colorStateList) {
            this.f17032m = colorStateList;
            setBackground(getBackground());
        }
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f17033n = -1;
        if (view == null) {
            d();
        } else {
            this.f17034o = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i11) {
        this.f17033n = i11;
        d();
    }

    public void setLiftableOverrideEnabled(boolean z11) {
        this.f17028i = z11;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i11) {
        if (i11 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i11);
    }

    void setPendingAction(int i11) {
        this.f17025f = i11;
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.D;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.D = drawable != null ? drawable.mutate() : null;
            this.E = e();
            Drawable drawable3 = this.D;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.D.setState(getDrawableState());
                }
                f7.a.m(this.D, getLayoutDirection());
                this.D.setVisible(getVisibility() == 0, false);
                this.D.setCallback(this);
            }
            G();
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i11) {
        setStatusBarForeground(new ColorDrawable(i11));
    }

    public void setStatusBarForegroundResource(int i11) {
        setStatusBarForeground(i0.a.b(getContext(), i11));
    }

    @Deprecated
    public void setTargetElevation(float f11) {
        com.google.android.material.appbar.g.b(this, f11);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z11 = i11 == 0;
        Drawable drawable = this.D;
        if (drawable != null) {
            drawable.setVisible(z11, false);
        }
    }

    void u(int i11) {
        this.f17020a = i11;
        if (!willNotDraw()) {
            postInvalidateOnAnimation();
        }
        List<b> list = this.f17027h;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                b bVar = this.f17027h.get(i12);
                if (bVar != null) {
                    bVar.a(this, i11);
                }
            }
        }
    }

    WindowInsetsCompat v(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = getFitsSystemWindows() ? windowInsetsCompat : null;
        if (!n7.b.a(this.f17026g, windowInsetsCompat2)) {
            this.f17026g = windowInsetsCompat2;
            G();
            requestLayout();
        }
        return windowInsetsCompat;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.D;
    }

    public boolean w(@NonNull g gVar) {
        return this.f17038x.remove(gVar);
    }

    void x() {
        this.f17025f = 0;
    }

    public AppBarLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87828a);
    }

    public void setExpanded(boolean z11, boolean z12) {
        y(z11, z12, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = L;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f17021b = -1;
        this.f17022c = -1;
        this.f17023d = -1;
        this.f17025f = 0;
        this.f17037r = new ArrayList();
        this.f17038x = new LinkedHashSet<>();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            com.google.android.material.appbar.g.a(this);
        }
        com.google.android.material.appbar.g.c(this, attributeSet, i11, i12);
        TypedArray typedArrayI = com.google.android.material.internal.w.i(context2, attributeSet, l.f88053a, i11, i12, new int[0]);
        this.f17032m = ns.c.a(context2, typedArrayI, l.f88123h);
        this.f17039y = j.f(context2, xr.c.K, getResources().getInteger(xr.h.f87974a));
        this.A = j.g(context2, xr.c.U, yr.b.f91153a);
        int i13 = l.f88103f;
        if (typedArrayI.hasValue(i13)) {
            y(typedArrayI.getBoolean(i13, false), false, false);
        }
        if (typedArrayI.hasValue(l.f88093e)) {
            com.google.android.material.appbar.g.b(this, typedArrayI.getDimensionPixelSize(r10, 0));
        }
        setBackground(typedArrayI.getDrawable(l.f88063b));
        if (Build.VERSION.SDK_INT >= 26) {
            int i14 = l.f88083d;
            if (typedArrayI.hasValue(i14)) {
                setKeyboardNavigationCluster(typedArrayI.getBoolean(i14, false));
            }
            int i15 = l.f88073c;
            if (typedArrayI.hasValue(i15)) {
                setTouchscreenBlocksFocus(typedArrayI.getBoolean(i15, false));
            }
        }
        this.F = getResources().getDimension(xr.e.f87876a);
        this.f17031l = typedArrayI.getBoolean(l.f88113g, false);
        this.f17033n = typedArrayI.getResourceId(l.f88133i, -1);
        setStatusBarForeground(typedArrayI.getDrawable(l.f88143j));
        typedArrayI.recycle();
        ViewCompat.u0(this, new a());
    }

    public static class e extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f17060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Interpolator f17061c;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17059a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f88163l);
            this.f17059a = typedArrayObtainStyledAttributes.getInt(l.f88183n, 0);
            f(typedArrayObtainStyledAttributes.getInt(l.f88173m, 0));
            int i11 = l.f88193o;
            if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                this.f17061c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(i11, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        private c a(int i11) {
            if (i11 != 1) {
                return null;
            }
            return new d();
        }

        public c b() {
            return this.f17060b;
        }

        public int c() {
            return this.f17059a;
        }

        public Interpolator d() {
            return this.f17061c;
        }

        boolean e() {
            int i11 = this.f17059a;
            return (i11 & 1) == 1 && (i11 & 10) != 0;
        }

        public void f(int i11) {
            this.f17060b = a(i11);
        }

        public void g(int i11) {
            this.f17059a = i11;
        }

        public e(int i11, int i12) {
            super(i11, i12);
            this.f17059a = 1;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f17059a = 1;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f17059a = 1;
        }

        public e(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f17059a = 1;
        }
    }
}
