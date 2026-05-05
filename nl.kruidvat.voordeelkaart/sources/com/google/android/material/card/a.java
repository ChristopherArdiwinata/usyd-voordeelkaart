package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.google.android.material.internal.w;
import qs.i;
import qs.l;
import qs.o;
import xr.k;

/* JADX INFO: compiled from: MaterialCardView.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends CardView implements Checkable, o {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f17367n = {R.attr.state_checkable};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f17368o = {R.attr.state_checked};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f17369p = {xr.c.f87837e0};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f17370q = k.f88041o;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final c f17371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f17372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17373l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17374m;

    /* JADX INFO: renamed from: com.google.android.material.card.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCardView.java */
    public interface InterfaceC0250a {
    }

    public a(Context context) {
        this(context, null);
    }

    private void g() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f17371j.i();
        }
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f17371j.j().getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f17371j.k();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f17371j.l();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f17371j.m();
    }

    public int getCheckedIconGravity() {
        return this.f17371j.n();
    }

    public int getCheckedIconMargin() {
        return this.f17371j.o();
    }

    public int getCheckedIconSize() {
        return this.f17371j.p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f17371j.q();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f17371j.A().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f17371j.A().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f17371j.A().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f17371j.A().top;
    }

    public float getProgress() {
        return this.f17371j.u();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f17371j.s();
    }

    public ColorStateList getRippleColor() {
        return this.f17371j.v();
    }

    @NonNull
    public l getShapeAppearanceModel() {
        return this.f17371j.w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f17371j.x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f17371j.y();
    }

    public int getStrokeWidth() {
        return this.f17371j.z();
    }

    public boolean h() {
        c cVar = this.f17371j;
        return cVar != null && cVar.D();
    }

    public boolean i() {
        return this.f17374m;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f17373l;
    }

    void j(int i11, int i12, int i13, int i14) {
        super.setContentPadding(i11, i12, i13, i14);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f17371j.d0();
        i.f(this, this.f17371j.j());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 3);
        if (h()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f17367n);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f17368o);
        }
        if (i()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f17369p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(h());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f17371j.H(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f17372k) {
            if (!this.f17371j.C()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f17371j.I(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i11) {
        this.f17371j.J(ColorStateList.valueOf(i11));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f11) {
        super.setCardElevation(f11);
        this.f17371j.f0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f17371j.K(colorStateList);
    }

    public void setCheckable(boolean z11) {
        this.f17371j.L(z11);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        if (this.f17373l != z11) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f17371j.O(drawable);
    }

    public void setCheckedIconGravity(int i11) {
        if (this.f17371j.n() != i11) {
            this.f17371j.P(i11);
        }
    }

    public void setCheckedIconMargin(int i11) {
        this.f17371j.Q(i11);
    }

    public void setCheckedIconMarginResource(int i11) {
        if (i11 != -1) {
            this.f17371j.Q(getResources().getDimensionPixelSize(i11));
        }
    }

    public void setCheckedIconResource(int i11) {
        this.f17371j.O(i0.a.b(getContext(), i11));
    }

    public void setCheckedIconSize(int i11) {
        this.f17371j.R(i11);
    }

    public void setCheckedIconSizeResource(int i11) {
        if (i11 != 0) {
            this.f17371j.R(getResources().getDimensionPixelSize(i11));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f17371j.S(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z11) {
        super.setClickable(z11);
        c cVar = this.f17371j;
        if (cVar != null) {
            cVar.d0();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i11, int i12, int i13, int i14) {
        this.f17371j.Z(i11, i12, i13, i14);
    }

    public void setDragged(boolean z11) {
        if (this.f17374m != z11) {
            this.f17374m = z11;
            refreshDrawableState();
            g();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f11) {
        super.setMaxCardElevation(f11);
        this.f17371j.h0();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z11) {
        super.setPreventCornerOverlap(z11);
        this.f17371j.h0();
        this.f17371j.e0();
    }

    public void setProgress(float f11) {
        this.f17371j.U(f11);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f11) {
        super.setRadius(f11);
        this.f17371j.T(f11);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f17371j.V(colorStateList);
    }

    public void setRippleColorResource(int i11) {
        this.f17371j.V(i0.a.a(getContext(), i11));
    }

    @Override // qs.o
    public void setShapeAppearanceModel(@NonNull l lVar) {
        setClipToOutline(lVar.v(getBoundsAsRectF()));
        this.f17371j.W(lVar);
    }

    public void setStrokeColor(int i11) {
        setStrokeColor(ColorStateList.valueOf(i11));
    }

    public void setStrokeWidth(int i11) {
        this.f17371j.Y(i11);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z11) {
        super.setUseCompatPadding(z11);
        this.f17371j.h0();
        this.f17371j.e0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (h() && isEnabled()) {
            this.f17373l = !this.f17373l;
            refreshDrawableState();
            g();
            this.f17371j.N(this.f17373l, true);
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.A);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f17371j.J(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f17371j.X(colorStateList);
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i11) {
        int i12 = f17370q;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f17373l = false;
        this.f17374m = false;
        this.f17372k = true;
        TypedArray typedArrayI = w.i(getContext(), attributeSet, xr.l.f88078c4, i11, i12, new int[0]);
        c cVar = new c(this, attributeSet, i11, i12);
        this.f17371j = cVar;
        cVar.J(super.getCardBackgroundColor());
        cVar.Z(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        cVar.G(typedArrayI);
        typedArrayI.recycle();
    }

    public void setOnCheckedChangeListener(InterfaceC0250a interfaceC0250a) {
    }
}
