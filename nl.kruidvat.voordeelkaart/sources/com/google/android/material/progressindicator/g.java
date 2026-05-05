package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.internal.w;

/* JADX INFO: compiled from: CircularProgressIndicatorSpec.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f18034o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f18035p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f18036q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f18037r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f18038s;

    public g(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87840g);
    }

    public g(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, f.f18033q);
    }

    public g(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(xr.e.f87901m0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(xr.e.f87899l0);
        TypedArray typedArrayI = w.i(context, attributeSet, xr.l.f88278x1, i11, i12, new int[0]);
        this.f18034o = typedArrayI.getInt(xr.l.f88287y1, 0);
        this.f18035p = Math.max(ns.c.c(context, typedArrayI, xr.l.C1, dimensionPixelSize), this.f17977a * 2);
        this.f18036q = ns.c.c(context, typedArrayI, xr.l.B1, dimensionPixelSize2);
        this.f18037r = typedArrayI.getInt(xr.l.A1, 0);
        this.f18038s = typedArrayI.getBoolean(xr.l.f88296z1, true);
        typedArrayI.recycle();
        h();
    }
}
