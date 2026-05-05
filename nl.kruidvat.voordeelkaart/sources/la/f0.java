package la;

import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi22.java */
/* JADX INFO: loaded from: classes3.dex */
class f0 extends e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f47096f = true;

    /* JADX INFO: compiled from: ViewUtilsApi22.java */
    static class a {
        static void a(View view, int i11, int i12, int i13, int i14) {
            view.setLeftTopRightBottom(i11, i12, i13, i14);
        }
    }

    f0() {
    }

    @Override // la.d0
    public void d(View view, int i11, int i12, int i13, int i14) {
        if (f47096f) {
            try {
                a.a(view, i11, i12, i13, i14);
            } catch (NoSuchMethodError unused) {
                f47096f = false;
            }
        }
    }
}
