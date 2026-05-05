package s1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ProcessingException;
import b1.n1;
import b1.y0;
import i1.e0;
import j1.v;
import j1.w;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import r1.n0;
import r1.r0;
import r1.z0;

/* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final r0 f66951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final e0 f66952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final e0 f66953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f66954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f66955e;

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    class a implements l1.c<n1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f66956a;

        a(n0 n0Var) {
            this.f66956a = n0Var;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            if (this.f66956a.t() == 2 && (th2 instanceof CancellationException)) {
                y0.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            y0.m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + z0.a(this.f66956a.t()), th2);
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(n1 n1Var) {
            n7.g.g(n1Var);
            try {
                r.this.f66951a.c(n1Var);
            } catch (ProcessingException e11) {
                y0.d("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e11);
            }
        }
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static abstract class b {
        public static b d(n0 n0Var, n0 n0Var2, List<d> list) {
            return new s1.b(n0Var, n0Var2, list);
        }

        public abstract List<d> a();

        public abstract n0 b();

        public abstract n0 c();
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static class c extends HashMap<d, n0> {
    }

    public r(e0 e0Var, e0 e0Var2, r0 r0Var) {
        this.f66952b = e0Var;
        this.f66953c = e0Var2;
        this.f66951a = r0Var;
    }

    public static /* synthetic */ void a(r rVar) {
        c cVar = rVar.f66954d;
        if (cVar != null) {
            Iterator<n0> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(e0 e0Var, e0 e0Var2, n0 n0Var, n0 n0Var2, Map.Entry<d, n0> entry) {
        n0 value = entry.getValue();
        y0.a("DualSurfaceProcessorNode", "     -> outputEdge = " + value);
        Size sizeF = n0Var.s().f();
        Rect rectA = entry.getKey().a().a();
        if (!n0Var.u()) {
            e0Var = null;
        }
        n1.a aVarF = n1.a.f(sizeF, rectA, e0Var, entry.getKey().a().c(), entry.getKey().a().g());
        Size sizeF2 = n0Var2.s().f();
        Rect rectA2 = entry.getKey().b().a();
        if (!n0Var2.u()) {
            e0Var2 = null;
        }
        l1.n.j(value.j(entry.getKey().a().b(), aVarF, n1.a.f(sizeF2, rectA2, e0Var2, entry.getKey().b().c(), entry.getKey().b().g())), new a(value), k1.a.d());
    }

    private void e(e0 e0Var, e0 e0Var2, n0 n0Var, n0 n0Var2, Map<d, n0> map) {
        for (final Map.Entry<d, n0> entry : map.entrySet()) {
            final e0 e0Var3 = e0Var;
            final e0 e0Var4 = e0Var2;
            final n0 n0Var3 = n0Var;
            final n0 n0Var4 = n0Var2;
            c(e0Var3, e0Var4, n0Var3, n0Var4, entry);
            entry.getValue().e(new Runnable() { // from class: s1.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66945a.c(e0Var3, e0Var4, n0Var3, n0Var4, entry);
                }
            });
            e0Var = e0Var3;
            e0Var2 = e0Var4;
            n0Var = n0Var3;
            n0Var2 = n0Var4;
        }
    }

    private void f(e0 e0Var, n0 n0Var, boolean z11) {
        try {
            this.f66951a.d(n0Var.l(e0Var, z11));
        } catch (ProcessingException e11) {
            y0.d("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e11);
        }
    }

    private n0 h(n0 n0Var, t1.f fVar) {
        Rect rectA = fVar.a();
        int iC = fVar.c();
        boolean zG = fVar.g();
        Matrix matrix = new Matrix(n0Var.r());
        matrix.postConcat(w.e(new RectF(rectA), w.r(fVar.d()), iC, zG));
        n7.g.a(w.j(w.f(rectA, iC), fVar.d()));
        Rect rectP = w.p(fVar.d());
        return new n0(fVar.e(), fVar.b(), n0Var.s().i().f(fVar.d()).a(), matrix, false, rectP, n0Var.q() - iC, -1, n0Var.w() != zG);
    }

    public void d() {
        this.f66951a.a();
        v.e(new Runnable() { // from class: s1.p
            @Override // java.lang.Runnable
            public final void run() {
                r.a(this.f66944a);
            }
        });
    }

    public c g(b bVar) {
        v.b();
        y0.a("DualSurfaceProcessorNode", "DualSurfaceProcessorNode Transform Processor = " + this.f66951a + "\n   primary input = " + bVar.b() + "\n   secondary input = " + bVar.c());
        Iterator<d> it = bVar.a().iterator();
        while (it.hasNext()) {
            y0.a("SurfaceProcessorNode", "   outputConfig = " + it.next());
        }
        this.f66955e = bVar;
        this.f66954d = new c();
        n0 n0VarB = this.f66955e.b();
        n0 n0VarC = this.f66955e.c();
        for (d dVar : this.f66955e.a()) {
            this.f66954d.put(dVar, h(n0VarB, dVar.a()));
        }
        f(this.f66952b, n0VarB, true);
        f(this.f66953c, n0VarC, false);
        e(this.f66952b, this.f66953c, n0VarB, n0VarC, this.f66954d);
        return this.f66954d;
    }
}
