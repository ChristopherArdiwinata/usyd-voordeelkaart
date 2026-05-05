package i1;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Size;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SessionProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface h2 {
    void a();

    int b(p2 p2Var, a aVar);

    default int c(androidx.camera.core.impl.k kVar, p2 p2Var, a aVar) {
        return -1;
    }

    void d();

    void e();

    default Map<Integer, List<Size>> f(Size size) {
        return Collections.EMPTY_MAP;
    }

    int g(boolean z11, p2 p2Var, a aVar);

    default List<Pair<CameraCharacteristics.Key, Object>> h() {
        return Collections.EMPTY_LIST;
    }

    void i(e2 e2Var);

    void j(androidx.camera.core.impl.k kVar);

    androidx.camera.core.impl.w k(b1.p pVar, y1 y1Var);

    /* JADX INFO: compiled from: SessionProcessor.java */
    public interface a {
        default void a(int i11) {
        }

        default void b(int i11) {
        }

        default void e(int i11) {
        }

        default void onCaptureProcessProgressed(int i11) {
        }

        default void onCaptureSequenceAborted(int i11) {
        }

        default void c(int i11, long j11) {
        }

        default void d(long j11, int i11, v vVar) {
        }
    }
}
