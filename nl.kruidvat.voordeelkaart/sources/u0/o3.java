package u0;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.k;
import androidx.concurrent.futures.c;
import t0.a;
import u0.q5;

/* JADX INFO: compiled from: CropRegionZoomImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class o3 implements q5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0.b0 f74585a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c.a<Void> f74587c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f74586b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f74588d = null;

    o3(v0.b0 b0Var) {
        this.f74585a = b0Var;
    }

    @Override // u0.q5.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f74587c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f74588d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f74587c.c(null);
            this.f74587c = null;
            this.f74588d = null;
        }
    }

    @Override // u0.q5.b
    public float b() {
        return 1.0f;
    }

    @Override // u0.q5.b
    public void c(a.C1072a c1072a) {
        Rect rect = this.f74586b;
        if (rect != null) {
            c1072a.g(CaptureRequest.SCALER_CROP_REGION, rect, k.c.REQUIRED);
        }
    }

    @Override // u0.q5.b
    public void d() {
        this.f74588d = null;
        this.f74586b = null;
        c.a<Void> aVar = this.f74587c;
        if (aVar != null) {
            aVar.f(new CameraControl$OperationCanceledException("Camera is not active."));
            this.f74587c = null;
        }
    }

    @Override // u0.q5.b
    public float e() {
        Float f11 = (Float) this.f74585a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f11 == null) {
            return 1.0f;
        }
        return f11.floatValue() < b() ? b() : f11.floatValue();
    }
}
