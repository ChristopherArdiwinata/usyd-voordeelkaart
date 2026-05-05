package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FlowLayout.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17923d;

    public i(@NonNull Context context) {
        this(context, null);
    }

    private static int a(int i11, int i12, int i13) {
        return i12 != Integer.MIN_VALUE ? i12 != 1073741824 ? i13 : i11 : Math.min(i13, i11);
    }

    private void d(@NonNull Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, xr.l.f88216q2, 0, 0);
        this.f17920a = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88234s2, 0);
        this.f17921b = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88225r2, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int b(@NonNull View view) {
        Object tag = view.getTag(xr.g.f87935a0);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public boolean c() {
        return this.f17922c;
    }

    protected int getItemSpacing() {
        return this.f17921b;
    }

    protected int getLineSpacing() {
        return this.f17920a;
    }

    protected int getRowCount() {
        return this.f17923d;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int marginEnd;
        int marginStart;
        boolean z12;
        if (getChildCount() == 0) {
            this.f17923d = 0;
            return;
        }
        boolean z13 = true;
        this.f17923d = 1;
        boolean z14 = getLayoutDirection() == 1;
        int paddingRight = z14 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z14 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i15 = 0;
        int measuredWidth = paddingRight;
        int i16 = paddingTop;
        while (i15 < getChildCount()) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(xr.g.f87935a0, -1);
                z12 = z13;
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginStart = marginLayoutParams.getMarginStart();
                    marginEnd = marginLayoutParams.getMarginEnd();
                } else {
                    marginEnd = 0;
                    marginStart = 0;
                }
                int measuredWidth2 = measuredWidth + marginStart + childAt.getMeasuredWidth();
                int i17 = i13 - i11;
                int i18 = i17 - paddingLeft;
                z12 = z13;
                if (!this.f17922c && measuredWidth2 > i18) {
                    measuredWidth2 = paddingRight + marginStart + childAt.getMeasuredWidth();
                    i16 = paddingTop + this.f17920a;
                    this.f17923d++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(xr.g.f87935a0, Integer.valueOf(this.f17923d - 1));
                int measuredHeight = childAt.getMeasuredHeight() + i16;
                if (z14) {
                    childAt.layout(i17 - measuredWidth2, i16, (i17 - measuredWidth) - marginStart, measuredHeight);
                } else {
                    childAt.layout(measuredWidth + marginStart, i16, measuredWidth2, measuredHeight);
                }
                measuredWidth += marginStart + marginEnd + childAt.getMeasuredWidth() + this.f17921b;
                paddingTop = measuredHeight;
            }
            i15++;
            z13 = z12;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i12);
        int i15 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i15 - getPaddingRight();
        int i16 = paddingTop;
        int i17 = 0;
        for (int i18 = 0; i18 < getChildCount(); i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i11, i12);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i13 = marginLayoutParams.leftMargin;
                    i14 = marginLayoutParams.rightMargin;
                } else {
                    i13 = 0;
                    i14 = 0;
                }
                int i19 = paddingLeft2;
                if (paddingLeft2 + i13 + childAt.getMeasuredWidth() <= paddingRight || c()) {
                    paddingLeft = i19;
                } else {
                    paddingLeft = getPaddingLeft();
                    i16 = this.f17920a + paddingTop;
                }
                int measuredWidth = paddingLeft + i13 + childAt.getMeasuredWidth();
                int measuredHeight = i16 + childAt.getMeasuredHeight();
                if (measuredWidth > i17) {
                    i17 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i13 + i14 + childAt.getMeasuredWidth() + this.f17921b;
                if (i18 == getChildCount() - 1) {
                    i17 += i14;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(a(size, mode, i17 + getPaddingRight()), a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    protected void setItemSpacing(int i11) {
        this.f17921b = i11;
    }

    protected void setLineSpacing(int i11) {
        this.f17920a = i11;
    }

    public void setSingleLine(boolean z11) {
        this.f17922c = z11;
    }

    public i(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public i(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17922c = false;
        d(context, attributeSet);
    }
}
