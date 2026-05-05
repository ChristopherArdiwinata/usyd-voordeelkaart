package la;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi21.java */
/* JADX INFO: loaded from: classes3.dex */
class e0 extends d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f47094d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f47095e = true;

    /* JADX INFO: compiled from: ViewUtilsApi21.java */
    static class a {
        static void a(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        static void b(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    e0() {
    }

    @Override // la.d0
    public void g(View view, Matrix matrix) {
        if (f47094d) {
            try {
                a.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f47094d = false;
            }
        }
    }

    @Override // la.d0
    public void h(View view, Matrix matrix) {
        if (f47095e) {
            try {
                a.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f47095e = false;
            }
        }
    }
}
