package y0;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import i1.SurfaceConfig;

/* JADX INFO: compiled from: MaxPreviewSize.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtraCroppingQuirk f88526a;

    public l() {
        this((ExtraCroppingQuirk) androidx.camera.camera2.internal.compat.quirk.b.b(ExtraCroppingQuirk.class));
    }

    public Size a(Size size) {
        Size sizeD;
        ExtraCroppingQuirk extraCroppingQuirk = this.f88526a;
        return (extraCroppingQuirk == null || (sizeD = extraCroppingQuirk.d(SurfaceConfig.d.PRIV)) == null || sizeD.getWidth() * sizeD.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeD;
    }

    l(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f88526a = extraCroppingQuirk;
    }
}
