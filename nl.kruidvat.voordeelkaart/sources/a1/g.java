package a1;

import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.k;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import l1.n;
import t0.a;
import u0.x;

/* JADX INFO: compiled from: Camera2CameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f481d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    c.a<Void> f484g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f478a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f479b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f482e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a.C1072a f483f = new a.C1072a();

    public g(x xVar, Executor executor) {
        this.f480c = xVar;
        this.f481d = executor;
    }

    public static /* synthetic */ Object a(final g gVar, final c.a aVar) {
        gVar.f481d.execute(new Runnable() { // from class: a1.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f476a.q(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    public static /* synthetic */ Object b(final g gVar, final c.a aVar) {
        gVar.f481d.execute(new Runnable() { // from class: a1.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f473a.q(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    private void h(l lVar) {
        synchronized (this.f482e) {
            this.f483f.d(lVar);
        }
    }

    private void k() {
        synchronized (this.f482e) {
            this.f483f = new a.C1072a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        c.a<Void> aVar = this.f484g;
        if (aVar != null) {
            aVar.c(null);
            this.f484g = null;
        }
    }

    private void m(Exception exc) {
        c.a<Void> aVar = this.f484g;
        if (aVar != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            aVar.f(exc);
            this.f484g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(boolean z11) {
        if (this.f478a == z11) {
            return;
        }
        this.f478a = z11;
        if (!z11) {
            m(new CameraControl$OperationCanceledException("The camera control has became inactive."));
        } else if (this.f479b) {
            r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(c.a<Void> aVar) {
        this.f479b = true;
        m(new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options."));
        this.f484g = aVar;
        if (this.f478a) {
            r();
        }
    }

    private void r() {
        this.f480c.e0().h(new Runnable() { // from class: a1.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f475a.l();
            }
        }, this.f481d);
        this.f479b = false;
    }

    public com.google.common.util.concurrent.f<Void> g(l lVar) {
        h(lVar);
        return n.s(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: a1.a
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return g.a(this.f469a, aVar);
            }
        }));
    }

    public void i(a.C1072a c1072a) {
        synchronized (this.f482e) {
            c1072a.e(this.f483f.a(), k.c.ALWAYS_OVERRIDE);
        }
    }

    public com.google.common.util.concurrent.f<Void> j() {
        k();
        return n.s(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: a1.c
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return g.b(this.f472a, aVar);
            }
        }));
    }

    public t0.a n() {
        t0.a aVarC;
        synchronized (this.f482e) {
            aVarC = this.f483f.c();
        }
        return aVarC;
    }

    public void o(final boolean z11) {
        this.f481d.execute(new Runnable() { // from class: a1.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f470a.p(z11);
            }
        });
    }
}
