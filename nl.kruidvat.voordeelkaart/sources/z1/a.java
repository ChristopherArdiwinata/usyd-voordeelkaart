package z1;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.Iterator;
import java.util.List;
import z1.d;

/* JADX INFO: compiled from: AggregatedCameraDeviceSetupCompat.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d> f91321a;

    a(List<d> list) {
        this.f91321a = list;
    }

    @Override // z1.d
    public d.a a(SessionConfiguration sessionConfiguration) throws CameraAccessException {
        Iterator<d> it = this.f91321a.iterator();
        while (it.hasNext()) {
            d.a aVarA = it.next().a(sessionConfiguration);
            if (aVarA.a() != 0) {
                return aVarA;
            }
        }
        return new d.a(0, 0, 0L);
    }
}
