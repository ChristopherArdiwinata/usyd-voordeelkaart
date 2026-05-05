package u0;

import androidx.camera.core.impl.i;
import t0.a;

/* JADX INFO: compiled from: ImageCaptureOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
final class f4 extends a1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final f4 f74410c = new f4(new y0.k());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y0.k f74411b;

    private f4(y0.k kVar) {
        this.f74411b = kVar;
    }

    @Override // u0.a1, androidx.camera.core.impl.i.b
    public void a(androidx.camera.core.impl.d0<?> d0Var, i.a aVar) {
        super.a(d0Var, aVar);
        if (!(d0Var instanceof androidx.camera.core.impl.o)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        androidx.camera.core.impl.o oVar = (androidx.camera.core.impl.o) d0Var;
        a.C1072a c1072a = new a.C1072a();
        if (oVar.o0()) {
            this.f74411b.a(oVar.i0(), c1072a);
        }
        aVar.e(c1072a.c());
    }
}
