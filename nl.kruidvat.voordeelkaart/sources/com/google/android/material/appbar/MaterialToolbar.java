package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.w;
import com.google.android.material.internal.x;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import qs.h;
import qs.i;
import xr.k;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private static final int f17062m2 = k.C;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private static final ImageView.ScaleType[] f17063n2 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private Integer f17064h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private boolean f17065i2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private boolean f17066j2;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private ImageView.ScaleType f17067k2;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private Boolean f17068l2;

    public MaterialToolbar(@NonNull Context context) {
        this(context, null);
    }

    private Pair<Integer, Integer> N(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i11 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i11 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i11 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void O(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : com.google.android.material.drawable.c.f(background);
        if (colorStateListValueOf != null) {
            h hVar = new h();
            hVar.i0(colorStateListValueOf);
            hVar.W(context);
            hVar.h0(getElevation());
            setBackground(hVar);
        }
    }

    private void P(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i11 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i12 = measuredWidth2 + i11;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i11, 0), Math.max(i12 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i11 += iMax;
            i12 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i12 - i11, WXVideoFileObject.FILE_SIZE_LIMIT), view.getMeasuredHeightAndState());
        }
        view.layout(i11, view.getTop(), i12, view.getBottom());
    }

    private void Q() {
        if (this.f17065i2 || this.f17066j2) {
            TextView textViewG = x.g(this);
            TextView textViewE = x.e(this);
            if (textViewG == null && textViewE == null) {
                return;
            }
            Pair<Integer, Integer> pairN = N(textViewG, textViewE);
            if (this.f17065i2 && textViewG != null) {
                P(textViewG, pairN);
            }
            if (!this.f17066j2 || textViewE == null) {
                return;
            }
            P(textViewE, pairN);
        }
    }

    private Drawable R(Drawable drawable) {
        if (drawable == null || this.f17064h2 == null) {
            return drawable;
        }
        Drawable drawableR = f7.a.r(drawable.mutate());
        drawableR.setTint(this.f17064h2.intValue());
        return drawableR;
    }

    private void S() {
        ImageView imageViewC = x.c(this);
        if (imageViewC != null) {
            Boolean bool = this.f17068l2;
            if (bool != null) {
                imageViewC.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f17067k2;
            if (scaleType != null) {
                imageViewC.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f17067k2;
    }

    public Integer getNavigationIconTint() {
        return this.f17064h2;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        Q();
        S();
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        i.d(this, f11);
    }

    public void setLogoAdjustViewBounds(boolean z11) {
        Boolean bool = this.f17068l2;
        if (bool == null || bool.booleanValue() != z11) {
            this.f17068l2 = Boolean.valueOf(z11);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f17067k2 != scaleType) {
            this.f17067k2 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(R(drawable));
    }

    public void setNavigationIconTint(int i11) {
        this.f17064h2 = Integer.valueOf(i11);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z11) {
        if (this.f17066j2 != z11) {
            this.f17066j2 = z11;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z11) {
        if (this.f17065i2 != z11) {
            this.f17065i2 = z11;
            requestLayout();
        }
    }

    public MaterialToolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.T);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = f17062m2;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        Context context2 = getContext();
        TypedArray typedArrayI = w.i(context2, attributeSet, l.Z4, i11, i12, new int[0]);
        int i13 = l.f88079c5;
        if (typedArrayI.hasValue(i13)) {
            setNavigationIconTint(typedArrayI.getColor(i13, -1));
        }
        this.f17065i2 = typedArrayI.getBoolean(l.f88099e5, false);
        this.f17066j2 = typedArrayI.getBoolean(l.f88089d5, false);
        int i14 = typedArrayI.getInt(l.f88069b5, -1);
        if (i14 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f17063n2;
            if (i14 < scaleTypeArr.length) {
                this.f17067k2 = scaleTypeArr[i14];
            }
        }
        int i15 = l.f88059a5;
        if (typedArrayI.hasValue(i15)) {
            this.f17068l2 = Boolean.valueOf(typedArrayI.getBoolean(i15, false));
        }
        typedArrayI.recycle();
        O(context2);
    }
}
