package androidx.camera.core.impl;

import androidx.camera.core.impl.w;
import b1.p0;
import java.util.List;

/* JADX INFO: compiled from: ForwardingCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements CameraControlInternal {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraControlInternal f3986b;

    public m(CameraControlInternal cameraControlInternal) {
        this.f3986b = cameraControlInternal;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a() {
        this.f3986b.a();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void b(w.b bVar) {
        this.f3986b.b(bVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> c(List<i> list, int i11, int i12) {
        return this.f3986b.c(list, i11, i12);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void d(int i11) {
        this.f3986b.d(i11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public k e() {
        return this.f3986b.e();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void f(k kVar) {
        this.f3986b.f(kVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<h1.l> g(int i11, int i12) {
        return this.f3986b.g(i11, i12);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void h() {
        this.f3986b.h();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void i(p0.j jVar) {
        this.f3986b.i(jVar);
    }
}
