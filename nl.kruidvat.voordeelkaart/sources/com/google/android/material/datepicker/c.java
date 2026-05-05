package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CalendarStyle.java */
/* JADX INFO: loaded from: classes4.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    final b f17548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    final b f17549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    final b f17550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    final b f17551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    final b f17552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    final b f17553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    final b f17554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    final Paint f17555h;

    c(@NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(ns.b.f(context, xr.c.f87865z, i.class.getCanonicalName()), xr.l.H3);
        this.f17548a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(xr.l.L3, 0));
        this.f17554g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(xr.l.J3, 0));
        this.f17549b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(xr.l.K3, 0));
        this.f17550c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(xr.l.M3, 0));
        ColorStateList colorStateListA = ns.c.a(context, typedArrayObtainStyledAttributes, xr.l.N3);
        this.f17551d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(xr.l.P3, 0));
        this.f17552e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(xr.l.O3, 0));
        this.f17553f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(xr.l.Q3, 0));
        Paint paint = new Paint();
        this.f17555h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
