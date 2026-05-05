package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.x;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;

/* JADX INFO: loaded from: classes4.dex */
public class SearchBar extends Toolbar {
    private static final int E2 = xr.k.f88036j;
    private int A2;
    private ActionMenuView B2;
    private ImageButton C2;
    private final AppBarLayout.g D2;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private final TextView f18127h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private final TextView f18128i2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private final FrameLayout f18129j2;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private final int f18130k2;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private boolean f18131l2;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private final ColorStateList f18132m2;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private final boolean f18133n2;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private final boolean f18134o2;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final com.google.android.material.search.a f18135p2;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private final Drawable f18136q2;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private final boolean f18137r2;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private final boolean f18138s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private View f18139t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private Integer f18140u2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private Drawable f18141v2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f18142w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f18143x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private qs.h f18144y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f18145z2;

    class a extends AppBarLayout.g {
        a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.g
        public void a(float f11, int i11, float f12) {
            if (SearchBar.this.f18132m2 != null) {
                SearchBar.this.f18144y2.i0(ColorStateList.valueOf(gs.a.j(SearchBar.this.f18130k2, SearchBar.this.f18132m2.getDefaultColor(), f12)));
            }
        }
    }

    static class b extends u7.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f18148c;

        class a implements Parcelable.ClassLoaderCreator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i11) {
                return new b[i11];
            }
        }

        public b(Parcel parcel) {
            this(parcel, null);
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.f18148c);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18148c = parcel.readString();
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SearchBar(@NonNull Context context) {
        this(context, null);
    }

    private void Q() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists == null || this.f18132m2 == null) {
            return;
        }
        appBarLayoutParentIfExists.c(this.D2);
    }

    private int R(int i11, int i12) {
        return i11 == 0 ? i12 : i11;
    }

    private ActionMenuView S() {
        if (this.B2 == null) {
            this.B2 = x.a(this);
        }
        return this.B2;
    }

    private ImageButton T() {
        if (this.C2 == null) {
            this.C2 = x.d(this);
        }
        return this.C2;
    }

    private void U(qs.l lVar, int i11, float f11, float f12, int i12) {
        qs.h hVar = new qs.h(lVar);
        this.f18144y2 = hVar;
        hVar.W(getContext());
        this.f18144y2.h0(f11);
        if (f12 >= 0.0f) {
            this.f18144y2.s0(f12, i12);
        }
        int iD = gs.a.d(this, h0.a.f33127x);
        this.f18144y2.i0(ColorStateList.valueOf(i11));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iD);
        qs.h hVar2 = this.f18144y2;
        setBackground(new RippleDrawable(colorStateListValueOf, hVar2, hVar2));
    }

    private void V() {
        setNavigationIcon(getNavigationIcon() == null ? this.f18136q2 : getNavigationIcon());
        setNavigationIconDecorative(true);
    }

    private void W(int i11, String str, String str2) {
        if (i11 != -1) {
            androidx.core.widget.m.m(this.f18127h2, i11);
            androidx.core.widget.m.m(this.f18128i2, i11);
        }
        setText(str);
        setHint(str2);
        setTextCentered(this.f18145z2);
    }

    private void X(View view, int i11, int i12, int i13, int i14) {
        if (getLayoutDirection() == 1) {
            view.layout(getMeasuredWidth() - i13, i12, getMeasuredWidth() - i11, i14);
        } else {
            view.layout(i11, i12, i13, i14);
        }
    }

    private void Y() {
        int measuredWidth = (getMeasuredWidth() / 2) - (this.f18129j2.getMeasuredWidth() / 2);
        int measuredWidth2 = this.f18129j2.getMeasuredWidth() + measuredWidth;
        int measuredHeight = (getMeasuredHeight() / 2) - (this.f18129j2.getMeasuredHeight() / 2);
        int measuredHeight2 = this.f18129j2.getMeasuredHeight() + measuredHeight;
        boolean z11 = getLayoutDirection() == 1;
        View viewS = S();
        ImageButton imageButtonT = T();
        int measuredWidth3 = (this.f18129j2.getMeasuredWidth() / 2) - (this.f18127h2.getMeasuredWidth() / 2);
        int measuredWidth4 = this.f18127h2.getMeasuredWidth() + measuredWidth3;
        int i11 = measuredWidth3 + measuredWidth;
        int i12 = measuredWidth4 + measuredWidth;
        View view = z11 ? viewS : imageButtonT;
        if (z11) {
            viewS = imageButtonT;
        }
        int iMax = view != null ? Math.max(view.getRight() - i11, 0) : 0;
        int i13 = i11 + iMax;
        int i14 = i12 + iMax;
        int iMax2 = viewS != null ? Math.max(i14 - viewS.getLeft(), 0) : 0;
        int i15 = i13 - iMax2;
        int i16 = i14 - iMax2;
        int iMax3 = ((iMax - iMax2) + Math.max(Math.max(getPaddingLeft() - i15, getContentInsetLeft() - i15), 0)) - Math.max(Math.max(i16 - (getMeasuredWidth() - getPaddingRight()), i16 - (getMeasuredWidth() - getContentInsetRight())), 0);
        this.f18129j2.layout(measuredWidth + iMax3, measuredHeight, measuredWidth2 + iMax3, measuredHeight2);
    }

    private void Z(View view) {
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i11 = measuredWidth2 + measuredWidth;
        int measuredHeight = view.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        X(view, measuredWidth2, measuredHeight2, i11, measuredHeight2 + measuredHeight);
    }

    private Drawable a0(Drawable drawable) {
        int iD;
        if (!this.f18137r2 || drawable == null) {
            return drawable;
        }
        Integer num = this.f18140u2;
        if (num != null) {
            iD = num.intValue();
        } else {
            iD = gs.a.d(this, drawable == this.f18136q2 ? xr.c.f87844i : xr.c.f87842h);
        }
        Drawable drawableR = f7.a.r(drawable.mutate());
        drawableR.setTint(iD);
        return drawableR;
    }

    private void b0(int i11, int i12) {
        View view = this.f18139t2;
        if (view != null) {
            view.measure(i11, i12);
        }
    }

    private void c0() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists != null) {
            appBarLayoutParentIfExists.w(this.D2);
        }
    }

    private void d0() {
        if (this.f18134o2 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(xr.e.f87918w);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = R(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = R(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = R(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = R(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    private void e0() {
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        boolean z11 = getLayoutDirection() == 1;
        ImageButton imageButtonD = x.d(this);
        int width = (imageButtonD == null || !imageButtonD.isClickable()) ? 0 : z11 ? getWidth() - imageButtonD.getLeft() : imageButtonD.getRight();
        ActionMenuView actionMenuViewA = x.a(this);
        int right = actionMenuViewA != null ? z11 ? actionMenuViewA.getRight() : getWidth() - actionMenuViewA.getLeft() : 0;
        float f11 = -(z11 ? right : width);
        if (!z11) {
            width = right;
        }
        setHandwritingBoundsOffsets(f11, 0.0f, -width, 0.0f);
    }

    private void f0() {
        if (getLayoutParams() instanceof AppBarLayout.e) {
            AppBarLayout.e eVar = (AppBarLayout.e) getLayoutParams();
            if (this.f18143x2) {
                if (eVar.c() == 0) {
                    eVar.g(53);
                }
            } else if (eVar.c() == 53) {
                eVar.g(0);
            }
        }
    }

    private AppBarLayout getAppBarLayoutParentIfExists() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof AppBarLayout) {
                return (AppBarLayout) parent;
            }
        }
        return null;
    }

    private void h0(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", OTUXParamsKeys.OT_UX_TITLE) != null) {
            throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
            throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
        }
    }

    private void setNavigationIconDecorative(boolean z11) {
        ImageButton imageButtonD = x.d(this);
        if (imageButtonD == null) {
            return;
        }
        imageButtonD.setClickable(!z11);
        imageButtonD.setFocusable(!z11);
        Drawable background = imageButtonD.getBackground();
        if (background != null) {
            this.f18141v2 = background;
        }
        imageButtonD.setBackgroundDrawable(z11 ? null : this.f18141v2);
        e0();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (this.f18133n2 && this.f18139t2 == null && !(view instanceof ActionMenuView)) {
            this.f18139t2 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i11, layoutParams);
    }

    public void g0() {
        this.f18135p2.b(this);
    }

    public View getCenterView() {
        return this.f18139t2;
    }

    float getCompatElevation() {
        qs.h hVar = this.f18144y2;
        return hVar != null ? hVar.C() : getElevation();
    }

    public float getCornerSize() {
        return this.f18144y2.P();
    }

    protected int getDefaultMarginVerticalResource() {
        return xr.e.f87919x;
    }

    protected int getDefaultNavigationIconResource() {
        return xr.f.f87925d;
    }

    public CharSequence getHint() {
        return this.f18127h2.getHint();
    }

    public int getMaxWidth() {
        return this.A2;
    }

    int getMenuResId() {
        return this.f18142w2;
    }

    TextView getPlaceholderTextView() {
        return this.f18128i2;
    }

    public int getStrokeColor() {
        return this.f18144y2.L().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f18144y2.N();
    }

    @NonNull
    public CharSequence getText() {
        return this.f18127h2.getText();
    }

    public boolean getTextCentered() {
        return this.f18145z2;
    }

    @NonNull
    public TextView getTextView() {
        return this.f18127h2;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        qs.i.f(this, this.f18144y2);
        d0();
        f0();
        if (this.f18131l2) {
            Q();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c0();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        View view = this.f18139t2;
        if (view != null) {
            Z(view);
        }
        e0();
        if (this.f18127h2 == null || !this.f18145z2) {
            return;
        }
        Y();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13 = this.A2;
        if (i13 >= 0 && i13 < View.MeasureSpec.getSize(i11)) {
            i11 = View.MeasureSpec.makeMeasureSpec(this.A2, View.MeasureSpec.getMode(i11));
        }
        super.onMeasure(i11, i12);
        b0(i11, i12);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.a());
        setText(bVar.f18148c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    protected Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        CharSequence text = getText();
        bVar.f18148c = text == null ? null : text.toString();
        return bVar;
    }

    public void setCenterView(View view) {
        View view2 = this.f18139t2;
        if (view2 != null) {
            removeView(view2);
            this.f18139t2 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z11) {
        this.f18143x2 = z11;
        f0();
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        qs.h hVar = this.f18144y2;
        if (hVar != null) {
            hVar.h0(f11);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f18127h2.setHint(charSequence);
    }

    public void setLiftOnScroll(boolean z11) {
        this.f18131l2 = z11;
        if (z11) {
            Q();
        } else {
            c0();
        }
    }

    public void setMaxWidth(int i11) {
        if (this.A2 != i11) {
            this.A2 = i11;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(a0(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f18138s2) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z11) {
        this.f18135p2.a(z11);
    }

    void setPlaceholderText(String str) {
        this.f18128i2.setText(str);
    }

    public void setStrokeColor(int i11) {
        if (getStrokeColor() != i11) {
            this.f18144y2.u0(ColorStateList.valueOf(i11));
        }
    }

    public void setStrokeWidth(float f11) {
        if (getStrokeWidth() != f11) {
            this.f18144y2.v0(f11);
        }
    }

    public void setText(CharSequence charSequence) {
        this.f18127h2.setText(charSequence);
        this.f18128i2.setText(charSequence);
    }

    public void setTextCentered(boolean z11) {
        this.f18145z2 = z11;
        TextView textView = this.f18127h2;
        if (textView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (z11) {
            layoutParams.gravity = 1;
            this.f18127h2.setGravity(1);
        } else {
            layoutParams.gravity = 0;
            this.f18127h2.setGravity(0);
        }
        this.f18127h2.setLayoutParams(layoutParams);
        this.f18128i2.setLayoutParams(layoutParams);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void x(int i11) {
        super.x(i11);
        this.f18142w2 = i11;
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f18146h;

        public ScrollingViewBehavior() {
            this.f18146h = false;
        }

        private void Y(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        @Override // com.google.android.material.appbar.d
        protected boolean T() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            boolean zL = super.l(coordinatorLayout, view, view2);
            if (!this.f18146h && (view2 instanceof AppBarLayout)) {
                this.f18146h = true;
                Y((AppBarLayout) view2);
            }
            return zL;
        }

        public ScrollingViewBehavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18146h = false;
        }
    }

    public SearchBar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.D);
    }

    public void setHint(int i11) {
        this.f18127h2.setHint(i11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBar(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = E2;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f18142w2 = -1;
        this.D2 = new a();
        Context context2 = getContext();
        h0(attributeSet);
        this.f18136q2 = i0.a.b(context2, getDefaultNavigationIconResource());
        this.f18135p2 = new com.google.android.material.search.a();
        TypedArray typedArrayI = com.google.android.material.internal.w.i(context2, attributeSet, xr.l.f88209p5, i11, i12, new int[0]);
        qs.l lVarM = qs.l.e(context2, attributeSet, i11, i12).m();
        int color = typedArrayI.getColor(xr.l.f88255u5, 0);
        this.f18130k2 = color;
        this.f18132m2 = ns.c.a(context2, typedArrayI, xr.l.B5);
        float dimension = typedArrayI.getDimension(xr.l.f88282x5, 0.0f);
        this.f18134o2 = typedArrayI.getBoolean(xr.l.f88264v5, true);
        this.f18143x2 = typedArrayI.getBoolean(xr.l.f88273w5, true);
        boolean z11 = typedArrayI.getBoolean(xr.l.f88300z5, false);
        this.f18138s2 = typedArrayI.getBoolean(xr.l.f88291y5, false);
        this.f18137r2 = typedArrayI.getBoolean(xr.l.G5, true);
        int i13 = xr.l.C5;
        if (typedArrayI.hasValue(i13)) {
            this.f18140u2 = Integer.valueOf(typedArrayI.getColor(i13, -1));
        }
        int resourceId = typedArrayI.getResourceId(xr.l.f88219q5, -1);
        String string = typedArrayI.getString(xr.l.f88237s5);
        String string2 = typedArrayI.getString(xr.l.f88246t5);
        float dimension2 = typedArrayI.getDimension(xr.l.E5, -1.0f);
        int color2 = typedArrayI.getColor(xr.l.D5, 0);
        this.f18145z2 = typedArrayI.getBoolean(xr.l.F5, false);
        this.f18131l2 = typedArrayI.getBoolean(xr.l.A5, false);
        this.A2 = typedArrayI.getDimensionPixelSize(xr.l.f88228r5, -1);
        typedArrayI.recycle();
        if (!z11) {
            V();
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(xr.i.f88000x, this);
        this.f18133n2 = true;
        this.f18127h2 = (TextView) findViewById(xr.g.K);
        this.f18128i2 = (TextView) findViewById(xr.g.J);
        this.f18129j2 = (FrameLayout) findViewById(xr.g.L);
        setElevation(dimension);
        W(resourceId, string, string2);
        U(lVarM, color, dimension, dimension2, color2);
    }

    public void setText(int i11) {
        this.f18127h2.setText(i11);
        this.f18128i2.setText(i11);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
