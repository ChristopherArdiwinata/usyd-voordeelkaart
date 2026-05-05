package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.adjust.sdk.network.ErrorCodes;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.a;
import com.google.android.material.internal.l;
import com.google.android.material.internal.w;
import java.util.List;
import ns.d;
import ns.f;
import qs.o;
import xr.j;
import xr.k;
import yr.i;

/* JADX INFO: loaded from: classes4.dex */
public class Chip extends AppCompatCheckBox implements a.InterfaceC0252a, o, l<Chip> {
    private static final int D = k.f88043q;
    private static final Rect E = new Rect();
    private static final int[] F = {R.attr.state_selected};
    private static final int[] H = {R.attr.state_checkable};
    private final Rect A;
    private final RectF B;
    private final f C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.material.chip.a f17461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InsetDrawable f17462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RippleDrawable f17463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View.OnClickListener f17464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l.a<Chip> f17466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f17467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17471o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f17472p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17473q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f17474r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final c f17475x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17476y;

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, @NonNull Outline outline) {
            if (Chip.this.f17461e != null) {
                Chip.this.f17461e.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    private class c extends v7.a {
        c(Chip chip) {
            super(chip);
        }

        @Override // v7.a
        protected void A(int i11, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i11 != 1) {
                accessibilityNodeInfoCompat.x0("");
                accessibilityNodeInfoCompat.p0(Chip.E);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfoCompat.x0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                accessibilityNodeInfoCompat.x0(Chip.this.getContext().getString(j.f88012k, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            accessibilityNodeInfoCompat.p0(Chip.this.getCloseIconTouchBoundsInt());
            accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f6578i);
            accessibilityNodeInfoCompat.C0(Chip.this.isEnabled());
            accessibilityNodeInfoCompat.t0(Button.class.getName());
        }

        @Override // v7.a
        protected void B(int i11, boolean z11) {
            if (i11 == 1) {
                Chip.this.f17470n = z11;
            }
            if (Chip.this.f17461e.P1(Chip.this.f17470n)) {
                Chip.this.refreshDrawableState();
            }
        }

        @Override // v7.a
        protected int o(float f11, float f12) {
            return (Chip.this.n() && Chip.this.getCloseIconTouchBounds().contains(f11, f12)) ? 1 : 0;
        }

        @Override // v7.a
        protected void p(@NonNull List<Integer> list) {
            list.add(0);
            if (Chip.this.n() && Chip.this.s() && Chip.this.f17464h != null) {
                list.add(1);
            }
        }

        @Override // v7.a
        protected boolean w(int i11, int i12, Bundle bundle) {
            if (i12 != 16) {
                return false;
            }
            if (i11 == 0) {
                return Chip.this.performClick();
            }
            if (i11 == 1) {
                return Chip.this.t();
            }
            return false;
        }

        @Override // v7.a
        protected void z(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.r0(Chip.this.r());
            accessibilityNodeInfoCompat.u0(Chip.this.isClickable());
            accessibilityNodeInfoCompat.t0(Chip.this.getAccessibilityClassName());
            accessibilityNodeInfoCompat.c1(Chip.this.getText());
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    private void A() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f17461e) == null) {
            return;
        }
        int iB1 = (int) (aVar.b1() + this.f17461e.B1() + this.f17461e.I0());
        int iG1 = (int) (this.f17461e.g1() + this.f17461e.C1() + this.f17461e.E0());
        if (this.f17462f != null) {
            Rect rect = new Rect();
            this.f17462f.getPadding(rect);
            iG1 += rect.left;
            iB1 += rect.right;
        }
        setPaddingRelative(iG1, getPaddingTop(), iB1, getPaddingBottom());
    }

    private void B() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.p(getContext(), paint, this.C);
        }
    }

    private void C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    public static /* synthetic */ void b(Chip chip, CompoundButton compoundButton, boolean z11) {
        l.a<Chip> aVar = chip.f17466j;
        if (aVar != null) {
            aVar.a(chip, z11);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f17465i;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.B.setEmpty();
        if (n() && this.f17464h != null) {
            this.f17461e.q1(this.B);
        }
        return this.B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.A.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.A;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.A1();
        }
        return null;
    }

    private void k(@NonNull com.google.android.material.chip.a aVar) {
        aVar.I2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    @NonNull
    private int[] l() {
        ?? IsEnabled = isEnabled();
        int i11 = IsEnabled;
        if (this.f17470n) {
            i11 = IsEnabled + 1;
        }
        int i12 = i11;
        if (this.f17469m) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (this.f17468l) {
            i13 = i12 + 1;
        }
        int i14 = i13;
        if (isChecked()) {
            i14 = i13 + 1;
        }
        int[] iArr = new int[i14];
        int i15 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i15 = 1;
        }
        if (this.f17470n) {
            iArr[i15] = 16842908;
            i15++;
        }
        if (this.f17469m) {
            iArr[i15] = 16843623;
            i15++;
        }
        if (this.f17468l) {
            iArr[i15] = 16842919;
            i15++;
        }
        if (isChecked()) {
            iArr[i15] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        com.google.android.material.chip.a aVar = this.f17461e;
        return (aVar == null || aVar.j1() == null) ? false : true;
    }

    private void o(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayI = w.i(context, attributeSet, xr.l.A0, i11, D, new int[0]);
        this.f17471o = typedArrayI.getBoolean(xr.l.f88115g1, false);
        this.f17473q = (int) Math.ceil(typedArrayI.getDimension(xr.l.U0, ns.b.e(context)));
        typedArrayI.recycle();
    }

    private void p() {
        setOutlineProvider(new b());
    }

    private void q(int i11, int i12, int i13, int i14) {
        this.f17462f = new InsetDrawable((Drawable) this.f17461e, i11, i12, i13, i14);
    }

    private void setCloseIconHovered(boolean z11) {
        if (this.f17469m != z11) {
            this.f17469m = z11;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z11) {
        if (this.f17468l != z11) {
            this.f17468l = z11;
            refreshDrawableState();
        }
    }

    private void u() {
        if (this.f17462f != null) {
            this.f17462f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            y();
        }
    }

    private void w(com.google.android.material.chip.a aVar) {
        if (aVar != null) {
            aVar.I2(null);
        }
    }

    private void x() {
        if (n() && s() && this.f17464h != null) {
            ViewCompat.j0(this, this.f17475x);
            this.f17476y = true;
        } else {
            ViewCompat.j0(this, null);
            this.f17476y = false;
        }
    }

    private void y() {
        z();
    }

    private void z() {
        this.f17463g = new RippleDrawable(os.a.a(this.f17461e.x1()), getBackgroundDrawable(), null);
        this.f17461e.e3(false);
        setBackground(this.f17463g);
        A();
    }

    @Override // com.google.android.material.chip.a.InterfaceC0252a
    public void a() {
        m(this.f17473q);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return !this.f17476y ? super.dispatchHoverEvent(motionEvent) : this.f17475x.i(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f17476y) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f17475x.j(keyEvent) || this.f17475x.n() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f17461e;
        if ((aVar == null || !aVar.H1()) ? false : this.f17461e.E2(l())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f17474r)) {
            return this.f17474r;
        }
        if (!r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof com.google.android.material.chip.b) && ((com.google.android.material.chip.b) parent).i()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f17462f;
        return insetDrawable == null ? this.f17461e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.X0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.Y0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.Z0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return Math.max(0.0f, aVar.a1());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f17461e;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.b1();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.c1();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.d1();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.e1();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.f1();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.g1();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.h1();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.i1();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.j1();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.k1();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.l1();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.m1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.n1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.p1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.t1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@NonNull Rect rect) {
        if (this.f17476y && (this.f17475x.n() == 1 || this.f17475x.k() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public i getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.u1();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.v1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.w1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.x1();
        }
        return null;
    }

    @NonNull
    public qs.l getShapeAppearanceModel() {
        return this.f17461e.K();
    }

    public i getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.y1();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.B1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            return aVar.C1();
        }
        return 0.0f;
    }

    public boolean m(int i11) {
        this.f17473q = i11;
        if (!v()) {
            if (this.f17462f != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int iMax = Math.max(0, i11 - this.f17461e.getIntrinsicHeight());
        int iMax2 = Math.max(0, i11 - this.f17461e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f17462f != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int i12 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i13 = iMax > 0 ? iMax / 2 : 0;
        if (this.f17462f != null) {
            Rect rect = new Rect();
            this.f17462f.getPadding(rect);
            if (rect.top == i13 && rect.bottom == i13 && rect.left == i12 && rect.right == i12) {
                y();
                return true;
            }
        }
        if (getMinHeight() != i11) {
            setMinHeight(i11);
        }
        if (getMinWidth() != i11) {
            setMinWidth(i11);
        }
        q(i12, i13, i12, i13);
        y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        qs.i.f(this, this.f17461e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F);
        }
        if (r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, H);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z11, int i11, Rect rect) {
        super.onFocusChanged(z11, i11, rect);
        if (this.f17476y) {
            this.f17475x.v(z11, i11, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof com.google.android.material.chip.b) {
            com.google.android.material.chip.b bVar = (com.google.android.material.chip.b) getParent();
            AccessibilityNodeInfoCompat.l1(accessibilityNodeInfo).w0(AccessibilityNodeInfoCompat.f.a(bVar.b(this), 1, bVar.c() ? bVar.g(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i11) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), ErrorCodes.UNSUPPORTED_ENCODING_EXCEPTION) : super.onResolvePointerIcon(motionEvent, i11);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        if (this.f17472p != i11) {
            this.f17472p = i11;
            A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L35
            goto L40
        L21:
            boolean r0 = r5.f17468l
            if (r0 == 0) goto L40
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L41
        L2c:
            boolean r0 = r5.f17468l
            if (r0 == 0) goto L35
            r5.t()
            r0 = r2
            goto L36
        L35:
            r0 = r3
        L36:
            r5.setCloseIconPressed(r3)
            goto L41
        L3a:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r2)
            goto L2a
        L40:
            r0 = r3
        L41:
            if (r0 != 0) goto L4b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
            goto L4b
        L4a:
            return r3
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean r() {
        com.google.android.material.chip.a aVar = this.f17461e;
        return aVar != null && aVar.G1();
    }

    public boolean s() {
        com.google.android.material.chip.a aVar = this.f17461e;
        return aVar != null && aVar.I1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f17474r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f17463g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f17463g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i11) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.Q1(z11);
        }
    }

    public void setCheckableResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.R1(i11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar == null) {
            this.f17467k = z11;
        } else if (aVar.G1()) {
            super.setChecked(z11);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.S1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z11) {
        setCheckedIconVisible(z11);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i11) {
        setCheckedIconVisible(i11);
    }

    public void setCheckedIconResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.T1(i11);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.U1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.V1(i11);
        }
    }

    public void setCheckedIconVisible(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.W1(i11);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.Y1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.Z1(i11);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.a2(f11);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.b2(i11);
        }
    }

    public void setChipDrawable(@NonNull com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f17461e;
        if (aVar2 != aVar) {
            w(aVar2);
            this.f17461e = aVar;
            aVar.T2(false);
            k(this.f17461e);
            m(this.f17473q);
        }
    }

    public void setChipEndPadding(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.c2(f11);
        }
    }

    public void setChipEndPaddingResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.d2(i11);
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.e2(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z11) {
        setChipIconVisible(z11);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i11) {
        setChipIconVisible(i11);
    }

    public void setChipIconResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.f2(i11);
        }
    }

    public void setChipIconSize(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.g2(f11);
        }
    }

    public void setChipIconSizeResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.h2(i11);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.i2(colorStateList);
        }
    }

    public void setChipIconTintResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.j2(i11);
        }
    }

    public void setChipIconVisible(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.k2(i11);
        }
    }

    public void setChipMinHeight(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.m2(f11);
        }
    }

    public void setChipMinHeightResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.n2(i11);
        }
    }

    public void setChipStartPadding(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.o2(f11);
        }
    }

    public void setChipStartPaddingResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.p2(i11);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.q2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.r2(i11);
        }
    }

    public void setChipStrokeWidth(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.s2(f11);
        }
    }

    public void setChipStrokeWidthResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.t2(i11);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i11) {
        setText(getResources().getString(i11));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.v2(drawable);
        }
        x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.w2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z11) {
        setCloseIconVisible(z11);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i11) {
        setCloseIconVisible(i11);
    }

    public void setCloseIconEndPadding(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.x2(f11);
        }
    }

    public void setCloseIconEndPaddingResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.y2(i11);
        }
    }

    public void setCloseIconResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.z2(i11);
        }
        x();
    }

    public void setCloseIconSize(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.A2(f11);
        }
    }

    public void setCloseIconSizeResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.B2(i11);
        }
    }

    public void setCloseIconStartPadding(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.C2(f11);
        }
    }

    public void setCloseIconStartPaddingResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.D2(i11);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.F2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.G2(i11);
        }
    }

    public void setCloseIconVisible(int i11) {
        setCloseIconVisible(getResources().getBoolean(i11));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i13 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, i12, i13, i14);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i13 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i11, i12, i13, i14);
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.h0(f11);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f17461e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.J2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z11) {
        this.f17471o = z11;
        m(this.f17473q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i11) {
        if (i11 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i11);
        }
    }

    public void setHideMotionSpec(i iVar) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.K2(iVar);
        }
    }

    public void setHideMotionSpecResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.L2(i11);
        }
    }

    public void setIconEndPadding(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.M2(f11);
        }
    }

    public void setIconEndPaddingResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.N2(i11);
        }
    }

    public void setIconStartPadding(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.O2(f11);
        }
    }

    public void setIconStartPaddingResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.P2(i11);
        }
    }

    @Override // com.google.android.material.internal.l
    public void setInternalOnCheckedChangeListener(l.a<Chip> aVar) {
        this.f17466j = aVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i11) {
        if (this.f17461e == null) {
            return;
        }
        super.setLayoutDirection(i11);
    }

    @Override // android.widget.TextView
    public void setLines(int i11) {
        if (i11 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i11);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i11) {
        if (i11 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i11);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i11) {
        super.setMaxWidth(i11);
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.Q2(i11);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i11) {
        if (i11 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i11);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f17465i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f17464h = onClickListener;
        x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.R2(colorStateList);
        }
        if (this.f17461e.E1()) {
            return;
        }
        z();
    }

    public void setRippleColorResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.S2(i11);
            if (this.f17461e.E1()) {
                return;
            }
            z();
        }
    }

    @Override // qs.o
    public void setShapeAppearanceModel(@NonNull qs.l lVar) {
        this.f17461e.setShapeAppearanceModel(lVar);
    }

    public void setShowMotionSpec(i iVar) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.U2(iVar);
        }
    }

    public void setShowMotionSpecResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.V2(i11);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z11) {
        if (!z11) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z11);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.f3() ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f17461e;
        if (aVar2 != null) {
            aVar2.W2(charSequence);
        }
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.X2(dVar);
        }
        B();
    }

    public void setTextAppearanceResource(int i11) {
        setTextAppearance(getContext(), i11);
    }

    public void setTextEndPadding(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.Z2(f11);
        }
    }

    public void setTextEndPaddingResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.a3(i11);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i11, float f11) {
        super.setTextSize(i11, f11);
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.b3(TypedValue.applyDimension(i11, f11, getResources().getDisplayMetrics()));
        }
        B();
    }

    public void setTextStartPadding(float f11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.c3(f11);
        }
    }

    public void setTextStartPaddingResource(int i11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.d3(i11);
        }
    }

    public boolean t() {
        boolean z11 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f17464h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z11 = true;
        }
        if (this.f17476y) {
            this.f17475x.H(1, 1);
        }
        return z11;
    }

    public boolean v() {
        return this.f17471o;
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87838f);
    }

    public void setCloseIconVisible(boolean z11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.H2(z11);
        }
        x();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i11) {
        int i12 = D;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.A = new Rect();
        this.B = new RectF();
        this.C = new a();
        Context context2 = getContext();
        C(attributeSet);
        com.google.android.material.chip.a aVarN0 = com.google.android.material.chip.a.N0(context2, attributeSet, i11, i12);
        o(context2, attributeSet, i11);
        setChipDrawable(aVarN0);
        aVarN0.h0(getElevation());
        TypedArray typedArrayI = w.i(context2, attributeSet, xr.l.A0, i11, i12, new int[0]);
        boolean zHasValue = typedArrayI.hasValue(xr.l.f88165l1);
        typedArrayI.recycle();
        this.f17475x = new c(this);
        x();
        if (!zHasValue) {
            p();
        }
        setChecked(this.f17467k);
        setText(aVarN0.z1());
        setEllipsize(aVarN0.t1());
        B();
        if (!this.f17461e.f3()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        A();
        if (v()) {
            setMinHeight(this.f17473q);
        }
        this.f17472p = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ds.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                Chip.b(this.f24445a, compoundButton, z11);
            }
        });
    }

    public void setCheckedIconVisible(boolean z11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.X1(z11);
        }
    }

    public void setChipIconVisible(boolean z11) {
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.l2(z11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.Y2(i11);
        }
        B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i11) {
        super.setTextAppearance(i11);
        com.google.android.material.chip.a aVar = this.f17461e;
        if (aVar != null) {
            aVar.Y2(i11);
        }
        B();
    }

    class a extends f {
        a() {
        }

        @Override // ns.f
        public void b(@NonNull Typeface typeface, boolean z11) {
            Chip chip = Chip.this;
            chip.setText(chip.f17461e.f3() ? Chip.this.f17461e.z1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }

        @Override // ns.f
        public void a(int i11) {
        }
    }
}
