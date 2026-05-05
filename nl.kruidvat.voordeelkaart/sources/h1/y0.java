package h1;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.concurrent.futures.c;
import b1.p0;
import h1.l1;
import java.util.Objects;

/* JADX INFO: compiled from: RequestWithCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class y0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1 f33568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l1.a f33569b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Void> f33572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.a<Void> f33573f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.common.util.concurrent.f<Void> f33576i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33574g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f33575h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f33570c = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: h1.w0
        @Override // androidx.concurrent.futures.c.InterfaceC0062c
        public final Object a(c.a aVar) {
            return y0.h(this.f33549a, aVar);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f33571d = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: h1.x0
        @Override // androidx.concurrent.futures.c.InterfaceC0062c
        public final Object a(c.a aVar) {
            return y0.i(this.f33566a, aVar);
        }
    });

    y0(l1 l1Var, l1.a aVar) {
        this.f33568a = l1Var;
        this.f33569b = aVar;
    }

    public static /* synthetic */ Object h(y0 y0Var, c.a aVar) {
        y0Var.f33572e = aVar;
        return "CaptureCompleteFuture";
    }

    public static /* synthetic */ Object i(y0 y0Var, c.a aVar) {
        y0Var.f33573f = aVar;
        return "RequestCompleteFuture";
    }

    private void j(ImageCaptureException imageCaptureException) {
        j1.v.b();
        this.f33574g = true;
        com.google.common.util.concurrent.f<Void> fVar = this.f33576i;
        Objects.requireNonNull(fVar);
        fVar.cancel(true);
        this.f33572e.f(imageCaptureException);
        this.f33573f.c(null);
    }

    private void m() {
        n7.g.j(this.f33570c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    private void p() {
        if (!this.f33568a.s() || this.f33568a.r()) {
            if (!this.f33568a.s()) {
                n7.g.j(!this.f33571d.isDone(), "The callback can only complete once.");
            }
            this.f33573f.c(null);
        }
    }

    private void q(ImageCaptureException imageCaptureException) {
        j1.v.b();
        this.f33568a.v(imageCaptureException);
    }

    @Override // h1.a1
    public void a(Bitmap bitmap) {
        j1.v.b();
        if (this.f33574g) {
            return;
        }
        this.f33568a.w(bitmap);
    }

    @Override // h1.a1
    public void b() {
        j1.v.b();
        if (this.f33574g || this.f33575h) {
            return;
        }
        this.f33575h = true;
        this.f33568a.j();
        p0.g gVarL = this.f33568a.l();
        if (gVarL != null) {
            gVarL.b();
        }
    }

    @Override // h1.a1
    public void c(ImageCaptureException imageCaptureException) {
        j1.v.b();
        if (this.f33574g) {
            return;
        }
        m();
        p();
        q(imageCaptureException);
    }

    @Override // h1.a1
    public void d(androidx.camera.core.o oVar) {
        j1.v.b();
        if (this.f33574g) {
            oVar.close();
            return;
        }
        m();
        p();
        this.f33568a.x(oVar);
    }

    @Override // h1.a1
    public void e(ImageCaptureException imageCaptureException) {
        j1.v.b();
        if (this.f33574g) {
            return;
        }
        boolean zF = this.f33568a.f();
        if (!zF) {
            q(imageCaptureException);
        }
        p();
        this.f33572e.f(imageCaptureException);
        if (zF) {
            this.f33569b.f(this.f33568a);
        }
    }

    @Override // h1.a1
    public void f() {
        j1.v.b();
        if (this.f33574g) {
            return;
        }
        if (!this.f33575h) {
            b();
        }
        this.f33572e.c(null);
    }

    @Override // h1.a1
    public void g(p0.i iVar) {
        j1.v.b();
        if (this.f33574g) {
            return;
        }
        m();
        p();
        this.f33568a.y(iVar);
    }

    @Override // h1.a1
    public boolean isAborted() {
        return this.f33574g;
    }

    void k(ImageCaptureException imageCaptureException) {
        j1.v.b();
        if (this.f33571d.isDone()) {
            return;
        }
        j(imageCaptureException);
        q(imageCaptureException);
    }

    void l() {
        j1.v.b();
        if (this.f33571d.isDone()) {
            return;
        }
        j(new ImageCaptureException(3, "The request is aborted silently and retried.", null));
        this.f33569b.f(this.f33568a);
    }

    com.google.common.util.concurrent.f<Void> n() {
        j1.v.b();
        return this.f33570c;
    }

    com.google.common.util.concurrent.f<Void> o() {
        j1.v.b();
        return this.f33571d;
    }

    @Override // h1.a1
    public void onCaptureProcessProgressed(int i11) {
        j1.v.b();
        if (this.f33574g) {
            return;
        }
        this.f33568a.u(i11);
    }

    public void r(com.google.common.util.concurrent.f<Void> fVar) {
        j1.v.b();
        n7.g.j(this.f33576i == null, "CaptureRequestFuture can only be set once.");
        this.f33576i = fVar;
    }
}
