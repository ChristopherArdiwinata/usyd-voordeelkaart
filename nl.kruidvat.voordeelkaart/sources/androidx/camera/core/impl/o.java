package androidx.camera.core.impl;

import androidx.camera.core.impl.k;
import b1.p0;
import i1.v0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageCaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class o implements d0<p0>, q, m1.g {
    public static final k.a<Integer> Q;
    public static final k.a<Integer> R;
    public static final k.a<v0> S;
    public static final k.a<Integer> T;
    public static final k.a<Integer> U;
    public static final k.a<Integer> V;
    public static final k.a<b1.v0> W;
    public static final k.a<Boolean> X;
    public static final k.a<Integer> Y;
    public static final k.a<Integer> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final k.a<p0.j> f3987a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final k.a<u1.c> f3988b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final k.a<Boolean> f3989c0;
    private final t P;

    static {
        Class cls = Integer.TYPE;
        Q = k.a.a("camerax.core.imageCapture.captureMode", cls);
        R = k.a.a("camerax.core.imageCapture.flashMode", cls);
        S = k.a.a("camerax.core.imageCapture.captureBundle", v0.class);
        T = k.a.a("camerax.core.imageCapture.bufferFormat", Integer.class);
        U = k.a.a("camerax.core.imageCapture.outputFormat", Integer.class);
        V = k.a.a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        W = k.a.a("camerax.core.imageCapture.imageReaderProxyProvider", b1.v0.class);
        X = k.a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        Y = k.a.a("camerax.core.imageCapture.flashType", cls);
        Z = k.a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        f3987a0 = k.a.a("camerax.core.imageCapture.screenFlash", p0.j.class);
        f3988b0 = k.a.a("camerax.core.useCase.postviewResolutionSelector", u1.c.class);
        f3989c0 = k.a.a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public o(t tVar) {
        this.P = tVar;
    }

    public v0 h0(v0 v0Var) {
        return (v0) g(S, v0Var);
    }

    public int i0() {
        return ((Integer) a(Q)).intValue();
    }

    public int j0(int i11) {
        return ((Integer) g(R, Integer.valueOf(i11))).intValue();
    }

    public int k0(int i11) {
        return ((Integer) g(Y, Integer.valueOf(i11))).intValue();
    }

    public b1.v0 l0() {
        return (b1.v0) g(W, null);
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.P;
    }

    public Executor m0(Executor executor) {
        return (Executor) g(m1.g.L, executor);
    }

    public p0.j n0() {
        return (p0.j) g(f3987a0, null);
    }

    @Override // androidx.camera.core.impl.p
    public int o() {
        return ((Integer) a(p.f3990j)).intValue();
    }

    public boolean o0() {
        return b(Q);
    }
}
