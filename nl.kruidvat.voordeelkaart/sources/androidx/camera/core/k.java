package androidx.camera.core;

import i1.g1;

/* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
final class k extends j {
    k() {
    }

    @Override // androidx.camera.core.j
    o d(g1 g1Var) {
        return g1Var.i();
    }

    @Override // androidx.camera.core.j
    void l(o oVar) {
        l1.n.j(e(oVar), new a(oVar), k1.a.a());
    }

    @Override // androidx.camera.core.j
    void f() {
    }

    /* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
    class a implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f4097a;

        a(o oVar) {
            this.f4097a = oVar;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            this.f4097a.close();
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
        }
    }
}
