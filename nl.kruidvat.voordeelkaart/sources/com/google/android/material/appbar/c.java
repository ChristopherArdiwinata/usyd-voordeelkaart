package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: HeaderBehavior.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class c<V extends View> extends e<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f17075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OverScroller f17076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VelocityTracker f17081j;

    /* JADX INFO: compiled from: HeaderBehavior.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f17082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f17083b;

        a(CoordinatorLayout coordinatorLayout, V v11) {
            this.f17082a = coordinatorLayout;
            this.f17083b = v11;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f17083b == null || (overScroller = c.this.f17076e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                c.this.R(this.f17082a, this.f17083b);
                return;
            }
            c cVar = c.this;
            cVar.T(this.f17082a, this.f17083b, cVar.f17076e.getCurrY());
            this.f17083b.postOnAnimation(this);
        }
    }

    public c() {
        this.f17078g = -1;
        this.f17080i = -1;
    }

    private void M() {
        if (this.f17081j == null) {
            this.f17081j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean H(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r10, @androidx.annotation.NonNull V r11, @androidx.annotation.NonNull android.view.MotionEvent r12) {
        /*
            r9 = this;
            int r1 = r12.getActionMasked()
            r6 = -1
            r7 = 0
            r8 = 1
            if (r1 == r8) goto L4d
            r3 = 2
            if (r1 == r3) goto L2d
            r2 = 3
            if (r1 == r2) goto L71
            r2 = 6
            if (r1 == r2) goto L13
            goto L4b
        L13:
            int r1 = r12.getActionIndex()
            if (r1 != 0) goto L1b
            r1 = r8
            goto L1c
        L1b:
            r1 = r7
        L1c:
            int r2 = r12.getPointerId(r1)
            r9.f17078g = r2
            float r1 = r12.getY(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            int r1 = (int) r1
            r9.f17079h = r1
            goto L4b
        L2d:
            int r1 = r9.f17078g
            int r1 = r12.findPointerIndex(r1)
            if (r1 != r6) goto L36
            return r7
        L36:
            float r1 = r12.getY(r1)
            int r1 = (int) r1
            int r3 = r9.f17079h
            int r3 = r3 - r1
            r9.f17079h = r1
            int r4 = r9.O(r11)
            r5 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.S(r1, r2, r3, r4, r5)
        L4b:
            r1 = r7
            goto L80
        L4d:
            android.view.VelocityTracker r1 = r9.f17081j
            if (r1 == 0) goto L71
            r1.addMovement(r12)
            android.view.VelocityTracker r1 = r9.f17081j
            r3 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r3)
            android.view.VelocityTracker r1 = r9.f17081j
            int r3 = r9.f17078g
            float r5 = r1.getYVelocity(r3)
            int r1 = r9.P(r11)
            int r3 = -r1
            r4 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.N(r1, r2, r3, r4, r5)
            r1 = r8
            goto L72
        L71:
            r1 = r7
        L72:
            r9.f17077f = r7
            r9.f17078g = r6
            android.view.VelocityTracker r2 = r9.f17081j
            if (r2 == 0) goto L80
            r2.recycle()
            r2 = 0
            r9.f17081j = r2
        L80:
            android.view.VelocityTracker r2 = r9.f17081j
            if (r2 == 0) goto L87
            r2.addMovement(r12)
        L87:
            boolean r2 = r9.f17077f
            if (r2 != 0) goto L8f
            if (r1 == 0) goto L8e
            goto L8f
        L8e:
            return r7
        L8f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.c.H(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    boolean L(V v11) {
        return false;
    }

    final boolean N(CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11, int i12, float f11) {
        Runnable runnable = this.f17075d;
        if (runnable != null) {
            v11.removeCallbacks(runnable);
            this.f17075d = null;
        }
        if (this.f17076e == null) {
            this.f17076e = new OverScroller(v11.getContext());
        }
        this.f17076e.fling(0, I(), 0, Math.round(f11), 0, 0, i11, i12);
        if (!this.f17076e.computeScrollOffset()) {
            R(coordinatorLayout, v11);
            return false;
        }
        a aVar = new a(coordinatorLayout, v11);
        this.f17075d = aVar;
        v11.postOnAnimation(aVar);
        return true;
    }

    int O(@NonNull V v11) {
        return -v11.getHeight();
    }

    int P(@NonNull V v11) {
        return v11.getHeight();
    }

    int Q() {
        return I();
    }

    final int S(CoordinatorLayout coordinatorLayout, V v11, int i11, int i12, int i13) {
        return U(coordinatorLayout, v11, Q() - i11, i12, i13);
    }

    int T(CoordinatorLayout coordinatorLayout, V v11, int i11) {
        return U(coordinatorLayout, v11, i11, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int U(CoordinatorLayout coordinatorLayout, V v11, int i11, int i12, int i13) {
        int iB;
        int I = I();
        if (i12 == 0 || I < i12 || I > i13 || I == (iB = h7.a.b(i11, i12, i13))) {
            return 0;
        }
        K(iB);
        return I - iB;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f17080i < 0) {
            this.f17080i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f17077f) {
            int i11 = this.f17078g;
            if (i11 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i11)) == -1) {
                return false;
            }
            int y11 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y11 - this.f17079h) > this.f17080i) {
                this.f17079h = y11;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f17078g = -1;
            int x11 = (int) motionEvent.getX();
            int y12 = (int) motionEvent.getY();
            boolean z11 = L(v11) && coordinatorLayout.B(v11, x11, y12);
            this.f17077f = z11;
            if (z11) {
                this.f17079h = y12;
                this.f17078g = motionEvent.getPointerId(0);
                M();
                OverScroller overScroller = this.f17076e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f17076e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f17081j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17078g = -1;
        this.f17080i = -1;
    }

    void R(CoordinatorLayout coordinatorLayout, V v11) {
    }
}
