package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.h;
import androidx.appcompat.widget.m;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.e;
import com.google.android.material.internal.a0;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import java.util.List;
import n7.g;
import qs.o;
import xr.k;
import yr.i;
import yr.l;

/* JADX INFO: loaded from: classes4.dex */
public class FloatingActionButton extends a0 implements js.a, o, CoordinatorLayout.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f17711r = k.f88032f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f17712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f17713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f17714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PorterDuff.Mode f17715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f17716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f17722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Rect f17723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f17724n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final m f17725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final js.b f17726p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f17727q;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: I */
        public /* bridge */ /* synthetic */ boolean f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            return super.f(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: M */
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            return super.l(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: N */
        public /* bridge */ /* synthetic */ boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i11) {
            return super.p(coordinatorLayout, floatingActionButton, i11);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ void k(@NonNull CoordinatorLayout.f fVar) {
            super.k(fVar);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    class a implements e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f17731a;

        a(b bVar) {
            this.f17731a = bVar;
        }

        @Override // com.google.android.material.floatingactionbutton.e.g
        public void a() {
            this.f17731a.b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.e.g
        public void b() {
            this.f17731a.a(FloatingActionButton.this);
        }
    }

    private class c implements ps.b {
        c() {
        }

        @Override // ps.b
        public void a(int i11, int i12, int i13, int i14) {
            FloatingActionButton.this.f17723m.set(i11, i12, i13, i14);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i11 + floatingActionButton.f17720j, i12 + FloatingActionButton.this.f17720j, i13 + FloatingActionButton.this.f17720j, i14 + FloatingActionButton.this.f17720j);
        }

        @Override // ps.b
        public void b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // ps.b
        public boolean c() {
            return FloatingActionButton.this.f17722l;
        }
    }

    class d<T extends FloatingActionButton> implements e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final l<T> f17734a;

        d(@NonNull l<T> lVar) {
            this.f17734a = lVar;
        }

        @Override // com.google.android.material.floatingactionbutton.e.f
        public void a() {
            this.f17734a.b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.e.f
        public void b() {
            this.f17734a.a(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof d) && ((d) obj).f17734a.equals(this.f17734a);
        }

        public int hashCode() {
            return this.f17734a.hashCode();
        }
    }

    public FloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    private e getImpl() {
        if (this.f17727q == null) {
            this.f17727q = new e(this, new c());
        }
        return this.f17727q;
    }

    private int i(int i11) {
        int i12 = this.f17719i;
        if (i12 != 0) {
            return i12;
        }
        Resources resources = getResources();
        return i11 != -1 ? i11 != 1 ? resources.getDimensionPixelSize(xr.e.f87882d) : resources.getDimensionPixelSize(xr.e.f87880c) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? i(1) : i(0);
    }

    private void j(@NonNull Rect rect) {
        h(rect);
        int i11 = -this.f17727q.x();
        rect.inset(i11, i11);
    }

    private void o(@NonNull Rect rect) {
        int i11 = rect.left;
        Rect rect2 = this.f17723m;
        rect.left = i11 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    private void p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f17714d;
        if (colorStateList == null) {
            f7.a.c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f17715e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(h.e(colorForState, mode));
    }

    private e.g s(b bVar) {
        if (bVar == null) {
            return null;
        }
        return new a(bVar);
    }

    @Override // js.a
    public boolean a() {
        return this.f17726p.c();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
    }

    public void e(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().e(animatorListener);
    }

    public void f(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().f(animatorListener);
    }

    public void g(@NonNull l<? extends FloatingActionButton> lVar) {
        getImpl().g(new d(lVar));
    }

    @Override // android.widget.ImageButton, android.widget.ImageView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "com.google.android.material.floatingactionbutton.FloatingActionButton";
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f17712b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f17713c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().p();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().s();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().u();
    }

    public Drawable getContentBackground() {
        return getImpl().o();
    }

    public int getCustomSize() {
        return this.f17719i;
    }

    public int getExpandedComponentIdHint() {
        return this.f17726p.b();
    }

    public i getHideMotionSpec() {
        return getImpl().r();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f17716f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f17716f;
    }

    @NonNull
    public qs.l getShapeAppearanceModel() {
        return (qs.l) g.g(getImpl().v());
    }

    public i getShowMotionSpec() {
        return getImpl().w();
    }

    public int getSize() {
        return this.f17718h;
    }

    int getSizeDimension() {
        return i(this.f17718h);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f17714d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f17715e;
    }

    public boolean getUseCompatPadding() {
        return this.f17722l;
    }

    public void h(@NonNull Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        o(rect);
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
    }

    public void k(b bVar) {
        l(bVar, true);
    }

    void l(b bVar, boolean z11) {
        getImpl().y(s(bVar), z11);
    }

    public boolean m() {
        return getImpl().B();
    }

    public boolean n() {
        return getImpl().C();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().D();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().F();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        int sizeDimension = getSizeDimension();
        this.f17720j = (sizeDimension - this.f17721k) / 2;
        getImpl().c0();
        int iMin = Math.min(View.resolveSize(sizeDimension, i11), View.resolveSize(sizeDimension, i12));
        Rect rect = this.f17723m;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ss.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ss.a aVar = (ss.a) parcelable;
        super.onRestoreInstanceState(aVar.a());
        this.f17726p.d((Bundle) g.g(aVar.f69375c.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ss.a aVar = new ss.a(parcelableOnSaveInstanceState);
        aVar.f69375c.put("expandableWidgetHelper", this.f17726p.e());
        return aVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            j(this.f17724n);
            if (!this.f17724n.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void q(b bVar) {
        r(bVar, true);
    }

    void r(b bVar, boolean z11) {
        getImpl().a0(s(bVar), z11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f17712b != colorStateList) {
            this.f17712b = colorStateList;
            getImpl().K(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f17713c != mode) {
            this.f17713c = mode;
            getImpl().L(mode);
        }
    }

    public void setCompatElevation(float f11) {
        getImpl().M(f11);
    }

    public void setCompatElevationResource(int i11) {
        setCompatElevation(getResources().getDimension(i11));
    }

    public void setCompatHoveredFocusedTranslationZ(float f11) {
        getImpl().P(f11);
    }

    public void setCompatHoveredFocusedTranslationZResource(int i11) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i11));
    }

    public void setCompatPressedTranslationZ(float f11) {
        getImpl().T(f11);
    }

    public void setCompatPressedTranslationZResource(int i11) {
        setCompatPressedTranslationZ(getResources().getDimension(i11));
    }

    public void setCustomSize(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i11 != this.f17719i) {
            this.f17719i = i11;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        getImpl().d0(f11);
    }

    public void setEnsureMinTouchTargetSize(boolean z11) {
        if (z11 != getImpl().q()) {
            getImpl().N(z11);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i11) {
        this.f17726p.f(i11);
    }

    public void setHideMotionSpec(i iVar) {
        getImpl().O(iVar);
    }

    public void setHideMotionSpecResource(int i11) {
        setHideMotionSpec(i.d(getContext(), i11));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().b0();
            if (this.f17714d != null) {
                p();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        this.f17725o.i(i11);
        p();
    }

    public void setMaxImageSize(int i11) {
        this.f17721k = i11;
        getImpl().R(i11);
    }

    public void setRippleColor(int i11) {
        setRippleColor(ColorStateList.valueOf(i11));
    }

    @Override // android.view.View
    public void setScaleX(float f11) {
        super.setScaleX(f11);
        getImpl().I();
    }

    @Override // android.view.View
    public void setScaleY(float f11) {
        super.setScaleY(f11);
        getImpl().I();
    }

    public void setShadowPaddingEnabled(boolean z11) {
        getImpl().V(z11);
    }

    @Override // qs.o
    public void setShapeAppearanceModel(@NonNull qs.l lVar) {
        getImpl().W(lVar);
    }

    public void setShowMotionSpec(i iVar) {
        getImpl().X(iVar);
    }

    public void setShowMotionSpecResource(int i11) {
        setShowMotionSpec(i.d(getContext(), i11));
    }

    public void setSize(int i11) {
        this.f17719i = 0;
        if (i11 != this.f17718h) {
            this.f17718h = i11;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f17714d != colorStateList) {
            this.f17714d = colorStateList;
            p();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f17715e != mode) {
            this.f17715e = mode;
            p();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f11) {
        super.setTranslationX(f11);
        getImpl().J();
    }

    @Override // android.view.View
    public void setTranslationY(float f11) {
        super.setTranslationY(f11);
        getImpl().J();
    }

    @Override // android.view.View
    public void setTranslationZ(float f11) {
        super.setTranslationZ(f11);
        getImpl().J();
    }

    public void setUseCompatPadding(boolean z11) {
        if (this.f17722l != z11) {
            this.f17722l = z11;
            getImpl().E();
        }
    }

    @Override // com.google.android.material.internal.a0, android.widget.ImageView, android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
    }

    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f17728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f17729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17730c;

        public BaseBehavior() {
            this.f17730c = true;
        }

        private boolean J(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            return (this.f17730c && ((CoordinatorLayout.f) floatingActionButton.getLayoutParams()).e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0) ? false : true;
        }

        private static boolean K(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                return ((CoordinatorLayout.f) layoutParams).f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private void L(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f17723m;
            if (rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
            int i11 = 0;
            int i12 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                i11 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                i11 = -rect.top;
            }
            if (i11 != 0) {
                ViewCompat.T(floatingActionButton, i11);
            }
            if (i12 != 0) {
                ViewCompat.S(floatingActionButton, i12);
            }
        }

        private boolean O(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull FloatingActionButton floatingActionButton) {
            if (J(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f17728a == null) {
                this.f17728a = new Rect();
            }
            Rect rect = this.f17728a;
            com.google.android.material.internal.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.l(this.f17729b, false);
                return true;
            }
            floatingActionButton.r(this.f17729b, false);
            return true;
        }

        private boolean P(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            if (J(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.l(this.f17729b, false);
                return true;
            }
            floatingActionButton.r(this.f17729b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            Rect rect2 = floatingActionButton.f17723m;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                O(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!K(view)) {
                return false;
            }
            P(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i11) {
            List<View> listR = coordinatorLayout.r(floatingActionButton);
            int size = listR.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = listR.get(i12);
                if (!(view instanceof AppBarLayout)) {
                    if (K(view) && P(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (O(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.I(floatingActionButton, i11);
            L(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void k(@NonNull CoordinatorLayout.f fVar) {
            if (fVar.f6269h == 0) {
                fVar.f6269h = 80;
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xr.l.f88186n2);
            this.f17730c = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88196o2, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87857r);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f17716f != colorStateList) {
            this.f17716f = colorStateList;
            getImpl().U(this.f17716f);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = f17711r;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f17723m = new Rect();
        this.f17724n = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayI = w.i(context2, attributeSet, xr.l.X1, i11, i12, new int[0]);
        this.f17712b = ns.c.a(context2, typedArrayI, xr.l.Z1);
        this.f17713c = z.m(typedArrayI.getInt(xr.l.f88056a2, -1), null);
        this.f17716f = ns.c.a(context2, typedArrayI, xr.l.f88156k2);
        this.f17718h = typedArrayI.getInt(xr.l.f88106f2, -1);
        this.f17719i = typedArrayI.getDimensionPixelSize(xr.l.f88096e2, 0);
        this.f17717g = typedArrayI.getDimensionPixelSize(xr.l.f88066b2, 0);
        float dimension = typedArrayI.getDimension(xr.l.f88076c2, 0.0f);
        float dimension2 = typedArrayI.getDimension(xr.l.f88126h2, 0.0f);
        float dimension3 = typedArrayI.getDimension(xr.l.f88146j2, 0.0f);
        this.f17722l = typedArrayI.getBoolean(xr.l.f88176m2, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(xr.e.f87895j0);
        setMaxImageSize(typedArrayI.getDimensionPixelSize(xr.l.f88136i2, 0));
        i iVarC = i.c(context2, typedArrayI, xr.l.f88166l2);
        i iVarC2 = i.c(context2, typedArrayI, xr.l.f88116g2);
        qs.l lVarM = qs.l.g(context2, attributeSet, i11, i12, qs.l.f63658m).m();
        boolean z11 = typedArrayI.getBoolean(xr.l.f88086d2, false);
        setEnabled(typedArrayI.getBoolean(xr.l.Y1, true));
        typedArrayI.recycle();
        m mVar = new m(this);
        this.f17725o = mVar;
        mVar.g(attributeSet, i11);
        this.f17726p = new js.b(this);
        getImpl().W(lVarM);
        getImpl().A(this.f17712b, this.f17713c, this.f17716f, this.f17717g);
        getImpl().S(dimensionPixelSize);
        getImpl().M(dimension);
        getImpl().P(dimension2);
        getImpl().T(dimension3);
        getImpl().X(iVarC);
        getImpl().O(iVarC2);
        getImpl().N(z11);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public static abstract class b {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b(FloatingActionButton floatingActionButton) {
        }
    }
}
