package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class z {

    /* JADX INFO: compiled from: ViewUtils.java */
    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f17946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f17947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f17948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f17949d;

        a(boolean z11, boolean z12, boolean z13, d dVar) {
            this.f17946a = z11;
            this.f17947b = z12;
            this.f17948c = z13;
            this.f17949d = dVar;
        }

        @Override // com.google.android.material.internal.z.d
        @NonNull
        public WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull e eVar) {
            if (this.f17946a) {
                eVar.f17955d += windowInsetsCompat.i();
            }
            boolean zL = z.l(view);
            if (this.f17947b) {
                if (zL) {
                    eVar.f17954c += windowInsetsCompat.j();
                } else {
                    eVar.f17952a += windowInsetsCompat.j();
                }
            }
            if (this.f17948c) {
                if (zL) {
                    eVar.f17952a += windowInsetsCompat.k();
                } else {
                    eVar.f17954c += windowInsetsCompat.k();
                }
            }
            eVar.a(view);
            d dVar = this.f17949d;
            return dVar != null ? dVar.a(view, windowInsetsCompat, eVar) : windowInsetsCompat;
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class b implements androidx.core.view.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f17950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f17951b;

        b(d dVar, e eVar) {
            this.f17950a = dVar;
            this.f17951b = eVar;
        }

        @Override // androidx.core.view.b0
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            return this.f17950a.a(view, windowInsetsCompat, new e(this.f17951b));
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public interface d {
        WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, e eVar);
    }

    @NonNull
    public static Rect b(@NonNull View view, @NonNull View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i13 = i11 - iArr2[0];
        int i14 = i12 - iArr2[1];
        return new Rect(i13, i14, view2.getWidth() + i13, view2.getHeight() + i14);
    }

    @NonNull
    public static Rect c(@NonNull View view) {
        return d(view, 0);
    }

    @NonNull
    public static Rect d(@NonNull View view, int i11) {
        return new Rect(view.getLeft(), view.getTop() + i11, view.getRight(), view.getBottom() + i11);
    }

    public static void e(@NonNull View view, AttributeSet attributeSet, int i11, int i12, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, xr.l.f88279x2, i11, i12);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88288y2, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(xr.l.f88297z2, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(xr.l.A2, false);
        typedArrayObtainStyledAttributes.recycle();
        f(view, new a(z11, z12, z13, dVar));
    }

    public static void f(@NonNull View view, @NonNull d dVar) {
        ViewCompat.u0(view, new b(dVar, new e(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        n(view);
    }

    public static float g(@NonNull Context context, int i11) {
        return TypedValue.applyDimension(1, i11, context.getResources().getDisplayMetrics());
    }

    public static Integer h(@NonNull View view) {
        ColorStateList colorStateListF = com.google.android.material.drawable.c.f(view.getBackground());
        if (colorStateListF != null) {
            return Integer.valueOf(colorStateListF.getDefaultColor());
        }
        return null;
    }

    private static InputMethodManager i(@NonNull View view) {
        return (InputMethodManager) b7.a.k(view.getContext(), InputMethodManager.class);
    }

    public static float j(@NonNull View view) {
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        return elevation;
    }

    public static void k(@NonNull View view, boolean z11) {
        WindowInsetsControllerCompat windowInsetsControllerCompatI;
        if (z11 && (windowInsetsControllerCompatI = ViewCompat.I(view)) != null) {
            windowInsetsControllerCompatI.a(WindowInsetsCompat.p.d());
            return;
        }
        InputMethodManager inputMethodManagerI = i(view);
        if (inputMethodManagerI != null) {
            inputMethodManagerI.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean l(View view) {
        return view.getLayoutDirection() == 1;
    }

    public static PorterDuff.Mode m(int i11, PorterDuff.Mode mode) {
        if (i11 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i11 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i11 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i11) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void n(@NonNull View view) {
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void o(@NonNull final View view, final boolean z11) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.y
            @Override // java.lang.Runnable
            public final void run() {
                z.p(view, z11);
            }
        });
    }

    public static void p(@NonNull View view, boolean z11) {
        WindowInsetsControllerCompat windowInsetsControllerCompatI;
        if (!z11 || (windowInsetsControllerCompatI = ViewCompat.I(view)) == null) {
            i(view).showSoftInput(view, 1);
        } else {
            windowInsetsControllerCompatI.e(WindowInsetsCompat.p.d());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f17955d;

        public e(int i11, int i12, int i13, int i14) {
            this.f17952a = i11;
            this.f17953b = i12;
            this.f17954c = i13;
            this.f17955d = i14;
        }

        public void a(View view) {
            view.setPaddingRelative(this.f17952a, this.f17953b, this.f17954c, this.f17955d);
        }

        public e(@NonNull e eVar) {
            this.f17952a = eVar.f17952a;
            this.f17953b = eVar.f17953b;
            this.f17954c = eVar.f17954c;
            this.f17955d = eVar.f17955d;
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NonNull View view) {
            view.removeOnAttachStateChangeListener(this);
            view.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
