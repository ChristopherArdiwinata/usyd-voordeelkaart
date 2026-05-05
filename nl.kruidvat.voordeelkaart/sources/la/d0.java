package la;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: ViewUtilsApi19.java */
/* JADX INFO: loaded from: classes3.dex */
class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f47075a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f47076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f47077c;

    /* JADX INFO: compiled from: ViewUtilsApi19.java */
    static class a {
        static float a(View view) {
            return view.getTransitionAlpha();
        }

        static void b(View view, float f11) {
            view.setTransitionAlpha(f11);
        }
    }

    d0() {
    }

    public float b(View view) {
        if (f47075a) {
            try {
                return a.a(view);
            } catch (NoSuchMethodError unused) {
                f47075a = false;
            }
        }
        return view.getAlpha();
    }

    public void d(View view, int i11, int i12, int i13, int i14) {
        throw null;
    }

    public void e(View view, float f11) {
        if (f47075a) {
            try {
                a.b(view, f11);
                return;
            } catch (NoSuchMethodError unused) {
                f47075a = false;
            }
        }
        view.setAlpha(f11);
    }

    public void f(View view, int i11) {
        if (!f47077c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f47076b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f47077c = true;
        }
        Field field = f47076b;
        if (field != null) {
            try {
                f47076b.setInt(view, i11 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void g(View view, Matrix matrix) {
        throw null;
    }

    public void h(View view, Matrix matrix) {
        throw null;
    }

    public void a(View view) {
    }

    public void c(View view) {
    }
}
