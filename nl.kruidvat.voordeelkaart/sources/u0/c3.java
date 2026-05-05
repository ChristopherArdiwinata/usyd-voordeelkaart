package u0;

import android.hardware.camera2.CameraCaptureSession;
import i1.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CaptureCallbackConverter.java */
/* JADX INFO: loaded from: classes.dex */
final class c3 {
    static CameraCaptureSession.CaptureCallback a(i1.l lVar) {
        if (lVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(lVar, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : z0.a(arrayList);
    }

    static void b(i1.l lVar, List<CameraCaptureSession.CaptureCallback> list) {
        if (lVar instanceof m.a) {
            Iterator<i1.l> it = ((m.a) lVar).f().iterator();
            while (it.hasNext()) {
                b(it.next(), list);
            }
        } else if (lVar instanceof b3) {
            list.add(((b3) lVar).g());
        } else {
            list.add(new a3(lVar));
        }
    }
}
