package androidx.camera.core.impl;

import androidx.camera.core.impl.k;
import b1.f0;

/* JADX INFO: compiled from: ImageInputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface p extends v {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k.a<Integer> f3990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k.a<Integer> f3991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k.a<f0> f3992l;

    static {
        Class cls = Integer.TYPE;
        f3990j = k.a.a("camerax.core.imageInput.inputFormat", cls);
        f3991k = k.a.a("camerax.core.imageInput.secondaryInputFormat", cls);
        f3992l = k.a.a("camerax.core.imageInput.inputDynamicRange", f0.class);
    }

    default f0 M() {
        return (f0) n7.g.g((f0) g(f3992l, f0.f9408c));
    }

    default boolean P() {
        return b(f3992l);
    }

    default int Y() {
        return ((Integer) g(f3991k, 0)).intValue();
    }

    default int o() {
        return ((Integer) a(f3990j)).intValue();
    }
}
