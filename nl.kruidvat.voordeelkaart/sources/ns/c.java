package ns;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.s0;

/* JADX INFO: compiled from: MaterialResources.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static ColorStateList a(@NonNull Context context, @NonNull TypedArray typedArray, int i11) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0 || (colorStateListA = i0.a.a(context, resourceId)) == null) ? typedArray.getColorStateList(i11) : colorStateListA;
    }

    public static ColorStateList b(@NonNull Context context, @NonNull s0 s0Var, int i11) {
        int iN;
        ColorStateList colorStateListA;
        return (!s0Var.s(i11) || (iN = s0Var.n(i11, 0)) == 0 || (colorStateListA = i0.a.a(context, iN)) == null) ? s0Var.c(i11) : colorStateListA;
    }

    public static int c(@NonNull Context context, @NonNull TypedArray typedArray, int i11, int i12) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i11, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i11, i12);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i12);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable d(@NonNull Context context, @NonNull TypedArray typedArray, int i11) {
        int resourceId;
        Drawable drawableB;
        return (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0 || (drawableB = i0.a.b(context, resourceId)) == null) ? typedArray.getDrawable(i11) : drawableB;
    }

    static int e(@NonNull TypedArray typedArray, int i11, int i12) {
        return typedArray.hasValue(i11) ? i11 : i12;
    }

    public static d f(@NonNull Context context, @NonNull TypedArray typedArray, int i11) {
        int resourceId;
        if (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0) {
            return null;
        }
        return new d(context, resourceId);
    }

    public static boolean g(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean h(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
