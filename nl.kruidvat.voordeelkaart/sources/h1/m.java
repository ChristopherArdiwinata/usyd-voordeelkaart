package h1;

import java.util.List;

/* JADX INFO: compiled from: CameraRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<androidx.camera.core.impl.i> f33493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a1 f33494b;

    public m(List<androidx.camera.core.impl.i> list, a1 a1Var) {
        this.f33493a = list;
        this.f33494b = a1Var;
    }

    List<androidx.camera.core.impl.i> a() {
        return this.f33493a;
    }

    boolean b() {
        return this.f33494b.isAborted();
    }
}
