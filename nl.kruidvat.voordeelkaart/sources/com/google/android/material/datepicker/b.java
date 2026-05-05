package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CalendarItemStyle.java */
/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Rect f17542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f17543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f17544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f17545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final qs.l f17547f;

    private b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i11, qs.l lVar, @NonNull Rect rect) {
        n7.g.d(rect.left);
        n7.g.d(rect.top);
        n7.g.d(rect.right);
        n7.g.d(rect.bottom);
        this.f17542a = rect;
        this.f17543b = colorStateList2;
        this.f17544c = colorStateList;
        this.f17545d = colorStateList3;
        this.f17546e = i11;
        this.f17547f = lVar;
    }

    @NonNull
    static b a(@NonNull Context context, int i11) {
        n7.g.b(i11 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, xr.l.R3);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(xr.l.S3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(xr.l.U3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(xr.l.T3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(xr.l.V3, 0));
        ColorStateList colorStateListA = ns.c.a(context, typedArrayObtainStyledAttributes, xr.l.W3);
        ColorStateList colorStateListA2 = ns.c.a(context, typedArrayObtainStyledAttributes, xr.l.f88068b4);
        ColorStateList colorStateListA3 = ns.c.a(context, typedArrayObtainStyledAttributes, xr.l.Z3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88058a4, 0);
        qs.l lVarM = qs.l.b(context, typedArrayObtainStyledAttributes.getResourceId(xr.l.X3, 0), typedArrayObtainStyledAttributes.getResourceId(xr.l.Y3, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, lVarM, rect);
    }

    int b() {
        return this.f17542a.bottom;
    }

    int c() {
        return this.f17542a.top;
    }

    void d(@NonNull TextView textView) {
        e(textView, null, null);
    }

    void e(@NonNull TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        qs.h hVar = new qs.h();
        qs.h hVar2 = new qs.h();
        hVar.setShapeAppearanceModel(this.f17547f);
        hVar2.setShapeAppearanceModel(this.f17547f);
        if (colorStateList == null) {
            colorStateList = this.f17544c;
        }
        hVar.i0(colorStateList);
        hVar.t0(this.f17546e, this.f17545d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f17543b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f17543b.withAlpha(30), hVar, hVar2);
        Rect rect = this.f17542a;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
