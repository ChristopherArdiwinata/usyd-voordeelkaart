package i1;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;

/* JADX INFO: compiled from: ImmediateSurface.java */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends DeferrableSurface {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Surface f35874o;

    public h1(Surface surface, Size size, int i11) {
        super(size, i11);
        this.f35874o = surface;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    public com.google.common.util.concurrent.f<Surface> o() {
        return l1.n.p(this.f35874o);
    }

    public h1(Surface surface) {
        this.f35874o = surface;
    }
}
