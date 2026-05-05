package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.e0;
import b1.f0;
import i1.SurfaceConfig;
import java.util.List;

/* JADX INFO: compiled from: AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    a() {
    }

    public static a a(SurfaceConfig surfaceConfig, int i11, Size size, f0 f0Var, List<e0.b> list, k kVar, int i12, Range<Integer> range, boolean z11) {
        return new b(surfaceConfig, i11, size, f0Var, list, kVar, i12, range, z11);
    }

    public abstract List<e0.b> b();

    public abstract f0 c();

    public abstract int d();

    public abstract k e();

    public abstract int f();

    public abstract Size g();

    public abstract SurfaceConfig h();

    public abstract Range<Integer> i();

    public abstract boolean j();

    public x k(k kVar) {
        return x.a(g()).g(f()).c(i()).b(c()).d(kVar).a();
    }
}
