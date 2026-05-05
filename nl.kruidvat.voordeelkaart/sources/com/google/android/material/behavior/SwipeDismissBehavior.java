package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import v7.c;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    v7.c f17136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f17137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17139d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17141f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17140e = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17142g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f17143h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f17144i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f17145j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c.AbstractC1180c f17146k = new a();

    class a extends c.AbstractC1180c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f17147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f17148b = -1;

        a() {
        }

        private boolean n(@NonNull View view, float f11) {
            if (f11 == 0.0f) {
                return Math.abs(view.getLeft() - this.f17147a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f17143h);
            }
            boolean z11 = view.getLayoutDirection() == 1;
            int i11 = SwipeDismissBehavior.this.f17142g;
            if (i11 == 2) {
                return true;
            }
            if (i11 == 0) {
                return z11 ? f11 < 0.0f : f11 > 0.0f;
            }
            if (i11 == 1) {
                if (z11) {
                    return f11 > 0.0f;
                }
                if (f11 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // v7.c.AbstractC1180c
        public int a(@NonNull View view, int i11, int i12) {
            int width;
            int width2;
            int width3;
            boolean z11 = view.getLayoutDirection() == 1;
            int i13 = SwipeDismissBehavior.this.f17142g;
            if (i13 == 0) {
                if (z11) {
                    width = this.f17147a - view.getWidth();
                    width2 = this.f17147a;
                } else {
                    width = this.f17147a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i13 != 1) {
                width = this.f17147a - view.getWidth();
                width2 = view.getWidth() + this.f17147a;
            } else if (z11) {
                width = this.f17147a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f17147a - view.getWidth();
                width2 = this.f17147a;
            }
            return SwipeDismissBehavior.L(width, i11, width2);
        }

        @Override // v7.c.AbstractC1180c
        public int b(@NonNull View view, int i11, int i12) {
            return view.getTop();
        }

        @Override // v7.c.AbstractC1180c
        public int d(@NonNull View view) {
            return view.getWidth();
        }

        @Override // v7.c.AbstractC1180c
        public void i(@NonNull View view, int i11) {
            this.f17148b = i11;
            this.f17147a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f17139d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f17139d = false;
            }
        }

        @Override // v7.c.AbstractC1180c
        public void j(int i11) {
            c cVar = SwipeDismissBehavior.this.f17137b;
            if (cVar != null) {
                cVar.b(i11);
            }
        }

        @Override // v7.c.AbstractC1180c
        public void k(@NonNull View view, int i11, int i12, int i13, int i14) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f17144i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f17145j;
            float fAbs = Math.abs(i11 - this.f17147a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.K(0.0f, 1.0f - SwipeDismissBehavior.N(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
        @Override // v7.c.AbstractC1180c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void l(@androidx.annotation.NonNull android.view.View r3, float r4, float r5) {
            /*
                r2 = this;
                r5 = -1
                r2.f17148b = r5
                int r5 = r3.getWidth()
                boolean r0 = r2.n(r3, r4)
                if (r0 == 0) goto L23
                r0 = 0
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 < 0) goto L1d
                int r4 = r3.getLeft()
                int r0 = r2.f17147a
                if (r4 >= r0) goto L1b
                goto L1d
            L1b:
                int r0 = r0 + r5
                goto L21
            L1d:
                int r4 = r2.f17147a
                int r0 = r4 - r5
            L21:
                r4 = 1
                goto L26
            L23:
                int r0 = r2.f17147a
                r4 = 0
            L26:
                com.google.android.material.behavior.SwipeDismissBehavior r5 = com.google.android.material.behavior.SwipeDismissBehavior.this
                v7.c r5 = r5.f17136a
                int r1 = r3.getTop()
                boolean r5 = r5.H(r0, r1)
                if (r5 == 0) goto L3f
                com.google.android.material.behavior.SwipeDismissBehavior$d r5 = new com.google.android.material.behavior.SwipeDismissBehavior$d
                com.google.android.material.behavior.SwipeDismissBehavior r0 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r5.<init>(r3, r4)
                r3.postOnAnimation(r5)
                return
            L3f:
                if (r4 == 0) goto L4a
                com.google.android.material.behavior.SwipeDismissBehavior r4 = com.google.android.material.behavior.SwipeDismissBehavior.this
                com.google.android.material.behavior.SwipeDismissBehavior$c r4 = r4.f17137b
                if (r4 == 0) goto L4a
                r4.a(r3)
            L4a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.l(android.view.View, float, float):void");
        }

        @Override // v7.c.AbstractC1180c
        public boolean m(View view, int i11) {
            int i12 = this.f17148b;
            return (i12 == -1 || i12 == i11) && SwipeDismissBehavior.this.J(view);
        }
    }

    class b implements AccessibilityViewCommand {
        b() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean a(@NonNull View view, AccessibilityViewCommand.a aVar) {
            if (!SwipeDismissBehavior.this.J(view)) {
                return false;
            }
            boolean z11 = view.getLayoutDirection() == 1;
            int i11 = SwipeDismissBehavior.this.f17142g;
            ViewCompat.S(view, (!(i11 == 0 && z11) && (i11 != 1 || z11)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f17137b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    public interface c {
        void a(View view);

        void b(int i11);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f17151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f17152b;

        d(View view, boolean z11) {
            this.f17151a = view;
            this.f17152b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            v7.c cVar2 = SwipeDismissBehavior.this.f17136a;
            if (cVar2 != null && cVar2.k(true)) {
                this.f17151a.postOnAnimation(this);
            } else {
                if (!this.f17152b || (cVar = SwipeDismissBehavior.this.f17137b) == null) {
                    return;
                }
                cVar.a(this.f17151a);
            }
        }
    }

    static float K(float f11, float f12, float f13) {
        return Math.min(Math.max(f11, f12), f13);
    }

    static int L(int i11, int i12, int i13) {
        return Math.min(Math.max(i11, i12), i13);
    }

    private void M(ViewGroup viewGroup) {
        if (this.f17136a == null) {
            this.f17136a = this.f17141f ? v7.c.l(viewGroup, this.f17140e, this.f17146k) : v7.c.m(viewGroup, this.f17146k);
        }
    }

    static float N(float f11, float f12, float f13) {
        return (f13 - f11) / (f12 - f11);
    }

    private void S(View view) {
        ViewCompat.d0(view, 1048576);
        if (J(view)) {
            ViewCompat.f0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6594y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean H(CoordinatorLayout coordinatorLayout, V v11, MotionEvent motionEvent) {
        if (this.f17136a == null) {
            return false;
        }
        if (this.f17139d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f17136a.A(motionEvent);
        return true;
    }

    public boolean J(@NonNull View view) {
        return true;
    }

    public void O(float f11) {
        this.f17145j = K(0.0f, f11, 1.0f);
    }

    public void P(c cVar) {
        this.f17137b = cVar;
    }

    public void Q(float f11) {
        this.f17144i = K(0.0f, f11, 1.0f);
    }

    public void R(int i11) {
        this.f17142g = i11;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
        boolean zB = this.f17138c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zB = coordinatorLayout.B(v11, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f17138c = zB;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f17138c = false;
        }
        if (zB) {
            M(coordinatorLayout);
            if (!this.f17139d && this.f17136a.I(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
        boolean zP = super.p(coordinatorLayout, v11, i11);
        if (v11.getImportantForAccessibility() == 0) {
            v11.setImportantForAccessibility(1);
            S(v11);
        }
        return zP;
    }
}
