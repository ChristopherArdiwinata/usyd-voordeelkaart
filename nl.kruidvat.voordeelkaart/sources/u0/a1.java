package u0;

import androidx.camera.core.impl.i;

/* JADX INFO: compiled from: Camera2CaptureOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
class a1 implements i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a1 f74295a = new a1();

    a1() {
    }

    @Override // androidx.camera.core.impl.i.b
    public void a(androidx.camera.core.impl.d0<?> d0Var, i.a aVar) {
        androidx.camera.core.impl.i iVarU = d0Var.u(null);
        androidx.camera.core.impl.k kVarI0 = androidx.camera.core.impl.t.i0();
        int iK = androidx.camera.core.impl.i.b().k();
        if (iVarU != null) {
            iK = iVarU.k();
            aVar.a(iVarU.c());
            kVarI0 = iVarU.g();
        }
        aVar.r(kVarI0);
        t0.a aVar2 = new t0.a(d0Var);
        aVar.u(aVar2.j0(iK));
        aVar.c(b3.f(aVar2.m0(z0.c())));
        aVar.e(aVar2.i0());
    }
}
