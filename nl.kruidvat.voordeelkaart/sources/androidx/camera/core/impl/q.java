package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.camera.core.impl.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ImageOutputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface q extends v {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k.a<Integer> f3993m = k.a.a("camerax.core.imageOutput.targetAspectRatio", b1.a.class);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k.a<Integer> f3994n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final k.a<Integer> f3995o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final k.a<Integer> f3996p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final k.a<Size> f3997q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final k.a<Size> f3998r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final k.a<Size> f3999s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k.a<List<Pair<Integer, Size[]>>> f4000t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k.a<u1.c> f4001u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final k.a<List<Size>> f4002v;

    static {
        Class cls = Integer.TYPE;
        f3994n = k.a.a("camerax.core.imageOutput.targetRotation", cls);
        f3995o = k.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        f3996p = k.a.a("camerax.core.imageOutput.mirrorMode", cls);
        f3997q = k.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        f3998r = k.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        f3999s = k.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        f4000t = k.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        f4001u = k.a.a("camerax.core.imageOutput.resolutionSelector", u1.c.class);
        f4002v = k.a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void z(q qVar) {
        boolean zC = qVar.C();
        boolean z11 = qVar.U(null) != null;
        if (zC && z11) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (qVar.y(null) != null) {
            if (zC || z11) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default boolean C() {
        return b(f3993m);
    }

    default int F() {
        return ((Integer) a(f3993m)).intValue();
    }

    default int K(int i11) {
        return ((Integer) g(f3994n, Integer.valueOf(i11))).intValue();
    }

    default List<Size> N(List<Size> list) {
        List list2 = (List) g(f4002v, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    default Size Q(Size size) {
        return (Size) g(f3998r, size);
    }

    default Size U(Size size) {
        return (Size) g(f3997q, size);
    }

    default int g0(int i11) {
        return ((Integer) g(f3996p, Integer.valueOf(i11))).intValue();
    }

    default Size i(Size size) {
        return (Size) g(f3999s, size);
    }

    default List<Pair<Integer, Size[]>> k(List<Pair<Integer, Size[]>> list) {
        return (List) g(f4000t, list);
    }

    default u1.c l() {
        return (u1.c) a(f4001u);
    }

    default int v(int i11) {
        return ((Integer) g(f3995o, Integer.valueOf(i11))).intValue();
    }

    default u1.c y(u1.c cVar) {
        return (u1.c) g(f4001u, cVar);
    }
}
