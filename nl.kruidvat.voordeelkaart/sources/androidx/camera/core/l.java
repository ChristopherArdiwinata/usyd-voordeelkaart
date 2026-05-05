package androidx.camera.core;

import androidx.camera.core.e;
import androidx.camera.core.l;
import i1.g1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
final class l extends j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final Executor f4099v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Object f4100w = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    o f4101x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b f4102y;

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final WeakReference<l> f4105d;

        b(o oVar, l lVar) {
            super(oVar);
            this.f4105d = new WeakReference<>(lVar);
            e(new e.a() { // from class: androidx.camera.core.m
                @Override // androidx.camera.core.e.a
                public final void d(o oVar2) {
                    l.b.g(this.f4106a, oVar2);
                }
            });
        }

        public static /* synthetic */ void g(b bVar, o oVar) {
            final l lVar = bVar.f4105d.get();
            if (lVar != null) {
                lVar.f4099v.execute(new Runnable() { // from class: androidx.camera.core.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        lVar.w();
                    }
                });
            }
        }
    }

    l(Executor executor) {
        this.f4099v = executor;
    }

    @Override // androidx.camera.core.j
    o d(g1 g1Var) {
        return g1Var.a();
    }

    @Override // androidx.camera.core.j
    void f() {
        synchronized (this.f4100w) {
            try {
                o oVar = this.f4101x;
                if (oVar != null) {
                    oVar.close();
                    this.f4101x = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.j
    void l(o oVar) {
        synchronized (this.f4100w) {
            try {
                if (!this.f4096u) {
                    oVar.close();
                    return;
                }
                if (this.f4102y == null) {
                    b bVar = new b(oVar, this);
                    this.f4102y = bVar;
                    l1.n.j(e(bVar), new a(bVar), k1.a.a());
                } else {
                    if (oVar.v1().d() <= this.f4102y.v1().d()) {
                        oVar.close();
                    } else {
                        o oVar2 = this.f4101x;
                        if (oVar2 != null) {
                            oVar2.close();
                        }
                        this.f4101x = oVar;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        synchronized (this.f4100w) {
            try {
                this.f4102y = null;
                o oVar = this.f4101x;
                if (oVar != null) {
                    this.f4101x = null;
                    l(oVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    class a implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f4103a;

        a(b bVar) {
            this.f4103a = bVar;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            this.f4103a.close();
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
        }
    }
}
