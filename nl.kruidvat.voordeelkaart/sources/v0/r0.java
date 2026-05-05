package v0;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.Set;

/* JADX INFO: compiled from: CameraManagerCompatApi30Impl.java */
/* JADX INFO: loaded from: classes.dex */
class r0 extends q0 {
    r0(Context context) {
        super(context);
    }

    @Override // v0.s0, v0.o0.b
    public Set<Set<String>> d() throws CameraAccessExceptionCompat {
        try {
            return this.f77066a.getConcurrentCameraIds();
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.e(e11);
        }
    }
}
