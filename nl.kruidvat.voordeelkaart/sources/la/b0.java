package la;

import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ViewGroupUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f47066a = true;

    /* JADX INFO: compiled from: ViewGroupUtils.java */
    static class a {
        static void a(ViewGroup viewGroup, boolean z11) {
            viewGroup.suppressLayout(z11);
        }
    }

    private static void a(ViewGroup viewGroup, boolean z11) {
        if (f47066a) {
            try {
                a.a(viewGroup, z11);
            } catch (NoSuchMethodError unused) {
                f47066a = false;
            }
        }
    }

    static void b(ViewGroup viewGroup, boolean z11) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.a(viewGroup, z11);
        } else {
            a(viewGroup, z11);
        }
    }
}
