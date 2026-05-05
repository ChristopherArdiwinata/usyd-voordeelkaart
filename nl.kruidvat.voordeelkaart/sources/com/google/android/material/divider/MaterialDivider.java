package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import b7.a;
import com.google.android.material.internal.w;
import qs.h;
import xr.c;
import xr.e;
import xr.k;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f17666f = k.f88051y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final h f17667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17671e;

    public MaterialDivider(@NonNull Context context) {
        this(context, null);
    }

    public int getDividerColor() {
        return this.f17669c;
    }

    public int getDividerInsetEnd() {
        return this.f17671e;
    }

    public int getDividerInsetStart() {
        return this.f17670d;
    }

    public int getDividerThickness() {
        return this.f17668b;
    }

    @Override // android.view.View
    protected void onDraw(@NonNull Canvas canvas) {
        int width;
        int i11;
        super.onDraw(canvas);
        boolean z11 = getLayoutDirection() == 1;
        int i12 = z11 ? this.f17671e : this.f17670d;
        if (z11) {
            width = getWidth();
            i11 = this.f17670d;
        } else {
            width = getWidth();
            i11 = this.f17671e;
        }
        this.f17667a.setBounds(i12, 0, width - i11, getBottom() - getTop());
        this.f17667a.draw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i13 = this.f17668b;
            if (i13 > 0 && measuredHeight != i13) {
                measuredHeight = i13;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i11) {
        if (this.f17669c != i11) {
            this.f17669c = i11;
            this.f17667a.i0(ColorStateList.valueOf(i11));
            invalidate();
        }
    }

    public void setDividerColorResource(int i11) {
        setDividerColor(a.d(getContext(), i11));
    }

    public void setDividerInsetEnd(int i11) {
        this.f17671e = i11;
    }

    public void setDividerInsetEndResource(int i11) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i11));
    }

    public void setDividerInsetStart(int i11) {
        this.f17670d = i11;
    }

    public void setDividerInsetStartResource(int i11) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i11));
    }

    public void setDividerThickness(int i11) {
        if (this.f17668b != i11) {
            this.f17668b = i11;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i11) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i11));
    }

    public MaterialDivider(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.C);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = f17666f;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        Context context2 = getContext();
        this.f17667a = new h();
        TypedArray typedArrayI = w.i(context2, attributeSet, l.f88299z4, i11, i12, new int[0]);
        this.f17668b = typedArrayI.getDimensionPixelSize(l.D4, getResources().getDimensionPixelSize(e.D));
        this.f17670d = typedArrayI.getDimensionPixelOffset(l.C4, 0);
        this.f17671e = typedArrayI.getDimensionPixelOffset(l.B4, 0);
        setDividerColor(ns.c.a(context2, typedArrayI, l.A4).getDefaultColor());
        typedArrayI.recycle();
    }
}
