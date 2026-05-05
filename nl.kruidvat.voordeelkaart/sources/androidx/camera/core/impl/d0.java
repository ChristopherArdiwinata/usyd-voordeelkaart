package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import b1.a2;
import b1.g0;
import h1.b1;
import h1.f1;
import i1.k2;
import java.util.Objects;

/* JADX INFO: compiled from: UseCaseConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface d0<T extends a2> extends m1.n<T>, p {
    public static final k.a<Integer> A;
    public static final k.a<Integer> B;
    public static final k.a<Range<Integer>> C;
    public static final k.a<Boolean> D;
    public static final k.a<Boolean> E;
    public static final k.a<Boolean> F;
    public static final k.a<e0.b> G;
    public static final k.a<Integer> H;
    public static final k.a<Integer> I;
    public static final k.a<b1.b> J;
    public static final k.a<k2> K;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final k.a<w> f3927w = k.a.a("camerax.core.useCase.defaultSessionConfig", w.class);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final k.a<i> f3928x = k.a.a("camerax.core.useCase.defaultCaptureConfig", i.class);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final k.a<w.e> f3929y = k.a.a("camerax.core.useCase.sessionConfigUnpacker", w.e.class);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final k.a<i.b> f3930z = k.a.a("camerax.core.useCase.captureConfigUnpacker", i.b.class);

    /* JADX INFO: compiled from: UseCaseConfig.java */
    class a implements b1.b {
        a() {
        }

        @Override // h1.b1.b
        public b1 a(h1.c0 c0Var) {
            return new f1(c0Var);
        }
    }

    /* JADX INFO: compiled from: UseCaseConfig.java */
    public interface b<T extends a2, C extends d0<T>, B> extends g0<T> {
        C b();
    }

    static {
        Class cls = Integer.TYPE;
        A = k.a.a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        B = k.a.a("camerax.core.useCase.sessionType", cls);
        C = k.a.a("camerax.core.useCase.targetFrameRate", Range.class);
        D = k.a.a("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class);
        Class cls2 = Boolean.TYPE;
        E = k.a.a("camerax.core.useCase.zslDisabled", cls2);
        F = k.a.a("camerax.core.useCase.highResolutionDisabled", cls2);
        G = k.a.a("camerax.core.useCase.captureType", e0.b.class);
        H = k.a.a("camerax.core.useCase.previewStabilizationMode", cls);
        I = k.a.a("camerax.core.useCase.videoStabilizationMode", cls);
        J = k.a.a("camerax.core.useCase.takePictureManagerProvider", b1.b.class);
        K = k.a.a("camerax.core.useCase.streamUseCase", k2.class);
    }

    default int A() {
        return ((Integer) g(I, 0)).intValue();
    }

    default Range<Integer> B(Range<Integer> range) {
        return (Range) g(C, range);
    }

    default int E(int i11) {
        return ((Integer) g(A, Integer.valueOf(i11))).intValue();
    }

    default int G() {
        return ((Integer) g(H, 0)).intValue();
    }

    default boolean I() {
        Boolean bool = (Boolean) g(D, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    default w R() {
        return (w) a(f3927w);
    }

    default boolean S(boolean z11) {
        return ((Boolean) g(E, Boolean.valueOf(z11))).booleanValue();
    }

    default k2 V() {
        k2 k2Var = (k2) g(K, k2.DEFAULT);
        Objects.requireNonNull(k2Var);
        return k2Var;
    }

    default e0.b W() {
        return (e0.b) a(G);
    }

    default boolean c0(boolean z11) {
        return ((Boolean) g(F, Boolean.valueOf(z11))).booleanValue();
    }

    default boolean e0() {
        return b(C);
    }

    default w.e f0(w.e eVar) {
        return (w.e) g(f3929y, eVar);
    }

    default int n(int i11) {
        return ((Integer) g(B, Integer.valueOf(i11))).intValue();
    }

    default w p(w wVar) {
        return (w) g(f3927w, wVar);
    }

    default b1.b r() {
        b1.b bVar = (b1.b) g(J, new a());
        Objects.requireNonNull(bVar);
        return bVar;
    }

    default i.b s(i.b bVar) {
        return (i.b) g(f3930z, bVar);
    }

    default i u(i iVar) {
        return (i) g(f3928x, iVar);
    }
}
