package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.q;
import com.google.android.material.internal.w;
import gs.a;
import xr.c;
import xr.k;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialRadioButton extends q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f18123g = k.f88046t;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[][] f18124h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f18125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18126f;

    public MaterialRadioButton(@NonNull Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f18125e == null) {
            int iD = a.d(this, h0.a.f33126w);
            int iD2 = a.d(this, c.f87842h);
            int iD3 = a.d(this, c.f87848k);
            int[][] iArr = f18124h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = a.j(iD3, iD, 1.0f);
            iArr2[1] = a.j(iD3, iD2, 0.54f);
            iArr2[2] = a.j(iD3, iD2, 0.38f);
            iArr2[3] = a.j(iD3, iD2, 0.38f);
            this.f18125e = new ColorStateList(iArr, iArr2);
        }
        return this.f18125e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f18126f && androidx.core.widget.c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z11) {
        this.f18126f = z11;
        if (z11) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, null);
        }
    }

    public MaterialRadioButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.K);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = f18123g;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        Context context2 = getContext();
        TypedArray typedArrayI = w.i(context2, attributeSet, l.E4, i11, i12, new int[0]);
        int i13 = l.F4;
        if (typedArrayI.hasValue(i13)) {
            androidx.core.widget.c.d(this, ns.c.a(context2, typedArrayI, i13));
        }
        this.f18126f = typedArrayI.getBoolean(l.G4, false);
        typedArrayI.recycle();
    }
}
