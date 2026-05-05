package la;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi23.java */
/* JADX INFO: loaded from: classes3.dex */
class g0 extends f0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f47097g = true;

    /* JADX INFO: compiled from: ViewUtilsApi23.java */
    static class a {
        static void a(View view, int i11) {
            view.setTransitionVisibility(i11);
        }
    }

    g0() {
    }

    @Override // la.d0
    public void f(View view, int i11) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i11);
        } else if (f47097g) {
            try {
                a.a(view, i11);
            } catch (NoSuchMethodError unused) {
                f47097g = false;
            }
        }
    }
}
