package y0;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import java.util.Iterator;
import java.util.List;
import t0.a;

/* JADX INFO: compiled from: TorchStateReset.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88516a;

    public a0() {
        this.f88516a = androidx.camera.camera2.internal.compat.quirk.b.b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public androidx.camera.core.impl.i a(androidx.camera.core.impl.i iVar) {
        i.a aVar = new i.a();
        aVar.u(iVar.k());
        Iterator<DeferrableSurface> it = iVar.i().iterator();
        while (it.hasNext()) {
            aVar.f(it.next());
        }
        aVar.e(iVar.g());
        a.C1072a c1072a = new a.C1072a();
        c1072a.f(CaptureRequest.FLASH_MODE, 0);
        aVar.e(c1072a.c());
        return aVar.h();
    }

    public boolean b(List<CaptureRequest> list, boolean z11) {
        if (!this.f88516a || !z11) {
            return false;
        }
        Iterator<CaptureRequest> it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next().get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
