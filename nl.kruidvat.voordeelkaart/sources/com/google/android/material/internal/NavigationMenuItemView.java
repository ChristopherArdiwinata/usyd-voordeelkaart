package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.x0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationMenuItemView extends j implements k.a {

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static final int[] f17835s1 = {R.attr.state_checked};
    private int B;
    private boolean C;
    boolean D;
    boolean E;
    private final CheckedTextView F;
    private FrameLayout H;
    private androidx.appcompat.view.menu.g L;
    private ColorStateList M;
    private boolean N;
    private Drawable Q;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final androidx.core.view.a f17836d1;

    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.r0(NavigationMenuItemView.this.D);
        }
    }

    public NavigationMenuItemView(@NonNull Context context) {
        this(context, null);
    }

    private StateListDrawable A() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(h0.a.f33127x, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f17835s1, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean B() {
        return this.L.getTitle() == null && this.L.getIcon() == null && this.L.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.H == null) {
                this.H = (FrameLayout) ((ViewStub) findViewById(xr.g.f87946g)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.H.removeAllViews();
            this.H.addView(view);
        }
    }

    private void z() {
        if (B()) {
            this.F.setVisibility(8);
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.H.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.F.setVisibility(0);
        FrameLayout frameLayout2 = this.H;
        if (frameLayout2 != null) {
            LinearLayoutCompat.a aVar2 = (LinearLayoutCompat.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.H.setLayoutParams(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(@NonNull androidx.appcompat.view.menu.g gVar, int i11) {
        this.L = gVar;
        if (gVar.getItemId() > 0) {
            setId(gVar.getItemId());
        }
        setVisibility(gVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            setBackground(A());
        }
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setTitle(gVar.getTitle());
        setIcon(gVar.getIcon());
        setActionView(gVar.getActionView());
        setContentDescription(gVar.getContentDescription());
        x0.a(this, gVar.getTooltipText());
        z();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.g getItemData() {
        return this.L;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        androidx.appcompat.view.menu.g gVar = this.L;
        if (gVar != null && gVar.isCheckable() && this.L.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f17835s1);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z11) {
        refreshDrawableState();
        if (this.D != z11) {
            this.D = z11;
            this.f17836d1.sendAccessibilityEvent(this.F, 2048);
        }
    }

    public void setChecked(boolean z11) {
        refreshDrawableState();
        this.F.setChecked(z11);
        CheckedTextView checkedTextView = this.F;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z11 && this.E) ? 1 : 0);
    }

    public void setHorizontalPadding(int i11) {
        setPadding(i11, getPaddingTop(), i11, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.N) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = f7.a.r(drawable).mutate();
                drawable.setTintList(this.M);
            }
            int i11 = this.B;
            drawable.setBounds(0, 0, i11, i11);
        } else if (this.C) {
            if (this.Q == null) {
                Drawable drawableF = d7.h.f(getResources(), xr.f.f87933l, getContext().getTheme());
                this.Q = drawableF;
                if (drawableF != null) {
                    int i12 = this.B;
                    drawableF.setBounds(0, 0, i12, i12);
                }
            }
            drawable = this.Q;
        }
        this.F.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i11) {
        this.F.setCompoundDrawablePadding(i11);
    }

    public void setIconSize(int i11) {
        this.B = i11;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.M = colorStateList;
        this.N = colorStateList != null;
        androidx.appcompat.view.menu.g gVar = this.L;
        if (gVar != null) {
            setIcon(gVar.getIcon());
        }
    }

    public void setMaxLines(int i11) {
        this.F.setMaxLines(i11);
    }

    public void setNeedsEmptyIcon(boolean z11) {
        this.C = z11;
    }

    public void setTextAppearance(int i11) {
        androidx.core.widget.m.m(this.F, i11);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.F.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.F.setText(charSequence);
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.E = true;
        a aVar = new a();
        this.f17836d1 = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(xr.i.f87980d, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(xr.e.f87884e));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(xr.g.f87948h);
        this.F = checkedTextView;
        ViewCompat.j0(checkedTextView, aVar);
    }

    public void setShortcut(boolean z11, char c11) {
    }
}
