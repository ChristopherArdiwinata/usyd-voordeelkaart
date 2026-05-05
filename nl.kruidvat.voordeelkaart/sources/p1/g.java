package p1;

import android.media.MediaCodec;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import b1.g1;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: SurfaceSorter.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f59242a;

    public g() {
        this.f59242a = androidx.camera.core.internal.compat.quirk.a.b(SurfaceOrderQuirk.class) != null;
    }

    public static /* synthetic */ int a(g gVar, w.f fVar, w.f fVar2) {
        gVar.getClass();
        return gVar.b(fVar.f()) - gVar.b(fVar2.f());
    }

    private int b(DeferrableSurface deferrableSurface) {
        if (deferrableSurface.g() == MediaCodec.class) {
            return 2;
        }
        return (deferrableSurface.g() == g1.class || deferrableSurface.g() == v1.g.class) ? 0 : 1;
    }

    public void c(List<w.f> list) {
        if (this.f59242a) {
            Collections.sort(list, new Comparator() { // from class: p1.f
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return g.a(this.f59241a, (w.f) obj, (w.f) obj2);
                }
            });
        }
    }
}
