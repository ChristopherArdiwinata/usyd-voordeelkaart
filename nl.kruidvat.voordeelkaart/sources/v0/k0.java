package v0;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import b1.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v0.c0;

/* JADX INFO: compiled from: CameraDeviceCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class k0 implements c0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraDevice f77031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f77032b;

    /* JADX INFO: compiled from: CameraDeviceCompatBaseImpl.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f77033a;

        a(Handler handler) {
            this.f77033a = handler;
        }
    }

    k0(CameraDevice cameraDevice, Object obj) {
        this.f77031a = (CameraDevice) n7.g.g(cameraDevice);
        this.f77032b = obj;
    }

    private static void b(CameraDevice cameraDevice, List<w0.i> list) {
        String id2 = cameraDevice.getId();
        Iterator<w0.i> it = list.iterator();
        while (it.hasNext()) {
            String strC = it.next().c();
            if (strC != null && !strC.isEmpty()) {
                y0.l("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + strC + ". Ignoring.");
            }
        }
    }

    static void c(CameraDevice cameraDevice, w0.o oVar) {
        n7.g.g(cameraDevice);
        n7.g.g(oVar);
        n7.g.g(oVar.e());
        List<w0.i> listC = oVar.c();
        if (listC == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (oVar.a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        b(cameraDevice, listC);
    }

    static List<Surface> d(List<w0.i> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<w0.i> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().d());
        }
        return arrayList;
    }
}
