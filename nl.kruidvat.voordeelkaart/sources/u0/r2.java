package u0;

import android.util.Size;
import androidx.camera.core.impl.w;

/* JADX INFO: compiled from: Camera2SessionOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
final class r2 implements w.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final r2 f74646a = new r2();

    r2() {
    }

    @Override // androidx.camera.core.impl.w.e
    public void a(Size size, androidx.camera.core.impl.d0<?> d0Var, w.b bVar) {
        androidx.camera.core.impl.w wVarP = d0Var.p(null);
        androidx.camera.core.impl.k kVarI0 = androidx.camera.core.impl.t.i0();
        int iQ = androidx.camera.core.impl.w.b().q();
        if (wVarP != null) {
            iQ = wVarP.q();
            bVar.b(wVarP.c());
            bVar.d(wVarP.m());
            bVar.c(wVarP.k());
            kVarI0 = wVarP.g();
        }
        bVar.t(kVarI0);
        if (d0Var instanceof androidx.camera.core.impl.u) {
            y0.p.b(size, bVar);
        }
        t0.a aVar = new t0.a(d0Var);
        bVar.y(aVar.j0(iQ));
        bVar.f(aVar.k0(v2.b()));
        bVar.k(aVar.n0(u2.b()));
        bVar.e(b3.f(aVar.m0(z0.c())));
        bVar.z(d0Var.A());
        bVar.w(d0Var.G());
        androidx.camera.core.impl.s sVarK0 = androidx.camera.core.impl.s.k0();
        sVarK0.t(t0.a.W, aVar.l0(null));
        sVarK0.t(t0.a.R, Long.valueOf(aVar.o0(-1L)));
        bVar.g(sVarK0);
        bVar.g(aVar.i0());
    }
}
