package ts;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import xr.c;

/* JADX INFO: compiled from: MaterialThemeOverlay.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f74184a = {R.attr.theme, h0.a.R};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f74185b = {c.G};

    private static int a(@NonNull Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f74184a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    @NonNull
    private static int[] b(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i11, int i12) {
        int[] iArr2 = new int[iArr.length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
            for (int i13 = 0; i13 < iArr.length; i13++) {
                iArr2[i13] = typedArrayObtainStyledAttributes.getResourceId(i13, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        return iArr2;
    }

    private static int c(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        return b(context, attributeSet, f74185b, i11, i12)[0];
    }

    @NonNull
    public static Context d(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        return e(context, attributeSet, i11, i12, new int[0]);
    }

    @NonNull
    public static Context e(@NonNull Context context, AttributeSet attributeSet, int i11, int i12, @NonNull int[] iArr) {
        int iC = c(context, attributeSet, i11, i12);
        boolean z11 = (context instanceof androidx.appcompat.view.c) && ((androidx.appcompat.view.c) context).c() == iC;
        if (iC == 0 || z11) {
            return context;
        }
        androidx.appcompat.view.c cVar = new androidx.appcompat.view.c(context, iC);
        for (int i13 : b(context, attributeSet, iArr, i11, i12)) {
            if (i13 != 0) {
                cVar.getTheme().applyStyle(i13, true);
            }
        }
        int iA = a(context, attributeSet);
        if (iA != 0) {
            cVar.getTheme().applyStyle(iA, true);
        }
        return cVar;
    }
}
