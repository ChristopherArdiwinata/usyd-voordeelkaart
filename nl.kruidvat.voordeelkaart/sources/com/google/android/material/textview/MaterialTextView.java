package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import ns.b;
import ts.a;
import xr.c;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(@NonNull Context context) {
        this(context, null);
    }

    private void s(@NonNull Resources.Theme theme, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i11, l.O4);
        int iW = w(getContext(), typedArrayObtainStyledAttributes, l.R4, l.T4);
        typedArrayObtainStyledAttributes.recycle();
        if (iW >= 0) {
            setLineHeight(iW);
        }
    }

    private static boolean t(Context context) {
        return b.b(context, c.f87847j0, true);
    }

    private static int u(@NonNull Resources.Theme theme, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, l.U4, i11, i12);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(l.V4, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private void v(AttributeSet attributeSet, int i11, int i12) {
        int iU;
        Context context = getContext();
        if (t(context)) {
            Resources.Theme theme = context.getTheme();
            if (x(context, theme, attributeSet, i11, i12) || (iU = u(theme, attributeSet, i11, i12)) == -1) {
                return;
            }
            s(theme, iU);
        }
    }

    private static int w(@NonNull Context context, @NonNull TypedArray typedArray, @NonNull int... iArr) {
        int iC = -1;
        for (int i11 = 0; i11 < iArr.length && iC < 0; i11++) {
            iC = ns.c.c(context, typedArray, iArr[i11], -1);
        }
        return iC;
    }

    private static boolean x(@NonNull Context context, @NonNull Resources.Theme theme, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, l.U4, i11, i12);
        int iW = w(context, typedArrayObtainStyledAttributes, l.W4, l.X4);
        typedArrayObtainStyledAttributes.recycle();
        return iW != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(@NonNull Context context, int i11) {
        super.setTextAppearance(context, i11);
        if (t(context)) {
            s(context.getTheme(), i11);
        }
    }

    public MaterialTextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public MaterialTextView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(a.d(context, attributeSet, i11, 0), attributeSet, i11);
        v(attributeSet, i11, 0);
    }
}
