package androidx.camera.core.impl;

import androidx.camera.core.impl.k;
import i1.f1;
import i1.h2;
import java.util.List;

/* JADX INFO: compiled from: CameraConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface f extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k.a<e0> f3947a = k.a.a("camerax.core.camera.useCaseConfigFactory", e0.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k.a<f1> f3948b = k.a.a("camerax.core.camera.compatibilityId", f1.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k.a<Integer> f3949c = k.a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k.a<h2> f3950d = k.a.a("camerax.core.camera.SessionProcessor", h2.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k.a<Boolean> f3951e = k.a.a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k.a<Boolean> f3952f = k.a.a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k.a<a> f3953g = k.a.a("camerax.core.camera.PostviewFormatSelector", a.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k.a<Boolean> f3954h = k.a.a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f3955i = new a() { // from class: i1.x
        @Override // androidx.camera.core.impl.f.a
        public final int a(int i11, List list) {
            return androidx.camera.core.impl.f.O(i11, list);
        }
    };

    /* JADX INFO: compiled from: CameraConfig.java */
    public interface a {
        int a(int i11, List<Integer> list);
    }

    static /* synthetic */ int O(int i11, List list) {
        if (list.contains(35)) {
            return 35;
        }
        if (list.contains(256)) {
            return 256;
        }
        return list.contains(4101) ? 4101 : 0;
    }

    default h2 H(h2 h2Var) {
        return (h2) g(f3950d, h2Var);
    }

    default a J() {
        return (a) g(f3953g, f3955i);
    }

    default boolean T() {
        return ((Boolean) g(f3952f, Boolean.FALSE)).booleanValue();
    }

    f1 a0();

    default boolean b0() {
        return ((Boolean) g(f3954h, Boolean.FALSE)).booleanValue();
    }

    default e0 j() {
        return (e0) g(f3947a, e0.f3946a);
    }

    default int x() {
        return ((Integer) g(f3949c, 0)).intValue();
    }
}
