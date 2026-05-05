package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import java.util.Iterator;
import java.util.LinkedHashSet;
import qs.h;
import qs.l;
import qs.o;
import qs.q;
import qs.r;
import x7.f;
import x7.i;
import x7.j;
import xr.k;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButton extends AppCompatButton implements Checkable, o {
    private int A;
    private LinearLayout.LayoutParams B;
    private boolean C;
    private int D;
    private boolean E;
    int F;
    r H;
    int L;
    private float M;
    private float N;
    private i Q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final e f17303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinkedHashSet<b> f17304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f17305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f17306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f17307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f17308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f17309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f17312m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f17315p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f17317r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f17318x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f17319y;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final int[] f17299d1 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static final int[] f17300s1 = {R.attr.state_checked};

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final int f17301x1 = k.f88040n;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final int f17302y1 = xr.c.F;
    private static final f<MaterialButton> W1 = new a("widthIncrease");

    class a extends f<MaterialButton> {
        a(String str) {
            super(str);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(MaterialButton materialButton) {
            return materialButton.getDisplayedWidthIncrease();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(MaterialButton materialButton, float f11) {
            materialButton.setDisplayedWidthIncrease(f11);
        }
    }

    public interface b {
        void a(MaterialButton materialButton, boolean z11);
    }

    interface c {
        void a(MaterialButton materialButton, boolean z11);
    }

    static class d extends u7.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f17320c;

        class a implements Parcelable.ClassLoaderCreator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(@NonNull Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i11) {
                return new d[i11];
            }
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        private void e(@NonNull Parcel parcel) {
            this.f17320c = parcel.readInt() == 1;
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f17320c ? 1 : 0);
        }

        public d(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            e(parcel);
        }
    }

    public MaterialButton(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(MaterialButton materialButton) {
        materialButton.D = materialButton.getOpticalCenterShift();
        materialButton.s();
        materialButton.invalidate();
    }

    public static /* synthetic */ void b(MaterialButton materialButton, float f11) {
        int i11 = (int) (f11 * 0.11f);
        if (materialButton.D != i11) {
            materialButton.D = i11;
            materialButton.s();
            materialButton.invalidate();
        }
    }

    private j e() {
        return ls.j.h(getContext(), xr.c.V, k.f88028b);
    }

    private void f() {
        i iVar = new i(this, W1);
        this.Q = iVar;
        iVar.x(e());
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.M;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        h hVarG;
        if (this.C && this.E && (hVarG = this.f17303d.g()) != null) {
            return (int) (hVarG.B() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i11 = 0; i11 < lineCount; i11++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i11));
        }
        return (int) Math.ceil(fMax);
    }

    private boolean h() {
        int i11 = this.f17316q;
        return i11 == 3 || i11 == 4;
    }

    private boolean i() {
        int i11 = this.f17316q;
        return i11 == 1 || i11 == 2;
    }

    private boolean j() {
        int i11 = this.f17316q;
        return i11 == 16 || i11 == 32;
    }

    private boolean k() {
        return (getParent() instanceof com.google.android.material.button.d) && ((com.google.android.material.button.d) getParent()).getOrientation() == 0;
    }

    private boolean l() {
        return getLayoutDirection() == 1;
    }

    private boolean m() {
        e eVar = this.f17303d;
        return (eVar == null || eVar.q()) ? false : true;
    }

    private void n(boolean z11) {
        if (this.H == null) {
            return;
        }
        if (this.Q == null) {
            f();
        }
        if (this.E) {
            this.Q.t(Math.min(this.L, this.H.e(getDrawableState()).f63753a.a(getWidth())));
            if (z11) {
                this.Q.y();
            }
        }
    }

    private void p() {
        if (i()) {
            setCompoundDrawablesRelative(this.f17308i, null, null, null);
        } else if (h()) {
            setCompoundDrawablesRelative(null, null, this.f17308i, null);
        } else if (j()) {
            setCompoundDrawablesRelative(null, this.f17308i, null, null);
        }
    }

    private void q(boolean z11) {
        Drawable drawable = this.f17308i;
        if (drawable != null) {
            Drawable drawableMutate = f7.a.r(drawable).mutate();
            this.f17308i = drawableMutate;
            drawableMutate.setTintList(this.f17307h);
            PorterDuff.Mode mode = this.f17306g;
            if (mode != null) {
                this.f17308i.setTintMode(mode);
            }
            int intrinsicWidth = this.f17310k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f17308i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f17310k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f17308i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f17308i;
            int i11 = this.f17311l;
            int i12 = this.f17312m;
            drawable2.setBounds(i11, i12, intrinsicWidth + i11, intrinsicHeight + i12);
            this.f17308i.setVisible(true, z11);
        }
        if (z11) {
            p();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((!i() || drawable3 == this.f17308i) && ((!h() || drawable5 == this.f17308i) && (!j() || drawable4 == this.f17308i))) {
            return;
        }
        p();
    }

    private void r(int i11, int i12) {
        if (this.f17308i == null || getLayout() == null) {
            return;
        }
        if (!i() && !h()) {
            if (j()) {
                this.f17311l = 0;
                if (this.f17316q == 16) {
                    this.f17312m = 0;
                    q(false);
                    return;
                }
                int intrinsicHeight = this.f17310k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f17308i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i12 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f17313n) - getPaddingBottom()) / 2);
                if (this.f17312m != iMax) {
                    this.f17312m = iMax;
                    q(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f17312m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i13 = this.f17316q;
        if (i13 == 1 || i13 == 3 || ((i13 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i13 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f17311l = 0;
            q(false);
            return;
        }
        int intrinsicWidth = this.f17310k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f17308i.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i11 - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - this.f17313n) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (l() != (this.f17316q == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f17311l != textLayoutWidth) {
            this.f17311l = textLayoutWidth;
            q(false);
        }
    }

    private void s() {
        int i11 = (int) (this.M - this.N);
        int i12 = (i11 / 2) + this.D;
        getLayoutParams().width = (int) (this.f17318x + i11);
        setPaddingRelative(this.f17319y + i12, getPaddingTop(), (this.A + i11) - i12, getPaddingBottom());
    }

    private void setCheckedInternal(boolean z11) {
        if (!g() || this.f17314o == z11) {
            return;
        }
        this.f17314o = z11;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            ((MaterialButtonToggleGroup) getParent()).x(this, this.f17314o);
        }
        if (this.f17315p) {
            return;
        }
        this.f17315p = true;
        Iterator<b> it = this.f17304e.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f17314o);
        }
        this.f17315p = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f11) {
        if (this.M != f11) {
            this.M = f11;
            s();
            invalidate();
            if (getParent() instanceof com.google.android.material.button.d) {
                ((com.google.android.material.button.d) getParent()).k(this, (int) this.M);
            }
        }
    }

    public boolean g() {
        e eVar = this.f17303d;
        return eVar != null && eVar.r();
    }

    @NonNull
    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f17309j)) {
            return (g() ? CompoundButton.class : Button.class).getName();
        }
        return this.f17309j;
    }

    int getAllowedWidthDecrease() {
        return this.F;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m()) {
            return this.f17303d.b();
        }
        return 0;
    }

    public j getCornerSpringForce() {
        return this.f17303d.c();
    }

    public Drawable getIcon() {
        return this.f17308i;
    }

    public int getIconGravity() {
        return this.f17316q;
    }

    public int getIconPadding() {
        return this.f17313n;
    }

    public int getIconSize() {
        return this.f17310k;
    }

    public ColorStateList getIconTint() {
        return this.f17307h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f17306g;
    }

    public int getInsetBottom() {
        return this.f17303d.d();
    }

    public int getInsetTop() {
        return this.f17303d.e();
    }

    public ColorStateList getRippleColor() {
        if (m()) {
            return this.f17303d.i();
        }
        return null;
    }

    @NonNull
    public l getShapeAppearanceModel() {
        if (m()) {
            return this.f17303d.j();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public q getStateListShapeAppearanceModel() {
        if (m()) {
            return this.f17303d.k();
        }
        throw new IllegalStateException("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m()) {
            return this.f17303d.l();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m()) {
            return this.f17303d.m();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return m() ? this.f17303d.n() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m() ? this.f17303d.o() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f17314o;
    }

    void o() {
        LinearLayout.LayoutParams layoutParams = this.B;
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
            this.B = null;
            this.f17318x = -1.0f;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m()) {
            qs.i.f(this, this.f17303d.g());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f17299d1);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f17300s1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(g());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        super.onLayout(z11, i11, i12, i13, i14);
        r(getMeasuredWidth(), getMeasuredHeight());
        int i16 = getResources().getConfiguration().orientation;
        if (this.f17317r != i16) {
            this.f17317r = i16;
            this.f17318x = -1.0f;
        }
        if (this.f17318x == -1.0f) {
            this.f17318x = getMeasuredWidth();
            if (this.B == null && (getParent() instanceof com.google.android.material.button.d) && ((com.google.android.material.button.d) getParent()).getButtonSizeChange() != null) {
                this.B = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.B);
                layoutParams.width = (int) this.f17318x;
                setLayoutParams(layoutParams);
            }
        }
        if (this.F == -1) {
            if (this.f17308i == null) {
                i15 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.f17310k;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.f17308i.getIntrinsicWidth();
                }
                i15 = iconPadding + intrinsicWidth;
            }
            this.F = (getMeasuredWidth() - getTextLayoutWidth()) - i15;
        }
        if (this.f17319y == -1) {
            this.f17319y = getPaddingStart();
        }
        if (this.A == -1) {
            this.A = getPaddingEnd();
        }
        this.E = k();
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.a());
        setChecked(dVar.f17320c);
    }

    @Override // android.widget.TextView, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f17320c = this.f17314o;
        return dVar;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        r(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (isEnabled() && this.f17303d.s()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f17308i != null) {
            if (this.f17308i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f17309j = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        if (m()) {
            this.f17303d.u(i11);
        } else {
            super.setBackgroundColor(i11);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!m()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f17303d.v();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i11) {
        setBackgroundDrawable(i11 != 0 ? i0.a.b(getContext(), i11) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z11) {
        if (m()) {
            this.f17303d.w(z11);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        setCheckedInternal(z11);
    }

    public void setCornerRadius(int i11) {
        if (m()) {
            this.f17303d.x(i11);
        }
    }

    public void setCornerRadiusResource(int i11) {
        if (m()) {
            setCornerRadius(getResources().getDimensionPixelSize(i11));
        }
    }

    public void setCornerSpringForce(@NonNull j jVar) {
        this.f17303d.z(jVar);
    }

    void setDisplayedWidthDecrease(int i11) {
        this.N = Math.min(i11, this.F);
        s();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        if (m()) {
            this.f17303d.g().h0(f11);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f17308i != drawable) {
            this.f17308i = drawable;
            q(true);
            r(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i11) {
        if (this.f17316q != i11) {
            this.f17316q = i11;
            r(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i11) {
        if (this.f17313n != i11) {
            this.f17313n = i11;
            setCompoundDrawablePadding(i11);
        }
    }

    public void setIconResource(int i11) {
        setIcon(i11 != 0 ? i0.a.b(getContext(), i11) : null);
    }

    public void setIconSize(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f17310k != i11) {
            this.f17310k = i11;
            q(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f17307h != colorStateList) {
            this.f17307h = colorStateList;
            q(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f17306g != mode) {
            this.f17306g = mode;
            q(false);
        }
    }

    public void setIconTintResource(int i11) {
        setIconTint(i0.a.a(getContext(), i11));
    }

    public void setInsetBottom(int i11) {
        this.f17303d.A(i11);
    }

    public void setInsetTop(int i11) {
        this.f17303d.B(i11);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(c cVar) {
        this.f17305f = cVar;
    }

    public void setOpticalCenterEnabled(boolean z11) {
        if (this.C != z11) {
            this.C = z11;
            if (z11) {
                this.f17303d.y(new h.d() { // from class: com.google.android.material.button.a
                    @Override // qs.h.d
                    public final void a(float f11) {
                        MaterialButton.b(this.f17329a, f11);
                    }
                });
            } else {
                this.f17303d.y(null);
            }
            post(new Runnable() { // from class: com.google.android.material.button.b
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialButton.a(this.f17330a);
                }
            });
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z11) {
        c cVar = this.f17305f;
        if (cVar != null) {
            cVar.a(this, z11);
        }
        super.setPressed(z11);
        n(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m()) {
            this.f17303d.C(colorStateList);
        }
    }

    public void setRippleColorResource(int i11) {
        if (m()) {
            setRippleColor(i0.a.a(getContext(), i11));
        }
    }

    @Override // qs.o
    public void setShapeAppearanceModel(@NonNull l lVar) {
        if (!m()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f17303d.D(lVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z11) {
        if (m()) {
            this.f17303d.E(z11);
        }
    }

    void setSizeChange(@NonNull r rVar) {
        if (this.H != rVar) {
            this.H = rVar;
            n(true);
        }
    }

    public void setStateListShapeAppearanceModel(@NonNull q qVar) {
        if (!m()) {
            throw new IllegalStateException("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        if (this.f17303d.c() == null && qVar.f()) {
            this.f17303d.z(e());
        }
        this.f17303d.F(qVar);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m()) {
            this.f17303d.G(colorStateList);
        }
    }

    public void setStrokeColorResource(int i11) {
        if (m()) {
            setStrokeColor(i0.a.a(getContext(), i11));
        }
    }

    public void setStrokeWidth(int i11) {
        if (m()) {
            this.f17303d.H(i11);
        }
    }

    public void setStrokeWidthResource(int i11) {
        if (m()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i11));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m()) {
            this.f17303d.I(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m()) {
            this.f17303d.J(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i11) {
        super.setTextAlignment(i11);
        r(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z11) {
        this.f17303d.K(z11);
    }

    @Override // android.widget.TextView
    public void setWidth(int i11) {
        this.f17318x = -1.0f;
        super.setWidth(i11);
    }

    void setWidthChangeMax(int i11) {
        if (this.L != i11) {
            this.L = i11;
            n(true);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f17314o);
    }

    public MaterialButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87863x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@NonNull Context context, AttributeSet attributeSet, int i11) {
        l lVarM;
        int i12 = f17301x1;
        super(ts.a.e(context, attributeSet, i11, i12, new int[]{f17302y1}), attributeSet, i11);
        this.f17304e = new LinkedHashSet<>();
        this.f17314o = false;
        this.f17315p = false;
        this.f17317r = -1;
        this.f17318x = -1.0f;
        this.f17319y = -1;
        this.A = -1;
        this.F = -1;
        Context context2 = getContext();
        TypedArray typedArrayI = w.i(context2, attributeSet, xr.l.X2, i11, i12, new int[0]);
        this.f17313n = typedArrayI.getDimensionPixelSize(xr.l.f88167l3, 0);
        this.f17306g = z.m(typedArrayI.getInt(xr.l.f88197o3, -1), PorterDuff.Mode.SRC_IN);
        this.f17307h = ns.c.a(getContext(), typedArrayI, xr.l.f88187n3);
        this.f17308i = ns.c.d(getContext(), typedArrayI, xr.l.f88147j3);
        this.f17316q = typedArrayI.getInteger(xr.l.f88157k3, 1);
        this.f17310k = typedArrayI.getDimensionPixelSize(xr.l.f88177m3, 0);
        q qVarB = q.b(context2, typedArrayI, xr.l.f88226r3);
        if (qVarB != null) {
            lVarM = qVarB.c(true);
        } else {
            lVarM = l.e(context2, attributeSet, i11, i12).m();
        }
        boolean z11 = typedArrayI.getBoolean(xr.l.f88207p3, false);
        e eVar = new e(this, lVarM);
        this.f17303d = eVar;
        eVar.t(typedArrayI);
        setCheckedInternal(typedArrayI.getBoolean(xr.l.Z2, false));
        if (qVarB != null) {
            eVar.z(e());
            eVar.F(qVarB);
        }
        setOpticalCenterEnabled(z11);
        typedArrayI.recycle();
        setCompoundDrawablePadding(this.f17313n);
        q(this.f17308i != null);
    }
}
