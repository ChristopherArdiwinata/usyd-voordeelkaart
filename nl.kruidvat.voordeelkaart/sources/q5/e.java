package q5;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import q4.j;

/* JADX INFO: compiled from: ViewCompatShims.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: compiled from: ViewCompatShims.java */
    static class a {
        public static AutofillId a(View view) {
            return view.getAutofillId();
        }
    }

    /* JADX INFO: compiled from: ViewCompatShims.java */
    private static class b {
        static ContentCaptureSession a(View view) {
            return view.getContentCaptureSession();
        }
    }

    /* JADX INFO: compiled from: ViewCompatShims.java */
    private static class c {
        static void a(View view, int i11) {
            view.setImportantForContentCapture(i11);
        }
    }

    public static q5.b a(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return q5.b.b(a.a(view));
        }
        return null;
    }

    public static j b(View view) {
        ContentCaptureSession contentCaptureSessionA;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionA = b.a(view)) == null) {
            return null;
        }
        return d.f(contentCaptureSessionA, view);
    }

    public static void c(View view, int i11) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.a(view, i11);
        }
    }
}
