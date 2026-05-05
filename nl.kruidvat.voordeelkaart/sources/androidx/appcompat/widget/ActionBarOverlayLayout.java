package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.j;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements z, androidx.core.view.y, androidx.core.view.z {

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    static final int[] f3176s1 = {h0.a.f33105b, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final WindowInsetsCompat f3177x1 = new WindowInsetsCompat.a().d(e7.d.b(0, 1, 0, 1)).a();

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final Rect f3178y1 = new Rect();

    @NonNull
    private WindowInsetsCompat A;

    @NonNull
    private WindowInsetsCompat B;

    @NonNull
    private WindowInsetsCompat C;

    @NonNull
    private WindowInsetsCompat D;
    private d E;
    private OverScroller F;
    ViewPropertyAnimator H;
    final AnimatorListenerAdapter L;
    private final Runnable M;
    private final Runnable N;
    private final androidx.core.view.a0 Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f3181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarContainer f3182d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final f f3183d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a0 f3184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f3185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f3189j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Rect f3192m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f3193n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f3194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Rect f3195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f3196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f3197r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f3198x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Rect f3199y;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.H = null;
            actionBarOverlayLayout.f3189j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.H = null;
            actionBarOverlayLayout.f3189j = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.t();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.H = actionBarOverlayLayout.f3182d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.L);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.t();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.H = actionBarOverlayLayout.f3182d.animate().translationY(-ActionBarOverlayLayout.this.f3182d.getHeight()).setListener(ActionBarOverlayLayout.this.L);
        }
    }

    public interface d {
        void a();

        void b();

        void c(boolean z11);

        void d();

        void e();

        void onWindowVisibilityChanged(int i11);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i11, int i12) {
            super(i11, i12);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    private static final class f extends View {
        f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context) {
        this(context, null);
    }

    private boolean A(float f11) {
        this.F.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.F.getFinalY() > this.f3182d.getHeight();
    }

    private void l() {
        t();
        this.N.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean o(@androidx.annotation.NonNull android.view.View r3, @androidx.annotation.NonNull android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = r0
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = r0
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = r0
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            return r0
        L35:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.o(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    private boolean p() {
        ViewCompat.g(this.f3183d1, f3177x1, this.f3195p);
        return !this.f3195p.equals(f3178y1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private a0 s(View view) {
        if (view instanceof a0) {
            return (a0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void u(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f3176s1);
        this.f3179a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f3185f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.F = new OverScroller(context);
    }

    private void w() {
        t();
        postDelayed(this.N, 600L);
    }

    private void x() {
        t();
        postDelayed(this.M, 600L);
    }

    private void z() {
        t();
        this.M.run();
    }

    @Override // androidx.appcompat.widget.z
    public boolean a() {
        y();
        return this.f3184e.a();
    }

    @Override // androidx.appcompat.widget.z
    public boolean b() {
        y();
        return this.f3184e.b();
    }

    @Override // androidx.appcompat.widget.z
    public boolean c() {
        y();
        return this.f3184e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.z
    public boolean d() {
        y();
        return this.f3184e.d();
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.f3185f != null) {
            int bottom = this.f3182d.getVisibility() == 0 ? (int) (this.f3182d.getBottom() + this.f3182d.getTranslationY() + 0.5f) : 0;
            this.f3185f.setBounds(0, bottom, getWidth(), this.f3185f.getIntrinsicHeight() + bottom);
            this.f3185f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.z
    public boolean e() {
        y();
        return this.f3184e.e();
    }

    @Override // androidx.appcompat.widget.z
    public void f(int i11) {
        y();
        if (i11 == 2) {
            this.f3184e.m();
        } else if (i11 == 5) {
            this.f3184e.u();
        } else {
            if (i11 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.z
    public void g() {
        y();
        this.f3184e.o();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f3182d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.Q.a();
    }

    public CharSequence getTitle() {
        y();
        return this.f3184e.getTitle();
    }

    @Override // androidx.core.view.y
    public void h(View view, View view2, int i11, int i12) {
        if (i12 == 0) {
            onNestedScrollAccepted(view, view2, i11);
        }
    }

    @Override // androidx.core.view.y
    public void i(View view, int i11) {
        if (i11 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.y
    public void j(View view, int i11, int i12, int[] iArr, int i13) {
        if (i13 == 0) {
            onNestedPreScroll(view, i11, i12, iArr);
        }
    }

    @Override // androidx.core.view.z
    public void k(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        m(view, i11, i12, i13, i14, i15);
    }

    @Override // androidx.core.view.y
    public void m(View view, int i11, int i12, int i13, int i14, int i15) {
        if (i15 == 0) {
            onNestedScroll(view, i11, i12, i13, i14);
        }
    }

    @Override // androidx.core.view.y
    public boolean n(View view, View view2, int i11, int i12) {
        return i12 == 0 && onStartNestedScroll(view, view2, i11);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        y();
        WindowInsetsCompat windowInsetsCompatZ = WindowInsetsCompat.z(windowInsets, this);
        boolean zO = o(this.f3182d, new Rect(windowInsetsCompatZ.j(), windowInsetsCompatZ.l(), windowInsetsCompatZ.k(), windowInsetsCompatZ.i()), true, true, false, true);
        ViewCompat.g(this, windowInsetsCompatZ, this.f3192m);
        Rect rect = this.f3192m;
        WindowInsetsCompat windowInsetsCompatN = windowInsetsCompatZ.n(rect.left, rect.top, rect.right, rect.bottom);
        this.A = windowInsetsCompatN;
        boolean z11 = true;
        if (!this.B.equals(windowInsetsCompatN)) {
            this.B = this.A;
            zO = true;
        }
        if (this.f3193n.equals(this.f3192m)) {
            z11 = zO;
        } else {
            this.f3193n.set(this.f3192m);
        }
        if (z11) {
            requestLayout();
        }
        return windowInsetsCompatZ.a().c().b().x();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        u(getContext());
        ViewCompat.g0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i17 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i16, i17, measuredWidth + i16, measuredHeight + i17);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int measuredHeight;
        y();
        measureChildWithMargins(this.f3182d, i11, 0, i12, 0);
        e eVar = (e) this.f3182d.getLayoutParams();
        int iMax = Math.max(0, this.f3182d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f3182d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f3182d.getMeasuredState());
        boolean z11 = (ViewCompat.J(this) & 256) != 0;
        if (z11) {
            measuredHeight = this.f3179a;
            if (this.f3187h && this.f3182d.getTabContainer() != null) {
                measuredHeight += this.f3179a;
            }
        } else {
            measuredHeight = this.f3182d.getVisibility() != 8 ? this.f3182d.getMeasuredHeight() : 0;
        }
        this.f3194o.set(this.f3192m);
        this.C = this.A;
        if (this.f3186g || z11 || !p()) {
            this.C = new WindowInsetsCompat.a(this.C).d(e7.d.b(this.C.j(), this.C.l() + measuredHeight, this.C.k(), this.C.i())).a();
        } else {
            Rect rect = this.f3194o;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.C = this.C.n(0, measuredHeight, 0, 0);
        }
        o(this.f3181c, this.f3194o, true, true, true, true);
        if (!this.D.equals(this.C)) {
            WindowInsetsCompat windowInsetsCompat = this.C;
            this.D = windowInsetsCompat;
            ViewCompat.h(this.f3181c, windowInsetsCompat);
        }
        measureChildWithMargins(this.f3181c, i11, 0, i12, 0);
        e eVar2 = (e) this.f3181c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f3181c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f3181c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f3181c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i11, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i12, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f11, float f12, boolean z11) {
        if (!this.f3188i || !z11) {
            return false;
        }
        if (A(f12)) {
            l();
        } else {
            z();
        }
        this.f3189j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f11, float f12) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        int i15 = this.f3190k + i12;
        this.f3190k = i15;
        setActionBarHideOffset(i15);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i11) {
        this.Q.b(view, view2, i11);
        this.f3190k = getActionBarHideOffset();
        t();
        d dVar = this.E;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        if ((i11 & 2) == 0 || this.f3182d.getVisibility() != 0) {
            return false;
        }
        return this.f3188i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f3188i && !this.f3189j) {
            if (this.f3190k <= this.f3182d.getHeight()) {
                x();
            } else {
                w();
            }
        }
        d dVar = this.E;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i11) {
        super.onWindowSystemUiVisibilityChanged(i11);
        y();
        int i12 = this.f3191l ^ i11;
        this.f3191l = i11;
        boolean z11 = (i11 & 4) == 0;
        boolean z12 = (i11 & 256) != 0;
        d dVar = this.E;
        if (dVar != null) {
            dVar.c(!z12);
            if (z11 || !z12) {
                this.E.a();
            } else {
                this.E.d();
            }
        }
        if ((i12 & 256) == 0 || this.E == null) {
            return;
        }
        ViewCompat.g0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        this.f3180b = i11;
        d dVar = this.E;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i11) {
        t();
        this.f3182d.setTranslationY(-Math.max(0, Math.min(i11, this.f3182d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.E = dVar;
        if (getWindowToken() != null) {
            this.E.onWindowVisibilityChanged(this.f3180b);
            int i11 = this.f3191l;
            if (i11 != 0) {
                onWindowSystemUiVisibilityChanged(i11);
                ViewCompat.g0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z11) {
        this.f3187h = z11;
    }

    public void setHideOnContentScrollEnabled(boolean z11) {
        if (z11 != this.f3188i) {
            this.f3188i = z11;
            if (z11) {
                return;
            }
            t();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i11) {
        y();
        this.f3184e.setIcon(i11);
    }

    public void setLogo(int i11) {
        y();
        this.f3184e.q(i11);
    }

    @Override // androidx.appcompat.widget.z
    public void setMenu(Menu menu, j.a aVar) {
        y();
        this.f3184e.setMenu(menu, aVar);
    }

    @Override // androidx.appcompat.widget.z
    public void setMenuPrepared() {
        y();
        this.f3184e.setMenuPrepared();
    }

    public void setOverlayMode(boolean z11) {
        this.f3186g = z11;
    }

    @Override // androidx.appcompat.widget.z
    public void setWindowCallback(Window.Callback callback) {
        y();
        this.f3184e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.z
    public void setWindowTitle(CharSequence charSequence) {
        y();
        this.f3184e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void t() {
        removeCallbacks(this.M);
        removeCallbacks(this.N);
        ViewPropertyAnimator viewPropertyAnimator = this.H;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean v() {
        return this.f3186g;
    }

    void y() {
        if (this.f3181c == null) {
            this.f3181c = (ContentFrameLayout) findViewById(h0.f.f33181b);
            this.f3182d = (ActionBarContainer) findViewById(h0.f.f33182c);
            this.f3184e = s(findViewById(h0.f.f33180a));
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3180b = 0;
        this.f3192m = new Rect();
        this.f3193n = new Rect();
        this.f3194o = new Rect();
        this.f3195p = new Rect();
        this.f3196q = new Rect();
        this.f3197r = new Rect();
        this.f3198x = new Rect();
        this.f3199y = new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.f6528b;
        this.A = windowInsetsCompat;
        this.B = windowInsetsCompat;
        this.C = windowInsetsCompat;
        this.D = windowInsetsCompat;
        this.L = new a();
        this.M = new b();
        this.N = new c();
        u(context);
        this.Q = new androidx.core.view.a0(this);
        f fVar = new f(context);
        this.f3183d1 = fVar;
        addView(fVar);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        y();
        this.f3184e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z11) {
    }

    public void setUiOptions(int i11) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
    }
}
