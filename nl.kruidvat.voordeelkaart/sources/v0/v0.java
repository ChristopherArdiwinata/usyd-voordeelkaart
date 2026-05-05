package v0;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import b1.y0;
import v0.t0;

/* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class v0 implements t0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final StreamConfigurationMap f77080a;

    /* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i11) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i11);
        }
    }

    v0(StreamConfigurationMap streamConfigurationMap) {
        this.f77080a = streamConfigurationMap;
    }

    @Override // v0.t0.a
    public StreamConfigurationMap a() {
        return this.f77080a;
    }

    @Override // v0.t0.a
    public int[] d() {
        try {
            return this.f77080a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e11) {
            y0.m("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e11);
            return null;
        }
    }

    @Override // v0.t0.a
    public Size[] e() {
        return this.f77080a.getHighSpeedVideoSizes();
    }

    @Override // v0.t0.a
    public Range<Integer>[] f(Size size) throws IllegalArgumentException {
        return this.f77080a.getHighSpeedVideoFpsRangesFor(size);
    }

    @Override // v0.t0.a
    public Size[] g(int i11) {
        return a.a(this.f77080a, i11);
    }
}
