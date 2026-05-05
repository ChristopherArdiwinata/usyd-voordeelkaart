package com.google.android.material.sidesheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import ls.i;
import qs.h;
import qs.l;
import v7.c;
import xr.j;
import xr.k;

/* JADX INFO: loaded from: classes4.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements ls.b {
    private static final int F = j.f88026y;
    private static final int H = k.f88038l;
    private VelocityTracker A;
    private i B;
    private int C;

    @NonNull
    private final Set<g> D;
    private final c.AbstractC1180c E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.material.sidesheet.d f18227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f18228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f18229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f18230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l f18231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SideSheetBehavior<V>.d f18232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f18233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f18235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f18236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private v7.c f18237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f18239m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f18240n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f18241o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f18242p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f18243q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WeakReference<V> f18244r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private WeakReference<View> f18245x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f18246y;

    class a extends c.AbstractC1180c {
        a() {
        }

        @Override // v7.c.AbstractC1180c
        public int a(@NonNull View view, int i11, int i12) {
            return h7.a.b(i11, SideSheetBehavior.this.f18227a.g(), SideSheetBehavior.this.f18227a.f());
        }

        @Override // v7.c.AbstractC1180c
        public int b(@NonNull View view, int i11, int i12) {
            return view.getTop();
        }

        @Override // v7.c.AbstractC1180c
        public int d(@NonNull View view) {
            return SideSheetBehavior.this.f18240n + SideSheetBehavior.this.k0();
        }

        @Override // v7.c.AbstractC1180c
        public void j(int i11) {
            if (i11 == 1 && SideSheetBehavior.this.f18234h) {
                SideSheetBehavior.this.G0(1);
            }
        }

        @Override // v7.c.AbstractC1180c
        public void k(@NonNull View view, int i11, int i12, int i13, int i14) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewF0 = SideSheetBehavior.this.f0();
            if (viewF0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewF0.getLayoutParams()) != null) {
                SideSheetBehavior.this.f18227a.p(marginLayoutParams, view.getLeft(), view.getRight());
                viewF0.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.a0(view, i11);
        }

        @Override // v7.c.AbstractC1180c
        public void l(@NonNull View view, float f11, float f12) {
            int iW = SideSheetBehavior.this.W(view, f11, f12);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.L0(view, iW, sideSheetBehavior.K0());
        }

        @Override // v7.c.AbstractC1180c
        public boolean m(@NonNull View view, int i11) {
            return (SideSheetBehavior.this.f18235i == 1 || SideSheetBehavior.this.f18244r == null || SideSheetBehavior.this.f18244r.get() != view) ? false : true;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.G0(5);
            if (SideSheetBehavior.this.f18244r == null || SideSheetBehavior.this.f18244r.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.f18244r.get()).requestLayout();
        }
    }

    class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f18252c = new Runnable() { // from class: com.google.android.material.sidesheet.f
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.d.a(this.f18256a);
            }
        };

        d() {
        }

        public static /* synthetic */ void a(d dVar) {
            dVar.f18251b = false;
            if (SideSheetBehavior.this.f18237k != null && SideSheetBehavior.this.f18237k.k(true)) {
                dVar.b(dVar.f18250a);
            } else if (SideSheetBehavior.this.f18235i == 2) {
                SideSheetBehavior.this.G0(dVar.f18250a);
            }
        }

        void b(int i11) {
            if (SideSheetBehavior.this.f18244r == null || SideSheetBehavior.this.f18244r.get() == null) {
                return;
            }
            this.f18250a = i11;
            if (this.f18251b) {
                return;
            }
            ((View) SideSheetBehavior.this.f18244r.get()).postOnAnimation(this.f18252c);
            this.f18251b = true;
        }
    }

    public SideSheetBehavior() {
        this.f18232f = new d();
        this.f18234h = true;
        this.f18235i = 5;
        this.f18236j = 5;
        this.f18239m = 0.1f;
        this.f18246y = -1;
        this.D = new LinkedHashSet();
        this.E = new a();
    }

    private void A0(@NonNull V v11, Runnable runnable) {
        if (v0(v11)) {
            v11.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void D0(int i11) {
        com.google.android.material.sidesheet.d dVar = this.f18227a;
        if (dVar == null || dVar.j() != i11) {
            if (i11 == 0) {
                this.f18227a = new com.google.android.material.sidesheet.b(this);
                if (this.f18231e == null || s0()) {
                    return;
                }
                l.b bVarW = this.f18231e.w();
                bVarW.H(0.0f).y(0.0f);
                O0(bVarW.m());
                return;
            }
            if (i11 == 1) {
                this.f18227a = new com.google.android.material.sidesheet.a(this);
                if (this.f18231e == null || r0()) {
                    return;
                }
                l.b bVarW2 = this.f18231e.w();
                bVarW2.D(0.0f).u(0.0f);
                O0(bVarW2.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i11 + ". Must be 0 or 1.");
        }
    }

    private void E0(@NonNull V v11, int i11) {
        D0(Gravity.getAbsoluteGravity(((CoordinatorLayout.f) v11.getLayoutParams()).f6264c, i11) == 3 ? 1 : 0);
    }

    private boolean H0() {
        if (this.f18237k != null) {
            return this.f18234h || this.f18235i == 1;
        }
        return false;
    }

    public static /* synthetic */ boolean I(SideSheetBehavior sideSheetBehavior, int i11, View view, AccessibilityViewCommand.a aVar) {
        sideSheetBehavior.F0(i11);
        return true;
    }

    public static /* synthetic */ void J(SideSheetBehavior sideSheetBehavior, int i11) {
        V v11 = sideSheetBehavior.f18244r.get();
        if (v11 != null) {
            sideSheetBehavior.L0(v11, i11, false);
        }
    }

    private boolean J0(@NonNull V v11) {
        return (v11.isShown() || ViewCompat.o(v11) != null) && this.f18234h;
    }

    public static /* synthetic */ void K(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i11, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.f18227a.o(marginLayoutParams, yr.b.c(i11, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(View view, int i11, boolean z11) {
        if (!w0(view, i11, z11)) {
            G0(i11);
        } else {
            G0(2);
            this.f18232f.b(i11);
        }
    }

    private void M0() {
        V v11;
        WeakReference<V> weakReference = this.f18244r;
        if (weakReference == null || (v11 = weakReference.get()) == null) {
            return;
        }
        ViewCompat.d0(v11, 262144);
        ViewCompat.d0(v11, 1048576);
        if (this.f18235i != 5) {
            y0(v11, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6594y, 5);
        }
        if (this.f18235i != 3) {
            y0(v11, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6592w, 3);
        }
    }

    private void N0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference<V> weakReference = this.f18244r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v11 = this.f18244r.get();
        View viewF0 = f0();
        if (viewF0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewF0.getLayoutParams()) == null) {
            return;
        }
        this.f18227a.o(marginLayoutParams, (int) ((this.f18240n * v11.getScaleX()) + this.f18243q));
        viewF0.requestLayout();
    }

    private void O0(@NonNull l lVar) {
        h hVar = this.f18229c;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(lVar);
        }
    }

    private void P0(@NonNull View view) {
        int i11 = this.f18235i == 5 ? 4 : 0;
        if (view.getVisibility() != i11) {
            view.setVisibility(i11);
        }
    }

    private int U(int i11, V v11) {
        int i12 = this.f18235i;
        if (i12 == 1 || i12 == 2) {
            return i11 - this.f18227a.h(v11);
        }
        if (i12 == 3) {
            return 0;
        }
        if (i12 == 5) {
            return this.f18227a.e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f18235i);
    }

    private float V(float f11, float f12) {
        return Math.abs(f11 - f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int W(@NonNull View view, float f11, float f12) {
        if (u0(f11)) {
            return 3;
        }
        if (I0(view, f11)) {
            return (this.f18227a.m(f11, f12) || this.f18227a.l(view)) ? 5 : 3;
        }
        if (f11 != 0.0f && e.a(f11, f12)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - g0()) < Math.abs(left - this.f18227a.e()) ? 3 : 5;
    }

    private void X() {
        WeakReference<View> weakReference = this.f18245x;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f18245x = null;
    }

    private AccessibilityViewCommand Y(final int i11) {
        return new AccessibilityViewCommand() { // from class: rs.b
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public final boolean a(View view, AccessibilityViewCommand.a aVar) {
                return SideSheetBehavior.I(this.f66237a, i11, view, aVar);
            }
        };
    }

    private void Z(@NonNull Context context) {
        if (this.f18231e == null) {
            return;
        }
        h hVar = new h(this.f18231e);
        this.f18229c = hVar;
        hVar.W(context);
        ColorStateList colorStateList = this.f18230d;
        if (colorStateList != null) {
            this.f18229c.i0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f18229c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(@NonNull View view, int i11) {
        if (this.D.isEmpty()) {
            return;
        }
        float fB = this.f18227a.b(i11);
        Iterator<g> it = this.D.iterator();
        while (it.hasNext()) {
            it.next().b(view, fB);
        }
    }

    private void b0(View view) {
        if (ViewCompat.o(view) == null) {
            ViewCompat.l0(view, view.getResources().getString(F));
        }
    }

    private int c0(int i11, int i12, int i13, int i14) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, i12, i14);
        if (i13 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i13), WXVideoFileObject.FILE_SIZE_LIMIT);
        }
        if (size != 0) {
            i13 = Math.min(size, i13);
        }
        return View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
    }

    private ValueAnimator.AnimatorUpdateListener e0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewF0 = f0();
        if (viewF0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewF0.getLayoutParams()) == null) {
            return null;
        }
        final int iC = this.f18227a.c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: rs.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.K(this.f66239a, marginLayoutParams, iC, viewF0, valueAnimator);
            }
        };
    }

    private int h0() {
        com.google.android.material.sidesheet.d dVar = this.f18227a;
        return (dVar == null || dVar.j() == 0) ? 5 : 3;
    }

    private CoordinatorLayout.f q0() {
        V v11;
        WeakReference<V> weakReference = this.f18244r;
        if (weakReference == null || (v11 = weakReference.get()) == null || !(v11.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return (CoordinatorLayout.f) v11.getLayoutParams();
    }

    private boolean r0() {
        CoordinatorLayout.f fVarQ0 = q0();
        return fVarQ0 != null && ((ViewGroup.MarginLayoutParams) fVarQ0).leftMargin > 0;
    }

    private boolean s0() {
        CoordinatorLayout.f fVarQ0 = q0();
        return fVarQ0 != null && ((ViewGroup.MarginLayoutParams) fVarQ0).rightMargin > 0;
    }

    private boolean t0(@NonNull MotionEvent motionEvent) {
        return H0() && V((float) this.C, motionEvent.getX()) > ((float) this.f18237k.u());
    }

    private boolean u0(float f11) {
        return this.f18227a.k(f11);
    }

    private boolean v0(@NonNull V v11) {
        ViewParent parent = v11.getParent();
        return parent != null && parent.isLayoutRequested() && v11.isAttachedToWindow();
    }

    private boolean w0(View view, int i11, boolean z11) {
        int iL0 = l0(i11);
        v7.c cVarP0 = p0();
        if (cVarP0 != null) {
            return z11 ? cVarP0.H(iL0, view.getTop()) : cVarP0.J(view, iL0, view.getTop());
        }
        return false;
    }

    private void x0(@NonNull CoordinatorLayout coordinatorLayout) {
        int i11;
        View viewFindViewById;
        if (this.f18245x != null || (i11 = this.f18246y) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i11)) == null) {
            return;
        }
        this.f18245x = new WeakReference<>(viewFindViewById);
    }

    private void y0(V v11, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, int i11) {
        ViewCompat.f0(v11, accessibilityActionCompat, null, Y(i11));
    }

    private void z0() {
        VelocityTracker velocityTracker = this.A;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.A = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull Parcelable parcelable) {
        c cVar = (c) parcelable;
        if (cVar.a() != null) {
            super.B(coordinatorLayout, v11, cVar.a());
        }
        int i11 = cVar.f18249c;
        if (i11 == 1 || i11 == 2) {
            i11 = 5;
        }
        this.f18235i = i11;
        this.f18236j = i11;
    }

    public void B0(int i11) {
        this.f18246y = i11;
        X();
        WeakReference<V> weakReference = this.f18244r;
        if (weakReference != null) {
            V v11 = weakReference.get();
            if (i11 == -1 || !v11.isLaidOut()) {
                return;
            }
            v11.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @NonNull
    public Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11) {
        return new c(super.C(coordinatorLayout, v11), (SideSheetBehavior<?>) this);
    }

    public void C0(boolean z11) {
        this.f18234h = z11;
    }

    public void F0(final int i11) {
        if (i11 == 1 || i11 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i11 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference<V> weakReference = this.f18244r;
        if (weakReference == null || weakReference.get() == null) {
            G0(i11);
        } else {
            A0(this.f18244r.get(), new Runnable() { // from class: rs.a
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.J(this.f66235a, i11);
                }
            });
        }
    }

    void G0(int i11) {
        V v11;
        if (this.f18235i == i11) {
            return;
        }
        this.f18235i = i11;
        if (i11 == 3 || i11 == 5) {
            this.f18236j = i11;
        }
        WeakReference<V> weakReference = this.f18244r;
        if (weakReference == null || (v11 = weakReference.get()) == null) {
            return;
        }
        P0(v11);
        Iterator<g> it = this.D.iterator();
        while (it.hasNext()) {
            it.next().a(v11, i11);
        }
        M0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
        if (!v11.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f18235i == 1 && actionMasked == 0) {
            return true;
        }
        if (H0()) {
            this.f18237k.A(motionEvent);
        }
        if (actionMasked == 0) {
            z0();
        }
        if (this.A == null) {
            this.A = VelocityTracker.obtain();
        }
        this.A.addMovement(motionEvent);
        if (H0() && actionMasked == 2 && !this.f18238l && t0(motionEvent)) {
            this.f18237k.b(v11, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f18238l;
    }

    boolean I0(@NonNull View view, float f11) {
        return this.f18227a.n(view, f11);
    }

    public boolean K0() {
        return true;
    }

    @Override // ls.b
    public void a() {
        i iVar = this.B;
        if (iVar == null) {
            return;
        }
        iVar.f();
    }

    @Override // ls.b
    public void b(@NonNull androidx.view.b bVar) {
        i iVar = this.B;
        if (iVar == null) {
            return;
        }
        iVar.j(bVar);
    }

    @Override // ls.b
    public void c(@NonNull androidx.view.b bVar) {
        i iVar = this.B;
        if (iVar == null) {
            return;
        }
        iVar.l(bVar, h0());
        N0();
    }

    @Override // ls.b
    public void d() {
        i iVar = this.B;
        if (iVar == null) {
            return;
        }
        androidx.view.b bVarC = iVar.c();
        if (bVarC == null || Build.VERSION.SDK_INT < 34) {
            F0(5);
        } else {
            this.B.h(bVarC, h0(), new b(), e0());
        }
    }

    int d0() {
        return this.f18240n;
    }

    public View f0() {
        WeakReference<View> weakReference = this.f18245x;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int g0() {
        return this.f18227a.d();
    }

    public float i0() {
        return this.f18239m;
    }

    float j0() {
        return 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void k(@NonNull CoordinatorLayout.f fVar) {
        super.k(fVar);
        this.f18244r = null;
        this.f18237k = null;
        this.B = null;
    }

    int k0() {
        return this.f18243q;
    }

    int l0(int i11) {
        if (i11 == 3) {
            return g0();
        }
        if (i11 == 5) {
            return this.f18227a.e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i11);
    }

    int m0() {
        return this.f18242p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void n() {
        super.n();
        this.f18244r = null;
        this.f18237k = null;
        this.B = null;
    }

    int n0() {
        return this.f18241o;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
        v7.c cVar;
        if (!J0(v11)) {
            this.f18238l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z0();
        }
        if (this.A == null) {
            this.A = VelocityTracker.obtain();
        }
        this.A.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.C = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f18238l) {
            this.f18238l = false;
            return false;
        }
        return (this.f18238l || (cVar = this.f18237k) == null || !cVar.I(motionEvent)) ? false : true;
    }

    int o0() {
        return 500;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
        if (coordinatorLayout.getFitsSystemWindows() && !v11.getFitsSystemWindows()) {
            v11.setFitsSystemWindows(true);
        }
        if (this.f18244r == null) {
            this.f18244r = new WeakReference<>(v11);
            this.B = new i(v11);
            h hVar = this.f18229c;
            if (hVar != null) {
                v11.setBackground(hVar);
                h hVar2 = this.f18229c;
                float elevation = this.f18233g;
                if (elevation == -1.0f) {
                    elevation = v11.getElevation();
                }
                hVar2.h0(elevation);
            } else {
                ColorStateList colorStateList = this.f18230d;
                if (colorStateList != null) {
                    ViewCompat.n0(v11, colorStateList);
                }
            }
            P0(v11);
            M0();
            if (v11.getImportantForAccessibility() == 0) {
                v11.setImportantForAccessibility(1);
            }
            b0(v11);
        }
        E0(v11, i11);
        if (this.f18237k == null) {
            this.f18237k = v7.c.m(coordinatorLayout, this.E);
        }
        int iH = this.f18227a.h(v11);
        coordinatorLayout.I(v11, i11);
        this.f18241o = coordinatorLayout.getWidth();
        this.f18242p = this.f18227a.i(coordinatorLayout);
        this.f18240n = v11.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v11.getLayoutParams();
        this.f18243q = marginLayoutParams != null ? this.f18227a.a(marginLayoutParams) : 0;
        ViewCompat.S(v11, U(iH, v11));
        x0(coordinatorLayout);
        for (g gVar : this.D) {
            if (gVar instanceof g) {
                gVar.c(v11);
            }
        }
        return true;
    }

    v7.c p0() {
        return this.f18237k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v11.getLayoutParams();
        v11.measure(c0(i11, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, -1, marginLayoutParams.width), c0(i13, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, -1, marginLayoutParams.height));
        return true;
    }

    protected static class c extends u7.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f18249c;

        class a implements Parcelable.ClassLoaderCreator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(@NonNull Parcel parcel) {
                return new c(parcel, (ClassLoader) null);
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
            this.f18249c = parcel.readInt();
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f18249c);
        }

        public c(Parcelable parcelable, @NonNull SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f18249c = ((SideSheetBehavior) sideSheetBehavior).f18235i;
        }
    }

    public SideSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18232f = new d();
        this.f18234h = true;
        this.f18235i = 5;
        this.f18236j = 5;
        this.f18239m = 0.1f;
        this.f18246y = -1;
        this.D = new LinkedHashSet();
        this.E = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xr.l.f88210p6);
        int i11 = xr.l.f88229r6;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f18230d = ns.c.a(context, typedArrayObtainStyledAttributes, i11);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xr.l.f88256u6)) {
            this.f18231e = l.e(context, attributeSet, 0, H).m();
        }
        int i12 = xr.l.f88247t6;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            B0(typedArrayObtainStyledAttributes.getResourceId(i12, -1));
        }
        Z(context);
        this.f18233g = typedArrayObtainStyledAttributes.getDimension(xr.l.f88220q6, -1.0f);
        C0(typedArrayObtainStyledAttributes.getBoolean(xr.l.f88238s6, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f18228b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
