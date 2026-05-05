package i1;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;

/* JADX INFO: compiled from: SessionProcessorSurface.java */
/* JADX INFO: loaded from: classes.dex */
public final class i2 extends DeferrableSurface {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Surface f35881o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f35882p;

    @Override // androidx.camera.core.impl.DeferrableSurface
    public com.google.common.util.concurrent.f<Surface> o() {
        return l1.n.p(this.f35881o);
    }

    public int q() {
        return this.f35882p;
    }
}
