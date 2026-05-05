package hs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import androidx.annotation.NonNull;
import com.google.android.material.internal.w;
import xr.e;
import xr.l;

/* JADX INFO: compiled from: MaterialDialogs.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    @NonNull
    public static Rect a(@NonNull Context context, int i11, int i12) {
        TypedArray typedArrayI = w.i(context, null, l.I2, i11, i12, new int[0]);
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(l.L2, context.getResources().getDimensionPixelSize(e.S));
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(l.M2, context.getResources().getDimensionPixelSize(e.T));
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(l.K2, context.getResources().getDimensionPixelSize(e.R));
        int dimensionPixelSize4 = typedArrayI.getDimensionPixelSize(l.J2, context.getResources().getDimensionPixelSize(e.Q));
        typedArrayI.recycle();
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int i13 = layoutDirection == 1 ? dimensionPixelSize3 : dimensionPixelSize;
        if (layoutDirection != 1) {
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(i13, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize4);
    }

    @NonNull
    public static InsetDrawable b(Drawable drawable, @NonNull Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
