package r1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.camera.core.ProcessingException;
import androidx.core.util.Consumer;
import b1.n1;
import b1.z1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: SurfaceProcessorNode.java */
/* JADX INFO: loaded from: classes.dex */
public class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final r0 f64393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i1.e0 f64394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f64395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f64396d;

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    class a implements l1.c<n1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f64397a;

        a(n0 n0Var) {
            this.f64397a = n0Var;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            if (this.f64397a.t() == 2 && (th2 instanceof CancellationException)) {
                b1.y0.a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            b1.y0.m("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + z0.a(this.f64397a.t()), th2);
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(n1 n1Var) {
            n7.g.g(n1Var);
            try {
                v0.this.f64393a.c(n1Var);
            } catch (ProcessingException e11) {
                b1.y0.d("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e11);
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static abstract class b {
        public static b c(n0 n0Var, List<t1.f> list) {
            return new r1.c(n0Var, list);
        }

        public abstract List<t1.f> a();

        public abstract n0 b();
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static class c extends HashMap<t1.f, n0> {
    }

    public v0(i1.e0 e0Var, r0 r0Var) {
        this.f64394b = e0Var;
        this.f64393a = r0Var;
    }

    public static /* synthetic */ void b(Map map, z1.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int iB = hVar.b() - ((t1.f) entry.getKey()).c();
            if (((t1.f) entry.getKey()).g()) {
                iB = -iB;
            }
            ((n0) entry.getValue()).z(j1.w.u(iB), -1);
        }
    }

    public static /* synthetic */ void c(v0 v0Var) {
        c cVar = v0Var.f64395c;
        if (cVar != null) {
            Iterator<n0> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(n0 n0Var, Map.Entry<t1.f, n0> entry) {
        n0 value = entry.getValue();
        b1.y0.a("SurfaceProcessorNode", "     -> outputEdge = " + value);
        l1.n.j(value.j(entry.getKey().b(), n1.a.f(n0Var.s().f(), entry.getKey().a(), n0Var.u() ? this.f64394b : null, entry.getKey().c(), entry.getKey().g()), null), new a(value), k1.a.d());
    }

    private void g(final n0 n0Var, Map<t1.f, n0> map) {
        for (final Map.Entry<t1.f, n0> entry : map.entrySet()) {
            d(n0Var, entry);
            entry.getValue().e(new Runnable() { // from class: r1.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f64373a.d(n0Var, entry);
                }
            });
        }
    }

    private void h(n0 n0Var) {
        try {
            this.f64393a.d(n0Var.k(this.f64394b));
        } catch (ProcessingException e11) {
            b1.y0.d("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e11);
        }
    }

    private n0 k(n0 n0Var, t1.f fVar) {
        Rect rectP;
        Rect rectA = fVar.a();
        int iC = fVar.c();
        boolean zG = fVar.g();
        Matrix matrix = new Matrix(n0Var.r());
        Matrix matrixE = j1.w.e(new RectF(rectA), j1.w.r(fVar.d()), iC, zG);
        matrix.postConcat(matrixE);
        n7.g.a(j1.w.j(j1.w.f(rectA, iC), fVar.d()));
        if (fVar.k()) {
            n7.g.b(fVar.a().contains(n0Var.n()), String.format("Output crop rect %s must contain input crop rect %s", fVar.a(), n0Var.n()));
            rectP = new Rect();
            RectF rectF = new RectF(n0Var.n());
            matrixE.mapRect(rectF);
            rectF.round(rectP);
        } else {
            rectP = j1.w.p(fVar.d());
        }
        Rect rect = rectP;
        return new n0(fVar.e(), fVar.b(), n0Var.s().i().f(fVar.d()).a(), matrix, false, rect, n0Var.q() - iC, -1, n0Var.w() != zG);
    }

    public r0 e() {
        return this.f64393a;
    }

    public void f() {
        this.f64393a.a();
        j1.v.e(new Runnable() { // from class: r1.u0
            @Override // java.lang.Runnable
            public final void run() {
                v0.c(this.f64390a);
            }
        });
    }

    void i(n0 n0Var, final Map<t1.f, n0> map) {
        n0Var.f(new Consumer() { // from class: r1.t0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                v0.b(map, (z1.h) obj);
            }
        });
    }

    public c j(b bVar) {
        j1.v.b();
        b1.y0.a("SurfaceProcessorNode", "SurfaceProcessorNode Transform (Processor=" + this.f64393a + "\n   inputEdge = " + bVar.b());
        Iterator<t1.f> it = bVar.a().iterator();
        while (it.hasNext()) {
            b1.y0.a("SurfaceProcessorNode", "   outputConfig = " + it.next());
        }
        this.f64396d = bVar;
        this.f64395c = new c();
        n0 n0VarB = bVar.b();
        for (t1.f fVar : bVar.a()) {
            this.f64395c.put(fVar, k(n0VarB, fVar));
        }
        h(n0VarB);
        g(n0VarB, this.f64395c);
        i(n0VarB, this.f64395c);
        return this.f64395c;
    }
}
