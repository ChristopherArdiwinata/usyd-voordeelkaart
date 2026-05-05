package i1;

import android.content.Context;
import android.util.Size;
import androidx.camera.core.InitializationException;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
/* JADX INFO: loaded from: classes.dex */
public interface b0 extends i1 {

    /* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
    public interface a {
        b0 a(Context context, Object obj, Set<String> set) throws InitializationException;
    }

    SurfaceConfig b(int i11, String str, int i12, Size size, k2 k2Var);

    SurfaceStreamSpecQueryResult g(int i11, String str, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.d0<?>, List<Size>> map, boolean z11, boolean z12, boolean z13, boolean z14);
}
