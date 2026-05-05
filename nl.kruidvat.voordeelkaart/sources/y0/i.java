package y0;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import b1.y0;
import i1.d2;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ForceCloseDeferrableSurface.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f88524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f88525c;

    public i(d2 d2Var, d2 d2Var2) {
        this.f88523a = d2Var2.a(TextureViewIsClosedQuirk.class);
        this.f88524b = d2Var.a(PreviewOrientationIncorrectQuirk.class);
        this.f88525c = d2Var.a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public void a(List<DeferrableSurface> list) {
        if (!b() || list == null) {
            return;
        }
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        y0.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    public boolean b() {
        return this.f88523a || this.f88524b || this.f88525c;
    }
}
