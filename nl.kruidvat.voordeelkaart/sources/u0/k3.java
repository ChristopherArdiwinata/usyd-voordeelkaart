package u0;

import android.hardware.camera2.CameraDevice;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.List;
import java.util.Map;
import u0.z4;

/* JADX INFO: compiled from: CaptureSessionInterface.java */
/* JADX INFO: loaded from: classes.dex */
interface k3 {
    void a(List<androidx.camera.core.impl.i> list);

    boolean b();

    com.google.common.util.concurrent.f<Void> c(androidx.camera.core.impl.w wVar, CameraDevice cameraDevice, z4.a aVar);

    void close();

    void d();

    com.google.common.util.concurrent.f<Void> e(boolean z11);

    List<androidx.camera.core.impl.i> f();

    androidx.camera.core.impl.w g();

    void h(androidx.camera.core.impl.w wVar);

    void i(Map<DeferrableSurface, Long> map);
}
