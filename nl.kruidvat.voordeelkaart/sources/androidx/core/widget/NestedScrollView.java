package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import androidx.core.view.a0;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.f0;
import androidx.core.view.v;
import androidx.core.view.w;
import androidx.core.view.x;
import androidx.core.view.z;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import o7.q;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements z, w {
    private static final float Q = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final a f6698d1 = new a();

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static final int[] f6699s1 = {R.attr.fillViewport};
    private final int[] A;
    private int B;
    private int C;
    private f D;
    private final a0 E;
    private final x F;
    private float H;
    private e L;
    final d M;
    androidx.core.view.h N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f6702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private OverScroller f6703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f6704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeEffect f6705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    f0 f6706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f6710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f6711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private VelocityTracker f6712m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6713n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6715p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6716q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6717r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6718x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f6719y;

    static class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            q.a(accessibilityEvent, nestedScrollView.getScrollX());
            q.b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityNodeInfoCompat.t0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            accessibilityNodeInfoCompat.X0(true);
            if (nestedScrollView.getScrollY() > 0) {
                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6587r);
                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6586q);
                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.E);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
            if (super.performAccessibilityAction(view, i11, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i11 != 4096) {
                if (i11 == 8192 || i11 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.X(0, iMax, true);
                    return true;
                }
                if (i11 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.X(0, iMin, true);
            return true;
        }
    }

    static class b {
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    private static final class c {
        public static void a(View view, float f11) {
            try {
                view.setFrameContentVelocity(f11);
            } catch (LinkageError unused) {
            }
        }
    }

    class d implements androidx.core.view.i {
        d() {
        }

        @Override // androidx.core.view.i
        public boolean a(float f11) {
            if (f11 == 0.0f) {
                return false;
            }
            c();
            NestedScrollView.this.v((int) f11);
            return true;
        }

        @Override // androidx.core.view.i
        public float b() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // androidx.core.view.i
        public void c() {
            NestedScrollView.this.f6703d.abortAnimation();
        }
    }

    public interface e {
        void a(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14);
    }

    static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6721a;

        class a implements Parcelable.Creator<f> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i11) {
                return new f[i11];
            }
        }

        f(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f6721a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f6721a);
        }

        f(Parcel parcel) {
            super(parcel);
            this.f6721a = parcel.readInt();
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    private void A() {
        VelocityTracker velocityTracker = this.f6712m;
        if (velocityTracker == null) {
            this.f6712m = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void B() {
        this.f6703d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f6715p = viewConfiguration.getScaledTouchSlop();
        this.f6716q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6717r = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void C() {
        if (this.f6712m == null) {
            this.f6712m = VelocityTracker.obtain();
        }
    }

    private void D(int i11, int i12) {
        this.f6707h = i11;
        this.f6718x = i12;
        Y(2, 0);
    }

    private boolean E(View view) {
        return !G(view, 0, getHeight());
    }

    private static boolean F(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && F((View) parent, view2);
    }

    private boolean G(View view, int i11, int i12) {
        view.getDrawingRect(this.f6702c);
        offsetDescendantRectToMyCoords(view, this.f6702c);
        return this.f6702c.bottom + i11 >= getScrollY() && this.f6702c.top - i11 <= getScrollY() + i12;
    }

    private void H(int i11, int i12, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i11);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.F.e(0, scrollY2, 0, i11 - scrollY2, null, i12, iArr);
    }

    private void I(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6718x) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f6707h = (int) motionEvent.getY(i11);
            this.f6718x = motionEvent.getPointerId(i11);
            VelocityTracker velocityTracker = this.f6712m;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void L() {
        VelocityTracker velocityTracker = this.f6712m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6712m = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int M(int r4, float r5) {
        /*
            r3 = this;
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r4 = (float) r4
            int r0 = r3.getHeight()
            float r0 = (float) r0
            float r4 = r4 / r0
            android.widget.EdgeEffect r0 = r3.f6704e
            float r0 = androidx.core.widget.h.b(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L31
            android.widget.EdgeEffect r0 = r3.f6704e
            float r4 = -r4
            float r4 = androidx.core.widget.h.d(r0, r4, r5)
            float r4 = -r4
            android.widget.EdgeEffect r5 = r3.f6704e
            float r5 = androidx.core.widget.h.b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L2f
            android.widget.EdgeEffect r5 = r3.f6704e
            r5.onRelease()
        L2f:
            r1 = r4
            goto L54
        L31:
            android.widget.EdgeEffect r0 = r3.f6705f
            float r0 = androidx.core.widget.h.b(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L54
            android.widget.EdgeEffect r0 = r3.f6705f
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r5
            float r4 = androidx.core.widget.h.d(r0, r4, r2)
            android.widget.EdgeEffect r5 = r3.f6705f
            float r5 = androidx.core.widget.h.b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L2f
            android.widget.EdgeEffect r5 = r3.f6705f
            r5.onRelease()
            goto L2f
        L54:
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r1 = r1 * r4
            int r4 = java.lang.Math.round(r1)
            if (r4 == 0) goto L63
            r3.invalidate()
        L63:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.M(int, float):int");
    }

    private void N(boolean z11) {
        if (z11) {
            Y(2, 1);
        } else {
            a0(1);
        }
        this.C = getScrollY();
        postInvalidateOnAnimation();
    }

    private boolean O(int i11, int i12, int i13) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i14 = height + scrollY;
        boolean z11 = false;
        boolean z12 = i11 == 33;
        View viewU = u(z12, i12, i13);
        if (viewU == null) {
            viewU = this;
        }
        if (i12 < scrollY || i13 > i14) {
            P(z12 ? i12 - scrollY : i13 - i14, 0, 1, true);
            z11 = true;
        }
        if (viewU != findFocus()) {
            viewU.requestFocus(i11);
        }
        return z11;
    }

    private int P(int i11, int i12, int i13, boolean z11) {
        return Q(i11, -1, null, i12, i13, z11);
    }

    private void R(View view) {
        view.getDrawingRect(this.f6702c);
        offsetDescendantRectToMyCoords(view, this.f6702c);
        int iG = g(this.f6702c);
        if (iG != 0) {
            scrollBy(0, iG);
        }
    }

    private boolean S(Rect rect, boolean z11) {
        int iG = g(rect);
        boolean z12 = iG != 0;
        if (z12) {
            if (z11) {
                scrollBy(0, iG);
                return z12;
            }
            U(0, iG);
        }
        return z12;
    }

    private boolean T(EdgeEffect edgeEffect, int i11) {
        if (i11 > 0) {
            return true;
        }
        return x(-i11) < h.b(edgeEffect) * ((float) getHeight());
    }

    private void V(int i11, int i12, int i13, boolean z11) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f6701b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f6703d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i12 + scrollY, Math.max(0, height - height2))) - scrollY, i13);
            N(z11);
        } else {
            if (!this.f6703d.isFinished()) {
                a();
            }
            scrollBy(i11, i12);
        }
        this.f6701b = AnimationUtils.currentAnimationTimeMillis();
    }

    private boolean Z(MotionEvent motionEvent) {
        boolean z11;
        if (h.b(this.f6704e) != 0.0f) {
            h.d(this.f6704e, 0.0f, motionEvent.getX() / getWidth());
            z11 = true;
        } else {
            z11 = false;
        }
        if (h.b(this.f6705f) == 0.0f) {
            return z11;
        }
        h.d(this.f6705f, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void a() {
        this.f6703d.abortAnimation();
        a0(1);
    }

    private boolean d() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    private boolean e() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    private static int f(int i11, int i12, int i13) {
        if (i12 >= i13 || i11 < 0) {
            return 0;
        }
        return i12 + i11 > i13 ? i13 - i12 : i11;
    }

    private f0 getScrollFeedbackProvider() {
        if (this.f6706g == null) {
            this.f6706g = f0.a(this);
        }
        return this.f6706g;
    }

    private void q(int i11) {
        if (i11 != 0) {
            if (this.f6714o) {
                U(0, i11);
            } else {
                scrollBy(0, i11);
            }
        }
    }

    private boolean r(int i11) {
        if (h.b(this.f6704e) != 0.0f) {
            if (T(this.f6704e, i11)) {
                this.f6704e.onAbsorb(i11);
                return true;
            }
            v(-i11);
            return true;
        }
        if (h.b(this.f6705f) == 0.0f) {
            return false;
        }
        int i12 = -i11;
        if (T(this.f6705f, i12)) {
            this.f6705f.onAbsorb(i12);
            return true;
        }
        v(i12);
        return true;
    }

    private void s() {
        this.f6718x = -1;
        this.f6711l = false;
        L();
        a0(0);
        this.f6704e.onRelease();
        this.f6705f.onRelease();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.View u(boolean r13, int r14, int r15) {
        /*
            r12 = this;
            r0 = 2
            java.util.ArrayList r0 = r12.getFocusables(r0)
            int r1 = r0.size()
            r2 = 0
            r3 = 0
            r4 = r3
            r5 = r4
        Ld:
            if (r4 >= r1) goto L53
            java.lang.Object r6 = r0.get(r4)
            android.view.View r6 = (android.view.View) r6
            int r7 = r6.getTop()
            int r8 = r6.getBottom()
            if (r14 >= r8) goto L50
            if (r7 >= r15) goto L50
            r9 = 1
            if (r14 >= r7) goto L28
            if (r8 >= r15) goto L28
            r10 = r9
            goto L29
        L28:
            r10 = r3
        L29:
            if (r2 != 0) goto L2e
            r2 = r6
            r5 = r10
            goto L50
        L2e:
            if (r13 == 0) goto L36
            int r11 = r2.getTop()
            if (r7 < r11) goto L3e
        L36:
            if (r13 != 0) goto L40
            int r7 = r2.getBottom()
            if (r8 <= r7) goto L40
        L3e:
            r7 = r9
            goto L41
        L40:
            r7 = r3
        L41:
            if (r5 == 0) goto L48
            if (r10 == 0) goto L50
            if (r7 == 0) goto L50
            goto L4f
        L48:
            if (r10 == 0) goto L4d
            r2 = r6
            r5 = r9
            goto L50
        L4d:
            if (r7 == 0) goto L50
        L4f:
            r2 = r6
        L50:
            int r4 = r4 + 1
            goto Ld
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.u(boolean, int, int):android.view.View");
    }

    private float x(int i11) {
        double dLog = Math.log((Math.abs(i11) * 0.35f) / (this.f6700a * 0.015f));
        float f11 = Q;
        return (float) (((double) (this.f6700a * 0.015f)) * Math.exp((((double) f11) / (((double) f11) - 1.0d)) * dLog));
    }

    private boolean z(int i11, int i12) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i12 >= childAt.getTop() - scrollY && i12 < childAt.getBottom() - scrollY && i11 >= childAt.getLeft() && i11 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    boolean J(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        boolean z12;
        boolean z13;
        int i19;
        int overScrollMode = getOverScrollMode();
        boolean z14 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z15 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z16 = overScrollMode == 0 || (overScrollMode == 1 && z14);
        boolean z17 = overScrollMode == 0 || (overScrollMode == 1 && z15);
        int i21 = i13 + i11;
        int i22 = !z16 ? 0 : i17;
        int i23 = i14 + i12;
        int i24 = !z17 ? 0 : i18;
        int i25 = -i22;
        int i26 = i22 + i15;
        int i27 = -i24;
        int i28 = i24 + i16;
        if (i21 > i26) {
            i21 = i26;
            z12 = true;
        } else if (i21 < i25) {
            z12 = true;
            i21 = i25;
        } else {
            z12 = false;
        }
        if (i23 > i28) {
            i23 = i28;
            z13 = true;
        } else if (i23 < i27) {
            z13 = true;
            i23 = i27;
        } else {
            z13 = false;
        }
        if (!z13 || y(1)) {
            i19 = i21;
        } else {
            int i29 = i21;
            this.f6703d.springBack(i29, i23, 0, 0, 0, getScrollRange());
            i19 = i29;
        }
        onOverScrolled(i19, i23, z12, z13);
        return z12 || z13;
    }

    public boolean K(int i11) {
        boolean z11 = i11 == 130;
        int height = getHeight();
        if (z11) {
            this.f6702c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f6702c;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f6702c.top = getScrollY() - height;
            Rect rect2 = this.f6702c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f6702c;
        int i12 = rect3.top;
        int i13 = height + i12;
        rect3.bottom = i13;
        return O(i11, i12, i13);
    }

    int Q(int i11, int i12, MotionEvent motionEvent, int i13, int i14, boolean z11) {
        int i15;
        int i16;
        VelocityTracker velocityTracker;
        if (i14 == 1) {
            Y(2, i14);
        }
        boolean z12 = false;
        if (o(0, i11, this.A, this.f6719y, i14)) {
            int i17 = i11 - this.A[1];
            i16 = this.f6719y[1];
            i15 = i17;
        } else {
            i15 = i11;
            i16 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z13 = d() && !z11;
        int i18 = i15;
        boolean z14 = J(0, i15, 0, scrollY, 0, scrollRange, 0, 0, true) && !y(i14);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().c(motionEvent.getDeviceId(), motionEvent.getSource(), i12, scrollY2);
        }
        int[] iArr = this.A;
        iArr[1] = 0;
        p(0, scrollY2, 0, i18 - scrollY2, this.f6719y, i14, iArr);
        int i19 = i16 + this.f6719y[1];
        int i21 = i18 - this.A[1];
        int i22 = scrollY + i21;
        if (i22 < 0) {
            if (z13) {
                h.d(this.f6704e, (-i21) / getHeight(), i13 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().b(motionEvent.getDeviceId(), motionEvent.getSource(), i12, true);
                }
                if (!this.f6705f.isFinished()) {
                    this.f6705f.onRelease();
                }
            }
        } else if (i22 > scrollRange && z13) {
            h.d(this.f6705f, i21 / getHeight(), 1.0f - (i13 / getWidth()));
            if (motionEvent != null) {
                getScrollFeedbackProvider().b(motionEvent.getDeviceId(), motionEvent.getSource(), i12, false);
            }
            if (!this.f6704e.isFinished()) {
                this.f6704e.onRelease();
            }
        }
        if (this.f6704e.isFinished() && this.f6705f.isFinished()) {
            z12 = z14;
        } else {
            postInvalidateOnAnimation();
        }
        if (z12 && i14 == 0 && (velocityTracker = this.f6712m) != null) {
            velocityTracker.clear();
        }
        if (i14 == 1) {
            a0(i14);
            this.f6704e.onRelease();
            this.f6705f.onRelease();
        }
        return i19;
    }

    public final void U(int i11, int i12) {
        V(i11, i12, 250, false);
    }

    void W(int i11, int i12, int i13, boolean z11) {
        V(i11 - getScrollX(), i12 - getScrollY(), i13, z11);
    }

    void X(int i11, int i12, boolean z11) {
        W(i11, i12, 250, z11);
    }

    public boolean Y(int i11, int i12) {
        return this.F.p(i11, i12);
    }

    public void a0(int i11) {
        this.F.r(i11);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public boolean c(int i11) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i11);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !G(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i11 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i11 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i11 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            P(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f6702c);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f6702c);
            P(g(this.f6702c), 0, 1, true);
            viewFindNextFocus.requestFocus(i11);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && E(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        int i11;
        if (this.f6703d.isFinished()) {
            return;
        }
        this.f6703d.computeScrollOffset();
        int currY = this.f6703d.getCurrY();
        int iL = l(currY - this.C);
        this.C = currY;
        int[] iArr = this.A;
        iArr[1] = 0;
        o(0, iL, iArr, null, 1);
        int i12 = iL - this.A[1];
        int scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            c.a(this, Math.abs(this.f6703d.getCurrVelocity()));
        }
        if (i12 != 0) {
            int scrollY = getScrollY();
            J(0, i12, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            i11 = scrollRange;
            int scrollY2 = getScrollY() - scrollY;
            int i13 = i12 - scrollY2;
            int[] iArr2 = this.A;
            iArr2[1] = 0;
            p(0, scrollY2, 0, i13, this.f6719y, 1, iArr2);
            i12 = i13 - this.A[1];
        } else {
            i11 = scrollRange;
        }
        if (i12 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && i11 > 0)) {
                if (i12 < 0) {
                    if (this.f6704e.isFinished()) {
                        this.f6704e.onAbsorb((int) this.f6703d.getCurrVelocity());
                    }
                } else if (this.f6705f.isFinished()) {
                    this.f6705f.onAbsorb((int) this.f6703d.getCurrVelocity());
                }
            }
            a();
        }
        if (this.f6703d.isFinished()) {
            a0(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || t(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f11, float f12, boolean z11) {
        return this.F.a(f11, f12, z11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f11, float f12) {
        return this.F.b(f11, f12);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return o(i11, i12, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return this.F.f(i11, i12, i13, i14, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f6704e.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.f6704e.setSize(width, height);
            if (this.f6704e.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f6705f.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (b.a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (b.a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f6705f.setSize(width2, height2);
        if (this.f6705f.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    protected int g(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i11 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i12 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i11 - verticalFadingEdgeLength : i11;
        int i13 = rect.bottom;
        if (i13 > i12 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i12, (childAt.getBottom() + layoutParams.bottomMargin) - i11);
        }
        if (rect.top >= scrollY || i13 >= i12) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i12 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.E.a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    float getVerticalScrollFactorCompat() {
        if (this.H == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.H = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.H;
    }

    @Override // androidx.core.view.y
    public void h(View view, View view2, int i11, int i12) {
        this.E.c(view, view2, i11, i12);
        Y(2, i12);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return y(0);
    }

    @Override // androidx.core.view.y
    public void i(View view, int i11) {
        this.E.d(view, i11);
        a0(i11);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.F.l();
    }

    @Override // androidx.core.view.y
    public void j(View view, int i11, int i12, int[] iArr, int i13) {
        o(i11, i12, iArr, null, i13);
    }

    @Override // androidx.core.view.z
    public void k(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        H(i14, i15, iArr);
    }

    int l(int i11) {
        int height = getHeight();
        if (i11 > 0 && h.b(this.f6704e) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * h.d(this.f6704e, ((-i11) * 4.0f) / height, 0.5f));
            if (iRound != i11) {
                this.f6704e.finish();
            }
            return i11 - iRound;
        }
        if (i11 >= 0 || h.b(this.f6705f) == 0.0f) {
            return i11;
        }
        float f11 = height;
        int iRound2 = Math.round((f11 / 4.0f) * h.d(this.f6705f, (i11 * 4.0f) / f11, 0.5f));
        if (iRound2 != i11) {
            this.f6705f.finish();
        }
        return i11 - iRound2;
    }

    @Override // androidx.core.view.y
    public void m(View view, int i11, int i12, int i13, int i14, int i15) {
        H(i14, i15, null);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i11, int i12) {
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // androidx.core.view.y
    public boolean n(View view, View view2, int i11, int i12) {
        return (i11 & 2) != 0;
    }

    public boolean o(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        return this.F.d(i11, i12, iArr, iArr2, i13);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6709j = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i11;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f6711l) {
            if (v.a(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
                i11 = 9;
                width = (int) motionEvent.getX();
            } else if (v.a(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i11 = 26;
                axisValue = axisValue2;
            } else {
                i11 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                Q(-((int) (axisValue * getVerticalScrollFactorCompat())), i11, motionEvent, width, 1, v.a(motionEvent, 8194));
                if (i11 == 0) {
                    return true;
                }
                this.N.g(motionEvent, i11);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        int measuredHeight = 0;
        this.f6708i = false;
        View view = this.f6710k;
        if (view != null && F(view, this)) {
            R(this.f6710k);
        }
        this.f6710k = null;
        if (!this.f6709j) {
            if (this.D != null) {
                scrollTo(getScrollX(), this.D.f6721a);
                this.D = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i14 - i12) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iF = f(scrollY, paddingTop, measuredHeight);
            if (iF != scrollY) {
                scrollTo(getScrollX(), iF);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f6709j = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f6713n && View.MeasureSpec.getMode(i12) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, WXVideoFileObject.FILE_SIZE_LIMIT));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f11, float f12, boolean z11) {
        if (z11) {
            return false;
        }
        dispatchNestedFling(0.0f, f12, true);
        v((int) f12);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f11, float f12) {
        return dispatchNestedPreFling(f11, f12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
        j(view, i11, i12, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        H(i14, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i11) {
        h(view, view2, i11, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i11, int i12, boolean z11, boolean z12) {
        super.scrollTo(i11, i12);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i11, Rect rect) {
        if (i11 == 2) {
            i11 = 130;
        } else if (i11 == 1) {
            i11 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i11) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i11);
        if (viewFindNextFocus == null || E(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i11, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        this.D = fVar;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        fVar.f6721a = getScrollY();
        return fVar;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
        e eVar = this.L;
        if (eVar != null) {
            eVar.a(this, i11, i12, i13, i14);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !G(viewFindFocus, 0, i14)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f6702c);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f6702c);
        q(g(this.f6702c));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        return n(view, view2, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        i(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NestedScrollView nestedScrollView;
        ViewParent parent;
        C();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.B);
        if (actionMasked == 0) {
            nestedScrollView = this;
            if (getChildCount() == 0) {
                return false;
            }
            if (nestedScrollView.f6711l && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!nestedScrollView.f6703d.isFinished()) {
                a();
            }
            D((int) motionEvent.getY(), motionEvent.getPointerId(0));
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f6718x);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f6718x + " in onTouchEvent");
                } else {
                    int y11 = (int) motionEvent.getY(iFindPointerIndex);
                    int i11 = this.f6707h - y11;
                    int iM = i11 - M(i11, motionEvent.getX(iFindPointerIndex));
                    if (!this.f6711l && Math.abs(iM) > this.f6715p) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f6711l = true;
                        iM = iM > 0 ? iM - this.f6715p : iM + this.f6715p;
                    }
                    int i12 = iM;
                    if (this.f6711l) {
                        nestedScrollView = this;
                        int iQ = nestedScrollView.Q(i12, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        nestedScrollView.f6707h = y11 - iQ;
                        nestedScrollView.B += iQ;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f6711l && getChildCount() > 0 && this.f6703d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                s();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f6707h = (int) motionEvent.getY(actionIndex);
                this.f6718x = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                I(motionEvent);
                this.f6707h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f6718x));
            }
            nestedScrollView = this;
        } else {
            nestedScrollView = this;
            VelocityTracker velocityTracker = nestedScrollView.f6712m;
            velocityTracker.computeCurrentVelocity(1000, nestedScrollView.f6717r);
            int yVelocity = (int) velocityTracker.getYVelocity(nestedScrollView.f6718x);
            if (Math.abs(yVelocity) >= nestedScrollView.f6716q) {
                if (!r(yVelocity)) {
                    int i13 = -yVelocity;
                    float f11 = i13;
                    if (!dispatchNestedPreFling(0.0f, f11)) {
                        dispatchNestedFling(0.0f, f11, true);
                        v(i13);
                    }
                }
            } else if (nestedScrollView.f6703d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            s();
        }
        VelocityTracker velocityTracker2 = nestedScrollView.f6712m;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public void p(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        this.F.e(i11, i12, i13, i14, iArr, i15, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f6708i) {
            this.f6710k = view2;
        } else {
            R(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z11) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return S(rect, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        if (z11) {
            L();
        }
        super.requestDisallowInterceptTouchEvent(z11);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f6708i = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iF = f(i11, width, width2);
            int iF2 = f(i12, height, height2);
            if (iF == getScrollX() && iF2 == getScrollY()) {
                return;
            }
            super.scrollTo(iF, iF2);
        }
    }

    public void setFillViewport(boolean z11) {
        if (z11 != this.f6713n) {
            this.f6713n = z11;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z11) {
        this.F.m(z11);
    }

    public void setOnScrollChangeListener(e eVar) {
        this.L = eVar;
    }

    public void setSmoothScrollingEnabled(boolean z11) {
        this.f6714o = z11;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i11) {
        return Y(i11, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        a0(0);
    }

    public boolean t(KeyEvent keyEvent) {
        this.f6702c.setEmpty();
        if (!e()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? w(33) : c(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? w(130) : c(130);
            }
            if (keyCode == 62) {
                K(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return w(33);
            }
            if (keyCode == 93) {
                return w(130);
            }
            if (keyCode == 122) {
                K(33);
                return false;
            }
            if (keyCode == 123) {
                K(130);
                return false;
            }
        }
        return false;
    }

    public void v(int i11) {
        if (getChildCount() > 0) {
            this.f6703d.fling(getScrollX(), getScrollY(), 0, i11, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            N(true);
            if (Build.VERSION.SDK_INT >= 35) {
                c.a(this, Math.abs(this.f6703d.getCurrVelocity()));
            }
        }
    }

    public boolean w(int i11) {
        int childCount;
        boolean z11 = i11 == 130;
        int height = getHeight();
        Rect rect = this.f6702c;
        rect.top = 0;
        rect.bottom = height;
        if (z11 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f6702c.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f6702c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f6702c;
        return O(i11, rect3.top, rect3.bottom);
    }

    public boolean y(int i11) {
        return this.F.k(i11);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a7.a.f909c);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f6702c = new Rect();
        this.f6708i = true;
        this.f6709j = false;
        this.f6710k = null;
        this.f6711l = false;
        this.f6714o = true;
        this.f6718x = -1;
        this.f6719y = new int[2];
        this.A = new int[2];
        d dVar = new d();
        this.M = dVar;
        this.N = new androidx.core.view.h(getContext(), dVar);
        this.f6704e = h.a(context, attributeSet);
        this.f6705f = h.a(context, attributeSet);
        this.f6700a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        B();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6699s1, i11, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.E = new a0(this);
        this.F = new x(this);
        setNestedScrollingEnabled(true);
        ViewCompat.j0(this, f6698d1);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11) {
        if (getChildCount() <= 0) {
            super.addView(view, i11);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i11, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
