package u0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.view.AbstractC1396f0;
import java.util.concurrent.Executor;
import t0.a;
import u0.x;

/* JADX INFO: compiled from: ZoomControl.java */
/* JADX INFO: loaded from: classes.dex */
final class q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f74629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f74630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r5 f74631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.view.k0<b1.c2> f74632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f74633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f74634f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private x.c f74635g = new a();

    /* JADX INFO: compiled from: ZoomControl.java */
    class a implements x.c {
        a() {
        }

        @Override // u0.x.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            q5.this.f74633e.a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: compiled from: ZoomControl.java */
    interface b {
        void a(TotalCaptureResult totalCaptureResult);

        float b();

        void c(a.C1072a c1072a);

        void d();

        float e();
    }

    q5(x xVar, v0.b0 b0Var, Executor executor) {
        this.f74629a = xVar;
        this.f74630b = executor;
        b bVarB = b(b0Var);
        this.f74633e = bVarB;
        r5 r5Var = new r5(bVarB.e(), bVarB.b());
        this.f74631c = r5Var;
        r5Var.e(1.0f);
        this.f74632d = new androidx.view.k0<>(m1.f.e(r5Var));
        xVar.t(this.f74635g);
    }

    private static b b(v0.b0 b0Var) {
        return e(b0Var) ? new c(b0Var) : new o3(b0Var);
    }

    private static Range<Float> c(v0.b0 b0Var) {
        try {
            return (Range) b0Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e11) {
            b1.y0.m("ZoomControl", "AssertionError, fail to get camera characteristic.", e11);
            return null;
        }
    }

    static boolean e(v0.b0 b0Var) {
        return Build.VERSION.SDK_INT >= 30 && c(b0Var) != null;
    }

    private void g(b1.c2 c2Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f74632d.n(c2Var);
        } else {
            this.f74632d.l(c2Var);
        }
    }

    void a(a.C1072a c1072a) {
        this.f74633e.c(c1072a);
    }

    AbstractC1396f0<b1.c2> d() {
        return this.f74632d;
    }

    void f(boolean z11) {
        b1.c2 c2VarE;
        if (this.f74634f == z11) {
            return;
        }
        this.f74634f = z11;
        if (z11) {
            return;
        }
        synchronized (this.f74631c) {
            this.f74631c.e(1.0f);
            c2VarE = m1.f.e(this.f74631c);
        }
        g(c2VarE);
        this.f74633e.d();
        this.f74629a.f0();
    }
}
