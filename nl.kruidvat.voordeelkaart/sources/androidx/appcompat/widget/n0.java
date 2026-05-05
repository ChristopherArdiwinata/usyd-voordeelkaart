package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ThemeUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f3673a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f3674b = {-16842910};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f3675c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f3676d = {R.attr.state_activated};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f3677e = {R.attr.state_pressed};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f3678f = {R.attr.state_checked};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[] f3679g = {R.attr.state_selected};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[] f3680h = {-16842919, -16842908};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int[] f3681i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f3682j = new int[1];

    public static void a(@NonNull View view, @NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(h0.j.f33374y0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(h0.j.D0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int b(@NonNull Context context, int i11) {
        ColorStateList colorStateListE = e(context, i11);
        if (colorStateListE != null && colorStateListE.isStateful()) {
            return colorStateListE.getColorForState(f3674b, colorStateListE.getDefaultColor());
        }
        TypedValue typedValueF = f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueF, true);
        return d(context, i11, typedValueF.getFloat());
    }

    public static int c(@NonNull Context context, int i11) {
        int[] iArr = f3682j;
        iArr[0] = i11;
        s0 s0VarU = s0.u(context, null, iArr);
        try {
            return s0VarU.b(0, 0);
        } finally {
            s0VarU.x();
        }
    }

    static int d(@NonNull Context context, int i11, float f11) {
        return e7.c.k(c(context, i11), Math.round(Color.alpha(r0) * f11));
    }

    public static ColorStateList e(@NonNull Context context, int i11) {
        int[] iArr = f3682j;
        iArr[0] = i11;
        s0 s0VarU = s0.u(context, null, iArr);
        try {
            return s0VarU.c(0);
        } finally {
            s0VarU.x();
        }
    }

    private static TypedValue f() {
        ThreadLocal<TypedValue> threadLocal = f3673a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
