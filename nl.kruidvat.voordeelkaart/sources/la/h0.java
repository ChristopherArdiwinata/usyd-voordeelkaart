package la;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi29.java */
/* JADX INFO: loaded from: classes3.dex */
class h0 extends g0 {
    h0() {
    }

    @Override // la.d0
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // la.f0, la.d0
    public void d(View view, int i11, int i12, int i13, int i14) {
        view.setLeftTopRightBottom(i11, i12, i13, i14);
    }

    @Override // la.d0
    public void e(View view, float f11) {
        view.setTransitionAlpha(f11);
    }

    @Override // la.g0, la.d0
    public void f(View view, int i11) {
        view.setTransitionVisibility(i11);
    }

    @Override // la.e0, la.d0
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // la.e0, la.d0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
