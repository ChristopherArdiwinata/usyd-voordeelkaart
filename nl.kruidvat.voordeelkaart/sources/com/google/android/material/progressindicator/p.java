package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.google.android.material.internal.w;

/* JADX INFO: compiled from: LinearProgressIndicatorSpec.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f18114o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f18115p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f18116q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f18117r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f18118s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f18119t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f18120u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f18121v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f18122w;

    public p(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.f87860u);
    }

    @Override // com.google.android.material.progressindicator.b
    public boolean g() {
        return super.g() && i() == a();
    }

    @Override // com.google.android.material.progressindicator.b
    void h() {
        super.h();
        if (this.f18117r < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.f18114o == 0) {
            if ((a() > 0 || (this.f18122w && i() > 0)) && this.f17985i == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.f17981e.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public int i() {
        return !this.f18122w ? a() : this.f18121v ? (int) (this.f17977a * this.f18120u) : this.f18119t;
    }

    public p(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, LinearProgressIndicator.f17956q);
    }

    public p(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayI = w.i(context, attributeSet, xr.l.B2, xr.c.f87860u, LinearProgressIndicator.f17956q, new int[0]);
        this.f18114o = typedArrayI.getInt(xr.l.C2, 1);
        this.f18115p = typedArrayI.getInt(xr.l.D2, 0);
        this.f18117r = Math.min(typedArrayI.getDimensionPixelSize(xr.l.G2, 0), this.f17977a);
        int i13 = xr.l.F2;
        if (typedArrayI.hasValue(i13)) {
            this.f18118s = Integer.valueOf(typedArrayI.getDimensionPixelSize(i13, 0));
        }
        TypedValue typedValuePeekValue = typedArrayI.peekValue(xr.l.E2);
        if (typedValuePeekValue != null) {
            int i14 = typedValuePeekValue.type;
            if (i14 == 5) {
                this.f18119t = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayI.getResources().getDisplayMetrics()), this.f17977a / 2);
                this.f18121v = false;
                this.f18122w = true;
            } else if (i14 == 6) {
                this.f18120u = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f18121v = true;
                this.f18122w = true;
            }
        }
        typedArrayI.recycle();
        h();
        this.f18116q = this.f18115p == 1;
    }
}
