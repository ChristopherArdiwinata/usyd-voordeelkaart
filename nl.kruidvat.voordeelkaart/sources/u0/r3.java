package u0;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.k;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import t0.a;
import u0.x;

/* JADX INFO: compiled from: ExposureControl.java */
/* JADX INFO: loaded from: classes.dex */
public class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f74647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s3 f74648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f74649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f74650d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Integer> f74651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x.c f74652f;

    r3(x xVar, v0.b0 b0Var, Executor executor) {
        this.f74647a = xVar;
        this.f74648b = new s3(b0Var, 0);
        this.f74649c = executor;
    }

    private void a() {
        c.a<Integer> aVar = this.f74651e;
        if (aVar != null) {
            aVar.f(new CameraControl$OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.f74651e = null;
        }
        x.c cVar = this.f74652f;
        if (cVar != null) {
            this.f74647a.T(cVar);
            this.f74652f = null;
        }
    }

    void b(boolean z11) {
        if (z11 == this.f74650d) {
            return;
        }
        this.f74650d = z11;
        if (z11) {
            return;
        }
        this.f74648b.b(0);
        a();
    }

    void c(a.C1072a c1072a) {
        c1072a.g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f74648b.a()), k.c.REQUIRED);
    }
}
