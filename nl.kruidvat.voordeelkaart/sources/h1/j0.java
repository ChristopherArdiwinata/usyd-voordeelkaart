package h1;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import i1.g1;
import i1.p2;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: NoMetadataImageReader.java */
/* JADX INFO: loaded from: classes.dex */
public class j0 implements i1.g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1.g1 f33484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v0 f33485b;

    j0(i1.g1 g1Var) {
        this.f33484a = g1Var;
    }

    public static /* synthetic */ void d(j0 j0Var, g1.a aVar, i1.g1 g1Var) {
        j0Var.getClass();
        aVar.a(j0Var);
    }

    private androidx.camera.core.o l(androidx.camera.core.o oVar) {
        if (oVar == null) {
            return null;
        }
        p2 p2VarB = this.f33485b == null ? p2.b() : p2.a(new Pair(this.f33485b.j(), this.f33485b.i().get(0)));
        this.f33485b = null;
        return new androidx.camera.core.s(oVar, new Size(oVar.c(), oVar.b()), new m1.b(new v1.l(p2VarB, oVar.v1().d())));
    }

    @Override // i1.g1
    public androidx.camera.core.o a() {
        return l(this.f33484a.a());
    }

    @Override // i1.g1
    public int b() {
        return this.f33484a.b();
    }

    @Override // i1.g1
    public int c() {
        return this.f33484a.c();
    }

    @Override // i1.g1
    public void close() {
        this.f33484a.close();
    }

    @Override // i1.g1
    public int e() {
        return this.f33484a.e();
    }

    @Override // i1.g1
    public void f() {
        this.f33484a.f();
    }

    @Override // i1.g1
    public int g() {
        return this.f33484a.g();
    }

    @Override // i1.g1
    public Surface getSurface() {
        return this.f33484a.getSurface();
    }

    @Override // i1.g1
    public void h(final g1.a aVar, Executor executor) {
        this.f33484a.h(new g1.a() { // from class: h1.i0
            @Override // i1.g1.a
            public final void a(i1.g1 g1Var) {
                j0.d(this.f33480a, aVar, g1Var);
            }
        }, executor);
    }

    @Override // i1.g1
    public androidx.camera.core.o i() {
        return l(this.f33484a.i());
    }

    void j(v0 v0Var) {
        n7.g.j(this.f33485b == null, "Pending request should be null");
        this.f33485b = v0Var;
    }

    void k() {
        this.f33485b = null;
    }
}
