package q5;

import android.os.Build;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.Objects;
import q4.j;

/* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f62463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f62464b;

    /* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
    private static class a {
        static AutofillId a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j11) {
            return contentCaptureSession.newAutofillId(autofillId, j11);
        }

        static ViewStructure b(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j11) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j11);
        }

        static void c(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        static void d(ContentCaptureSession contentCaptureSession, AutofillId autofillId) {
            contentCaptureSession.notifyViewDisappeared(autofillId);
        }

        public static void e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        static void f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }
    }

    private d(ContentCaptureSession contentCaptureSession, View view) {
        this.f62463a = contentCaptureSession;
        this.f62464b = view;
    }

    public static d f(ContentCaptureSession contentCaptureSession, View view) {
        return new d(contentCaptureSession, view);
    }

    @Override // q4.j
    public f a(AutofillId autofillId, long j11) {
        if (Build.VERSION.SDK_INT >= 29) {
            return f.i(a.b(c.a(this.f62463a), autofillId, j11));
        }
        return null;
    }

    @Override // q4.j
    public void b(AutofillId autofillId) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.d(c.a(this.f62463a), autofillId);
        }
    }

    @Override // q4.j
    public void c(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.c(c.a(this.f62463a), viewStructure);
        }
    }

    @Override // q4.j
    public AutofillId d(long j11) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionA = c.a(this.f62463a);
        b bVarA = e.a(this.f62464b);
        Objects.requireNonNull(bVarA);
        return a.a(contentCaptureSessionA, bVarA.a(), j11);
    }

    @Override // q4.j
    public void e(AutofillId autofillId, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.e(c.a(this.f62463a), autofillId, charSequence);
        }
    }

    @Override // q4.j
    public void flush() {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSessionA = c.a(this.f62463a);
            b bVarA = e.a(this.f62464b);
            Objects.requireNonNull(bVarA);
            a.f(contentCaptureSessionA, bVarA.a(), new long[]{Long.MIN_VALUE});
        }
    }
}
