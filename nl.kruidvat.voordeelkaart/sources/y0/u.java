package y0;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import i1.SurfaceConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ResolutionCorrector.java */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtraCroppingQuirk f88542a;

    public u() {
        this((ExtraCroppingQuirk) androidx.camera.camera2.internal.compat.quirk.b.b(ExtraCroppingQuirk.class));
    }

    public List<Size> a(SurfaceConfig.d dVar, List<Size> list) {
        Size sizeD;
        ExtraCroppingQuirk extraCroppingQuirk = this.f88542a;
        if (extraCroppingQuirk == null || (sizeD = extraCroppingQuirk.d(dVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeD);
        for (Size size : list) {
            if (!size.equals(sizeD)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    u(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f88542a = extraCroppingQuirk;
    }
}
