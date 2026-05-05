package v1;

import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.t;
import java.util.List;

/* JADX INFO: compiled from: StreamSharingConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements d0<g>, androidx.camera.core.impl.q, m1.o {
    static final k.a<List<e0.b>> Q = k.a.a("camerax.core.streamSharing.captureTypes", List.class);
    private final t P;

    i(t tVar) {
        this.P = tVar;
    }

    public List<e0.b> h0() {
        return (List) a(Q);
    }

    @Override // androidx.camera.core.impl.v
    public androidx.camera.core.impl.k m() {
        return this.P;
    }
}
