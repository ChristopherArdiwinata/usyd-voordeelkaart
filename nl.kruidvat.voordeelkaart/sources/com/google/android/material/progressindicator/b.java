package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.google.android.material.internal.w;

/* JADX INFO: compiled from: BaseProgressIndicatorSpec.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public int[] f17981e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f17990n;

    protected b(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(xr.e.f87903n0);
        TypedArray typedArrayI = w.i(context, attributeSet, xr.l.f88213q, i11, i12, new int[0]);
        this.f17977a = ns.c.c(context, typedArrayI, xr.l.A, dimensionPixelSize);
        TypedValue typedValuePeekValue = typedArrayI.peekValue(xr.l.f88294z);
        if (typedValuePeekValue != null) {
            int i13 = typedValuePeekValue.type;
            if (i13 == 5) {
                this.f17978b = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayI.getResources().getDisplayMetrics()), this.f17977a / 2);
                this.f17980d = false;
            } else if (i13 == 6) {
                this.f17979c = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f17980d = true;
            }
        }
        this.f17983g = typedArrayI.getInt(xr.l.f88267w, 0);
        this.f17984h = typedArrayI.getInt(xr.l.f88222r, 0);
        this.f17985i = typedArrayI.getDimensionPixelSize(xr.l.f88249u, 0);
        int iAbs = Math.abs(typedArrayI.getDimensionPixelSize(xr.l.D, 0));
        this.f17986j = Math.abs(typedArrayI.getDimensionPixelSize(xr.l.E, iAbs));
        this.f17987k = Math.abs(typedArrayI.getDimensionPixelSize(xr.l.F, iAbs));
        this.f17988l = Math.abs(typedArrayI.getDimensionPixelSize(xr.l.B, 0));
        this.f17989m = typedArrayI.getDimensionPixelSize(xr.l.C, 0);
        this.f17990n = typedArrayI.getFloat(xr.l.f88231s, 1.0f);
        e(context, typedArrayI);
        f(context, typedArrayI);
        typedArrayI.recycle();
    }

    private void e(@NonNull Context context, @NonNull TypedArray typedArray) {
        int i11 = xr.l.f88240t;
        if (!typedArray.hasValue(i11)) {
            this.f17981e = new int[]{gs.a.b(context, h0.a.A, -1)};
            return;
        }
        if (typedArray.peekValue(i11).type != 1) {
            this.f17981e = new int[]{typedArray.getColor(i11, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i11, -1));
        this.f17981e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void f(@NonNull Context context, @NonNull TypedArray typedArray) {
        int i11 = xr.l.f88285y;
        if (typedArray.hasValue(i11)) {
            this.f17982f = typedArray.getColor(i11, -1);
            return;
        }
        this.f17982f = this.f17981e[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f11 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f17982f = gs.a.a(this.f17982f, (int) (f11 * 255.0f));
    }

    public int a() {
        return this.f17980d ? (int) (this.f17977a * this.f17979c) : this.f17978b;
    }

    public boolean b(boolean z11) {
        if (this.f17988l <= 0) {
            return false;
        }
        if (z11 || this.f17987k <= 0) {
            return z11 && this.f17986j > 0;
        }
        return true;
    }

    public boolean c() {
        return this.f17984h != 0;
    }

    public boolean d() {
        return this.f17983g != 0;
    }

    public boolean g() {
        return this.f17980d && this.f17979c == 0.5f;
    }

    void h() {
        if (this.f17985i < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
