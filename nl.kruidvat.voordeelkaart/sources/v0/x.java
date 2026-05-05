package v0;

import android.hardware.camera2.CameraCharacteristics;
import v0.b0;

/* JADX INFO: compiled from: CameraCharacteristicsBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class x implements b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final CameraCharacteristics f77081a;

    x(CameraCharacteristics cameraCharacteristics) {
        this.f77081a = cameraCharacteristics;
    }

    @Override // v0.b0.a
    public CameraCharacteristics a() {
        return this.f77081a;
    }

    @Override // v0.b0.a
    public <T> T b(CameraCharacteristics.Key<T> key) {
        return (T) this.f77081a.get(key);
    }
}
