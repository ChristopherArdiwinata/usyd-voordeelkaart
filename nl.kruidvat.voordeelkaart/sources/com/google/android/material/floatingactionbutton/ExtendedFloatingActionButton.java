package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.w;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final int f17672p2 = xr.k.f88047u;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    static final Property<View, Float> f17673q2 = new f(Float.class, OTUXParamsKeys.OT_UX_WIDTH);

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    static final Property<View, Float> f17674r2 = new g(Float.class, OTUXParamsKeys.OT_UX_HEIGHT);

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    static final Property<View, Float> f17675s2 = new h(Float.class, "paddingStart");

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    static final Property<View, Float> f17676t2 = new i(Float.class, "paddingEnd");
    private int X1;
    private boolean Y1;
    private final com.google.android.material.floatingactionbutton.a Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    @NonNull
    private final com.google.android.material.floatingactionbutton.f f17677a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NonNull
    private final com.google.android.material.floatingactionbutton.f f17678b2;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private final com.google.android.material.floatingactionbutton.f f17679c2;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private final com.google.android.material.floatingactionbutton.f f17680d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private final int f17681e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private int f17682f2;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private int f17683g2;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    @NonNull
    private final CoordinatorLayout.c<ExtendedFloatingActionButton> f17684h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private boolean f17685i2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private boolean f17686j2;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private boolean f17687k2;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    @NonNull
    protected ColorStateList f17688l2;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private int f17689m2;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private int f17690n2;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private final int f17691o2;

    class a implements n {
        a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams a() {
            return new ViewGroup.LayoutParams(c(), b());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int b() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int c() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }
    }

    class b implements n {
        b() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams a() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int b() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int c() {
            return ((ExtendedFloatingActionButton.this.getMeasuredWidth() - ExtendedFloatingActionButton.this.getPaddingStart()) - ExtendedFloatingActionButton.this.getPaddingEnd()) + ExtendedFloatingActionButton.this.f17682f2 + ExtendedFloatingActionButton.this.f17683g2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f17683g2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f17682f2;
        }
    }

    class c implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f17697a;

        c(n nVar) {
            this.f17697a = nVar;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams a() {
            return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.f17690n2 == 0 ? -2 : ExtendedFloatingActionButton.this.f17690n2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int b() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (ExtendedFloatingActionButton.this.f17690n2 != -1) {
                return (ExtendedFloatingActionButton.this.f17690n2 == 0 || ExtendedFloatingActionButton.this.f17690n2 == -2) ? this.f17697a.b() : ExtendedFloatingActionButton.this.f17690n2;
            }
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f17697a.b();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.height != -2) {
                return (view.getHeight() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingTop() + view.getPaddingBottom());
            }
            return this.f17697a.b();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int c() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f17697a.c();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.width != -2) {
                return (view.getWidth() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingLeft() + view.getPaddingRight());
            }
            return this.f17697a.c();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f17683g2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f17682f2;
        }
    }

    class d implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f17699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f17700b;

        d(n nVar, n nVar2) {
            this.f17699a = nVar;
            this.f17700b = nVar2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams a() {
            return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.f17689m2 == 0 ? -2 : ExtendedFloatingActionButton.this.f17689m2, ExtendedFloatingActionButton.this.f17690n2 != 0 ? ExtendedFloatingActionButton.this.f17690n2 : -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int b() {
            return ExtendedFloatingActionButton.this.f17690n2 == -1 ? this.f17699a.b() : (ExtendedFloatingActionButton.this.f17690n2 == 0 || ExtendedFloatingActionButton.this.f17690n2 == -2) ? this.f17700b.b() : ExtendedFloatingActionButton.this.f17690n2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int c() {
            return ExtendedFloatingActionButton.this.f17689m2 == -1 ? this.f17699a.c() : (ExtendedFloatingActionButton.this.f17689m2 == 0 || ExtendedFloatingActionButton.this.f17689m2 == -2) ? this.f17700b.c() : ExtendedFloatingActionButton.this.f17689m2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f17683g2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f17682f2;
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f17702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.floatingactionbutton.f f17703b;

        e(com.google.android.material.floatingactionbutton.f fVar, l lVar) {
            this.f17703b = fVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f17702a = true;
            this.f17703b.k();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f17703b.m();
            if (this.f17702a) {
                return;
            }
            this.f17703b.o(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f17703b.onAnimationStart(animator);
            this.f17702a = false;
        }
    }

    class f extends Property<View, Float> {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f11) {
            view.getLayoutParams().width = f11.intValue();
            view.requestLayout();
        }
    }

    class g extends Property<View, Float> {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f11) {
            view.getLayoutParams().height = f11.intValue();
            view.requestLayout();
        }
    }

    class h extends Property<View, Float> {
        h(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getPaddingStart());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f11) {
            view.setPaddingRelative(f11.intValue(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
        }
    }

    class i extends Property<View, Float> {
        i(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getPaddingEnd());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f11) {
            view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), f11.intValue(), view.getPaddingBottom());
        }
    }

    public static abstract class l {
    }

    interface n {
        ViewGroup.LayoutParams a();

        int b();

        int c();

        int getPaddingEnd();

        int getPaddingStart();
    }

    public ExtendedFloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    private n G(int i11) {
        b bVar = new b();
        c cVar = new c(bVar);
        return i11 != 1 ? i11 != 2 ? new d(cVar, bVar) : cVar : bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H() {
        return getVisibility() == 0 ? this.X1 == 1 : this.X1 != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I() {
        return getVisibility() != 0 ? this.X1 == 2 : this.X1 != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(int i11, l lVar) {
        com.google.android.material.floatingactionbutton.f fVar;
        if (i11 == 0) {
            fVar = this.f17679c2;
        } else if (i11 == 1) {
            fVar = this.f17680d2;
        } else if (i11 == 2) {
            fVar = this.f17677a2;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("Unknown strategy type: " + i11);
            }
            fVar = this.f17678b2;
        }
        if (fVar.j()) {
            return;
        }
        if (!L()) {
            fVar.h();
            fVar.o(lVar);
            return;
        }
        if (i11 == 2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                this.f17689m2 = layoutParams.width;
                this.f17690n2 = layoutParams.height;
            } else {
                this.f17689m2 = getWidth();
                this.f17690n2 = getHeight();
            }
        }
        measure(0, 0);
        AnimatorSet animatorSetN = fVar.n();
        animatorSetN.addListener(new e(fVar, lVar));
        Iterator<Animator.AnimatorListener> it = fVar.f().iterator();
        while (it.hasNext()) {
            animatorSetN.addListener(it.next());
        }
        animatorSetN.start();
    }

    private void K() {
        this.f17688l2 = getTextColors();
    }

    private boolean L() {
        if (this.Y1) {
            return (isLaidOut() || (!I() && this.f17687k2)) && !isInEditMode();
        }
        return false;
    }

    protected void M(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "com.google.android.material.floatingactionbutton.FloatingActionButton";
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<ExtendedFloatingActionButton> getBehavior() {
        return this.f17684h2;
    }

    int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    int getCollapsedSize() {
        int i11 = this.f17681e2;
        return i11 < 0 ? (Math.min(getPaddingStart(), getPaddingEnd()) * 2) + getIconSize() : i11;
    }

    public yr.i getExtendMotionSpec() {
        return this.f17678b2.i();
    }

    public yr.i getHideMotionSpec() {
        return this.f17680d2.i();
    }

    public yr.i getShowMotionSpec() {
        return this.f17679c2.i();
    }

    public yr.i getShrinkMotionSpec() {
        return this.f17677a2.i();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f17685i2 && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f17685i2 = false;
            this.f17677a2.h();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z11) {
        this.f17687k2 = z11;
    }

    public void setAnimationEnabled(boolean z11) {
        this.Y1 = z11;
    }

    public void setExtendMotionSpec(yr.i iVar) {
        this.f17678b2.g(iVar);
    }

    public void setExtendMotionSpecResource(int i11) {
        setExtendMotionSpec(yr.i.d(getContext(), i11));
    }

    public void setExtended(boolean z11) {
        if (this.f17685i2 == z11) {
            return;
        }
        com.google.android.material.floatingactionbutton.f fVar = z11 ? this.f17678b2 : this.f17677a2;
        if (fVar.j()) {
            return;
        }
        fVar.h();
    }

    public void setHideMotionSpec(yr.i iVar) {
        this.f17680d2.g(iVar);
    }

    public void setHideMotionSpecResource(int i11) {
        setHideMotionSpec(yr.i.d(getContext(), i11));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        super.setPadding(i11, i12, i13, i14);
        if (!this.f17685i2 || this.f17686j2) {
            return;
        }
        this.f17682f2 = getPaddingStart();
        this.f17683g2 = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i11, int i12, int i13, int i14) {
        super.setPaddingRelative(i11, i12, i13, i14);
        if (!this.f17685i2 || this.f17686j2) {
            return;
        }
        this.f17682f2 = i11;
        this.f17683g2 = i13;
    }

    public void setShowMotionSpec(yr.i iVar) {
        this.f17679c2.g(iVar);
    }

    public void setShowMotionSpecResource(int i11) {
        setShowMotionSpec(yr.i.d(getContext(), i11));
    }

    public void setShrinkMotionSpec(yr.i iVar) {
        this.f17677a2.g(iVar);
    }

    public void setShrinkMotionSpecResource(int i11) {
        setShrinkMotionSpec(yr.i.d(getContext(), i11));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i11) {
        super.setTextColor(i11);
        K();
    }

    public ExtendedFloatingActionButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87856q);
    }

    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f17692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f17693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17694c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f17693b = false;
            this.f17694c = true;
        }

        private static boolean K(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                return ((CoordinatorLayout.f) layoutParams).f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private boolean N(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f17693b || this.f17694c) && ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams()).e() == view.getId();
        }

        private boolean P(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!N(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f17692a == null) {
                this.f17692a = new Rect();
            }
            Rect rect = this.f17692a;
            com.google.android.material.internal.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                O(extendedFloatingActionButton);
                return true;
            }
            I(extendedFloatingActionButton);
            return true;
        }

        private boolean Q(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!N(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                O(extendedFloatingActionButton);
                return true;
            }
            I(extendedFloatingActionButton);
            return true;
        }

        protected void I(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.J(this.f17694c ? 3 : 0, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public boolean f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, @NonNull Rect rect) {
            return super.f(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                P(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!K(view)) {
                return false;
            }
            Q(view, extendedFloatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, int i11) {
            List<View> listR = coordinatorLayout.r(extendedFloatingActionButton);
            int size = listR.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = listR.get(i12);
                if (!(view instanceof AppBarLayout)) {
                    if (K(view) && Q(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (P(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.I(extendedFloatingActionButton, i11);
            return true;
        }

        protected void O(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.J(this.f17694c ? 2 : 1, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void k(@NonNull CoordinatorLayout.f fVar) {
            if (fVar.f6269h == 0) {
                fVar.f6269h = 80;
            }
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xr.l.U1);
            this.f17693b = typedArrayObtainStyledAttributes.getBoolean(xr.l.V1, false);
            this.f17694c = typedArrayObtainStyledAttributes.getBoolean(xr.l.W1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = f17672p2;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.X1 = 0;
        this.Y1 = true;
        com.google.android.material.floatingactionbutton.a aVar = new com.google.android.material.floatingactionbutton.a();
        this.Z1 = aVar;
        m mVar = new m(aVar);
        this.f17679c2 = mVar;
        k kVar = new k(aVar);
        this.f17680d2 = kVar;
        this.f17685i2 = true;
        this.f17686j2 = false;
        this.f17687k2 = false;
        Context context2 = getContext();
        this.f17684h2 = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayI = w.i(context2, attributeSet, xr.l.N1, i11, i12, new int[0]);
        yr.i iVarC = yr.i.c(context2, typedArrayI, xr.l.S1);
        yr.i iVarC2 = yr.i.c(context2, typedArrayI, xr.l.R1);
        yr.i iVarC3 = yr.i.c(context2, typedArrayI, xr.l.P1);
        yr.i iVarC4 = yr.i.c(context2, typedArrayI, xr.l.T1);
        this.f17681e2 = typedArrayI.getDimensionPixelSize(xr.l.O1, -1);
        int i13 = typedArrayI.getInt(xr.l.Q1, 1);
        this.f17691o2 = i13;
        this.f17682f2 = getPaddingStart();
        this.f17683g2 = getPaddingEnd();
        com.google.android.material.floatingactionbutton.a aVar2 = new com.google.android.material.floatingactionbutton.a();
        j jVar = new j(aVar2, G(i13), true);
        this.f17678b2 = jVar;
        j jVar2 = new j(aVar2, new a(), false);
        this.f17677a2 = jVar2;
        mVar.g(iVarC);
        kVar.g(iVarC2);
        jVar.g(iVarC3);
        jVar2.g(iVarC4);
        typedArrayI.recycle();
        setShapeAppearanceModel(qs.l.g(context2, attributeSet, i11, i12, qs.l.f63658m).m());
        K();
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        K();
    }

    class j extends com.google.android.material.floatingactionbutton.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final n f17705g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f17706h;

        j(com.google.android.material.floatingactionbutton.a aVar, n nVar, boolean z11) {
            super(ExtendedFloatingActionButton.this, aVar);
            this.f17705g = nVar;
            this.f17706h = z11;
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void h() {
            ExtendedFloatingActionButton.this.f17685i2 = this.f17706h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!this.f17706h) {
                ExtendedFloatingActionButton.this.f17689m2 = layoutParams.width;
                ExtendedFloatingActionButton.this.f17690n2 = layoutParams.height;
            }
            layoutParams.width = this.f17705g.a().width;
            layoutParams.height = this.f17705g.a().height;
            if (this.f17706h) {
                ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
                extendedFloatingActionButton.M(extendedFloatingActionButton.f17688l2);
            } else if (ExtendedFloatingActionButton.this.getText() != null && ExtendedFloatingActionButton.this.getText() != "") {
                ExtendedFloatingActionButton.this.M(ColorStateList.valueOf(0));
            }
            ExtendedFloatingActionButton.this.setPaddingRelative(this.f17705g.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f17705g.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public boolean j() {
            return this.f17706h == ExtendedFloatingActionButton.this.f17685i2 || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public int l() {
            return this.f17706h ? xr.b.f87821b : xr.b.f87820a;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void m() {
            super.m();
            ExtendedFloatingActionButton.this.f17686j2 = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f17705g.a().width;
            layoutParams.height = this.f17705g.a().height;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        @NonNull
        public AnimatorSet n() {
            yr.i iVarC = c();
            if (iVarC.j(OTUXParamsKeys.OT_UX_WIDTH)) {
                PropertyValuesHolder[] propertyValuesHolderArrG = iVarC.g(OTUXParamsKeys.OT_UX_WIDTH);
                propertyValuesHolderArrG[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f17705g.c());
                iVarC.l(OTUXParamsKeys.OT_UX_WIDTH, propertyValuesHolderArrG);
            }
            if (iVarC.j(OTUXParamsKeys.OT_UX_HEIGHT)) {
                PropertyValuesHolder[] propertyValuesHolderArrG2 = iVarC.g(OTUXParamsKeys.OT_UX_HEIGHT);
                propertyValuesHolderArrG2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f17705g.b());
                iVarC.l(OTUXParamsKeys.OT_UX_HEIGHT, propertyValuesHolderArrG2);
            }
            if (iVarC.j("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrG3 = iVarC.g("paddingStart");
                propertyValuesHolderArrG3[0].setFloatValues(ExtendedFloatingActionButton.this.getPaddingStart(), this.f17705g.getPaddingStart());
                iVarC.l("paddingStart", propertyValuesHolderArrG3);
            }
            if (iVarC.j("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrG4 = iVarC.g("paddingEnd");
                propertyValuesHolderArrG4[0].setFloatValues(ExtendedFloatingActionButton.this.getPaddingEnd(), this.f17705g.getPaddingEnd());
                iVarC.l("paddingEnd", propertyValuesHolderArrG4);
            }
            if (iVarC.j("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrG5 = iVarC.g("labelOpacity");
                boolean z11 = this.f17706h;
                propertyValuesHolderArrG5[0].setFloatValues(z11 ? 0.0f : 1.0f, z11 ? 1.0f : 0.0f);
                iVarC.l("labelOpacity", propertyValuesHolderArrG5);
            }
            return super.b(iVarC);
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.f17685i2 = this.f17706h;
            ExtendedFloatingActionButton.this.f17686j2 = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void o(l lVar) {
        }
    }

    class k extends com.google.android.material.floatingactionbutton.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f17708g;

        public k(com.google.android.material.floatingactionbutton.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void h() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public boolean j() {
            return ExtendedFloatingActionButton.this.H();
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void k() {
            super.k();
            this.f17708g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public int l() {
            return xr.b.f87822c;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void m() {
            super.m();
            ExtendedFloatingActionButton.this.X1 = 0;
            if (this.f17708g) {
                return;
            }
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f17708g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.X1 = 1;
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void o(l lVar) {
        }
    }

    class m extends com.google.android.material.floatingactionbutton.b {
        public m(com.google.android.material.floatingactionbutton.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void h() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public boolean j() {
            return ExtendedFloatingActionButton.this.I();
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public int l() {
            return xr.b.f87823d;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void m() {
            super.m();
            ExtendedFloatingActionButton.this.X1 = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.X1 = 2;
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void o(l lVar) {
        }
    }
}
