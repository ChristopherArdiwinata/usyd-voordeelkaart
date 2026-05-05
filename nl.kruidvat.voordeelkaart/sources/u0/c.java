package u0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.k;
import androidx.concurrent.futures.c;
import t0.a;
import u0.q5;

/* JADX INFO: compiled from: AndroidRZoomImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements q5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0.b0 f74308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Range<Float> f74309b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.a<Void> f74311d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f74313f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f74310c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f74312e = 1.0f;

    c(v0.b0 b0Var) {
        this.f74313f = false;
        this.f74308a = b0Var;
        this.f74309b = (Range) b0Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f74313f = b0Var.i();
    }

    @Override // u0.q5.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f74311d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f11 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f11 == null) {
                return;
            }
            if (this.f74312e == f11.floatValue()) {
                this.f74311d.c(null);
                this.f74311d = null;
            }
        }
    }

    @Override // u0.q5.b
    public float b() {
        return ((Float) this.f74309b.getLower()).floatValue();
    }

    @Override // u0.q5.b
    public void c(a.C1072a c1072a) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f74310c);
        k.c cVar = k.c.REQUIRED;
        c1072a.g(key, fValueOf, cVar);
        if (this.f74313f) {
            w0.b.a(c1072a, cVar);
        }
    }

    @Override // u0.q5.b
    public void d() {
        this.f74310c = 1.0f;
        c.a<Void> aVar = this.f74311d;
        if (aVar != null) {
            aVar.f(new CameraControl$OperationCanceledException("Camera is not active."));
            this.f74311d = null;
        }
    }

    @Override // u0.q5.b
    public float e() {
        return ((Float) this.f74309b.getUpper()).floatValue();
    }
}
