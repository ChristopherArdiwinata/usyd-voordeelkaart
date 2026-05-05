package h1;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.core.e;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;
import androidx.camera.core.internal.utils.ImageUtil;
import h1.b1;
import h1.x;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImagePipeline.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f33446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final p1.b f33447g = new p1.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.impl.o f33448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.core.impl.i f33449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f33450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u0 f33451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x.c f33452e;

    public d0(androidx.camera.core.impl.o oVar, Size size, CameraCharacteristics cameraCharacteristics, b1.j jVar, boolean z11, k0 k0Var) {
        j1.v.b();
        this.f33448a = oVar;
        this.f33449b = i.a.j(oVar).h();
        x xVar = new x();
        this.f33450c = xVar;
        Executor executorM0 = oVar.m0(k1.a.c());
        Objects.requireNonNull(executorM0);
        u0 u0Var = new u0(executorM0, cameraCharacteristics, jVar != null ? new r1.y(jVar) : null);
        this.f33451d = u0Var;
        ArrayList arrayList = new ArrayList();
        if (oVar.Y() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            arrayList.add(Integer.valueOf(i()));
        }
        x.c cVarN = x.c.n(size, oVar.o(), arrayList, z11, oVar.l0(), k0Var);
        this.f33452e = cVarN;
        u0Var.r(xVar.s(cVarN));
    }

    private m b(int i11, i1.v0 v0Var, l1 l1Var, a1 a1Var) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(v0Var.hashCode());
        List<androidx.camera.core.impl.j> listA = v0Var.a();
        Objects.requireNonNull(listA);
        for (androidx.camera.core.impl.j jVar : listA) {
            i.a aVar = new i.a();
            aVar.u(this.f33449b.k());
            aVar.e(this.f33449b.g());
            aVar.a(l1Var.q());
            aVar.f(this.f33452e.l());
            if (this.f33452e.e().size() > 1 && this.f33452e.j() != null) {
                aVar.f(this.f33452e.j());
            }
            boolean zL = l();
            if (zL) {
                DeferrableSurface deferrableSurfaceG = this.f33452e.g();
                Objects.requireNonNull(deferrableSurfaceG);
                aVar.f(deferrableSurfaceG);
            }
            aVar.s(zL);
            if (ImageUtil.h(this.f33452e.d()) || ImageUtil.i(this.f33452e.d())) {
                if (f33447g.a()) {
                    aVar.d(androidx.camera.core.impl.i.f3964i, Integer.valueOf(l1Var.n()));
                }
                aVar.d(androidx.camera.core.impl.i.f3965j, Integer.valueOf(g(l1Var)));
            }
            aVar.e(jVar.a().g());
            aVar.g(strValueOf, Integer.valueOf(jVar.getId()));
            aVar.q(i11);
            aVar.c(this.f33452e.a());
            if (this.f33452e.e().size() > 1 && this.f33452e.i() != null) {
                aVar.c(this.f33452e.i());
            }
            arrayList.add(aVar.h());
        }
        return new m(arrayList, a1Var);
    }

    private i1.v0 c() {
        i1.v0 v0VarH0 = this.f33448a.h0(b1.d0.b());
        Objects.requireNonNull(v0VarH0);
        return v0VarH0;
    }

    private v0 d(int i11, i1.v0 v0Var, l1 l1Var, a1 a1Var, com.google.common.util.concurrent.f<Void> fVar) {
        return new v0(v0Var, l1Var, a1Var, fVar, i11);
    }

    private int i() {
        Integer num = (Integer) this.f33448a.g(androidx.camera.core.impl.o.T, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f33448a.g(androidx.camera.core.impl.p.f3990j, null);
        if (num2 == null || num2.intValue() != 4101) {
            return (num2 == null || num2.intValue() != 32) ? 256 : 32;
        }
        return 4101;
    }

    private boolean l() {
        return this.f33452e.g() != null;
    }

    public void a() {
        j1.v.b();
        this.f33450c.n();
        this.f33451d.n();
    }

    n7.c<m, v0> e(l1 l1Var, a1 a1Var, com.google.common.util.concurrent.f<Void> fVar) {
        j1.v.b();
        i1.v0 v0VarC = c();
        int i11 = f33446f;
        f33446f = i11 + 1;
        return new n7.c<>(b(i11, v0VarC, l1Var, a1Var), d(i11, v0VarC, l1Var, a1Var, fVar));
    }

    public w.b f(Size size) {
        w.b bVarQ = w.b.q(this.f33448a, size);
        bVarQ.h(this.f33452e.l());
        if (this.f33452e.e().size() > 1 && this.f33452e.j() != null) {
            bVarQ.h(this.f33452e.j());
        }
        if (this.f33452e.g() != null) {
            bVarQ.v(this.f33452e.g());
        }
        return bVarQ;
    }

    int g(l1 l1Var) {
        return ((l1Var.l() != null) && j1.w.h(l1Var.i(), this.f33452e.k())) ? l1Var.h() == 0 ? 100 : 95 : l1Var.k();
    }

    public int h() {
        j1.v.b();
        return this.f33450c.i();
    }

    void j(b1.a aVar) {
        j1.v.b();
        this.f33452e.b().accept(aVar);
    }

    public void k(e.a aVar) {
        j1.v.b();
        this.f33450c.r(aVar);
    }

    void m(v0 v0Var) {
        j1.v.b();
        this.f33452e.h().accept(v0Var);
    }
}
