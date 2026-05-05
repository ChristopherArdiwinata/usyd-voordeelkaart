package com.google.android.material.bottomsheet;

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
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.internal.z;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import qs.l;
import v7.c;
import xr.j;
import xr.k;

/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements ls.b {

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private static final int f17205v2 = k.f88031e;
    private boolean A;
    private boolean B;
    private int C;
    private int D;
    private boolean E;
    private l F;
    private boolean H;
    private final BottomSheetBehavior<V>.i L;
    private ValueAnimator M;
    int N;
    int Q;
    private boolean W1;
    int X;
    private boolean X1;
    float Y;
    int Y1;
    int Z;
    int Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17206a;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    v7.c f17207a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17208b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f17209b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17210c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private int f17211c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17212d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    float f17213d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private boolean f17214d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17215e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private float f17216e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17217f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private int f17218f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17219g;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    int f17220g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17221h;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    int f17222h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17223i;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    WeakReference<V> f17224i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private qs.h f17225j;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    WeakReference<View> f17226j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f17227k;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    WeakReference<View> f17228k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17229l;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    WeakReference<View> f17230l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f17231m;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    @NonNull
    private final ArrayList<g> f17232m2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17233n;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private VelocityTracker f17234n2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17235o;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    ls.e f17236o2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f17237p;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    int f17238p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f17239q;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private int f17240q2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17241r;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    boolean f17242r2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    boolean f17243s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private Map<View, Integer> f17244s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    final SparseIntArray f17245t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private final c.AbstractC1180c f17246u2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f17247x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f17248x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17249y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f17250y1;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f17251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17252b;

        a(View view, int i11) {
            this.f17251a = view;
            this.f17252b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.h1(this.f17251a, this.f17252b, false);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.a1(5);
            WeakReference<V> weakReference = BottomSheetBehavior.this.f17224i2;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            BottomSheetBehavior.this.f17224i2.get().requestLayout();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f17225j != null) {
                BottomSheetBehavior.this.f17225j.j0(fFloatValue);
            }
        }
    }

    class d implements z.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f17256a;

        d(boolean z11) {
            this.f17256a = z11;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.z.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public androidx.core.view.WindowInsetsCompat a(android.view.View r11, androidx.core.view.WindowInsetsCompat r12, com.google.android.material.internal.z.e r13) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.d.a(android.view.View, androidx.core.view.WindowInsetsCompat, com.google.android.material.internal.z$e):androidx.core.view.WindowInsetsCompat");
        }
    }

    class e extends c.AbstractC1180c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f17258a;

        e() {
        }

        private boolean n(@NonNull View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f17222h2 + bottomSheetBehavior.s0()) / 2;
        }

        @Override // v7.c.AbstractC1180c
        public int a(@NonNull View view, int i11, int i12) {
            return view.getLeft();
        }

        @Override // v7.c.AbstractC1180c
        public int b(@NonNull View view, int i11, int i12) {
            return h7.a.b(i11, BottomSheetBehavior.this.s0(), e(view));
        }

        @Override // v7.c.AbstractC1180c
        public int e(@NonNull View view) {
            return BottomSheetBehavior.this.j0() ? BottomSheetBehavior.this.f17222h2 : BottomSheetBehavior.this.Z;
        }

        @Override // v7.c.AbstractC1180c
        public void j(int i11) {
            if (i11 == 1 && BottomSheetBehavior.this.f17250y1) {
                BottomSheetBehavior.this.a1(1);
            }
        }

        @Override // v7.c.AbstractC1180c
        public void k(@NonNull View view, int i11, int i12, int i13, int i14) {
            BottomSheetBehavior.this.o0(i12);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
        @Override // v7.c.AbstractC1180c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void l(@androidx.annotation.NonNull android.view.View r8, float r9, float r10) {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.e.l(android.view.View, float, float):void");
        }

        @Override // v7.c.AbstractC1180c
        public boolean m(@NonNull View view, int i11) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i12 = bottomSheetBehavior.Y1;
            if (i12 == 1 || bottomSheetBehavior.f17242r2) {
                return false;
            }
            if (i12 == 3 && bottomSheetBehavior.f17238p2 == i11) {
                WeakReference<View> weakReference = bottomSheetBehavior.f17230l2;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f17258a = SystemClock.uptimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f17224i2;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class f implements AccessibilityViewCommand {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17260a;

        f(int i11) {
            this.f17260a = i11;
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean a(@NonNull View view, AccessibilityViewCommand.a aVar) {
            BottomSheetBehavior.this.Z0(this.f17260a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f17206a = 0;
        this.f17208b = true;
        this.f17210c = false;
        this.f17229l = -1;
        this.f17231m = -1;
        this.L = new i(this, null);
        this.Y = 0.5f;
        this.f17213d1 = -1.0f;
        this.f17250y1 = true;
        this.W1 = true;
        this.Y1 = 4;
        this.Z1 = 4;
        this.f17216e2 = 0.1f;
        this.f17232m2 = new ArrayList<>();
        this.f17240q2 = -1;
        this.f17245t2 = new SparseIntArray();
        this.f17246u2 = new e();
    }

    private boolean C0(V v11) {
        ViewParent parent = v11.getParent();
        return parent != null && parent.isLayoutRequested() && v11.isAttachedToWindow();
    }

    private boolean E0(@NonNull CoordinatorLayout coordinatorLayout, int i11, int i12) {
        WeakReference<View> weakReference = this.f17228k2;
        View view = weakReference != null ? weakReference.get() : null;
        return view != null && coordinatorLayout.B(view, i11, i12);
    }

    private boolean F0(@NonNull CoordinatorLayout coordinatorLayout, int i11, int i12) {
        WeakReference<View> weakReference = this.f17230l2;
        View view = weakReference != null ? weakReference.get() : null;
        return view != null && coordinatorLayout.B(view, i11, i12);
    }

    private void H0(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, int i11) {
        ViewCompat.f0(view, accessibilityActionCompat, null, l0(i11));
    }

    private void I0() {
        this.f17238p2 = -1;
        this.f17240q2 = -1;
        VelocityTracker velocityTracker = this.f17234n2;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f17234n2 = null;
        }
    }

    private void J0(@NonNull h hVar) {
        int i11 = this.f17206a;
        if (i11 == 0) {
            return;
        }
        if (i11 == -1 || (i11 & 1) == 1) {
            this.f17217f = hVar.f17263d;
        }
        if (i11 == -1 || (i11 & 2) == 2) {
            this.f17208b = hVar.f17264e;
        }
        if (i11 == -1 || (i11 & 4) == 4) {
            this.f17243s1 = hVar.f17265f;
        }
        if (i11 == -1 || (i11 & 8) == 8) {
            this.f17248x1 = hVar.f17266g;
        }
    }

    private void K0(V v11, Runnable runnable) {
        if (C0(v11)) {
            v11.post(runnable);
        } else {
            runnable.run();
        }
    }

    private int b0(View view, int i11, int i12) {
        return ViewCompat.c(view, view.getResources().getString(i11), l0(i12));
    }

    private void b1(@NonNull View view) {
        boolean z11 = (Build.VERSION.SDK_INT < 29 || z0() || this.f17219g) ? false : true;
        if (this.f17237p || this.f17239q || this.f17241r || this.f17249y || this.A || this.B || z11) {
            z.f(view, new d(z11));
        }
    }

    private void d0() {
        int iH0 = h0();
        if (this.f17208b) {
            this.Z = Math.max(this.f17222h2 - iH0, this.Q);
        } else {
            this.Z = this.f17222h2 - iH0;
        }
    }

    private boolean d1() {
        if (this.f17207a2 != null) {
            return this.f17250y1 || this.Y1 == 1;
        }
        return false;
    }

    private float e0(float f11, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f11 > 0.0f) {
                return radius / f11;
            }
        }
        return 0.0f;
    }

    private void f0() {
        this.X = (int) (this.f17222h2 * (1.0f - this.Y));
    }

    private float g0() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        if (this.f17225j == null || (weakReference = this.f17224i2) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        V v11 = this.f17224i2.get();
        if (!x0() || (rootWindowInsets = v11.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(e0(this.f17225j.P(), rootWindowInsets.getRoundedCorner(0)), e0(this.f17225j.Q(), rootWindowInsets.getRoundedCorner(1)));
    }

    private int h0() {
        int i11;
        return this.f17219g ? Math.min(Math.max(this.f17221h, this.f17222h2 - ((this.f17220g2 * 9) / 16)), this.f17218f2) + this.C : (this.f17235o || this.f17237p || (i11 = this.f17233n) <= 0) ? this.f17217f + this.C : Math.max(this.f17217f, i11 + this.f17223i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1(View view, int i11, boolean z11) {
        int iV0 = v0(i11);
        v7.c cVar = this.f17207a2;
        if (cVar == null || (!z11 ? cVar.J(view, view.getLeft(), iV0) : cVar.H(view.getLeft(), iV0))) {
            a1(i11);
            return;
        }
        a1(2);
        k1(i11, true);
        this.L.c(i11);
    }

    private float i0(int i11) {
        float f11;
        float fS0;
        int i12 = this.Z;
        if (i11 > i12 || i12 == s0()) {
            int i13 = this.Z;
            f11 = i13 - i11;
            fS0 = this.f17222h2 - i13;
        } else {
            int i14 = this.Z;
            f11 = i14 - i11;
            fS0 = i14 - s0();
        }
        return f11 / fS0;
    }

    private void i1() {
        WeakReference<V> weakReference = this.f17224i2;
        if (weakReference != null) {
            j1(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.f17226j2;
        if (weakReference2 != null) {
            j1(weakReference2.get(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j0() {
        return A0() && B0();
    }

    private void j1(View view, int i11) {
        if (view == null) {
            return;
        }
        k0(view, i11);
        if (!this.f17208b && this.Y1 != 6) {
            this.f17245t2.put(i11, b0(view, j.f88002a, 6));
        }
        if (this.f17243s1 && B0() && this.Y1 != 5) {
            H0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6594y, 5);
        }
        int i12 = this.Y1;
        if (i12 == 3) {
            H0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6593x, this.f17208b ? 4 : 6);
            return;
        }
        if (i12 == 4) {
            H0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6592w, this.f17208b ? 3 : 6);
        } else {
            if (i12 != 6) {
                return;
            }
            H0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6593x, 4);
            H0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6592w, 3);
        }
    }

    private void k0(View view, int i11) {
        if (view == null) {
            return;
        }
        ViewCompat.d0(view, 524288);
        ViewCompat.d0(view, 262144);
        ViewCompat.d0(view, 1048576);
        int i12 = this.f17245t2.get(i11, -1);
        if (i12 != -1) {
            ViewCompat.d0(view, i12);
            this.f17245t2.delete(i11);
        }
    }

    private void k1(int i11, boolean z11) {
        boolean zY0;
        ValueAnimator valueAnimator;
        if (i11 == 2 || this.H == (zY0 = y0()) || this.f17225j == null) {
            return;
        }
        this.H = zY0;
        if (!z11 || (valueAnimator = this.M) == null) {
            ValueAnimator valueAnimator2 = this.M;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.M.cancel();
            }
            this.f17225j.j0(this.H ? g0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.M.reverse();
        } else {
            this.M.setFloatValues(this.f17225j.E(), zY0 ? g0() : 1.0f);
            this.M.start();
        }
    }

    private AccessibilityViewCommand l0(int i11) {
        return new f(i11);
    }

    private void l1(boolean z11) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.f17224i2;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z11) {
                if (this.f17244s2 != null) {
                    return;
                } else {
                    this.f17244s2 = new HashMap(childCount);
                }
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                if (childAt != this.f17224i2.get()) {
                    if (z11) {
                        this.f17244s2.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f17210c) {
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.f17210c && (map = this.f17244s2) != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(this.f17244s2.get(childAt).intValue());
                    }
                }
            }
            if (!z11) {
                this.f17244s2 = null;
            } else if (this.f17210c) {
                this.f17224i2.get().sendAccessibilityEvent(8);
            }
        }
    }

    private void m0(@NonNull Context context) {
        if (this.F == null) {
            return;
        }
        qs.h hVar = new qs.h(this.F);
        this.f17225j = hVar;
        hVar.W(context);
        ColorStateList colorStateList = this.f17227k;
        if (colorStateList != null) {
            this.f17225j.i0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f17225j.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m1(boolean z11) {
        V v11;
        if (this.f17224i2 != null) {
            d0();
            if (this.Y1 != 4 || (v11 = this.f17224i2.get()) == null) {
                return;
            }
            if (z11) {
                Z0(4);
            } else {
                v11.requestLayout();
            }
        }
    }

    private void n0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(g0(), 1.0f);
        this.M = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.M.addUpdateListener(new c());
    }

    @NonNull
    public static <V extends View> BottomSheetBehavior<V> q0(@NonNull V v11) {
        ViewGroup.LayoutParams layoutParams = v11.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) layoutParams).f();
        if (cVarF instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) cVarF;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private int r0(int i11, int i12, int i13, int i14) {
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

    private int v0(int i11) {
        if (i11 == 3) {
            return s0();
        }
        if (i11 == 4) {
            return this.Z;
        }
        if (i11 == 5) {
            return this.f17222h2;
        }
        if (i11 == 6) {
            return this.X;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i11);
    }

    private float w0() {
        VelocityTracker velocityTracker = this.f17234n2;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f17212d);
        return this.f17234n2.getYVelocity(this.f17238p2);
    }

    private boolean x0() {
        WeakReference<V> weakReference = this.f17224i2;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            this.f17224i2.get().getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean y0() {
        if (this.Y1 == 3) {
            return this.E || x0();
        }
        return false;
    }

    public boolean A0() {
        return this.f17243s1;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull Parcelable parcelable) {
        h hVar = (h) parcelable;
        super.B(coordinatorLayout, v11, hVar.a());
        J0(hVar);
        int i11 = hVar.f17262c;
        if (i11 == 1 || i11 == 2) {
            this.Y1 = 4;
            this.Z1 = 4;
        } else {
            this.Y1 = i11;
            this.Z1 = i11;
        }
    }

    public boolean B0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @NonNull
    public Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11) {
        return new h(super.C(coordinatorLayout, v11), (BottomSheetBehavior<?>) this);
    }

    public boolean D0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, @NonNull View view2, int i11, int i12) {
        this.f17211c2 = 0;
        this.f17214d2 = false;
        return (i11 & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void G(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r3, @androidx.annotation.NonNull V r4, @androidx.annotation.NonNull android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.s0()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.a1(r0)
            return
        Lf:
            boolean r3 = r2.D0()
            if (r3 == 0) goto L24
            java.lang.ref.WeakReference<android.view.View> r3 = r2.f17230l2
            if (r3 == 0) goto L23
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L23
            boolean r3 = r2.f17214d2
            if (r3 != 0) goto L24
        L23:
            return
        L24:
            int r3 = r2.f17211c2
            r5 = 6
            if (r3 <= 0) goto L39
            boolean r3 = r2.f17208b
            if (r3 == 0) goto L2f
            goto Laa
        L2f:
            int r3 = r4.getTop()
            int r6 = r2.X
            if (r3 <= r6) goto Laa
            goto La9
        L39:
            boolean r3 = r2.f17243s1
            if (r3 == 0) goto L49
            float r3 = r2.w0()
            boolean r3 = r2.e1(r4, r3)
            if (r3 == 0) goto L49
            r0 = 5
            goto Laa
        L49:
            int r3 = r2.f17211c2
            r6 = 4
            if (r3 != 0) goto L8e
            int r3 = r4.getTop()
            boolean r1 = r2.f17208b
            if (r1 == 0) goto L68
            int r5 = r2.Q
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.Z
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L92
            goto Laa
        L68:
            int r1 = r2.X
            if (r3 >= r1) goto L7e
            int r1 = r2.Z
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L77
            goto Laa
        L77:
            boolean r3 = r2.f1()
            if (r3 == 0) goto La9
            goto L92
        L7e:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.Z
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
            goto La9
        L8e:
            boolean r3 = r2.f17208b
            if (r3 == 0) goto L94
        L92:
            r0 = r6
            goto Laa
        L94:
            int r3 = r4.getTop()
            int r0 = r2.X
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.Z
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
        La9:
            r0 = r5
        Laa:
            r3 = 0
            r2.h1(r4, r0, r3)
            r2.f17214d2 = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.G(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    public void G0(@NonNull g gVar) {
        this.f17232m2.remove(gVar);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
        if (!v11.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.Y1 == 1 && actionMasked == 0) {
            return true;
        }
        if (d1()) {
            this.f17207a2.A(motionEvent);
        }
        if (actionMasked == 0) {
            I0();
        }
        if (this.f17234n2 == null) {
            this.f17234n2 = VelocityTracker.obtain();
        }
        this.f17234n2.addMovement(motionEvent);
        if (d1() && actionMasked == 2 && !this.f17209b2 && Math.abs(this.f17240q2 - motionEvent.getY()) > this.f17207a2.u()) {
            this.f17207a2.b(v11, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f17209b2;
    }

    public void L0(boolean z11) {
        this.f17250y1 = z11;
    }

    public void M0(boolean z11) {
        this.W1 = z11;
    }

    public void N0(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.N = i11;
        k1(this.Y1, true);
    }

    public void O0(boolean z11) {
        if (this.f17208b == z11) {
            return;
        }
        this.f17208b = z11;
        if (this.f17224i2 != null) {
            d0();
        }
        a1((this.f17208b && this.Y1 == 6) ? 3 : this.Y1);
        k1(this.Y1, true);
        i1();
    }

    public void P0(boolean z11) {
        this.f17235o = z11;
    }

    public void Q0(float f11) {
        if (f11 <= 0.0f || f11 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.Y = f11;
        if (this.f17224i2 != null) {
            f0();
        }
    }

    public void R0(boolean z11) {
        if (this.f17243s1 != z11) {
            this.f17243s1 = z11;
            if (!z11 && this.Y1 == 5) {
                Z0(4);
            }
            i1();
        }
    }

    public void S0(int i11) {
        this.f17231m = i11;
    }

    public void T0(int i11) {
        this.f17229l = i11;
    }

    public void U0(int i11) {
        V0(i11, false);
    }

    public final void V0(int i11, boolean z11) {
        if (i11 == -1) {
            if (this.f17219g) {
                return;
            } else {
                this.f17219g = true;
            }
        } else {
            if (!this.f17219g && this.f17217f == i11) {
                return;
            }
            this.f17219g = false;
            this.f17217f = Math.max(0, i11);
        }
        m1(z11);
    }

    public void W0(int i11) {
        this.f17206a = i11;
    }

    public void X0(int i11) {
        this.f17215e = i11;
    }

    public void Y0(boolean z11) {
        this.f17248x1 = z11;
    }

    public void Z0(int i11) {
        if (i11 == 1 || i11 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i11 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.f17243s1 && i11 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i11);
            return;
        }
        int i12 = (i11 == 6 && this.f17208b && v0(i11) <= this.Q) ? 3 : i11;
        WeakReference<V> weakReference = this.f17224i2;
        if (weakReference == null || weakReference.get() == null) {
            a1(i11);
        } else {
            V v11 = this.f17224i2.get();
            K0(v11, new a(v11, i12));
        }
    }

    @Override // ls.b
    public void a() {
        ls.e eVar = this.f17236o2;
        if (eVar == null) {
            return;
        }
        eVar.f();
    }

    void a1(int i11) {
        V v11;
        if (this.Y1 == i11) {
            return;
        }
        this.Y1 = i11;
        if (i11 == 4 || i11 == 3 || i11 == 6 || (this.f17243s1 && i11 == 5)) {
            this.Z1 = i11;
        }
        WeakReference<V> weakReference = this.f17224i2;
        if (weakReference == null || (v11 = weakReference.get()) == null) {
            return;
        }
        if (i11 == 3) {
            l1(true);
        } else if (i11 == 6 || i11 == 5 || i11 == 4) {
            l1(false);
        }
        k1(i11, true);
        for (int i12 = 0; i12 < this.f17232m2.size(); i12++) {
            this.f17232m2.get(i12).c(v11, i11);
        }
        i1();
    }

    @Override // ls.b
    public void b(@NonNull androidx.view.b bVar) {
        ls.e eVar = this.f17236o2;
        if (eVar == null) {
            return;
        }
        eVar.j(bVar);
    }

    @Override // ls.b
    public void c(@NonNull androidx.view.b bVar) {
        ls.e eVar = this.f17236o2;
        if (eVar == null) {
            return;
        }
        eVar.l(bVar);
    }

    public void c0(@NonNull g gVar) {
        if (this.f17232m2.contains(gVar)) {
            return;
        }
        this.f17232m2.add(gVar);
    }

    public boolean c1(long j11, float f11) {
        return false;
    }

    @Override // ls.b
    public void d() {
        ls.e eVar = this.f17236o2;
        if (eVar == null) {
            return;
        }
        androidx.view.b bVarC = eVar.c();
        if (bVarC == null || Build.VERSION.SDK_INT < 34) {
            Z0(this.f17243s1 ? 5 : 4);
        } else if (this.f17243s1) {
            this.f17236o2.h(bVarC, new b());
        } else {
            this.f17236o2.i(bVarC, null);
            Z0(4);
        }
    }

    boolean e1(@NonNull View view, float f11) {
        if (this.f17248x1) {
            return true;
        }
        if (B0() && view.getTop() >= this.Z) {
            return Math.abs((((float) view.getTop()) + (f11 * this.f17216e2)) - ((float) this.Z)) / ((float) h0()) > 0.5f;
        }
        return false;
    }

    public boolean f1() {
        return false;
    }

    public boolean g1() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void k(@NonNull CoordinatorLayout.f fVar) {
        super.k(fVar);
        this.f17224i2 = null;
        this.f17207a2 = null;
        this.f17236o2 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void n() {
        super.n();
        this.f17224i2 = null;
        this.f17207a2 = null;
        this.f17236o2 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
        int i11;
        v7.c cVar;
        if (!v11.isShown() || !this.f17250y1) {
            this.f17209b2 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            I0();
        }
        if (this.f17234n2 == null) {
            this.f17234n2 = VelocityTracker.obtain();
        }
        this.f17234n2.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            this.f17240q2 = y11;
            if (this.Y1 != 2 && F0(coordinatorLayout, x11, y11)) {
                this.f17238p2 = motionEvent.getPointerId(motionEvent.getActionIndex());
                if (!E0(coordinatorLayout, x11, this.f17240q2)) {
                    this.f17242r2 = true;
                }
            }
            this.f17209b2 = this.f17238p2 == -1 && !coordinatorLayout.B(v11, x11, this.f17240q2);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f17242r2 = false;
            this.f17238p2 = -1;
            if (this.f17209b2) {
                this.f17209b2 = false;
                return false;
            }
        }
        if (!this.f17209b2 && (cVar = this.f17207a2) != null && cVar.I(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference = this.f17230l2;
        View view = weakReference != null ? weakReference.get() : null;
        return (actionMasked != 2 || view == null || this.f17209b2 || this.Y1 == 1 || coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f17207a2 == null || (i11 = this.f17240q2) == -1 || Math.abs(((float) i11) - motionEvent.getY()) <= ((float) this.f17207a2.u())) ? false : true;
    }

    void o0(int i11) {
        V v11 = this.f17224i2.get();
        if (v11 == null || this.f17232m2.isEmpty()) {
            return;
        }
        float fI0 = i0(i11);
        for (int i12 = 0; i12 < this.f17232m2.size(); i12++) {
            this.f17232m2.get(i12).b(v11, fI0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
        if (coordinatorLayout.getFitsSystemWindows() && !v11.getFitsSystemWindows()) {
            v11.setFitsSystemWindows(true);
        }
        if (this.f17224i2 == null) {
            this.f17221h = coordinatorLayout.getResources().getDimensionPixelSize(xr.e.f87878b);
            b1(v11);
            ViewCompat.A0(v11, new com.google.android.material.bottomsheet.c(v11));
            this.f17224i2 = new WeakReference<>(v11);
            this.f17236o2 = new ls.e(v11);
            qs.h hVar = this.f17225j;
            if (hVar != null) {
                v11.setBackground(hVar);
                qs.h hVar2 = this.f17225j;
                float elevation = this.f17213d1;
                if (elevation == -1.0f) {
                    elevation = v11.getElevation();
                }
                hVar2.h0(elevation);
            } else {
                ColorStateList colorStateList = this.f17227k;
                if (colorStateList != null) {
                    ViewCompat.n0(v11, colorStateList);
                }
            }
            i1();
            if (v11.getImportantForAccessibility() == 0) {
                v11.setImportantForAccessibility(1);
            }
        }
        if (this.f17207a2 == null) {
            this.f17207a2 = v7.c.m(coordinatorLayout, this.f17246u2);
        }
        int top = v11.getTop();
        coordinatorLayout.I(v11, i11);
        this.f17220g2 = coordinatorLayout.getWidth();
        this.f17222h2 = coordinatorLayout.getHeight();
        int height = v11.getHeight();
        this.f17218f2 = height;
        int iMin = this.f17222h2;
        int i12 = iMin - height;
        int i13 = this.D;
        if (i12 < i13) {
            if (this.f17247x) {
                int i14 = this.f17231m;
                if (i14 != -1) {
                    iMin = Math.min(iMin, i14);
                }
                this.f17218f2 = iMin;
            } else {
                int iMin2 = iMin - i13;
                int i15 = this.f17231m;
                if (i15 != -1) {
                    iMin2 = Math.min(iMin2, i15);
                }
                this.f17218f2 = iMin2;
            }
        }
        this.Q = Math.max(0, this.f17222h2 - this.f17218f2);
        f0();
        d0();
        int i16 = this.Y1;
        if (i16 == 3) {
            ViewCompat.T(v11, s0());
        } else if (i16 == 6) {
            ViewCompat.T(v11, this.X);
        } else if (this.f17243s1 && i16 == 5) {
            ViewCompat.T(v11, this.f17222h2);
        } else if (i16 == 4) {
            ViewCompat.T(v11, this.Z);
        } else if (i16 == 1 || i16 == 2) {
            ViewCompat.T(v11, top - v11.getTop());
        }
        k1(this.Y1, false);
        this.f17230l2 = new WeakReference<>(p0(v11));
        for (int i17 = 0; i17 < this.f17232m2.size(); i17++) {
            this.f17232m2.get(i17).a(v11);
        }
        return true;
    }

    View p0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View viewP0 = p0(viewGroup.getChildAt(i11));
                if (viewP0 != null) {
                    return viewP0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v11.getLayoutParams();
        v11.measure(r0(i11, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, this.f17229l, marginLayoutParams.width), r0(i13, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, this.f17231m, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean s(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, float f11, float f12) {
        WeakReference<View> weakReference;
        return D0() && (weakReference = this.f17230l2) != null && view == weakReference.get() && (!(this.Y1 == 3 || this.X1) || super.s(coordinatorLayout, v11, view, f11, f12));
    }

    public int s0() {
        if (this.f17208b) {
            return this.Q;
        }
        return Math.max(this.N, this.f17247x ? 0 : this.D);
    }

    qs.h t0() {
        return this.f17225j;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, @NonNull int[] iArr, int i13) {
        if (i13 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f17230l2;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!D0() || view == view2) {
            int top = v11.getTop();
            int i14 = top - i12;
            if (i12 > 0) {
                if (!this.f17214d2 && !this.W1 && view == view2 && view.canScrollVertically(1)) {
                    this.X1 = true;
                    return;
                }
                if (i14 < s0()) {
                    int iS0 = top - s0();
                    iArr[1] = iS0;
                    ViewCompat.T(v11, -iS0);
                    a1(3);
                } else {
                    if (!this.f17250y1) {
                        return;
                    }
                    iArr[1] = i12;
                    ViewCompat.T(v11, -i12);
                    a1(1);
                }
            } else if (i12 < 0) {
                boolean zCanScrollVertically = view.canScrollVertically(-1);
                if (!this.f17214d2 && !this.W1 && view == view2 && zCanScrollVertically) {
                    this.X1 = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    if (i14 > this.Z && !j0()) {
                        int i15 = top - this.Z;
                        iArr[1] = i15;
                        ViewCompat.T(v11, -i15);
                        a1(4);
                    } else {
                        if (!this.f17250y1) {
                            return;
                        }
                        iArr[1] = i12;
                        ViewCompat.T(v11, -i12);
                        a1(1);
                    }
                }
            }
            o0(v11.getTop());
            this.f17211c2 = i12;
            this.f17214d2 = true;
            this.X1 = false;
        }
    }

    public int u0() {
        return this.Y1;
    }

    public boolean z0() {
        return this.f17235o;
    }

    private class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f17267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f17268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f17269c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.f17268b = false;
                v7.c cVar = BottomSheetBehavior.this.f17207a2;
                if (cVar != null && cVar.k(true)) {
                    i iVar = i.this;
                    iVar.c(iVar.f17267a);
                    return;
                }
                i iVar2 = i.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.Y1 == 2) {
                    bottomSheetBehavior.a1(iVar2.f17267a);
                }
            }
        }

        private i() {
            this.f17269c = new a();
        }

        void c(int i11) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.f17224i2;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f17267a = i11;
            if (this.f17268b) {
                return;
            }
            BottomSheetBehavior.this.f17224i2.get().postOnAnimation(this.f17269c);
            this.f17268b = true;
        }

        /* synthetic */ i(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    protected static class h extends u7.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f17262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f17263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f17264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f17265f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f17266g;

        class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(@NonNull Parcel parcel) {
                return new h(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i11) {
                return new h[i11];
            }
        }

        public h(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f17262c = parcel.readInt();
            this.f17263d = parcel.readInt();
            this.f17264e = parcel.readInt() == 1;
            this.f17265f = parcel.readInt() == 1;
            this.f17266g = parcel.readInt() == 1;
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f17262c);
            parcel.writeInt(this.f17263d);
            parcel.writeInt(this.f17264e ? 1 : 0);
            parcel.writeInt(this.f17265f ? 1 : 0);
            parcel.writeInt(this.f17266g ? 1 : 0);
        }

        public h(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f17262c = bottomSheetBehavior.Y1;
            this.f17263d = ((BottomSheetBehavior) bottomSheetBehavior).f17217f;
            this.f17264e = ((BottomSheetBehavior) bottomSheetBehavior).f17208b;
            this.f17265f = bottomSheetBehavior.f17243s1;
            this.f17266g = ((BottomSheetBehavior) bottomSheetBehavior).f17248x1;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        int i11;
        super(context, attributeSet);
        this.f17206a = 0;
        this.f17208b = true;
        this.f17210c = false;
        this.f17229l = -1;
        this.f17231m = -1;
        this.L = new i(this, null);
        this.Y = 0.5f;
        this.f17213d1 = -1.0f;
        this.f17250y1 = true;
        this.W1 = true;
        this.Y1 = 4;
        this.Z1 = 4;
        this.f17216e2 = 0.1f;
        this.f17232m2 = new ArrayList<>();
        this.f17240q2 = -1;
        this.f17245t2 = new SparseIntArray();
        this.f17246u2 = new e();
        this.f17223i = context.getResources().getDimensionPixelSize(xr.e.f87897k0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xr.l.Z);
        int i12 = xr.l.f88084d0;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.f17227k = ns.c.a(context, typedArrayObtainStyledAttributes, i12);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xr.l.f88268w0)) {
            this.F = l.e(context, attributeSet, xr.c.f87834d, f17205v2).m();
        }
        m0(context);
        n0();
        this.f17213d1 = typedArrayObtainStyledAttributes.getDimension(xr.l.f88074c0, -1.0f);
        int i13 = xr.l.f88054a0;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            T0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i13, -1));
        }
        int i14 = xr.l.f88064b0;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            S0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i14, -1));
        }
        int i15 = xr.l.f88154k0;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i15);
        if (typedValuePeekValue != null && (i11 = typedValuePeekValue.data) == -1) {
            U0(i11);
        } else {
            U0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i15, -1));
        }
        R0(typedArrayObtainStyledAttributes.getBoolean(xr.l.f88144j0, false));
        P0(typedArrayObtainStyledAttributes.getBoolean(xr.l.f88194o0, false));
        O0(typedArrayObtainStyledAttributes.getBoolean(xr.l.f88124h0, true));
        Y0(typedArrayObtainStyledAttributes.getBoolean(xr.l.f88184n0, false));
        L0(typedArrayObtainStyledAttributes.getBoolean(xr.l.f88094e0, true));
        M0(typedArrayObtainStyledAttributes.getBoolean(xr.l.f88104f0, true));
        W0(typedArrayObtainStyledAttributes.getInt(xr.l.f88164l0, 0));
        Q0(typedArrayObtainStyledAttributes.getFloat(xr.l.f88134i0, 0.5f));
        int i16 = xr.l.f88114g0;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i16);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            N0(typedValuePeekValue2.data);
        } else {
            N0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i16, 0));
        }
        X0(typedArrayObtainStyledAttributes.getInt(xr.l.f88174m0, 500));
        this.f17237p = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88232s0, false);
        this.f17239q = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88241t0, false);
        this.f17241r = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88250u0, false);
        this.f17247x = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88259v0, true);
        this.f17249y = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88204p0, false);
        this.A = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88214q0, false);
        this.B = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88223r0, false);
        this.E = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88277x0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f17212d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static abstract class g {
        public abstract void b(@NonNull View view, float f11);

        public abstract void c(@NonNull View view, int i11);

        void a(@NonNull View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, int i13, int i14, int i15, @NonNull int[] iArr) {
    }
}
