package u0;

import android.content.Context;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;

/* JADX INFO: compiled from: Camera2UseCaseConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class s2 implements androidx.camera.core.impl.e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p3 f74685b;

    public s2(Context context) {
        this.f74685b = p3.c(context);
    }

    @Override // androidx.camera.core.impl.e0
    public androidx.camera.core.impl.k a(e0.b bVar, int i11) {
        androidx.camera.core.impl.s sVarK0 = androidx.camera.core.impl.s.k0();
        w.b bVar2 = new w.b();
        bVar2.y(l5.b(bVar, i11));
        sVarK0.t(androidx.camera.core.impl.d0.f3927w, bVar2.p());
        sVarK0.t(androidx.camera.core.impl.d0.f3929y, r2.f74646a);
        i.a aVar = new i.a();
        aVar.u(l5.a(bVar, i11));
        sVarK0.t(androidx.camera.core.impl.d0.f3928x, aVar.h());
        sVarK0.t(androidx.camera.core.impl.d0.f3930z, bVar == e0.b.IMAGE_CAPTURE ? f4.f74410c : a1.f74295a);
        if (bVar == e0.b.PREVIEW) {
            sVarK0.t(androidx.camera.core.impl.q.f3999s, this.f74685b.f());
        }
        sVarK0.t(androidx.camera.core.impl.q.f3994n, Integer.valueOf(this.f74685b.d(true).getRotation()));
        if (bVar == e0.b.VIDEO_CAPTURE || bVar == e0.b.STREAM_SHARING) {
            sVarK0.t(androidx.camera.core.impl.d0.E, Boolean.TRUE);
        }
        return androidx.camera.core.impl.t.j0(sVarK0);
    }
}
