package v1;

import androidx.camera.core.impl.CameraControlInternal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import v1.g;

/* JADX INFO: compiled from: VirtualCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class p extends androidx.camera.core.impl.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g.a f77138c;

    p(CameraControlInternal cameraControlInternal, g.a aVar) {
        super(cameraControlInternal);
        this.f77138c = aVar;
    }

    private int m(androidx.camera.core.impl.i iVar) {
        Integer num = (Integer) iVar.g().g(androidx.camera.core.impl.i.f3965j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    private int n(androidx.camera.core.impl.i iVar) {
        Integer num = (Integer) iVar.g().g(androidx.camera.core.impl.i.f3964i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    @Override // androidx.camera.core.impl.m, androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> c(final List<androidx.camera.core.impl.i> list, int i11, int i12) {
        n7.g.b(list.size() == 1, "Only support one capture config.");
        final com.google.common.util.concurrent.f<h1.l> fVarG = g(i11, 1);
        return l1.n.k(Collections.singletonList(l1.d.a(fVarG).e(new l1.a() { // from class: v1.m
            @Override // l1.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return ((h1.l) fVarG.get()).a();
            }
        }, k1.a.a()).e(new l1.a() { // from class: v1.n
            @Override // l1.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                p pVar = this.f77135a;
                List list2 = list;
                return pVar.f77138c.a(pVar.m((androidx.camera.core.impl.i) list2.get(0)), pVar.n((androidx.camera.core.impl.i) list2.get(0)));
            }
        }, k1.a.a()).e(new l1.a() { // from class: v1.o
            @Override // l1.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return ((h1.l) fVarG.get()).b();
            }
        }, k1.a.a())));
    }
}
