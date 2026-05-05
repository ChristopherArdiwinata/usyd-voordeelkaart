package v0;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* JADX INFO: compiled from: StreamConfigurationMapCompatApi23Impl.java */
/* JADX INFO: loaded from: classes.dex */
class u0 extends v0 {
    u0(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // v0.t0.a
    public long b(int i11, Size size) {
        return this.f77080a.getOutputMinFrameDuration(i11, size);
    }

    @Override // v0.t0.a
    public Size[] c(int i11) {
        return this.f77080a.getOutputSizes(i11);
    }
}
