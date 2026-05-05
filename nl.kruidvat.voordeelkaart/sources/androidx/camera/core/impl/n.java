package androidx.camera.core.impl;

import androidx.camera.core.g;
import androidx.camera.core.impl.k;
import b1.v0;

/* JADX INFO: compiled from: ImageAnalysisConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements d0<androidx.camera.core.g>, q, m1.o {
    public static final k.a<Integer> Q = k.a.a("camerax.core.imageAnalysis.backpressureStrategy", g.b.class);
    public static final k.a<Integer> R = k.a.a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);
    public static final k.a<v0> S = k.a.a("camerax.core.imageAnalysis.imageReaderProxyProvider", v0.class);
    public static final k.a<Integer> T = k.a.a("camerax.core.imageAnalysis.outputImageFormat", g.e.class);
    public static final k.a<Boolean> U = k.a.a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);
    public static final k.a<Boolean> V = k.a.a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);
    private final t P;

    public n(t tVar) {
        this.P = tVar;
    }

    public int h0(int i11) {
        return ((Integer) g(Q, Integer.valueOf(i11))).intValue();
    }

    public int i0(int i11) {
        return ((Integer) g(R, Integer.valueOf(i11))).intValue();
    }

    public v0 j0() {
        return (v0) g(S, null);
    }

    public Boolean k0(Boolean bool) {
        return (Boolean) g(U, bool);
    }

    public int l0(int i11) {
        return ((Integer) g(T, Integer.valueOf(i11))).intValue();
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.P;
    }

    public Boolean m0(Boolean bool) {
        return (Boolean) g(V, bool);
    }

    @Override // androidx.camera.core.impl.p
    public int o() {
        return 35;
    }
}
