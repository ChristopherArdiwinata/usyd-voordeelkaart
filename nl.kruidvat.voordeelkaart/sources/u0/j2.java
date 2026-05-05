package u0;

import a1.l;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class j2 {

    /* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
    static class a {
        static CaptureRequest.Builder a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    private static void a(androidx.camera.core.impl.i iVar, CaptureRequest.Builder builder) {
        Range<Integer> rangeE = iVar.e();
        if (!rangeE.equals(androidx.camera.core.impl.x.f4032a)) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeE);
        }
        b1.y0.a("Camera2CaptureRequestBuilder", "applyAeFpsRange: expectedFrameRateRange = " + rangeE);
    }

    private static void b(CaptureRequest.Builder builder, androidx.camera.core.impl.k kVar) {
        a1.l lVarD = l.a.e(kVar).d();
        for (k.a<?> aVar : lVarD.e()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            try {
                builder.set(key, lVarD.a(aVar));
            } catch (IllegalArgumentException unused) {
                b1.y0.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    private static void c(CaptureRequest.Builder builder, int i11, y0.z zVar) {
        for (Map.Entry<CaptureRequest.Key<?>, Object> entry : zVar.a(i11).entrySet()) {
            builder.set(entry.getKey(), entry.getValue());
        }
    }

    static void d(androidx.camera.core.impl.i iVar, CaptureRequest.Builder builder) {
        Integer numH = h(iVar);
        if (numH != null) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numH);
        }
        b1.y0.a("Camera2CaptureRequestBuilder", "applyVideoStabilization: mode = " + numH);
    }

    public static CaptureRequest e(androidx.camera.core.impl.i iVar, CameraDevice cameraDevice, Map<DeferrableSurface, Surface> map, boolean z11, y0.z zVar) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> listG = g(iVar.i(), map);
        if (listG.isEmpty()) {
            return null;
        }
        i1.v vVarD = iVar.d();
        if (iVar.k() == 5 && vVarD != null && (vVarD.f() instanceof TotalCaptureResult)) {
            b1.y0.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = a.a(cameraDevice, (TotalCaptureResult) vVarD.f());
        } else {
            b1.y0.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (iVar.k() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z11 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(iVar.k());
            }
        }
        c(builderCreateCaptureRequest, iVar.k(), zVar);
        a(iVar, builderCreateCaptureRequest);
        d(iVar, builderCreateCaptureRequest);
        androidx.camera.core.impl.k kVarG = iVar.g();
        k.a<Integer> aVar = androidx.camera.core.impl.i.f3964i;
        if (kVarG.b(aVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) iVar.g().a(aVar));
        }
        androidx.camera.core.impl.k kVarG2 = iVar.g();
        k.a<Integer> aVar2 = androidx.camera.core.impl.i.f3965j;
        if (kVarG2.b(aVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) iVar.g().a(aVar2)).byteValue()));
        }
        b(builderCreateCaptureRequest, iVar.g());
        Iterator<Surface> it = listG.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget(it.next());
        }
        builderCreateCaptureRequest.setTag(iVar.j());
        return builderCreateCaptureRequest.build();
    }

    public static CaptureRequest f(androidx.camera.core.impl.i iVar, CameraDevice cameraDevice, y0.z zVar) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        b1.y0.a("Camera2CaptureRequestBuilder", "template type = " + iVar.k());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(iVar.k());
        c(builderCreateCaptureRequest, iVar.k(), zVar);
        a(iVar, builderCreateCaptureRequest);
        b(builderCreateCaptureRequest, iVar.g());
        return builderCreateCaptureRequest.build();
    }

    private static List<Surface> g(List<DeferrableSurface> list, Map<DeferrableSurface, Surface> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            Surface surface = map.get(it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }

    static Integer h(androidx.camera.core.impl.i iVar) {
        if (iVar.h() == 1 || iVar.l() == 1) {
            return 0;
        }
        if (iVar.h() == 2) {
            return 2;
        }
        return iVar.l() == 2 ? 1 : null;
    }
}
