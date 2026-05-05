package i1;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import e1.ResolvedFeatureGroup;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraInfoInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface d0 extends b1.p {
    Set<Integer> a();

    Set<b1.f0> b();

    void e(l lVar);

    String f();

    Rect g();

    List<Size> i(int i11);

    Object j();

    d2 k();

    List<Size> l(int i11);

    void m(Executor executor, l lVar);

    default Set<Integer> n() {
        return Collections.EMPTY_SET;
    }

    default void o(b1.u uVar) {
        r2.b(uVar);
    }

    default boolean p(ResolvedFeatureGroup bVar, b1.m1 m1Var) {
        for (d1.b bVar2 : bVar.a()) {
            if (!bVar2.d(this, m1Var)) {
                b1.y0.a("CameraInfoInternal", bVar2 + " is not supported.");
                return false;
            }
        }
        try {
            r2.c(this, m1Var, false, bVar);
            return true;
        } catch (CameraUseCaseAdapter.CameraException | IllegalArgumentException e11) {
            b1.y0.b("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e11);
            return false;
        }
    }

    default d0 getImplementation() {
        return this;
    }
}
