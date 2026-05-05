package v7;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f2.m1;
import java.util.ArrayList;
import java.util.List;
import o7.q;
import v7.b;

/* JADX INFO: compiled from: ExploreByTouchHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends androidx.core.view.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Rect f80240k = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b.a<AccessibilityNodeInfoCompat> f80241l = new C1178a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final b.InterfaceC1179b<m1<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat> f80242m = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AccessibilityManager f80247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f80248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f80249g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f80243a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f80244b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f80245c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f80246d = new int[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f80250h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f80251i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f80252j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: v7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class C1178a implements b.a<AccessibilityNodeInfoCompat> {
        C1178a() {
        }

        @Override // v7.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, Rect rect) {
            accessibilityNodeInfoCompat.m(rect);
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class b implements b.InterfaceC1179b<m1<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat> {
        b() {
        }

        @Override // v7.b.InterfaceC1179b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AccessibilityNodeInfoCompat a(m1<AccessibilityNodeInfoCompat> m1Var, int i11) {
            return m1Var.r(i11);
        }

        @Override // v7.b.InterfaceC1179b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(m1<AccessibilityNodeInfoCompat> m1Var) {
            return m1Var.q();
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    private class c extends AccessibilityNodeProviderCompat {
        c() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public AccessibilityNodeInfoCompat b(int i11) {
            return AccessibilityNodeInfoCompat.h0(a.this.u(i11));
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public AccessibilityNodeInfoCompat d(int i11) {
            int i12 = i11 == 2 ? a.this.f80250h : a.this.f80251i;
            if (i12 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i12);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public boolean f(int i11, int i12, Bundle bundle) {
            return a.this.C(i11, i12, bundle);
        }
    }

    public a(@NonNull View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f80248f = view;
        this.f80247e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (ViewCompat.w(view) == 0) {
            ViewCompat.q0(view, 1);
        }
    }

    private boolean D(int i11, int i12, Bundle bundle) {
        return i12 != 1 ? i12 != 2 ? i12 != 64 ? i12 != 128 ? w(i11, i12, bundle) : a(i11) : F(i11) : b(i11) : G(i11);
    }

    private boolean E(int i11, Bundle bundle) {
        return ViewCompat.X(this.f80248f, i11, bundle);
    }

    private boolean F(int i11) {
        int i12;
        if (!this.f80247e.isEnabled() || !this.f80247e.isTouchExplorationEnabled() || (i12 = this.f80250h) == i11) {
            return false;
        }
        if (i12 != Integer.MIN_VALUE) {
            a(i12);
        }
        this.f80250h = i11;
        this.f80248f.invalidate();
        H(i11, 32768);
        return true;
    }

    private void I(int i11) {
        int i12 = this.f80252j;
        if (i12 == i11) {
            return;
        }
        this.f80252j = i11;
        H(i11, 128);
        H(i12, 256);
    }

    private boolean a(int i11) {
        if (this.f80250h != i11) {
            return false;
        }
        this.f80250h = Integer.MIN_VALUE;
        this.f80248f.invalidate();
        H(i11, WXMediaMessage.THUMB_LENGTH_LIMIT);
        return true;
    }

    private boolean c() {
        int i11 = this.f80251i;
        return i11 != Integer.MIN_VALUE && w(i11, 16, null);
    }

    private AccessibilityEvent d(int i11, int i12) {
        return i11 != -1 ? e(i11, i12) : f(i12);
    }

    private AccessibilityEvent e(int i11, int i12) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i12);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatU = u(i11);
        accessibilityEventObtain.getText().add(accessibilityNodeInfoCompatU.H());
        accessibilityEventObtain.setContentDescription(accessibilityNodeInfoCompatU.v());
        accessibilityEventObtain.setScrollable(accessibilityNodeInfoCompatU.a0());
        accessibilityEventObtain.setPassword(accessibilityNodeInfoCompatU.Z());
        accessibilityEventObtain.setEnabled(accessibilityNodeInfoCompatU.S());
        accessibilityEventObtain.setChecked(accessibilityNodeInfoCompatU.P());
        y(i11, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(accessibilityNodeInfoCompatU.s());
        q.c(accessibilityEventObtain, this.f80248f, i11);
        accessibilityEventObtain.setPackageName(this.f80248f.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent f(int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        this.f80248f.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    @NonNull
    private AccessibilityNodeInfoCompat g(int i11) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatF0 = AccessibilityNodeInfoCompat.f0();
        accessibilityNodeInfoCompatF0.C0(true);
        accessibilityNodeInfoCompatF0.E0(true);
        accessibilityNodeInfoCompatF0.t0("android.view.View");
        Rect rect = f80240k;
        accessibilityNodeInfoCompatF0.p0(rect);
        accessibilityNodeInfoCompatF0.q0(rect);
        accessibilityNodeInfoCompatF0.R0(this.f80248f);
        A(i11, accessibilityNodeInfoCompatF0);
        if (accessibilityNodeInfoCompatF0.H() == null && accessibilityNodeInfoCompatF0.v() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatF0.m(this.f80244b);
        if (this.f80244b.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iK = accessibilityNodeInfoCompatF0.k();
        if ((iK & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iK & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatF0.P0(this.f80248f.getContext().getPackageName());
        accessibilityNodeInfoCompatF0.a1(this.f80248f, i11);
        if (this.f80250h == i11) {
            accessibilityNodeInfoCompatF0.m0(true);
            accessibilityNodeInfoCompatF0.a(128);
        } else {
            accessibilityNodeInfoCompatF0.m0(false);
            accessibilityNodeInfoCompatF0.a(64);
        }
        boolean z11 = this.f80251i == i11;
        if (z11) {
            accessibilityNodeInfoCompatF0.a(2);
        } else if (accessibilityNodeInfoCompatF0.U()) {
            accessibilityNodeInfoCompatF0.a(1);
        }
        accessibilityNodeInfoCompatF0.F0(z11);
        this.f80248f.getLocationOnScreen(this.f80246d);
        accessibilityNodeInfoCompatF0.n(this.f80243a);
        if (this.f80243a.equals(rect)) {
            accessibilityNodeInfoCompatF0.m(this.f80243a);
            if (accessibilityNodeInfoCompatF0.f6572b != -1) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatF02 = AccessibilityNodeInfoCompat.f0();
                for (int i12 = accessibilityNodeInfoCompatF0.f6572b; i12 != -1; i12 = accessibilityNodeInfoCompatF02.f6572b) {
                    accessibilityNodeInfoCompatF02.S0(this.f80248f, -1);
                    accessibilityNodeInfoCompatF02.p0(f80240k);
                    A(i12, accessibilityNodeInfoCompatF02);
                    accessibilityNodeInfoCompatF02.m(this.f80244b);
                    Rect rect2 = this.f80243a;
                    Rect rect3 = this.f80244b;
                    rect2.offset(rect3.left, rect3.top);
                }
                accessibilityNodeInfoCompatF02.j0();
            }
            this.f80243a.offset(this.f80246d[0] - this.f80248f.getScrollX(), this.f80246d[1] - this.f80248f.getScrollY());
        }
        if (this.f80248f.getLocalVisibleRect(this.f80245c)) {
            this.f80245c.offset(this.f80246d[0] - this.f80248f.getScrollX(), this.f80246d[1] - this.f80248f.getScrollY());
            if (this.f80243a.intersect(this.f80245c)) {
                accessibilityNodeInfoCompatF0.q0(this.f80243a);
                if (r(this.f80243a)) {
                    accessibilityNodeInfoCompatF0.j1(true);
                }
            }
        }
        return accessibilityNodeInfoCompatF0;
    }

    @NonNull
    private AccessibilityNodeInfoCompat h() {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatG0 = AccessibilityNodeInfoCompat.g0(this.f80248f);
        ViewCompat.V(this.f80248f, accessibilityNodeInfoCompatG0);
        ArrayList arrayList = new ArrayList();
        p(arrayList);
        if (accessibilityNodeInfoCompatG0.r() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            accessibilityNodeInfoCompatG0.d(this.f80248f, ((Integer) arrayList.get(i11)).intValue());
        }
        return accessibilityNodeInfoCompatG0;
    }

    private m1<AccessibilityNodeInfoCompat> l() {
        ArrayList arrayList = new ArrayList();
        p(arrayList);
        m1<AccessibilityNodeInfoCompat> m1Var = new m1<>();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            m1Var.n(arrayList.get(i11).intValue(), g(arrayList.get(i11).intValue()));
        }
        return m1Var;
    }

    private void m(int i11, Rect rect) {
        u(i11).m(rect);
    }

    private static Rect q(@NonNull View view, int i11, @NonNull Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i11 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i11 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i11 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i11 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean r(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f80248f.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f80248f.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int s(int i11) {
        if (i11 == 19) {
            return 33;
        }
        if (i11 != 21) {
            return i11 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean t(int i11, Rect rect) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat;
        m1<AccessibilityNodeInfoCompat> m1VarL = l();
        int i12 = this.f80251i;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatE = i12 == Integer.MIN_VALUE ? null : m1VarL.e(i12);
        if (i11 == 1 || i11 == 2) {
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) v7.b.d(m1VarL, f80242m, f80241l, accessibilityNodeInfoCompatE, i11, ViewCompat.y(this.f80248f) == 1, false);
        } else {
            if (i11 != 17 && i11 != 33 && i11 != 66 && i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i13 = this.f80251i;
            if (i13 != Integer.MIN_VALUE) {
                m(i13, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                q(this.f80248f, i11, rect2);
            }
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) v7.b.c(m1VarL, f80242m, f80241l, accessibilityNodeInfoCompatE, rect2, i11);
        }
        return G(accessibilityNodeInfoCompat != null ? m1VarL.m(m1VarL.k(accessibilityNodeInfoCompat)) : Integer.MIN_VALUE);
    }

    protected abstract void A(int i11, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    protected abstract void B(int i11, boolean z11);

    boolean C(int i11, int i12, Bundle bundle) {
        return i11 != -1 ? D(i11, i12, bundle) : E(i12, bundle);
    }

    public final boolean G(int i11) {
        int i12;
        if ((!this.f80248f.isFocused() && !this.f80248f.requestFocus()) || (i12 = this.f80251i) == i11) {
            return false;
        }
        if (i12 != Integer.MIN_VALUE) {
            b(i12);
        }
        if (i11 == Integer.MIN_VALUE) {
            return false;
        }
        this.f80251i = i11;
        B(i11, true);
        H(i11, 8);
        return true;
    }

    public final boolean H(int i11, int i12) {
        ViewParent parent;
        if (i11 == Integer.MIN_VALUE || !this.f80247e.isEnabled() || (parent = this.f80248f.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f80248f, d(i11, i12));
    }

    public final boolean b(int i11) {
        if (this.f80251i != i11) {
            return false;
        }
        this.f80251i = Integer.MIN_VALUE;
        B(i11, false);
        H(i11, 8);
        return true;
    }

    @Override // androidx.core.view.a
    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view) {
        if (this.f80249g == null) {
            this.f80249g = new c();
        }
        return this.f80249g;
    }

    public final boolean i(@NonNull MotionEvent motionEvent) {
        if (this.f80247e.isEnabled() && this.f80247e.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f80252j == Integer.MIN_VALUE) {
                    return false;
                }
                I(Integer.MIN_VALUE);
                return true;
            }
            int iO = o(motionEvent.getX(), motionEvent.getY());
            I(iO);
            if (iO != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(@androidx.annotation.NonNull android.view.KeyEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L5d
            int r0 = r7.getKeyCode()
            r3 = 61
            r4 = 0
            if (r0 == r3) goto L46
            r3 = 66
            if (r0 == r3) goto L36
            switch(r0) {
                case 19: goto L19;
                case 20: goto L19;
                case 21: goto L19;
                case 22: goto L19;
                case 23: goto L36;
                default: goto L18;
            }
        L18:
            goto L5d
        L19:
            boolean r3 = r7.hasNoModifiers()
            if (r3 == 0) goto L5d
            int r0 = s(r0)
            int r7 = r7.getRepeatCount()
            int r7 = r7 + r2
            r3 = r1
        L29:
            if (r1 >= r7) goto L35
            boolean r5 = r6.t(r0, r4)
            if (r5 == 0) goto L35
            int r1 = r1 + 1
            r3 = r2
            goto L29
        L35:
            return r3
        L36:
            boolean r0 = r7.hasNoModifiers()
            if (r0 == 0) goto L5d
            int r7 = r7.getRepeatCount()
            if (r7 != 0) goto L5d
            r6.c()
            return r2
        L46:
            boolean r0 = r7.hasNoModifiers()
            if (r0 == 0) goto L52
            r7 = 2
            boolean r7 = r6.t(r7, r4)
            return r7
        L52:
            boolean r7 = r7.hasModifiers(r2)
            if (r7 == 0) goto L5d
            boolean r7 = r6.t(r2, r4)
            return r7
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.a.j(android.view.KeyEvent):boolean");
    }

    public final int k() {
        return this.f80250h;
    }

    public final int n() {
        return this.f80251i;
    }

    protected abstract int o(float f11, float f12);

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        x(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        z(accessibilityNodeInfoCompat);
    }

    protected abstract void p(List<Integer> list);

    @NonNull
    AccessibilityNodeInfoCompat u(int i11) {
        return i11 == -1 ? h() : g(i11);
    }

    public final void v(boolean z11, int i11, Rect rect) {
        int i12 = this.f80251i;
        if (i12 != Integer.MIN_VALUE) {
            b(i12);
        }
        if (z11) {
            t(i11, rect);
        }
    }

    protected abstract boolean w(int i11, int i12, Bundle bundle);

    protected abstract void z(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    protected void x(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    protected void y(int i11, @NonNull AccessibilityEvent accessibilityEvent) {
    }
}
