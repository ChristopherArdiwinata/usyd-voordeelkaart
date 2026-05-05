package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.adyen.threeds2.R;

/* JADX INFO: compiled from: ForegroundLinearLayout.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends LinearLayoutCompat {
    boolean A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f17924p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f17925q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f17926r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f17927x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected boolean f17928y;

    public j(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f17924p;
        if (drawable != null) {
            if (this.A) {
                this.A = false;
                Rect rect = this.f17925q;
                Rect rect2 = this.f17926r;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f17928y) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f17927x, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        Drawable drawable = this.f17924p;
        if (drawable != null) {
            drawable.setHotspot(f11, f12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f17924p;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f17924p.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f17924p;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f17927x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f17924p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.A = z11 | this.A;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.A = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f17924p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f17924p);
            }
            this.f17924p = drawable;
            this.A = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f17927x == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i11) {
        if (this.f17927x != i11) {
            if ((8388615 & i11) == 0) {
                i11 |= 8388611;
            }
            if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i11 |= 48;
            }
            this.f17927x = i11;
            if (i11 == 119 && this.f17924p != null) {
                this.f17924p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f17924p;
    }

    public j(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public j(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17925q = new Rect();
        this.f17926r = new Rect();
        this.f17927x = R.styleable.AppCompatTheme_windowActionModeOverlay;
        this.f17928y = true;
        this.A = false;
        TypedArray typedArrayI = w.i(context, attributeSet, xr.l.f88243t2, i11, 0, new int[0]);
        this.f17927x = typedArrayI.getInt(xr.l.f88261v2, this.f17927x);
        Drawable drawable = typedArrayI.getDrawable(xr.l.f88252u2);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f17928y = typedArrayI.getBoolean(xr.l.f88270w2, true);
        typedArrayI.recycle();
    }
}
