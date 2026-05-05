package i1;

import androidx.camera.core.impl.CameraControlInternal;
import i1.e0;
import java.util.Collection;

/* JADX INFO: compiled from: AdapterCameraInternal.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f35861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f35862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f35863c;

    public e(e0 e0Var, d dVar) {
        this.f35861a = e0Var;
        this.f35862b = dVar;
        this.f35863c = new c(e0Var.h(), dVar.s().H(null));
    }

    @Override // i1.e0
    public com.google.common.util.concurrent.f<Void> a() {
        return this.f35861a.a();
    }

    @Override // i1.e0, b1.i
    public b1.p b() {
        return this.f35862b;
    }

    @Override // i1.e0
    public v1<e0.a> c() {
        return this.f35861a.c();
    }

    @Override // b1.a2.c
    public void e(b1.a2 a2Var) {
        this.f35861a.e(a2Var);
    }

    @Override // b1.a2.c
    public void f(b1.a2 a2Var) {
        this.f35861a.f(a2Var);
    }

    @Override // b1.a2.c
    public void g(b1.a2 a2Var) {
        this.f35861a.g(a2Var);
    }

    @Override // i1.e0
    public CameraControlInternal h() {
        return this.f35863c;
    }

    @Override // i1.e0
    public androidx.camera.core.impl.f i() {
        return this.f35861a.i();
    }

    @Override // i1.e0
    public void j(boolean z11) {
        this.f35861a.j(z11);
    }

    @Override // i1.e0
    public void k(Collection<b1.a2> collection) {
        this.f35861a.k(collection);
    }

    @Override // i1.e0
    public void l(Collection<b1.a2> collection) {
        this.f35861a.l(collection);
    }

    @Override // i1.e0
    public d0 m() {
        return this.f35862b;
    }

    @Override // b1.a2.c
    public void n(b1.a2 a2Var) {
        this.f35861a.n(a2Var);
    }

    @Override // i1.e0
    public boolean o() {
        return this.f35861a.o();
    }

    @Override // i1.e0
    public void p(androidx.camera.core.impl.f fVar) {
        this.f35861a.p(fVar);
    }

    @Override // i1.e0
    public boolean q() {
        return this.f35861a.q();
    }

    @Override // i1.e0
    public void r(boolean z11) {
        this.f35861a.r(z11);
    }
}
