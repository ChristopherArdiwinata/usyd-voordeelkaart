package v1;

import androidx.camera.core.impl.CameraControlInternal;
import b1.a2;
import i1.d0;
import i1.e0;
import i1.v1;
import j1.v;
import java.util.Collection;
import v1.g;

/* JADX INFO: compiled from: VirtualCamera.java */
/* JADX INFO: loaded from: classes.dex */
class j implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f77114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f77115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f77116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a2.c f77117d;

    j(e0 e0Var, a2.c cVar, g.a aVar) {
        this.f77114a = e0Var;
        this.f77117d = cVar;
        this.f77115b = new p(e0Var.h(), aVar);
        this.f77116c = new q(e0Var.m());
    }

    @Override // i1.e0
    public com.google.common.util.concurrent.f<Void> a() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // i1.e0
    public v1<e0.a> c() {
        return this.f77114a.c();
    }

    @Override // b1.a2.c
    public void e(a2 a2Var) {
        v.b();
        this.f77117d.e(a2Var);
    }

    @Override // b1.a2.c
    public void f(a2 a2Var) {
        v.b();
        this.f77117d.f(a2Var);
    }

    @Override // b1.a2.c
    public void g(a2 a2Var) {
        v.b();
        this.f77117d.g(a2Var);
    }

    @Override // i1.e0
    public CameraControlInternal h() {
        return this.f77115b;
    }

    @Override // i1.e0
    public void k(Collection<a2> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // i1.e0
    public void l(Collection<a2> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // i1.e0
    public d0 m() {
        return this.f77116c;
    }

    @Override // b1.a2.c
    public void n(a2 a2Var) {
        v.b();
        this.f77117d.n(a2Var);
    }

    @Override // i1.e0
    public boolean q() {
        return false;
    }

    void s(int i11) {
        this.f77116c.s(i11);
    }
}
